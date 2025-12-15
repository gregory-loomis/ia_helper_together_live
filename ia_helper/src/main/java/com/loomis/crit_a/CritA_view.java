package com.loomis.crit_a;

import com.loomis.abstract_classes.View;

public class CritA_view extends View {   

    public CritA_view(String[] menu){
        super(menu);
    }

    
    public void displayQuestions(String questions){
        System.out.println("\n" + questions + "\n");
    }
}
