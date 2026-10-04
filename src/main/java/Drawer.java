import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JFrame;


/**
 * Die Klasse Drawer
 * Datum: 23.12.2021
 * Diese Klasse dient zur Erzeugung vom Spielfeld und zur Hinzufuegung des Spielfeldes im GUI-Fenster.
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class Drawer
{

    /** The panel. */
    private JPanel[][] panel;

    /** The my frame. */
    private JFrame myFrame;

    /** The frame width X. */
    private int frameWidthX;

    /** The frame width Y. */
    private int frameWidthY;

    /** The cell width. */
    private int cellWidth;


    /**
     * Instantiates a new drawer.
     * the method gets the frame object from the main App to add jframe cells (trees, fire) to the game field.
     *
     * @param frame the frame
     */
    // main-Methode
    public Drawer(JFrame frame)
    {
        myFrame = frame;
    }

    /**
     * The get Method for Variable FrameWidthX
     * @return frameWidthX
     *
     */

    public int getframeWidthX () {
        return frameWidthX;
    }

    /**
     * The set Method for Variable FrameWidthX
     * @param n the int n
     *
     */

    public void setframeWidthX (int n) {
        this.frameWidthX = n;

    }

    /**
     * The get Method for Variable FrameWidthY
     * @return frameWidthY
     *
     * */

    public int getframeWidthY () {
        return frameWidthY;
    }

    /**
     *
     * The set Method for Variable FrameWidthY
     * @param m the int m
     *
     *
     * */

    public void setframeWidthY(int m) {
        this.frameWidthY = m;

    }

    /**
     *
     * The get Method for Variable cellWidth
     * @return cellWidth
     *
     * */

    public int getcellWidth() {
        return cellWidth;
    }

    /**
     *
     * The set Method for Variable cellWidth
     * @param s the int s
     *
     * */

    public void setcellWidth(int s ) {
        this.cellWidth = s;

    }

    /**
     * The get Method for JPanel-Variable panel
     * @return panel
     *
     * */

    public JPanel [][] getpanel () {
        return panel;
   }

    /**
     *
     * The set Method for JPanel-Variable panel
     * @param panel the JPanel array object
     *
     * */

    public void setpanel (JPanel [][] panel) {

        this.panel = panel;
    }


    /**
     * Initialize field.
     *
     * @param sizeX the size X
     * @param sizeY the size Y
     */

    /**
     * Das Spielfeldpanel ist intialisert und wird zum JPanel-Layer hinzugefuegt.
     * Mit der int Eingabeparameter frameWidthX + i*cellWidth, frameWidthY + j*cellWidth, cellWidth, cellWidth auf Methode setBounds wird die Koordinate und die Abgrenzung jeder Zelle bestimmt.
     * Mit der Methode setBackground wird die Farbe vom Hintergrund jeder Zelle auf weiss festgelegt.
     * Mit der Methode getContentPane() wird jeder Zelle endlich zum JPanel-Container hinzugefuegt.
     * Endlich wird diese GUI-Komponente auf Hauptfenster myFrame hinzugefuegt.
     *
     */

    public void initializeField(int sizeX, int sizeY){
        for (int j = 0; j < sizeY; j++) {
            for (int i = 0; i < sizeX; i++) {
                panel[i][j] = new JPanel();
                panel[i][j].setBounds(getframeWidthX() + i*getcellWidth(), getframeWidthY() + j*getcellWidth(), getcellWidth(), getcellWidth());
                panel[i][j].setBackground(Color.white);
                panel[i][j].setBorder(BorderFactory.createLineBorder(Color.black));
                myFrame.getContentPane().add(panel[i][j]);
            }
        }
    }

    /**
     * Sets the cell size.
     */
    public void setCellSize(){
       /* empty */
    }

    /**
     * This method changes the color of the panel at the position x, y that has been added to the JFrame earlier
     * according to the state of the cell (tree, burning, etc.)
     *
     * @param indexX the index X
     * @param indexY the index Y
     * @param i the type
     */

    /*
    * Zellenzustand: 0 = Leer
    *                1 = Baum
    *                2 = Feuer
    *
    */
    public void drawCell(int indexX, int indexY, byte i){
        switch(i){
            case 1: panel[indexX][indexY].setBackground(Color.green);
            break;

            case 2: panel[indexX][indexY].setBackground(Color.red);
            break;

            default: panel[indexX][indexY].setBackground(Color.white);
            break;
        }
    }
}
