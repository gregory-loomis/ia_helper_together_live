package com.loomis;

import com.loomis.abstract_classes.Controller;
import com.loomis.crit_a.CritA_controller;

public class MainController extends Controller{
    public MainController() {
        super("Main", Menus.getMainMenu(), null, new MainView(Menus.getMainMenu()));
    }

    @Override
    protected void handleChoice(int choice) {
        switch (choice) {
            case 1 -> openCritA();
            case 2 -> System.out.println("TODO: CritB");
            case 3 -> System.out.println("TODO: CritC");
            case 4 -> System.out.println("TODO: CritD");
            case 5 -> System.out.println("TODO: CritE");
            case 6 -> System.out.println("TODO: Appendix");
            case 0 -> System.out.println("Goodbye");
            default -> System.out.println("Unknown menu item");
        }
        System.out.println();
    }

    private CritA_controller openCritA(){ return new CritA_controller(Menus.getCritAMenu());}
}
