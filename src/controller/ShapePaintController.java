package controller;

import controller.commands.CopyCommand;
import controller.commands.DeleteCommand;
import controller.commands.GroupCommand;
import controller.commands.PasteCommand;
import controller.commands.RedoCommand;
import controller.commands.UndoCommand;
import controller.commands.UngroupCommand;
import controller.interfaces.ICommand;
import model.ShapeList;
import model.interfaces.IApplicationState;
import view.EventName;
import view.interfaces.IUiModule;

public class ShapePaintController {
    private final IUiModule uiModule;
    private final IApplicationState applicationState;
    private final ShapeList shapeList;

    public ShapePaintController(IUiModule uiModule, IApplicationState applicationState, ShapeList shapeList) {
        this.uiModule = uiModule;
        this.applicationState = applicationState;
        this.shapeList = shapeList;
        setupEvents();
    }

    private void setupEvents() {
        uiModule.addEvent(EventName.CHOOSE_SHAPE, applicationState::setActiveShape);
        uiModule.addEvent(EventName.CHOOSE_PRIMARY_COLOR, applicationState::setActivePrimaryColor);
        uiModule.addEvent(EventName.CHOOSE_SECONDARY_COLOR, applicationState::setActiveSecondaryColor);
        uiModule.addEvent(EventName.CHOOSE_SHADING_TYPE, applicationState::setActiveShadingType);
        uiModule.addEvent(EventName.CHOOSE_MOUSE_MODE, applicationState::setActiveStartAndEndPointMode);
        uiModule.addEvent(EventName.UNDO, this::undo);
        uiModule.addEvent(EventName.REDO, this::redo);
        uiModule.addEvent(EventName.COPY, this::copy);
        uiModule.addEvent(EventName.PASTE, this::paste);
        uiModule.addEvent(EventName.DELETE, this::delete);
        uiModule.addEvent(EventName.GROUP, this::group);
        uiModule.addEvent(EventName.UNGROUP, this::ungroup);
    }

    private void executeCommand(ICommand command) {
        command.execute();
    }

    private void undo() {
        executeCommand(new UndoCommand());
    }

    private void redo() {
        executeCommand(new RedoCommand());
    }

    private void copy() {
        executeCommand(new CopyCommand(shapeList));
    }

    private void paste() {
        executeCommand(new PasteCommand(shapeList));
    }

    private void delete() {
        executeCommand(new DeleteCommand(shapeList));
    }

    private void group() {
        executeCommand(new GroupCommand(shapeList));
    }

    private void ungroup() {
        executeCommand(new UngroupCommand(shapeList));
    }
}
