package com.loomis.crit_a;

import com.loomis.abstract_classes.Controller;

public class CritA_controller extends Controller{
    public CritA_controller(String[] menu){
        super("Criterion A", menu, new CritA_model(), new CritA_view(menu));
        
    }

   

    //"Markscheme", "Examples", "Interview Questions", "Create/Edit", "Delete", "Back to Main"
    @Override
    protected void handleChoice(int choice) {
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
        String example = ((CritA_model)model).getExample();
        view.displayExample(example);
    }

    private void questions() {
        String questions = ((CritA_model)model).getQuestions();
        ((CritA_view)view).displayQuestions(questions);
    }

    private void editor() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void deleteResponse() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
