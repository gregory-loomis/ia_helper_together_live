package com.loomis.abstract_classes;

import com.loomis.App;
import com.loomis.Input;

public abstract class Controller {
    protected String[] menu;
    protected Model model;
    protected View view;
    protected String title;

    public Controller(String title, String[] menu, Model model, View view){
        this.menu = menu;
        this.model = model;
        this.view = view;
        this.title = title;

        App.clearTerminal();
        menuChoiceListener();
    }

    private void menuChoiceListener(){        
        int choice = -1;
        while (choice != 0 && choice < menu.length){
            view.displayMenu(title);
            try {
                choice = Input.SCAN.nextInt();
                App.clearTerminal();
                if (choice >= 0 && choice < menu.length) {
                    handleChoice(choice);
                } else {
                    choice = -1;
                    view.displayError();
                    Input.SCAN.nextLine();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                App.clearTerminal();
                Input.SCAN.nextLine();
                choice = -1;
                view.displayError();
            }
        }
    }

    protected abstract void handleChoice(int choice);
}
