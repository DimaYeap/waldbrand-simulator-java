import javax.swing.JPanel;


/**
 * Die Klasse App
 * Datum: 23.12.2021
 * Diese Klasse dient zum Ausführung der Applikation im GUI-Modus / Konsolenmodus
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class App {

    /** The num cells X. */
    /* game field size in number of cells */
    public static int numCellsX = 30;

    /** The num cells Y. */
    public static  int numCellsY = 20;

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        long time = 0;
        long lastTime = 0;
        long deltaT; // in milliseconds

    // Ein Objekt der Klasse Hauptfenster2 wird hier erzeugt.
        Hauptfenster2 window = new Hauptfenster2();

    /**
      *
      * Mit der Eingabe boolean Parameter "true" auf die Methode "setVisible" wird das Anzeige des GUI-Fensters aktiviert.
      * Durch die Hinzufügung der Methode zum Objekt window wird das GUI-Fenster geöffnet auf dem Bildschirm
      */
        window.setVisible(true);

   // Ein Objekt der Klasse myConsole wird hier erzeugt.
        gameConsole myConsole = new gameConsole();

  // Ein Objekt der Klasse CellData wird hier erzeugt.
        CellData gameField = new CellData();

    /**
      *
      * Mit der Eingabe integer Parameter numCellsX und numCellsY auf die Methode "setSize" wird die Größe des Spielfeldes festgelegt.
      */

        gameField.setSize(numCellsX, numCellsY);
    /**
      *
      * Mit der Eingabe integer Parameter gameField.getSizeX() * 10 + 300, gameField.getSizeY() * 10 + 370  auf die Methode "setSize" wird die Größe des Hauptfensters festgelegt.
      */
        window.setSize(gameField.getSizeX() * 10 + 300, gameField.getSizeY() * 10 + 370);
    /**
      *
      * Mit der Eingabe integer Parameter gameField.getSizeY() * 10 + 100  auf die Methode "setBorderY" wird die Positionsgrenze in Y-Richtung festgelegt.
      */

        window.setBorderY(gameField.getSizeY() * 10 + 100);

    /*
     * Feld wird auf dem Feld, JFrame erzeugt
     * Mittels die Set-Methode werden Werte fuer private Variable eingesetzt.
     */

        Drawer myDrawer = new Drawer(window.getFrame());
        JPanel [][] panel = new JPanel [100][100];
        myDrawer.setpanel(panel);
        myDrawer.setframeWidthX(40);
        myDrawer.setframeWidthY(40);
        myDrawer.setcellWidth(10);
        myDrawer.initializeField(gameField.getSizeX(), gameField.getSizeY());
    // Feld wird auf Konsolenmodus erzeugt
        myConsole.initialize(gameField.getSizeY());

    /**
      * This gives CellData Object to GUI to set Values
      */
        window.setCellDataObject(gameField);

        boolean app = true;
        boolean gameRunning;

        while (app) {
            time = System.currentTimeMillis();
            deltaT = window.getGameSpeedValue();

    /**
     *  Solange das Spiel läuft, wird die Methoden bezüglich der Baum, Wasser, Feuer und Blitz zum Spielfeld im GUI-Fenster/Konsolenmodus hinzugefügt.
     *  Durch die Methoden drawCell und printCell werden die Spielfeldkasten im Spielfeld im GUI-Fenster/Konsolenmodus gezeichnet.
     */
            gameRunning = window.getPauseStatus();
            if (gameRunning) {
                if ((time - lastTime) >= deltaT) {
                    gameField.step();
                    myConsole.backToStart();
                    for (int yPos = 0; yPos < gameField.getSizeY(); yPos++) {
                        for (int xPos = 0; xPos < gameField.getSizeX(); xPos++) {
                            myDrawer.drawCell(xPos, yPos, gameField.getCellValue(xPos, yPos));
                            myConsole.printCell(xPos, yPos, gameField.getCellValue(xPos, yPos));
                        }
                        myConsole.nextLine();
                    }
                    lastTime = time;
                }
            }
            app = window.getEndGame();
        }

    }
}
