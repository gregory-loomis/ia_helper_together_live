package com.loomis.crit_a;

public class CritA_view {
    private final String[] menu;

    public CritA_view(String[] menu){
        this.menu = menu;
    }

    public void displayMenu(){
        System.out.println("\nCriterion A Menu");
        for(int i=0; i<menu.length-1; i++){
            System.out.println((i+1)+": "+ menu[i]);
        }
        System.out.println("0: "+menu[menu.length-1]);
        System.out.println();
        System.out.print("Choice: ");
    }

    public void displayError(){
        System.out.println("**** Please type a number between 0 and "+(menu.length-1));
    }

    public void displayMarkscheme(){
        System.out.println("TODO: Markscheme view");
    }

    public void displayExample(String example){
        System.out.println("\n" + example + "\n");
    }

    public void displayQuestions(String questions){
        System.out.println("\n" + questions + "\n");
    }
}
