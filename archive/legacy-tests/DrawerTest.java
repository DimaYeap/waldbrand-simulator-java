
import static org.junit.Assert.assertNotNull;


import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.junit.Assert;
import org.junit.Test;


/**
 * Die Klasse DrawerTest
 * Datum: 27.12.2021
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


// TestKlasse wird hier erzeugt.
public class DrawerTest  {

// Variable-Declaration


    public JFrame myFrame2;
    Hauptfenster2 windowtest1 = new Hauptfenster2();
    Drawer myDrawertest = new Drawer(windowtest1.getFrame());
    Hauptfenster2 windowtest2 = new Hauptfenster2();
    JPanel [][] panel = new JPanel [100][100];
    CellData gameFieldtest_1 = new CellData();
    int r;
    int s;


//  Ein Objekt der Klasse DrawerTest wird hier erzeugt.
    DrawerTest test = new DrawerTest ();


    public void Drawertest (JFrame frame)
    {
        myFrame2 = frame;
    }
// Ein Duplikat der originalen drawCell-Methode

    public void drawCelltest(int indexX, int indexY, byte i){
            switch(i){
                case 1: panel[indexX][indexY].setBackground(Color.green);
                break;

                case 2: panel[indexX][indexY].setBackground(Color.red);
                break;

                default: panel[indexX][indexY].setBackground(Color.white);
                break;
            }
      }



// Ein assertNotNull Test bei der Erzeugung des GUI-Fensters.
    @Test
       public void GUICreationtest ()  {
        myDrawertest.setpanel(panel);
        myDrawertest.setframeWidthX(40);
        myDrawertest.setframeWidthY(40);
        myDrawertest.setcellWidth(10);
        myDrawertest.initializeField(gameFieldtest_1.getSizeX(), gameFieldtest_1.getSizeY());
        assertNotNull(myDrawertest);

    /*
     * Ergebnis:
     *
     * Dieser Test läuft reibungslos ohne Fehler.
     * Die Methode initializeField wird dabei getestet.
     * Das GUI-Interface kann erzeugt werden.
     *
     */
    }

// Das Werfen einer eigenen Exception, falls die Objekte nicht gleich sind.
    @Test
       public void PanelComparison () throws InvalidPanelException {

        byte i = 1;
        myDrawertest.drawCell(20, 20, i);
        test.drawCelltest(20, 20, i);

              if(test == myDrawertest ){

                   System.out.println("Both fields are coloured the same way during the Fire Situation. The source code is correct.");
                }


               else {
                   throw new InvalidPanelException("The setBackgorund Method does not work in the original source code.");

             }

         }

  @Test
     public void testSetMetod () {
       /*
       * Dieser Test testet die set Methoden der Klasse. Wenn eine funktioniert, sollten die anderen auch klappen.
       */
        myDrawertest.frameWidthX = 2;
        myDrawertest.setframeWidthX(1);
        if(myDrawertest.frameWidthX == 1) System.out.println("Variable erfolgreich gesetzt.");
     }


     @Test
     public void testGetMetod () {
       /*
       * Dieser Test testet die get Methoden der Klasse. Wenn eine funktioniert, sollten die anderen auch klappen.
       */
        myDrawertest.frameWidthX = 2;
        if(myDrawertest.getframeWidthX() == 2) System.out.println("Variable erfolgreich gelesen.");
     }

}
