package controller.commands;

import controller.interfaces.ICommand;
import controller.interfaces.IUndoable;
import model.*;
import model.interfaces.IShape;
import model.persistence.CommandHistory;
import model.createshapes.GroupedShapes;
import model.createshapes.ShapeFactory;

import java.util.ArrayList;

public class PasteCommand implements ICommand, IUndoable {
    private static final int PASTE_OFFSET = 50;

    private final ShapeList shapeList;
    private final ArrayList<IShape> pastedShapeList = new ArrayList<>();
    private final Point startPoint = new Point();
    private final Point endPoint = new Point();

    ShapeAttributes shapeAttributes;
    IShape shapeToPaste;


    public PasteCommand(ShapeList shapeList) {
        this.shapeList = shapeList;
    }

    @Override
    public void execute() {
        if (!(shapeList.getCopyList().isEmpty())) {
            for (IShape shape : shapeList.getCopyList()) {
                shapeToPaste = shape;

                startPoint.x = shapeToPaste.getStartX() + PASTE_OFFSET;
                startPoint.y = shapeToPaste.getStartY() + PASTE_OFFSET;
                endPoint.x = shapeToPaste.getEndX() + PASTE_OFFSET;
                endPoint.y = shapeToPaste.getEndY() + PASTE_OFFSET;

                if (shape.getIShapeType().equals("GROUP")) {
                    shapeToPaste = new GroupedShapes(startPoint, endPoint, PASTE_OFFSET);
                    createGroupToPaste(shape, shapeToPaste);
                    shapeToPaste.move(PASTE_OFFSET, PASTE_OFFSET);
                } else {
                    shapeAttributes = new ShapeAttributes(shape.getShapeType(), shape.getShapeShadingType(), shape.getPrimaryColor(), shape.getSecondaryColor());
                    shapeToPaste = ShapeFactory.createShape(shapeAttributes, startPoint, endPoint);
                }
                pastedShapeList.add(shapeToPaste);
            }
            for (IShape shape : pastedShapeList) {
                shapeList.add(shape);
            }
            CommandHistory.add(this);
        }
    }

    private void createGroupToPaste(IShape shape, IShape shapeToPaste) {
        for (IShape s : shape.getChildren()) {
            createGroupToPasteRecursive(s, shapeToPaste);
        }
    }

    private void createGroupToPasteRecursive(IShape shape, IShape shapeToPaste) {
        if (shape.getIShapeType().equals("GROUP")) {
            for (IShape s : shape.getChildren()) {
                createGroupToPasteRecursive(s, shapeToPaste);
            }

        } else {
            startPoint.x = shape.getStartX() + PASTE_OFFSET;
            startPoint.y = shape.getStartY() + PASTE_OFFSET;
            endPoint.x = shape.getEndX() + PASTE_OFFSET;
            endPoint.y = shape.getEndY() + PASTE_OFFSET;

            shapeAttributes = new ShapeAttributes(shape.getShapeType(), shape.getShapeShadingType(), shape.getPrimaryColor(), shape.getSecondaryColor());
            shapeToPaste.getChildren().add(ShapeFactory.createShape(shapeAttributes, startPoint, endPoint));
        }
    }

    @Override
    public void undo() {
        for (IShape shape : pastedShapeList) {
            shapeList.remove(shape);
        }
    }

    @Override
    public void redo() {
        for (IShape shape : pastedShapeList) {
            shapeList.add(shape);
        }
    }
}
