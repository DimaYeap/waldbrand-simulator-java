import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Die Klasse CellDataTest
 * Datum: 27.12.2021
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class CellDataTest {


    CellDataTest celltest = new CellDataTest();
    CellData mockcell = new CellData();
    public int dimensiontestX = 50;
    public int dimensiontestY = 20;
    // private byte[][] cell = new byte[50][20];
    // private byte[][] lastCell = new byte[50][20];
    int ergebnisX;
    int ergebnisY;


    public void initializetest () {


      mockcell.setdimensionX(50);
      mockcell.setdimensionY(20);
      mockcell.settreeSeedChance(0.5);
      mockcell.settreeGrowChance1(0.02);
      mockcell.setlightningChance1(0.002);


  }

  @Test
    public void sizetest() {

      // Die Dimensionspruefung der Spielfeldes
         ergebnisX = mockcell.getSizeX();
         ergebnisY = mockcell.getSizeY();
         assertEquals("Both the original cells and mockcells have same dimension value on GUI-Interface", ergebnisX, dimensiontestX);
         assertEquals("Both the original cells and mockcells have same dimension value on GUI-Interface",  ergebnisY, dimensiontestY);

    }



   @Test
      public void fieldfillingtest ()  {

       // Die Erzeugung vom Spielfeldesarray wird hier geprueft.
           final byte [][] cellarraytest = new byte [mockcell.getSizeX()][mockcell.getSizeY()];
           final byte [][] cellarray = new byte [50][20];
           assertArrayEquals(cellarraytest, cellarray);

   }

  @Test
     public void checkGrowNewTreesTest(){
       //Testen bei der Eingabe von einer falschen Zelle
       try {
         mockcell.checkGrowNewTrees(1000, 1000);
       } catch (OverflowException ove) {
         System.out.println("Overflow");
       }

       try {
         mockcell.checkGrowNewTrees(-1, -1);
       } catch (OverflowException ove) {
         System.out.println("Overflow");
       }

       //Testen der Funktionalität:
       mockcell.treeGrowChance = 1; //es wächst auf jeden Fall ein Baum

       mockcell.lastCell[1][1] = 2; //Zelle brennt
       mockcell.cell[1][1] = 0;
       mockcell.checkGrowNewTrees(1, 1);
       if(!(mockcell.cell[1][1] == 0)) System.out.println("Fehler, das Feld muss leer bleiben");

       mockcell.lastCell[1][1] = 0; //Zelle ist leer
       mockcell.cell[1][1] = 0;
       mockcell.checkGrowNewTrees(1, 1);
       if(!(mockcell.cell[1][1] == 1)) System.out.println("Fehler, ein Baum muss wachsen");
     }

  @Test
    public void testSetDimensionX(){
      /*
      * Testen der set Methode
      * für diesen Test die Parameter der Klasse auf public ändern
      */

      mockcell.setDimensionX(1);
      if(mockcell.dimensionX == 1) System.out.println("Set Methode erfolgreich");
    }

   @Test
    public void testFireExtinguish(){
      /*
      * Overflow testen:
      * Fehlermeldung für falschen Wert ist nicht vorgesehen, da die Methode normal private ist.
      */
       mockcell.checkFireExtinguish(5000, 5000);
    }

  @Test
    public void testNeighborBurning(){

      /* Test der Randerkennung */
      if(!(mockcell.checkNeighborBurning(0,0,-1,0)) && !(mockcell.checkNeighborBurning(0,0,0,-1))
         System.out.println("Erfolgreich Grenzen erkannt.");

      /* Test der Branderkennung einer Nachbarzelle
       *  0 2 0
       *  2 1 2
       *  0 2 0
       */
      mockcell.lastCell[0][1] = 2;
      mockcell.lastCell[1][0] = 2;
      mockcell.lastCell[1][2] = 2;
      mockcell.lastCell[2][1] = 2;
      mockcell.lastCell[1][1] = 1;

      if(mockcell.checkNeighborBurning(2,2,0,-1) && mockcell.checkNeighborBurning(2,2,0,1) &&
         mockcell.checkNeighborBurning(2,2,1,0) && mockcell.checkNeighborBurning(2,2,-1,0))
         System.out.println("Brand in allen 4 Fällen erkannt.");
    }

  @Test
    public void testCatchFire(){
      /*
      * Sollte bei einer leeren Zelle nicht funktionieren.
      */
      mockcell.lastCell[0][1] = 2;
      mockcell.lastCell[1][0] = 2;
      mockcell.lastCell[1][2] = 2;
      mockcell.lastCell[2][1] = 2;
      mockcell.lastCell[1][1] = 0;

      if(!mockcell.checkCatchFire(1,1)) System.out.println("Alles hat richtig funktioniert.");
    }

  @Test
    public void testLightningHit(){
      /*
      * Testschleife um etwa die Richtigkeit der Wahrscheinlichkeit abzuschätzen
      */
        mockcell.lastCell[1][1] = 1;
        int testCounter = 0;

        for(int i = 0; i < 10000; i++){
          cell[posX][posY] = 0;
          checkLightningHit(1, 1);
          if(mockcell.cell[1][1] == 0) testCounter++;
        }

        double calculatedChance = testCounter / 10000.0;

        String answer = "berechnte Wahrscheinlichkeit: " + calculatedChance +
          "Soll Wahrscheinlichkeit: " + mockcell.lightningChance;
        System.out.println(answer);

    }

  @Test
    public void testSetTreeGrowChance(){
      /* Wenn diese set Methode klappt, dann sollten die anderen auch klappen */
      mockcell.setTreeGrowChance(5.0);
      if(mockcell.treeGrowChance == 5.0) System.out.println("Set Methode klappt.");
    }

  @Test
    public void test(){
      /*
      *
      */

    }

}
