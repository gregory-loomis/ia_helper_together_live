package com.loomis.crit_a;

import com.loomis.App;
import com.loomis.Input;
import com.loomis.Menus;

public class CritA_controller {
    private final String[] menu;
    private final CritA_view view;
    private final CritA_model model;

    public CritA_controller(){
        menu = Menus.getCritAMenu();
        view = new CritA_view(menu);
        model = new CritA_model();

        App.clearTerminal();
        menuChoiceListener();
    }

    private void menuChoiceListener() {
        int choice = -1;
        while(choice != 0){
            view.displayMenu();
            try {
                choice = Input.SCAN.nextInt();
                App.clearTerminal();
                if(choice >= 0 && choice < menu.length){
                    handleChoice(choice);
                }else{
                    choice = -1;
                    view.displayError();
                    Input.SCAN.nextLine();
                }
            } catch (Exception e) {                
                App.clearTerminal();
                System.out.println(e.getMessage());
                Input.SCAN.nextLine();
                choice = -1;
                view.displayError();
            }
        }
    }

    //"Markscheme", "Examples", "Interview Questions", "Create/Edit", "Delete", "Back to Main"
    private void handleChoice(int choice) {
        switch(choice){
            case 1 -> markscheme();
            case 2 -> example();
            case 3 -> questions();
            case 4 -> editor();
            case 5 -> deleteResponse();
            case 0 -> System.out.println();
            default -> System.out.println("unknown menu item");
        }
    }

    private void markscheme() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void example() {
        String example = model.getExample();
        view.displayExample(example);
    }

    private void questions() {
        String questions = model.getQuestions();
        view.displayQuestions(questions);
    }

    private void editor() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void deleteResponse() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
