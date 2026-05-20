package controller.commands;

import controller.interfaces.ICommand;
import controller.interfaces.IUndoable;
import model.Point;
import model.ShapeAttributes;
import model.ShapeList;
import model.createshapes.ShapeFactory;
import model.interfaces.IShape;
import model.persistence.CommandHistory;

public class CreateShape implements ICommand, IUndoable {
    private IShape ishape;
    private final ShapeList shapeList;
    private final Point startPoint;
    private final Point endPoint;
    private final ShapeAttributes shapeAttributes;

    public CreateShape(ShapeList shapeList, ShapeAttributes shapeAttributes, Point startPoint, Point endPoint) {
        this.shapeList = shapeList;
        this.shapeAttributes = shapeAttributes;

        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    @Override
    public void execute() {
        ishape = ShapeFactory.createShape(shapeAttributes, startPoint, endPoint);
        shapeList.add(ishape);
        CommandHistory.add(this);
    }

    @Override
    public void undo() {
        shapeList.remove(ishape);
    }

    @Override
    public void redo() {
        shapeList.add(ishape);
    }

}
