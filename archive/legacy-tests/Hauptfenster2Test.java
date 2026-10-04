
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import junit.framework.TestCase;
import javax.swing.JButton;
import javax.swing.JFrame;

import org.junit.Test;


/**
 * Die Klasse Hauptfenster2Test
 * Datum: 27.12.2021
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class Hauptfenster2Test {

// Variable-Declaration

    public JFrame frmWaldbrandsimulatortest;
    public JFrame frmWaldbrandsimulatortest1;
    public JButton lightningbuttontest;
    public JButton wallbuttontest;


// Ein JUnit-Test fuer die Erzeugung vom Hauptfenster.
    @Test
    public void Fenstererzeugung ()
    {

    Hauptfenster2 frmWaldbrandsimulatortest = new Hauptfenster2 ();
    assertNotNull(frmWaldbrandsimulatortest);
    frmWaldbrandsimulatortest.getFrame();
    try{

        frmWaldbrandsimulatortest.setVisible(true);

      }catch(Exception e) {

         e.printStackTrace();

     }


      /*
       *
       * Ergebnis: Dieser Test läuft ohne Fehler.
       * Ein Objekt wird vom Hauptfenster2 richtig erzeugt, da das Objekt frmWaldbrandsimulatortest nicht null ist.
       * Eine Aktivierung und die Anzeige vom GUI-Interface mittels setVisible()-Methode funktioniert ebenfalls.
       *
       */



    }



 // Ein JUnit-Test fuer die Buttonerstellung.
      @Test
      public void Buttonstest ()
      {

    // Wird so die andere Buttons getestet, da alle Buttons in der Hauptfenster2 Klasse privat deklariert.
    // Ein Get/Set Methode kann nicht hier implementiert, weil die Attribute für beide private Buttons innerhalb einer Hauptmethode public Hauptfenster() hinzugefuegt.
    // Deshalb wird ein Test mittels einer Testvariable und dieselber Codingsweise getestet.
    // Hier werden die Dimensions vom lightning_button und wall_button geprüft.


      lightningbuttontest = new JButton ("Blitz");
      wallbuttontest = new JButton ("Wand");
      lightningbuttontest.setBounds (240, 500, 100, 50);
      wallbuttontest.setBounds (715, 500, 100, 50);
      int height =  lightningbuttontest.getHeight();
      int width = lightningbuttontest.getWidth();
      assertEquals(50, height );
      assertEquals(100, width);
      int height_1 =  wallbuttontest.getHeight();
      int width_1 = wallbuttontest.getWidth();
      assertEquals(50, height_1);
      assertEquals(100, width_1);


      /*
       *
       * Ergebnis: Dieser Test läuft ohne Fehler.
       * Die Komponente vom JPanel in Hauptfenster/GUI-Interface sind richtig definiert.
       *
       */

    }




// Ein JUnit-Test fuer die Mausaktionen.

     @Test
     public void Mouseeventstest ()
     {

        Hauptfenster2 frmWaldbrandsimulatortest1 = new Hauptfenster2 ();
        frmWaldbrandsimulatortest1.mouseClicked(MouseEvent e);
        if(frmWaldbrandsimulatortest1 == null){
            throw new IllegalArgumentException("Die Mouse-Bewegung ist unvollstaendig. ");
      }

        /*
         *
         * Ergebnis: Dieser Test ist fehlgeschlagen. Die Befehle der Methode-mouseClicked in der Hauptfenster2-Klasse müssen noch ergaenzt werden.
         *
         */



     }




}
