package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample tests for {@link Board}. Extend this class with your own tests (Phase 2).
 *
 * <p>Tip: {@link Board#of(int[][])} builds a board with exactly the cells you want and no
 * random tiles, so the expected result of a move is fully determined.
 */
@DisplayName("Board")
class BoardTest {

    /** Returns the values of all cells of a board, row by row. */
    private static int[][] valuesOf(Board board) {
        int n = board.getSize();
        int[][] values = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = board.getCell(r, c).getValue();
            }
        }
        return values;
    }

    @Test
    @DisplayName("Board.of creates a board with exactly the given cells and score 0")
    void ofCreatesTheGivenBoard() {
        int[][] values = {
                {2, 0, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        Board board = Board.of(values);
        assertEquals(4, board.getSize());
        assertEquals(0, board.getScore());
        assertArrayEquals(values, valuesOf(board));
    }

    @Test
    @DisplayName("moving left merges two equal tiles and adds the new tile to the score")
    void moveLeftMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveLeft();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("empty positions and board fullness")
    void testEmptyPositions() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {0, 4}
        });

        assertEquals(2, board.getEmptyPositions().size());
        assertTrue(board.hasEmptyCells());
        assertFalse(board.isFull());

        board.setCell(0, 1, new Cell(2));
        board.setCell(1, 0, new Cell(2));

        assertFalse(board.hasEmptyCells());
        assertTrue(board.isFull());
    }

    @Test
    @DisplayName("get maximum value and winning state")
    void testMaxValueAndWinning() {
        Board board = Board.of(new int[][]{
                {2, 4},
                {8, 2048}
        });

        assertEquals(2048, board.getMaxValue());
        assertTrue(board.isWinningBoard());

        Board empty = Board.of(new int[][]{
                {0, 0},
                {0, 0}
        });

        assertEquals(0, empty.getMaxValue());
        assertFalse(empty.isWinningBoard());
    }

    @Test
    @DisplayName("losing board detection")
    void testLosingBoard() {
        Board board = Board.of(new int[][]{
                {2, 4},
                {8, 16}
        });

        assertTrue(board.isLosingBoard());

        Board movable = Board.of(new int[][]{
                {2, 2},
                {4, 8}
        });

        assertFalse(movable.isLosingBoard());
    }

    @Test
    @DisplayName("move right merges equal tiles")
    void testMoveRight() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        });

        assertTrue(board.moveRight());

        assertArrayEquals(new int[][]{
                {0, 0, 0, 4},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, valuesOf(board));

        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("move up merges equal tiles")
    void testMoveUp() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {2, 0}
        });

        assertTrue(board.moveUp());

        assertArrayEquals(new int[][]{
                {4, 0},
                {0, 0}
        }, valuesOf(board));
    }

    @Test
    @DisplayName("move down merges equal tiles")
    void testMoveDown() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {2, 0}
        });

        assertTrue(board.moveDown());

        assertArrayEquals(new int[][]{
                {0, 0},
                {4, 0}
        }, valuesOf(board));
    }

    @Test
    @DisplayName("move dispatches according to direction")
    void testMoveDirection() {
        Board board = Board.of(new int[][]{
                {2, 2},
                {0, 0}
        });

        assertTrue(board.move(Board.Direction.LEFT));

        assertArrayEquals(new int[][]{
                {4, 0},
                {0, 0}
        }, valuesOf(board));

        assertFalse(board.move(Board.Direction.LEFT));
    }

    @Test
    @DisplayName("random tile is added to an empty cell")
    void testAddRandomTile() {
        Board board = Board.of(new int[][]{
                {0, 0},
                {0, 0}
        });

        assertTrue(board.addRandomTile());

        assertEquals(1, board.getSize() * board.getSize()
                - board.getEmptyPositions().size());

        int max = board.getMaxValue();
        assertTrue(max == 2 || max == 4);

        Board full = Board.of(new int[][]{
                {2, 4},
                {8, 16}
        });

        assertFalse(full.addRandomTile());
    }

    @Test
    @DisplayName("copy constructor creates an independent board")
    void testCopyConstructor() {
        Board original = Board.of(new int[][]{
                {2, 0},
                {0, 4}
        });

        Board copy = new Board(original);

        assertEquals(original, copy);

        copy.setCell(0, 0, new Cell(8));

        assertEquals(2, original.getCell(0, 0).getValue());
    }

    @Test
    @DisplayName("board string representation")
    void testToString() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {0, 4}
        });

        String result = board.toString();

        assertTrue(result.contains("Score: 0"));
        assertTrue(result.contains("2"));
        assertTrue(result.contains("4"));
    }

    @Test
    @DisplayName("invalid board size is rejected")
    void testInvalidBoardSize() {
        assertThrows(IllegalArgumentException.class,
                () -> new Board(0));
    }

    @Test
    @DisplayName("invalid board cell is rejected")
    void testInvalidCell() {
        assertThrows(IllegalArgumentException.class,
                () -> Board.of(new int[][]{
                        {2, 3},
                        {4, 8}
                }));
    }
}
