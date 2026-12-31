/**
 * 2D array practice activities
 */
public class IntArrayWorker
{
  /** two dimensional matrix  of int values*/
  private int[][] matrix = null;
  
  /** set the matrix to the passed one
    * @param theMatrix the one to use
    */
  public void setMatrix(int[][] theMatrix)
  {
    matrix = theMatrix;
  }
  
  /**
   * Method to return the total 
   * @return the total of the values in the array
   */
  public int getTotal()
  {
    int total = 0;
    for (int row = 0; row < matrix.length; row++)
    {
      for (int col = 0; col < matrix[0].length; col++)
      {
        total = total + matrix[row][col];
      }
    }
    return total;
  }
  
  /**
   * Method to return the total using a nested for-each loop
   * @return the total of the values in the array
   */
  public int getTotalNested()
  {
    int total = 0;
    for (int[] rowArray : matrix)
    {
      for (int item : rowArray)
      {
        total = total + item;
      }
    }
    return total;
  }
  
  /**
   * Method to fill with an increasing count
   */
  public void fillCount()
  {
    int numCols = matrix[0].length;
    int count = 1;
    for (int row = 0; row < matrix.length; row++)
    {
      for (int col = 0; col < numCols; col++)
      {
        matrix[row][col] = count;
        count++;
      }
    }
  }
  
  /**
   * print the values in the array in rows and columns
   */
  public void print()
  {
    for (int row = 0; row < matrix.length; row++)
    {
      for (int col = 0; col < matrix[0].length; col++)
      {
        System.out.print( matrix[row][col] + " " );
      }
      System.out.println();
    }
    System.out.println();
  }
  
  
  /** 
   * fill the array with a pattern
   */
  public void fillPattern1()
  {
    for (int row = 0; row < matrix.length; row++)
    {
      for (int col = 0; col < matrix[0].length; 
           col++)
      {
        if (row < col)
          matrix[row][col] = 1;
        else if (row == col)
          matrix[row][col] = 2;
        else
          matrix[row][col] = 3;
      }
    }
  }
  
  /**
   * A4: Exercise 1   
   * Method to return the number of times the specified value appears in the matrix
   * @param value the value to count
   * @return the number of times value appears in the matrix
   */
  public int getCount(int value)
  {
    // TODO: write this method
    return 0;
  }
  
  /**
   * A4: Exercise 2   
   * Method to return the largest value in the matrix
   * @return the largest value in the matrix
   * 
   * @precondition the matrix has at least one row and one column
   */
  public int getLargest()
  {
    // TODO: write this method
    return 0;
  }
  
  /**
   * A4: Exercise 3
   * Method to return the total of the values in the specified column
   * @param col the index of the column to total
   * @return the total of the values in the column
   * 
   * @precondition col is a valid column index in the matrix
   */
  public int getColTotal(int col)
  {
    // TODO: write this method
    return 0;
  }
  
  /**
   * A4: Exercise 4
   * Method to determine if the matrix is a magic square. In a magic square, every row,
   *    every column, and both diagonals have the same total. Values may be repeated.
   *    For example, every total in {{2, 7, 6}, {9, 5, 1}, {4, 3, 8}} is 15.
   * @return true if the matrix is a magic square; false otherwise
   * 
   * @precondition the matrix has at least one row and the same number of rows and columns
   */
  public boolean isMagicSquare()
  {
    // TODO: write this method
    return false;
  }
  
  /**
   * A4: Extension 1
   * Method to return the index of the row whose values have the largest total.
   *    If two or more rows tie for the largest total, return the smallest of their indices.
   *    For example, for the matrix {{1, 2}, {5, 4}, {3, 3}} this method returns 1.
   * @return the index of the row with the largest total
   * 
   * @precondition the matrix has at least one row and one column
   */
  public int getLargestRow()
  {
    // TODO: write this method
    return 0;
  }
  
  /**
   * A4: Extension 2
   * Method to fill the matrix with the values 1 through n * n so that it is a magic square,
   *    where n is the number of rows. Use the following algorithm, which only works if n is odd:
   * 
   *    Set row = n - 1, column = n / 2.
   *    For k = 1 ... n * n
   *       Place k at [row][column].
   *       Increment row and column.
   *       If the row or column is n, replace it with 0.
   *       If the element at [row][column] has already been filled
   *          Set row and column to their previous values.
   *          Decrement row.
   * 
   * @precondition the matrix has the same number of rows and columns, that number is odd,
   *    and every element is 0 (that is, no element has been filled yet)
   */
  public void fillMagicSquare()
  {
    // TODO: write this method
  }
 
}