
import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;


/**
 * Die Klasse AppTest
 * Datum: 27.12.2021
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */



public class AppTest {


    CellData gameFieldtest = new CellData();
    Hauptfenster2 windowtest = new Hauptfenster2();
    gameConsole myConsoletest = new gameConsole();
    boolean gameRunningtest;
    boolean apptest = true;
    long timetest = 0;
    long lastTimetest = 0;
    long deltaTtest; // in milliseconds
    int x;
    int y;


/*
 * Da alle Verfahren zum Laufen der Applikation in der App-Klasse unter der Main-Methode laufen,
 * wobei die andere Klasse unter der Main-Methode aufgerufen werden,
 * wird kein Instanzierungstest vom Objekt der Klasse App gemacht.
 */


    @Test
    public void Hauptfenster () {

      // GUI-Erstellung wird hier getestet.
      try {
          windowtest.setVisible(true);

     // Ansonst wird eine Fehlermeldung und die dazugehoerige Beschreibung ausgegeben.
      } catch (Exception e) {
          e.printStackTrace();

      }

     // Ergebnis: Dieser Test läuft fehlerfrei.
     // Testlaufzeit: 0,008s

    }


/*
 * Wurde getestet, aber der Test muss auskommentiert sein, wenn andere Tests durchgeführt werden müssen.
 *
 *  @Test
        public void GUIActionstest1 () {


           while (apptest) {
                 timetest = System.currentTimeMillis();
                 deltaTtest = windowtest.getGameSpeedValue();

                 gameRunningtest = windowtest.getPauseStatus();
                 if (gameRunningtest) {
                     if ((timetest - lastTimetest) > deltaTtest) {
                         gameFieldtest.step();
                     }
                 }

             }
 *
 *
 * Ergebnis:

             Der Test läuft reibungslos ohne Fehler.
             Solange Zeile 108 (timetest - lastTimetest) >/>= deltaTtest) ist, sollte die Spielfeldaktivitaet laufen.

 *
 */




    @Test
    public void Feldgroessetest () {


        x = App.numCellsX;
        y = App.numCellsY;
        assertEquals(30, x);
        assertEquals(20,y);

        /*  Ergebnis:
         *
         *  Testlaufzeit: 0,016s
         *  Obwohl der Test reibungslos läuft, sind die Variablen, in der Klasse App, numCellsX und numCellsY als public deklariert.
         *  Somit können die Werte von diesen Variablen von anderen Klassen aus modifiziert werden.
         *  Deshalb sollten diese Variablen als private deklariert werden, da sie eine groesse Rolle bei der Bestimmung der Spielfeldgroesse spielen.
         *
         */

   }

    @Test
    public void Fenstergroesseetest () {

        final byte [][] Overallfieldsize = new byte [800][570];
        final byte [][] Overallfieldsizetest = new byte [gameFieldtest.getSizeX() * 10 + 300][gameFieldtest.getSizeY() * 10 + 370];
        assertArrayEquals(Overallfieldsize, Overallfieldsizetest);




      /* Ergebnis:
       *
       * Der Test dient zur Prüfung der Erzeugung vom GUI-Hauptfenster mit der richtigen Groesse.
       * Der Test läuft ohne Fehler
       * Testlaufzeit: 0,721s
       *
       */

    }

   @Test
    public void MaximumsTest () {

      CellData gameFieldTest = new CellData();
      gameFieldTest.setSize(5000, 5000);

      Hauptfenster2 testMaxWindow = new Hauptfenster2();
      testMaxWindow.setVisible(true);
      testMaxWindow.setSize(5000, 5000);



      /* Ergebnis:
       *
       * Überprüfung was passiert, wenn das Feld zu groß ist für den Bildschirm.
       * Visuelle Überprüfung der Ergebnisse.
       * Fehlermeldung für maximale Feldgröße nicht vorgesehen.
       *
       */

    }






}
