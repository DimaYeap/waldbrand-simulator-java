import java.io.Console;


/**
 * The Class gameConsoleTest.
 * Datum: 15.01.2022
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class gameConsoleTest {

  private:

  public:

  gameConsole myConsole = new gameConsole();

  void nextLineTest() {
    /*
     * Wenn der Test erfolgreich ist, druckt die Konsole die Ziffern 1 - 5 in 5 Zeilen.
    */
    for(int i = 0; i < 5; i++)
    {
       myConsole.nextLine();
       String text = (i+1) + " ";
       System.out.println(text);
    }
  }

  void backToStartTest() {
    /*
    * Bei erfolgreichem Test werden die ersten 3 Zeilen wieder überschrieben.
    */
    myConsole.backToStart();
      System.out.println("A");
      System.out.println("B");
      System.out.println("Test fehlgeschlagen");
    myConsole.backToStart();
      System.out.println("X");
      System.out.println("Y");
      System.out.println("Test erfolgreich!     ");
  }

  void printCell() {
    /*
    * Bei erfolgreichem Test erscheinen in der Konsole 3 farbige Kästchen nebeneinander
    * (weiss, grün, rot)
    */
    myConsole.printCell(0,0,0);
    myConsole.printCell(0,0,1);
    myConsole.printCell(0,0,2);
  }


}
