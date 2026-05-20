package main;

import controller.ShapePaintController;
import model.ShapeList;
import model.persistence.ApplicationState;
import view.ClickHandler;
import view.gui.Gui;
import view.gui.GuiWindow;
import view.gui.PaintCanvas;
import view.interfaces.IGuiWindow;
import view.interfaces.IUiModule;

import javax.swing.*;

public class Main {
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            PaintCanvas paintCanvas = PaintCanvas.getInstance();
            ShapeList shapeList = new ShapeList();

            paintCanvas.setShapeList(shapeList);
            shapeList.registerObserver(PaintCanvas.getInstance());

            IGuiWindow guiWindow = new GuiWindow(PaintCanvas.getInstance());
            IUiModule uiModule = new Gui(guiWindow);
            ApplicationState appState = new ApplicationState(uiModule);
            new ShapePaintController(uiModule, appState, shapeList);

            paintCanvas.addMouseListener(new ClickHandler(appState, shapeList));
        });
    }
}
