package com.loomis.abstract_classes;

public abstract class View {
    protected String[] menu;

    public View(String[] menu){
        this.menu = menu;
    }

    public void displayMenu(String title){
        System.out.println("\n" + title + " Menu");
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
}
