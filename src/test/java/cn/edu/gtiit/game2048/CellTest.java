package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample tests for {@link Cell}. Extend this class with your own tests (Phase 2).
 */
@DisplayName("Cell")
class CellTest {

    @Test
    @DisplayName("a cell with value 0 is empty and equals Cell.EMPTY")
    void cellWithValueZeroIsEmpty() {
        Cell cell = new Cell(0);
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getValue());
        assertEquals(Cell.EMPTY, cell);
    }

    @Test
    @DisplayName("a cell with value 2 is not empty")
    void cellWithValueTwoIsNotEmpty() {
        Cell cell = new Cell(2);
        assertFalse(cell.isEmpty());
        assertEquals(2, cell.getValue());
    }

    @Test
    @DisplayName("two equal non-empty cells can merge")
    void canMergeEqualCells() {
        Cell a = new Cell(2);
        Cell b = new Cell(2);

        assertTrue(a.canMergeWith(b));
    }

    @Test
    @DisplayName("different cells cannot merge")
    void cannotMergeDifferentCells() {
        assertFalse(new Cell(2).canMergeWith(new Cell(4)));
    }

    @Test
    @DisplayName("empty cells cannot merge")
    void cannotMergeEmptyCells() {
        assertFalse(Cell.EMPTY.canMergeWith(Cell.EMPTY));
    }

    @Test
    @DisplayName("merge doubles the value")
    void mergeDoublesValue() {
        Cell a = new Cell(4);
        Cell b = new Cell(4);

        Cell result = a.mergeWith(b);

        assertEquals(8, result.getValue());

        // Original cells remain unchanged.
        assertEquals(4, a.getValue());
        assertEquals(4, b.getValue());
    }

    @Test
    @DisplayName("cannot merge unequal cells")
    void mergeUnequalCellsThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Cell(2).mergeWith(new Cell(4)));
    }

    @Test
    @DisplayName("invalid cell value is rejected")
    void invalidValueThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Cell(6));
    }

    @Test
    @DisplayName("null cell is rejected")
    void nullCellThrowsException() {
        assertThrows(NullPointerException.class,
                () -> new Cell(2).canMergeWith(null));
    }
}
