package com.loomis;

public class Menus {
    private static final String[][] menus = {
        {"Criterion A", "Criterion B", "Criterion C", "Criterion D", "Criterion E", "Appendix", "Main Menu"},
        {"Markscheme", "Examples", "Interview Questions", "Create", "Edit", "Delete", "Back to Main"}
    };

    public static String[] getMainMenu(){
        return menus[0];
    }

    public static String[] getCritAMenu(){
        return menus[1];
    }

    public static String[] getMenu(int menuNum){
        return menus[menuNum];
    }
}
