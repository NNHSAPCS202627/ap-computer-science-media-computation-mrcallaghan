import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * JUnit tests for the exercise methods of IntArrayWorker
 */
public class IntArrayWorkerTest
{
  private IntArrayWorker worker;
  
  /** Creates a new worker before each test */
  @BeforeEach
  public void setUp()
  {
    worker = new IntArrayWorker();
  }
  
  //////////////////// getCount ////////////////////
  
  @Test
  public void getCountValueAppearsSeveralTimes()
  {
    int[][] nums = {{2, 1, 1, 1}, {3, 2, 1, 1}, {3, 3, 2, 1}};
    worker.setMatrix(nums);
    assertEquals(6, worker.getCount(1));
    assertEquals(3, worker.getCount(2));
    assertEquals(3, worker.getCount(3));
  }
  
  @Test
  public void getCountValueInCorners()
  {
    int[][] nums = {{7, 0, 7}, {0, 0, 0}, {7, 0, 7}};
    worker.setMatrix(nums);
    assertEquals(4, worker.getCount(7));
  }
  
  @Test
  public void getCountValueNotInMatrix()
  {
    int[][] nums = {{1, 2, 3}, {4, 5, 6}};
    worker.setMatrix(nums);
    assertEquals(0, worker.getCount(9));
  }
  
  //////////////////// getLargest ////////////////////
  
  @Test
  public void getLargestIsFirst()
  {
    int[][] nums = {{6, 2, 3}, {4, 5, 1}};
    worker.setMatrix(nums);
    assertEquals(6, worker.getLargest());
  }
  
  @Test
  public void getLargestIsInMiddle()
  {
    int[][] nums = {{1, 2, 3}, {4, 6, 5}, {3, 2, 1}};
    worker.setMatrix(nums);
    assertEquals(6, worker.getLargest());
  }
  
  @Test
  public void getLargestIsLast()
  {
    int[][] nums = {{1, 2, 3}, {4, 5, 6}};
    worker.setMatrix(nums);
    assertEquals(6, worker.getLargest());
  }
  
  @Test
  public void getLargestAppearsMoreThanOnce()
  {
    int[][] nums = {{6, 2, 6}, {4, 5, 1}};
    worker.setMatrix(nums);
    assertEquals(6, worker.getLargest());
  }
  
  @Test
  public void getLargestAllNegative()
  {
    int[][] nums = {{-5, -2, -9}, {-4, -7, -3}};
    worker.setMatrix(nums);
    assertEquals(-2, worker.getLargest());
  }
  
  //////////////////// getColTotal ////////////////////
  
  @Test
  public void getColTotalMoreColumnsThanRows()
  {
    int[][] nums = {{1, 2, 3}, {4, 5, 6}};
    worker.setMatrix(nums);
    assertEquals(5, worker.getColTotal(0));
    assertEquals(7, worker.getColTotal(1));
    assertEquals(9, worker.getColTotal(2));
  }
  
  @Test
  public void getColTotalMoreRowsThanColumns()
  {
    int[][] nums = {{1, 2}, {3, 4}, {5, 6}};
    worker.setMatrix(nums);
    assertEquals(9, worker.getColTotal(0));
    assertEquals(12, worker.getColTotal(1));
  }
  
  @Test
  public void getColTotalWithNegativeValues()
  {
    int[][] nums = {{-1, 2}, {3, -8}};
    worker.setMatrix(nums);
    assertEquals(2, worker.getColTotal(0));
    assertEquals(-6, worker.getColTotal(1));
  }
  
  //////////////////// isMagicSquare ////////////////////
  
  @Test
  public void isMagicSquareTrue()
  {
    int[][] three = {{2, 7, 6}, {9, 5, 1}, {4, 3, 8}};
    worker.setMatrix(three);
    assertTrue(worker.isMagicSquare());
    
    int[][] four = {{16, 3, 2, 13}, {5, 10, 11, 8}, {9, 6, 7, 12}, {4, 15, 14, 1}};
    worker.setMatrix(four);
    assertTrue(worker.isMagicSquare());
    
    int[][] one = {{5}};
    worker.setMatrix(one);
    assertTrue(worker.isMagicSquare());
  }
  
  @Test
  public void isMagicSquareOnlyRowsMatch()
  {
    int[][] nums = {{1, 2, 3}, {1, 2, 3}, {1, 2, 3}};
    worker.setMatrix(nums);
    assertFalse(worker.isMagicSquare());
  }
  
  @Test
  public void isMagicSquareOnlyColumnsMatch()
  {
    int[][] nums = {{1, 1, 1}, {2, 2, 2}, {3, 3, 3}};
    worker.setMatrix(nums);
    assertFalse(worker.isMagicSquare());
  }
  
  @Test
  public void isMagicSquareOneDiagonalDoesNotMatch()
  {
    // every row and column totals 6, but one diagonal does not
    int[][] downRight = {{1, 2, 3}, {3, 1, 2}, {2, 3, 1}};
    worker.setMatrix(downRight);
    assertFalse(worker.isMagicSquare());
    
    int[][] downLeft = {{3, 2, 1}, {2, 1, 3}, {1, 3, 2}};
    worker.setMatrix(downLeft);
    assertFalse(worker.isMagicSquare());
  }
}
