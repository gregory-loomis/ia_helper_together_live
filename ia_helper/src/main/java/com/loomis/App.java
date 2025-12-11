package com.loomis;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        openMainController();
        Input.close();
    }

    private static MainController openMainController(){ return new MainController();}

    public static void clearTerminal(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
}
