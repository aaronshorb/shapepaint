package view.gui;

import javax.swing.*;

import view.EventName;
import view.interfaces.IDialogChoice;
import view.interfaces.IEventCallback;
import view.interfaces.IGuiWindow;
import view.interfaces.IUiModule;

public class Gui implements IUiModule {

    private final IGuiWindow gui;

    public Gui(IGuiWindow gui) {
        this.gui = gui;
    }
    
	@Override
	public void addEvent(EventName eventName, IEventCallback callback) {
		JButton button = gui.getButton(eventName);
		button.addActionListener((ActionEvent) -> callback.run());
	}

    @Override
    public <T> T getDialogResponse(IDialogChoice<T> dialogSettings) {
        T currentSelection = dialogSettings.getCurrentSelection();

        Object selectedValue = JOptionPane.showInputDialog(null,
                dialogSettings.getDialogText(),
                dialogSettings.getDialogTitle(),
                JOptionPane.PLAIN_MESSAGE,
                null,
                dialogSettings.getDialogOptions(),
                currentSelection);

        if (selectedValue == null) {
            return currentSelection;
        }

        for (T option : dialogSettings.getDialogOptions()) {
            if (option.equals(selectedValue)) {
                return option;
            }
        }

        return currentSelection;
    }
}
