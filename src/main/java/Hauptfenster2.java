
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;


/**
 * The Class Hauptfenster2.
 * Datum: 23.12.2021
 * Diese Klasse dient zur Ausfuehrung des GUI-Fensters im GUI-Modus.
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class Hauptfenster2 extends JPanel implements MouseListener, MouseMotionListener{

    /** The frm waldbrandsimulator. */
    private JFrame frmWaldbrandsimulator;

    /** The jcomp 1. */
    private JLabel jcomp1;

    /** The treeplacing button. */
    private JButton treeplacingButton;

    /** The blitz slider. */
    private JSlider blitzSlider;

    /** The lightning button. */
    private JButton lightning_button;

    /** The baum slider. */
    private JSlider baum_slider;

    /** The delete button. */
    private JButton delete_button;

    /** The gamespeed slider. */
    private JSlider gamespeed_slider;

    /** The jcomp 8. */
    private JButton jcomp8;

    /** The wall button. */
    private JButton wall_button;

    /** The jcomp 10. */
    private JLabel jcomp10;

    /** The jcomp 11. */
    private JLabel jcomp11;

    /** The jcomp 12. */
    private JLabel jcomp12;

    /** The play pause toggle. */
    private JToggleButton playPauseToggle;

    /** The border X. */
    private int borderX;

    /** The border Y. */
    private int borderY = 300;

    /** The blitzSliderValue Variable stellt die automatische vordefinierte Verbrennungswahrscheinlichkeit im Spiel dar.*/
    private double blitzSliderValue = 0.0002;

    /** The The treeSliderValue Variable stellt die automatische vordefinierte Wachstumswahrscheinlichkeit im Spiel dar. */
    private double treeSliderValue = 0.02;

    /** The game speed slider value stellt die Spielverlaufgeschwindigkeit dar. */
    private int gameSpeedSliderValue = 5;

    /** The game delta T stellt das game speed steps (delta T in milliseconds) dar.*/
    private int[] gameDeltaT = {50, 80, 100, 200, 300, 400, 500, 1000, 1500, 2000, 3000};

    /** The x val clicked. */
    private int xValClicked = 0;

    /** The y val clicked. */
    private int yValClicked = 0;

    /** The click flag. */
    private boolean clickFlag = false;

    /** The app running. */
    private boolean appRunning = true;

    /** Wird aufgerufen vom App-Klasse in einer While-Schleife und dient dazu, dass das GUI-Fenster fuer die Erstellung vom Zelleninhalt bereit ist. */
    private boolean gameRunning = true;

    /** The private cell object. */
    private CellData privateCellObject;

    /**
     * Sets the cell data object.
     *
     * @param cellObject the new cell data object
     */
    public void setCellDataObject(CellData cellObject){
        privateCellObject = cellObject;
    }

    /**
     * Gets the pause status.
     * Wird in der App-Klasse zur aufgerufen, um zu pruefen, ob das Spiel sich im Pausestand befindet.
     * @return the pause status
     */
    public boolean getPauseStatus() {
        return gameRunning;
    }

    /**
     * Gets the mouse xvalue.
     * Stellt die Bewegung vom Maus-Cursor in x-Richtung dar.
     * @return the mouse xvalue
     */
    public int getMouseXvalue(){
        return xValClicked;
    }

    /**
     * Gets the mouse yvalue.
     * Stellt die Bewegung von Maus-Cursor in y-Richtung dar.
     * @return the mouse yvalue
     */
    public int getMouseYvalue(){
        return yValClicked;
    }

    /**
     * Sets the border X.
     * Stellt die Grenze vom Spielfeld in x-Richtung dar.
     * @param _borderX the new border X
     */
    public void setBorderX(int _borderX) {
        borderX = _borderX;
    }

    /**
     * Gets the end game.
     * Ruft das Spielende auf.
     * @return the end game
     */
    public boolean getEndGame() {
        return appRunning;
    }

    /**
     *
     * Stellt die Grenze vom Spielfeld in y-Richtung dar.
     * @param _borderY the new border Y
     */
    public void setBorderY(int _borderY) {
        borderY = _borderY;
    }

    /**
     *
     * Ruft das Fenster von der GUI-Methode auf.
     * @return the frame
     */
    public JFrame getFrame() {
       return frmWaldbrandsimulator;
    }


    /**
     *
     * Berechnet die Spielverlaufgeschwindigkeit und stellt sie ein.
     * @return the game speed value
     */
    public int getGameSpeedValue(){
        return gameDeltaT[10-gameSpeedSliderValue];
        /* 10-... mirrors gameSpeedSliderValue -> slider right is fast, slider left is slow */
    }

    /**
     *
     * Bestimmt die Fenstergroesse.
     * @param sizeX the size X
     * @param sizeY the size Y
     */
    @Override
    public void setSize(int sizeX, int sizeY){
        borderY = sizeY - 500;
        frmWaldbrandsimulator.setSize(new Dimension(sizeX,sizeY));
        frmWaldbrandsimulator.setVisible(true);
    }


    /**
     * Initialisierung vom GUI-Fenster und die Hinzufuegung von Methoden und Attributen.
     *
     */
    public Hauptfenster2() {
     /**
      * Initialisierung vom GUI-Fenster mittels Objekt vom Typ JFrame Klasse
      *
      */
        frmWaldbrandsimulator = new JFrame();
        frmWaldbrandsimulator.setTitle("Waldbrandsimulator");
        frmWaldbrandsimulator.getContentPane().setLayout(null);

        frmWaldbrandsimulator.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frmWaldbrandsimulator.setSize(new Dimension(800,700));

        /**
         * Mittels Konstruktur werden Namen der Attribute als Parameter eingegeben und definiert.
         *
         */
        jcomp1 = new JLabel ("newLabel");
        treeplacingButton = new JButton ("Baum");
        blitzSlider = new JSlider (0, 20);
        lightning_button = new JButton ("Blitz");
        baum_slider = new JSlider (0, 20);
        delete_button = new JButton ("Loeschen");
        gamespeed_slider = new JSlider (0, 10);
        jcomp8 = new JButton ("Wasser");
        wall_button = new JButton ("Wand");
        jcomp10 = new JLabel ("Blitz Wahrscheinlichkeit");
        jcomp11 = new JLabel ("Baum Wahrscheinlichkeit");
        jcomp12 = new JLabel ("Simulations Geschwindigkeit");
        playPauseToggle = new JToggleButton ("PLAY - PAUSE", true);

        /**
         *
         * Hier wird das Attribut blitzSlider mit den Methoden belegt.
         *
         */
        blitzSlider.setOrientation (JSlider.HORIZONTAL);
        blitzSlider.setMinorTickSpacing (1);
        blitzSlider.setMajorTickSpacing (10);
        blitzSlider.setPaintTicks (true);
        blitzSlider.setPaintLabels (false);
        blitzSlider.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e) {
                blitzSliderValue = blitzSlider.getValue()/10000.0;
                /* 20/10000 -> Werte von 0 bis 0.002 */
                privateCellObject.setLightningChance(blitzSliderValue);
            }
        });

        /**
         *
         * Hier wird das Attribut baum_slider mit den Methoden belegt.
         *
         */
        baum_slider.setOrientation (JSlider.HORIZONTAL);
        baum_slider.setMinorTickSpacing (1);
        baum_slider.setMajorTickSpacing (10);
        baum_slider.setPaintTicks (true);
        baum_slider.setPaintLabels (false);
        baum_slider.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e) {
                treeSliderValue = baum_slider.getValue()/300.0;
                /* 20/300 -> Werte von 0 bis 0.066*/
                privateCellObject.setTreeGrowChance(treeSliderValue);
            }
        });

        /**
         *
         * Hier wird das Attribut gamespeed_slider mit den Methoden belegt.
         *
         */

        gamespeed_slider.setOrientation (JSlider.HORIZONTAL);
        gamespeed_slider.setMinorTickSpacing (1);
        gamespeed_slider.setMajorTickSpacing (5);
        gamespeed_slider.setPaintTicks (true);
        gamespeed_slider.setPaintLabels (false);
        gamespeed_slider.addChangeListener(new ChangeListener(){
            public void stateChanged(ChangeEvent e) {
                gameSpeedSliderValue = gamespeed_slider.getValue();
                /* Werte von 0 bis 10 */

            }
        });

        playPauseToggle.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                gameRunning = playPauseToggle.isSelected();
            }
         });

        //adjust size and set layout
        setPreferredSize (new Dimension (907, 606));
        setLayout (null);

        //add components
        //frmWaldbrandsimulator.getContentPane().add (jcomp1);
        frmWaldbrandsimulator.getContentPane().add (treeplacingButton);
        frmWaldbrandsimulator.getContentPane().add (blitzSlider);
        frmWaldbrandsimulator.getContentPane().add (lightning_button);
        frmWaldbrandsimulator.getContentPane().add (baum_slider);
        frmWaldbrandsimulator.getContentPane().add (delete_button);
        frmWaldbrandsimulator.getContentPane().add (gamespeed_slider);
        frmWaldbrandsimulator.getContentPane().add (jcomp8);
        frmWaldbrandsimulator.getContentPane().add (wall_button);
        frmWaldbrandsimulator.getContentPane().add (jcomp10);
        frmWaldbrandsimulator.getContentPane().add (jcomp11);
        frmWaldbrandsimulator.getContentPane().add (jcomp12);
        frmWaldbrandsimulator.getContentPane().add (playPauseToggle);

        //set component bounds (only needed by Absolute Positioning)
        jcomp1.setBounds (5, 5, 895, 420);
        treeplacingButton.setBounds (80, 500, 100, 50);
        blitzSlider.setBounds (75, 445, 150, 50);
        lightning_button.setBounds (240, 500, 100, 50);
        baum_slider.setBounds (375, 445, 150, 50);
        delete_button.setBounds (400, 500, 100, 50);
        gamespeed_slider.setBounds (670, 445, 150, 55);
        jcomp8.setBounds (560, 500, 100, 50);
        wall_button.setBounds (715, 500, 100, 50);
        jcomp10.setBounds (85, 425, 145, 25);
        jcomp11.setBounds (375, 425, 160, 20);
        jcomp12.setBounds (665, 425, 185, 20);
        playPauseToggle.setBounds (370, 560, 150, 35);
    }


    /**
     * Wird vom MouseMotionListener Interface implementiert.
     * Diese Methode wird , wenn die Maus bei der gedrueckten linke Maustaste oder rechten Maustaste bewegt wird.
     * @param e the e
     */
    @Override
    public void mouseDragged(MouseEvent e) {


    }

    /**
     * Handling MouseEvent
     * Wird vom MouseMotionListener Interface implementiert.
     * Diese Methode wird aufgerufen, falls die Maus bewegt wird.
     * @param e the e
     */
    @Override
    public void mouseMoved(MouseEvent e) {


    }

    /**
     * Handling MouseEvent
     * Wird vom MouseListener Interface implementiert.
     * Diese Methode wird ausgefuehrt, wenn die Maustaste geklickt(gedreuckt und losgelassen) wird.
     * @param e the e
     */
    @Override
    public void mouseClicked(MouseEvent e) {


    }

    /**
     * Handling MouseEvent
     * Wird vom MouseListener Interface implementiert.
     * Die Methode wird ausgeführt, wenn die Maustaste gedrueckt wird.
     * @param e the e
     */
    @Override
    public void mousePressed(MouseEvent e) {


    }

    /**
     * Handling MouseEvent
     * Wird vom MouseListener Interface implementiert.
     * Die Methode wird ausgeführt, wenn die Maustaste losgelassen wird.
     * @param e the e
     */
    @Override
    public void mouseReleased(MouseEvent e) {


    }

    /**
     * Handling MouseEvent
     * Wird vom MouseListener Interface implementiert.
     * Die Methode wird ausgefuehrt, wenn die Maus die Oberflaeche betritt.
     * @param e the e
     */
    @Override
    public void mouseEntered(MouseEvent e) {


    }

    /**
     * Handling MouseEvent
     * Wird vom MouseListener Interface implementiert.
     * Die Methode wird ausgefuehrt, wenn die Maus die Oberflaeche verlässt.
     * @param e the e
     */
    @Override
    public void mouseExited(MouseEvent e) {


    }


}
