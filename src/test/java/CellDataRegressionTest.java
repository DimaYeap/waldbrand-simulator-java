import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CellDataRegressionTest {

    @Test
    void resizesTheSimulationGrid() {
        CellData field = new CellData();
        field.setSize(8, 5);
        assertEquals(8, field.getSizeX());
        assertEquals(5, field.getSizeY());
        assertEquals(0, field.getCellValue(7, 4));
    }

    @Test
    void legacyDimensionSettersUpdateTheCorrectAxis() {
        CellData field = new CellData();
        field.setdimensionX(11);
        field.setdimensionY(7);
        assertEquals(11, field.getdimensionX());
        assertEquals(7, field.getdimensionY());
    }

    @Test
    void rejectsNonPositiveGridDimensions() {
        CellData field = new CellData();
        assertThrows(IllegalArgumentException.class, () -> field.setSize(0, 5));
        assertThrows(IllegalArgumentException.class, () -> field.setSize(5, -1));
    }

    @Test
    void deterministicLightningIgnitesAndThenExtinguishesTrees() {
        CellData field = new CellData();
        field.setSize(4, 3);
        field.settreeSeedChance(1.0);
        field.fillField();
        field.copyArray();
        field.setLightningChance(1.0);

        field.step();
        assertEveryCellEquals(field, (byte) 2);

        field.setLightningChance(0.0);
        field.step();
        assertEveryCellEquals(field, (byte) 0);
    }

    private static void assertEveryCellEquals(CellData field, byte expected) {
        for (int y = 0; y < field.getSizeY(); y++) {
            for (int x = 0; x < field.getSizeX(); x++) {
                assertEquals(expected, field.getCellValue(x, y),
                        "Unexpected state at (" + x + ", " + y + ")");
            }
        }
    }
}
