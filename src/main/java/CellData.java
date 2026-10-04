/**
 * Die Klasse CellData
 * Datum: 23.12.2021
 * Diese Klasse unterstuetzt den Ablauf einer aktiven Spielrunde.
 * @author Paul Christian Marsch
 * @author Dmitrij Snizaruk
 * @author Navinan Sreerengan
 * @author Esmail Shokuhi
 * @author Mehran Ramezanigivi
 */


public class CellData {

    /** The dimension X. */ // Feldgroesse
    private int dimensionX;

    /** The dimension Y. */  // Feldgroesse
    private int dimensionY;

    /** The tree seed chance. */
    private double treeSeedChance;

    /** The tree grow chance. */
    private double treeGrowChance;

    /** The lightning strike chance. */
    private double lightningChance;

    /** The two dimensional array for data for each cell. */
    private byte[][] cell = new byte[50][20];

    /** The two dimensional array of last state of all cells. */
    private byte[][] lastCell = new byte[50][20];



    /**
     * Instantiates a new cell data.
     * and calls method fillField() to assign random trees to the game field as a start
     */
    /*Values
      0 = empty
      1 = tree
      2 = fire
    */
    public CellData(){
        fillField();
    }



   /**
    *
    * The set Method for Variable dimensionX
    * @param l the int l
    *
    */

    public void setdimensionX (int l) {
        this.dimensionX = l;

    }

    /**
     *
     * The get Method for Variable dimensionX
     * @return dimensionX
     *
     */

    public int getdimensionX () {
        return dimensionX;
    }


   /**
    *
    * The set Method for Variable dimensionY
    * @param p the int p
    *
    * */



    public void setdimensionY (int p) {
        this.dimensionY = p;

    }


    /**
     *
     * The get Method for Variable dimensionY
     * @return dimensionY
     *
     *
     *  */
    public int getdimensionY () {
        return dimensionY;
    }


   /**
    *
    * The get Method for Variable treeSeedChance
    * @return treeSeedChance
    *
    *
    *  */

    public double gettreeSeedChance () {
        return treeSeedChance;
    }

   /**
    * The set Method for Variable treeSeedChance
    * @param t the double t
    *
    * */

    public void settreeSeedChance (double t) {
        this.treeSeedChance = t;

    }

   /**
    *
    * The get Method for Variable treeGrowChance
    * @return treeGrowChance
    *
    *
    */


    public double gettreeGrowChance1 () {
        return treeGrowChance;
    }

   /**
    *
    * The set Method for Variable treeGrowChance
    * @param o the double o
    *
    * */

    public void settreeGrowChance1 (double o) {
        this.treeGrowChance = o;

    }



   /**
    *
    * The get Method for Variable lightningChance
    * @return lightningChance
    *
    *
    * */

    public double getlightningChance1 () {
        return lightningChance;
    }

   /**
    *
    * The set Method for Variable lightningChance
    * @param r the double r
    *
    */

    public void setlightningChance1 (double r) {
        this.lightningChance= r;

    }


   /**
     * This method checks, if a tree should be grown in the given cell (at position x, y)
     * by checking if the cell was empty in the last round and then comparing a random value
     * to the tree grow chance to decide wether to grow a tree
     *
     * @param posX the pos X
     * @param posY the pos Y
     */
    private void checkGrowNewTrees(int posX, int posY){
        if(lastCell[posX][posY] == 0) {
           double rand = Math.random();
           if(rand <= treeGrowChance){
                cell[posX][posY] = 1;
           }
       }
    }

    /**
     * This method checks if a cell (at position x, y) is buring (if the previous state of the cell is fire) and
     * if that is the case, it extinguishes it (sets new cell value to empty)
     *
     * @param xPos the x pos
     * @param yPos the y pos
     */
    private void checkFireExtinguish(int xPos, int yPos) {
        //cell == 2 -> on fire
        if(lastCell[xPos][yPos] == 2) cell[xPos][yPos] = 0;
    }

    /**
     * This method checks, if a neighbor cell in a given direction is burning.
     * First it checks, whether the given neighbor cell is out of the game field boundaries.
     * If this is not the case, it checks if the last state of this neigbor cell was fire.
     * it returns the outcome of that logical check
     *
     * @param posX the pos X
     * @param posY the pos Y
     * @param neigborRelativeX the neigbor relative X
     * @param neigborRelativeY the neigbor relative Y
     * @return true, if successful
     */
    private boolean checkNeighborBurning(int posX, int posY, int neigborRelativeX, int neigborRelativeY){
        /* in this direction, the cell lies next to a wall and cant catch fire from this special neigbor */
       if((posX + neigborRelativeX < 0) || (posX + neigborRelativeX >= dimensionX) ||
       (posY + neigborRelativeY < 0) || (posY + neigborRelativeY >= dimensionY)) return false;

       return (lastCell[posX + neigborRelativeX][posY + neigborRelativeY] == 2);
    }

    /**
     * This method checks, wether a cell should catch fire because of a burning neighbor. This is achieved
     * by checking if the cell contains a tree and if any of the neighbor cells in range of the given cell at pos x, y
     * were on fire. If that is the case, the method sets the given cell on fire.
     *
     * @param posX the pos X
     * @param posY the pos Y
     */
    private void checkCatchFire(int posX, int posY){
        if(lastCell[posX][posY] == 1){
        boolean fire = false;
        fire |= checkNeighborBurning(posX, posY, 0, -1);
        fire |= checkNeighborBurning(posX, posY, -1, 0);
        fire |= checkNeighborBurning(posX, posY, 1, 0);
        fire |= checkNeighborBurning(posX, posY, 0, 1);

        if(fire) cell[posX][posY] = 2;
        }
    }

    /**
     * This method checks, if a given cell at position x, y should be struck by lighning and should be put in
     * burning state.
     * It first checks, if the cell contains a tree. After that it creates a random number and compares it to the
     * lightning strike chance to decide, wether to strike the cell. The multiplying by 1000 is done because the
     * lightning strike chance is so small that the calculation is more precise.
     * If the calculation is true, the method sets the given cell on fire.
     *
     * @param posX the pos X
     * @param posY the pos Y
     */
    private void checkLightningHit(int posX, int posY){
        if(lastCell[posX][posY] == 1){
            double rand = Math.random()*1000.0;
                if(rand <= (lightningChance*1000.0)){
                    cell[posX][posY] = 2;
                }
        }
    }

    /**
     * This method cycles through all needed checks for all cells on the game field, to calculate the data for
     * the next game lifecycle.
     */
    private void cellActions(){
        for (int j = 0; j < dimensionY; j++) {
            for (int i = 0; i < dimensionX; i++) {
                checkGrowNewTrees(i, j);
                checkFireExtinguish(i, j);
                checkCatchFire(i, j);
                checkLightningHit(i, j);
            }
        }
        copyArray(); //copy at the end to prevent mass reactions
    }

    /**
     * This method copys the whole array data to another array to have an unchanged reference point for calculations.
     */
    public void copyArray(){
        for (int j = 0; j < dimensionY; j++) {
            for (int i = 0; i < dimensionX; i++) {
                lastCell[i][j] = cell[i][j]; //save cell data for next round
            }
        }
    }

    /**
     * Sets a new tree grow chance.
     *
     * @param newChance the new tree grow chance
     */
    public void setTreeGrowChance(double newChance){
        treeGrowChance = newChance;
    }

    /**
     * Sets a new lightning chance.
     *
     * @param newChance the new lightning chance
     */
    public void setLightningChance(double newChance){
        lightningChance = newChance;
    }

    /**
     * If a step is called, all cell actions are calculated
     */
    public void step(){
        cellActions();
    }

    /**
     * Gets the size X.
     *
     * @return the size X
     */
    public int getSizeX(){
        return dimensionX;
    }

    /**
     * Gets the size Y.
     *
     * @return the size Y
     */
    public int getSizeY(){
        return dimensionY;
    }

    /**
     * This method helps to initialize the game field.
     * It initializes the last cell array and the current cell array with empty cells
     * and places trees according to the tree seed chance.
     */
    public void fillField(){
        for (int j = 0; j < dimensionY; j++) {
            for (int i = 0; i < dimensionX; i++) {
                lastCell[i][j] = 0;
                cell[i][j] = 0;
                double rand = Math.random();
                if(rand <= treeSeedChance){
                    cell[i][j] = 1;
                }
            }
        }
    }

    /**
     * Sets the size of the game field and corrects the size of the data arrays to store the cell data in.
     * after that it calls fillField() method to initialize the changed cells.
     *
     * @param newSizeX the new size X
     * @param newSizeY the new size Y
     */
    public void setSize(int newSizeX, int newSizeY){
        if (newSizeX <= 0 || newSizeY <= 0) {
            throw new IllegalArgumentException("Field dimensions must be positive");
        }
        dimensionX = newSizeX;
        dimensionY = newSizeY;
        cell = new byte[dimensionX][dimensionY];
        lastCell = new byte[dimensionX][dimensionY];
        fillField();
    }

    /**
     * Gets the cell value.
     *
     * @param x the x
     * @param y the y
     * @return the cell value
     */
    public byte getCellValue(int x, int y){
        return cell[x][y];
    }
}
