public class IntArrayWorkerTester
{
  /** method to test setMatrix */
  public static void testSetMatrix()
  {
    IntArrayWorker worker = new IntArrayWorker();
    int[][] nums = {{1, 1, 1} ,{2,2,2}};
    worker.setMatrix(nums);
    System.out.println("This should have all 1's in first row and all 2's in second");
    worker.print();
  }
  
  /** Method to test fillPattern1 */
  public static void testFillPattern1()
  {
    IntArrayWorker worker = new IntArrayWorker();
    int[][] nums = new int[3][4];
    worker.setMatrix(nums);
    worker.fillPattern1();
    System.out.println("fills with 2's on diagonal, 3's to left, and 1's to right");
    worker.print();
  }
  
  /** Method to test getCount*/
//  public static void testGetCount()
//  {
//    IntArrayWorker worker = new IntArrayWorker();
//    int[][] nums = new int[3][4];
//    worker.setMatrix(nums);
//    worker.fillPattern1();
//    int count = worker.getCount(1);
//    System.out.println("Count should be 6 and count is " + count);
//  }
  
  /** Method to test getTotal */
  public static void testGetTotal()
  {
    IntArrayWorker worker = new IntArrayWorker();
    int [][] nums2 = {{1, 2, 3}, {4, 5, 6}};
    worker.setMatrix(nums2);
    int total = worker.getTotal();
    System.out.println("Total should be 21 and is " + total);
  }
  
  /** Method to test getTotalNested */
  public static void testGetTotalNested()
  {
    IntArrayWorker worker = new IntArrayWorker();
    int [][] nums2 = {{1, 2, 3}, {4, 5, 6}};
    worker.setMatrix(nums2);
    int total = worker.getTotalNested();
    System.out.println("Total should be 21 and is " + total);
  }
  
  /** Method to test getLargest */
//  public static void testGetLargest()
//  { // test when largest is last
//    IntArrayWorker worker = new IntArrayWorker();
//    int [][] nums2 = {{1, 2, 3}, {4, 5, 6}};
//    worker.setMatrix(nums2);
//    int largest = worker.getLargest();
//    System.out.println("Largest should be 6 and is " + largest); 
//    // test when largest is first
//    int[][] nums3 = {{6, 2, 3}, {4, 5, 1}};
//    worker.setMatrix(nums3);
//    largest = worker.getLargest();
//    System.out.println("Largest should be 6 and is " + largest); 
//    // test when largest is in the middle
//    int[][] nums4 = {{1, 2, 3}, {6, 5, 1}};
//    worker.setMatrix(nums4);
//    largest = worker.getLargest();
//    System.out.println("Largest should be 6 and is " + largest);
//    // test when duplicate largest
//    int[][] nums5 = {{6, 2, 6}, {4, 5, 1}};
//    worker.setMatrix(nums5);
//    largest = worker.getLargest();
//    System.out.println("Largest should be 6 and is " + largest);
//  }
  
  /** Method to test getColTotal */
//  public static void testGetColTotal()
//  {
//    IntArrayWorker worker = new IntArrayWorker();
//    int [][] nums2 = {{1, 2, 3}, {4, 5, 6}};
//    worker.setMatrix(nums2);
//    int total = worker.getColTotal(0);
//    System.out.println("Total for column 0 should be 5 and is " + total);
//    total = worker.getColTotal(1);
//    System.out.println("Total for column 1 should be 7 and is " + total);
//    total = worker.getColTotal(2);
//    System.out.println("Total for column 2 should be 9 and is " + total);
//  }
  
  /** Method to test isMagicSquare */
//  public static void testIsMagicSquare()
//  { // test a magic square
//    IntArrayWorker worker = new IntArrayWorker();
//    int [][] nums2 = {{2, 7, 6}, {9, 5, 1}, {4, 3, 8}};
//    worker.setMatrix(nums2);
//    boolean isMagic = worker.isMagicSquare();
//    System.out.println("Magic square should be true and is " + isMagic);
//    // test when only the rows have the same total
//    int[][] nums3 = {{1, 2, 3}, {1, 2, 3}, {1, 2, 3}};
//    worker.setMatrix(nums3);
//    isMagic = worker.isMagicSquare();
//    System.out.println("Magic square should be false and is " + isMagic);
//    // test when only the columns have the same total
//    int[][] nums4 = {{1, 1, 1}, {2, 2, 2}, {3, 3, 3}};
//    worker.setMatrix(nums4);
//    isMagic = worker.isMagicSquare();
//    System.out.println("Magic square should be false and is " + isMagic);
//    // test when one diagonal has a different total
//    int[][] nums5 = {{1, 2, 3}, {3, 1, 2}, {2, 3, 1}};
//    worker.setMatrix(nums5);
//    isMagic = worker.isMagicSquare();
//    System.out.println("Magic square should be false and is " + isMagic);
//    // test when the other diagonal has a different total
//    int[][] nums6 = {{3, 2, 1}, {2, 1, 3}, {1, 3, 2}};
//    worker.setMatrix(nums6);
//    isMagic = worker.isMagicSquare();
//    System.out.println("Magic square should be false and is " + isMagic);
//  }
  
  /** Method to test getLargestRow (extension 1) */
//  public static void testGetLargestRow()
//  { // test when largest row is first
//    IntArrayWorker worker = new IntArrayWorker();
//    int [][] nums2 = {{9, 9}, {1, 2}, {3, 4}};
//    worker.setMatrix(nums2);
//    int row = worker.getLargestRow();
//    System.out.println("Largest row should be 0 and is " + row);
//    // test when largest row is in the middle
//    int[][] nums3 = {{1, 2}, {5, 4}, {3, 3}};
//    worker.setMatrix(nums3);
//    row = worker.getLargestRow();
//    System.out.println("Largest row should be 1 and is " + row);
//    // test when largest row is last
//    int[][] nums4 = {{1, 2, 3}, {4, 5, 6}};
//    worker.setMatrix(nums4);
//    row = worker.getLargestRow();
//    System.out.println("Largest row should be 1 and is " + row);
//    // test when two rows tie for largest
//    int[][] nums5 = {{1, 1}, {4, 5}, {6, 3}};
//    worker.setMatrix(nums5);
//    row = worker.getLargestRow();
//    System.out.println("Largest row should be 1 and is " + row);
//    // test when every value is negative
//    int[][] nums6 = {{-5, -6}, {-9, -1}, {-2, -3}};
//    worker.setMatrix(nums6);
//    row = worker.getLargestRow();
//    System.out.println("Largest row should be 2 and is " + row);
//  }
  
  /** Method to test fillMagicSquare (extension 2) */
//  public static void testFillMagicSquare()
//  { // test a 3 x 3 matrix
//    IntArrayWorker worker = new IntArrayWorker();
//    int[][] nums2 = new int[3][3];
//    worker.setMatrix(nums2);
//    worker.fillMagicSquare();
//    System.out.println("Rows should be 4 9 2, then 3 5 7, then 8 1 6");
//    worker.print();
//    // test a 5 x 5 matrix
//    int[][] nums3 = new int[5][5];
//    worker.setMatrix(nums3);
//    worker.fillMagicSquare();
//    System.out.println("Every row, column, and diagonal should total 65");
//    System.out.println("First row should be 11 18 25 2 9");
//    worker.print();
//  }
  
  public static void main(String[] args)
  {
    testSetMatrix();
    testFillPattern1();
    //testGetCount(); 
    testGetTotal();
    testGetTotalNested();
    //testGetLargest();
    //testGetColTotal();
    //testIsMagicSquare();
    //testGetLargestRow();
    //testFillMagicSquare();
  }
}