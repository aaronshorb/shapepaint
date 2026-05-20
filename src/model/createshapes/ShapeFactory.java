package model.createshapes;

import model.Point;
import model.ShapeAttributes;
import model.interfaces.IShape;

public class ShapeFactory {
    private ShapeFactory() {
    }

    public static IShape createShape(ShapeAttributes shapeAttributes, Point startPoint, Point endPoint) {
        return switch (shapeAttributes.getShapeType()) {
            case RECTANGLE -> createRectangle(shapeAttributes, startPoint, endPoint);
            case ELLIPSE -> createEllipse(shapeAttributes, startPoint, endPoint);
            case TRIANGLE -> createTriangle(shapeAttributes, startPoint, endPoint);
        };
    }

    public static IShape createRectangle(ShapeAttributes shapeAttributes, Point startPoint, Point endPoint){
        int startX = startPoint.getX();
        int startY = startPoint.getY();
        int endX = endPoint.getX();
        int endY = endPoint.getY();

        return new Rectangle(shapeAttributes, startX, startY, endX, endY);
    }

    public static IShape createEllipse(ShapeAttributes shapeAttributes, Point startPoint, Point endPoint){
        int startX = startPoint.getX();
        int startY = startPoint.getY();
        int endX = endPoint.getX();
        int endY = endPoint.getY();

        return new Ellipse(shapeAttributes, startX, startY, endX, endY);
    }

    public static IShape createTriangle(ShapeAttributes shapeAttributes, Point startPoint, Point endPoint){
        int startX = startPoint.getX();
        int startY = startPoint.getY();
        int endX = endPoint.getX();
        int endY = endPoint.getY();

        int[] xPoints = new int[]{startX, endX, startX};
        int[] yPoints = new int[]{startY, endY, endY};

        return new Triangle(shapeAttributes, startX, startY, endX, endY, xPoints, yPoints);
    }
}
