import java.io.Console;


/**
 * The Class gameConsole.
 * Datum: 23.12.2021
 * Der Quellcode fuer diese Klasse ist unvollstaendig
 * Diese Klasse unterstuetzt den Ablauf einer aktiven Spielrunde im Konsolenmodus.
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class gameConsole {

    /** The console. */
    private Console console;

    /** The cell. */
    private String cell = " ";

    /** The line counter. */
    private int lineCounter = 0;

    /**
     * Instantiates a new game console.
     */
    public gameConsole() {
        console = System.console();
    }

    /**
     * This method makes space in the console window for the game field, that is drawn there.
     * It uses the ANSI Escape code \033[%dA to go up to the start with the console cursor again
     *
     * @param numOfLines the num of lines
     */
    public void initialize(int numOfLines){
        for (int index = 0; index < (numOfLines+2); index++) {
            System.out.println();
            lineCounter++;
        }
        lineCounter = lineCounter-4;
        System.out.printf("\033[%dA\r", lineCounter);
        lineCounter = 0;
    }

    /**
     * This method moves the cursor to the next line in the console.
     */
    public void nextLine(){
        //ANSI Escape Sequence: \033[ -> Escape 1B = one line down
        System.out.printf("\033[1B\r");
        lineCounter++;
    }

    /**
     * This method moves the cursor back to the start of the console window.
     * The cursor position is tracked by the lineCounter variable
     */
    public void backToStart(){
        //ANSI Escape Sequence
        //System.out.printf("\033[6;0f"); //absolute position
            System.out.printf("\033[%dA\r", lineCounter);
            lineCounter = 0;
    }

    /**
     * Prints the cell.
     * The ANSI Escape codes 41m, 42m and 47m represent the formatting of the console text with a background color
     * (white green and red)
     *
     * @param posX the pos X
     * @param posY the pos Y
     * @param cellValue
     */
    public void printCell(int posX, int posY, int cellValue) {
        switch (cellValue) {
            case 1:
                System.out.printf("\033[42mT \033[m");
                break;

            case 2:
                System.out.printf("\033[41mX \033[m");
                break;

            default:
                System.out.printf("\033[47mO \033[m");
                break;
        }
        System.out.printf("\033[0 m");
    }

}
