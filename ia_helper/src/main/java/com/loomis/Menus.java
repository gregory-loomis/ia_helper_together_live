package com.loomis;

public class Menus {
    private static final String[][] menus = {
        {"Criterion A", "Criterion B", "Criterion C", "Criterion D", "Criterion E", "Appendix", "Main Menu"},
        {"Markscheme", "Examples", "Interview Questions", "Create/Edit", "Delete", "Back to Main"},
        {"Markscheme", "Examples", "Record of Tasks", "Wire Frames", "Flow Charts", "UML Diagrams", "Create/Edit", "Delete", "Back to Main"},
        {"List All Tasks", "Add a Task", "Mark Task Complete", "Delete a Task", "Upcoming Tasks", "Completion Percentage", "Back to Crit B"}
    };

    public static String[] getMainMenu(){
        return menus[0];
    }

    public static String[] getCritAMenu(){
        return menus[1];
    }

    public static String[] getCritBMenu(){
        return menus[2];
    }

    public static String[] getRoTMenu(){
        return menus[3];
    }
}
