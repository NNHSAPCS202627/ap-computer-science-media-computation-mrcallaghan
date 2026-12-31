import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

/**
 * JUnit tests for the color, mirror, and cropAndCopy exercise methods of Picture.
 *    Most of these tests use tiny pictures with known colors. The mirrorTemple, mirrorArms, and
 *    mirrorGull tests use temple.jpg, snowman.jpg, and seagull.jpg from the images folder.
 */
public class PictureTest
{
    //////////////////// keepOnlyBlue ////////////////////

    @Test
    public void keepOnlyBlueOnePixel()
    {
        Color[][] original = {{new Color(10, 20, 30)}};
        Color[][] expected = {{new Color(0, 0, 30)}};
        Picture picture = makePicture(original);
        picture.keepOnlyBlue();
        checkPicture(expected, picture);
    }

    @Test
    public void keepOnlyBlueEveryPixel()
    {
        Color[][] original = {
                {new Color(255, 0, 0), new Color(0, 255, 0), new Color(0, 0, 255)},
                {new Color(255, 255, 255), new Color(200, 100, 0), new Color(12, 34, 56)}};
        Color[][] expected = {
                {new Color(0, 0, 0), new Color(0, 0, 0), new Color(0, 0, 255)},
                {new Color(0, 0, 255), new Color(0, 0, 0), new Color(0, 0, 56)}};
        Picture picture = makePicture(original);
        picture.keepOnlyBlue();
        checkPicture(expected, picture);
    }

    //////////////////// negate ////////////////////

    @Test
    public void negateOnePixel()
    {
        Color[][] original = {{new Color(10, 20, 30)}};
        Color[][] expected = {{new Color(245, 235, 225)}};
        Picture picture = makePicture(original);
        picture.negate();
        checkPicture(expected, picture);
    }

    @Test
    public void negateBlackAndWhite()
    {
        Color[][] original = {{Color.BLACK, Color.WHITE}};
        Color[][] expected = {{Color.WHITE, Color.BLACK}};
        Picture picture = makePicture(original);
        picture.negate();
        checkPicture(expected, picture);
    }

    @Test
    public void negateEveryPixel()
    {
        Color[][] original = {
                {new Color(255, 0, 0), new Color(0, 255, 0)},
                {new Color(0, 0, 255), new Color(100, 150, 200)},
                {new Color(1, 2, 3), new Color(254, 128, 127)}};
        Color[][] expected = {
                {new Color(0, 255, 255), new Color(255, 0, 255)},
                {new Color(255, 255, 0), new Color(155, 105, 55)},
                {new Color(254, 253, 252), new Color(1, 127, 128)}};
        Picture picture = makePicture(original);
        picture.negate();
        checkPicture(expected, picture);
    }

    //////////////////// grayscale ////////////////////

    // every average in these tests is a whole number, so rounding does not matter

    @Test
    public void grayscaleOnePixel()
    {
        Color[][] original = {{new Color(30, 60, 120)}};
        Color[][] expected = {{new Color(70, 70, 70)}};
        Picture picture = makePicture(original);
        picture.grayscale();
        checkPicture(expected, picture);
    }

    @Test
    public void grayscaleEveryPixel()
    {
        Color[][] original = {
                {new Color(255, 0, 0), new Color(0, 255, 0), new Color(0, 0, 255)},
                {new Color(200, 100, 0), new Color(1, 2, 6), new Color(250, 240, 230)}};
        Color[][] expected = {
                {new Color(85, 85, 85), new Color(85, 85, 85), new Color(85, 85, 85)},
                {new Color(100, 100, 100), new Color(3, 3, 3), new Color(240, 240, 240)}};
        Picture picture = makePicture(original);
        picture.grayscale();
        checkPicture(expected, picture);
    }

    //////////////////// mirrorVerticalRightToLeft ////////////////////

    @Test
    public void mirrorVerticalRightToLeftEvenWidth()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK, Color.CYAN, Color.MAGENTA}};
        Color[][] expected = {
                {Color.YELLOW, Color.BLUE, Color.BLUE, Color.YELLOW},
                {Color.MAGENTA, Color.CYAN, Color.CYAN, Color.MAGENTA}};
        Picture picture = makePicture(original);
        picture.mirrorVerticalRightToLeft();
        checkPicture(expected, picture);
    }

    @Test
    public void mirrorVerticalRightToLeftOddWidth()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN, Color.BLUE},
                {Color.YELLOW, Color.WHITE, Color.BLACK}};
        Color[][] expected = {
                {Color.BLUE, Color.GREEN, Color.BLUE},
                {Color.BLACK, Color.WHITE, Color.BLACK}};
        Picture picture = makePicture(original);
        picture.mirrorVerticalRightToLeft();
        checkPicture(expected, picture);
    }

    //////////////////// mirrorHorizontal ////////////////////

    @Test
    public void mirrorHorizontalEvenHeight()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN},
                {Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA}};
        Color[][] expected = {
                {Color.RED, Color.GREEN},
                {Color.BLUE, Color.YELLOW},
                {Color.BLUE, Color.YELLOW},
                {Color.RED, Color.GREEN}};
        Picture picture = makePicture(original);
        picture.mirrorHorizontal();
        checkPicture(expected, picture);
    }

    @Test
    public void mirrorHorizontalOddHeight()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN, Color.BLUE},
                {Color.YELLOW, Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA, Color.ORANGE}};
        Color[][] expected = {
                {Color.RED, Color.GREEN, Color.BLUE},
                {Color.YELLOW, Color.WHITE, Color.BLACK},
                {Color.RED, Color.GREEN, Color.BLUE}};
        Picture picture = makePicture(original);
        picture.mirrorHorizontal();
        checkPicture(expected, picture);
    }

    //////////////////// mirrorHorizontalBotToTop ////////////////////

    @Test
    public void mirrorHorizontalBotToTopEvenHeight()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN},
                {Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA}};
        Color[][] expected = {
                {Color.CYAN, Color.MAGENTA},
                {Color.WHITE, Color.BLACK},
                {Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA}};
        Picture picture = makePicture(original);
        picture.mirrorHorizontalBotToTop();
        checkPicture(expected, picture);
    }

    @Test
    public void mirrorHorizontalBotToTopOddHeight()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN, Color.BLUE},
                {Color.YELLOW, Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA, Color.ORANGE}};
        Color[][] expected = {
                {Color.CYAN, Color.MAGENTA, Color.ORANGE},
                {Color.YELLOW, Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA, Color.ORANGE}};
        Picture picture = makePicture(original);
        picture.mirrorHorizontalBotToTop();
        checkPicture(expected, picture);
    }

    //////////////////// mirrorDiagonal ////////////////////

    @Test
    public void mirrorDiagonalSquare()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN, Color.BLUE},
                {Color.YELLOW, Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA, Color.ORANGE}};
        Color[][] expected = {
                {Color.RED, Color.YELLOW, Color.CYAN},
                {Color.YELLOW, Color.WHITE, Color.MAGENTA},
                {Color.CYAN, Color.MAGENTA, Color.ORANGE}};
        Picture picture = makePicture(original);
        picture.mirrorDiagonal();
        checkPicture(expected, picture);
    }

    @Test
    public void mirrorDiagonalWidePicture()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK, Color.CYAN, Color.MAGENTA}};
        Color[][] expected = {
                {Color.RED, Color.WHITE, Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK, Color.CYAN, Color.MAGENTA}};
        Picture picture = makePicture(original);
        picture.mirrorDiagonal();
        checkPicture(expected, picture);
    }

    @Test
    public void mirrorDiagonalTallPicture()
    {
        Color[][] original = {
                {Color.RED, Color.GREEN},
                {Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA}};
        Color[][] expected = {
                {Color.RED, Color.BLUE},
                {Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK},
                {Color.CYAN, Color.MAGENTA}};
        Picture picture = makePicture(original);
        picture.mirrorDiagonal();
        checkPicture(expected, picture);
    }

    //////////////////// mirrorTemple ////////////////////

    @Test
    public void mirrorTemplePrintsCount()
    {
        Picture temple = new Picture("temple.jpg");

        // temporarily store what is printed instead of displaying it
        PrintStream console = System.out;
        ByteArrayOutputStream printed = new ByteArrayOutputStream();
        System.setOut(new PrintStream(printed, true));
        try
        {
            temple.mirrorTemple();
        }
        finally
        {
            System.setOut(console);
        }

        String output = printed.toString();
        assertTrue(output.contains("18410"), "should print 18410 but printed: " + output);
        assertFalse(output.contains("18409"), "should print the count only after the loops end");
    }

    //////////////////// mirrorArms ////////////////////

    // The mirrorArms and mirrorGull tests work no matter where you place each mirror, as long as
    // the original is unchanged and all of it is copied.

    @Test
    public void mirrorArmsLeftArm()
    {
        Picture original = new Picture("snowman.jpg");
        Picture result = new Picture("snowman.jpg");
        result.mirrorArms();
        checkRegionUnchanged(original, result, 165, 186, 110, 166);
        assertTrue(hasCopyAboveOrBelow(original, result, 165, 186, 110, 166),
            "there should be a mirrored copy of the arm on the left side of the picture");
    }

    @Test
    public void mirrorArmsRightArm()
    {
        Picture original = new Picture("snowman.jpg");
        Picture result = new Picture("snowman.jpg");
        result.mirrorArms();
        checkRegionUnchanged(original, result, 175, 191, 242, 286);
        assertTrue(hasCopyAboveOrBelow(original, result, 175, 191, 242, 286),
            "there should be a mirrored copy of the arm on the right side of the picture");
    }

    //////////////////// mirrorGull ////////////////////

    @Test
    public void mirrorGullToRight()
    {
        Picture original = new Picture("seagull.jpg");
        Picture result = new Picture("seagull.jpg");
        result.mirrorGull();
        checkRegionUnchanged(original, result, 240, 316, 245, 336);
        assertTrue(hasCopyToRight(original, result, 240, 316, 245, 336),
            "there should be a mirrored copy of the seagull to the right of the original");
    }

    //////////////////// cropAndCopy ////////////////////

    // Each pixel is a different color, so a pixel copied to the wrong place is always detected.
    private static final Color[][] SOURCE_COLORS = {
                {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW},
                {Color.WHITE, Color.BLACK, Color.CYAN, Color.MAGENTA},
                {Color.ORANGE, Color.PINK, Color.GRAY, Color.DARK_GRAY}};

    @Test
    public void cropAndCopyWideRegionToLowerRightCorner()
    {
        Color[][] expected = {
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.BLACK, Color.CYAN, Color.MAGENTA},
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.PINK, Color.GRAY, Color.DARK_GRAY}};
        Picture source = makePicture(SOURCE_COLORS);
        Picture destination = makeLightGrayPicture(4, 5);
        destination.cropAndCopy(source, 1, 3, 1, 4, 2, 2);
        checkPicture(expected, destination);

        // the source picture should not change
        checkPicture(SOURCE_COLORS, source);
    }

    @Test
    public void cropAndCopyTallRegion()
    {
        Color[][] expected = {
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.BLUE, Color.LIGHT_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.CYAN, Color.LIGHT_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY}};
        Picture source = makePicture(SOURCE_COLORS);
        Picture destination = makeLightGrayPicture(5, 4);
        destination.cropAndCopy(source, 0, 3, 2, 3, 1, 1);
        checkPicture(expected, destination);
    }

    @Test
    public void cropAndCopySquareRegionToTopRow()
    {
        Color[][] expected = {
                {Color.LIGHT_GRAY, Color.CYAN, Color.MAGENTA, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.GRAY, Color.DARK_GRAY, Color.LIGHT_GRAY},
                {Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY, Color.LIGHT_GRAY}};
        Picture source = makePicture(SOURCE_COLORS);
        Picture destination = makeLightGrayPicture(3, 4);
        destination.cropAndCopy(source, 1, 3, 2, 4, 0, 1);
        checkPicture(expected, destination);
    }

    //////////////////// helper methods ////////////////////

    // The tests above use these methods to create and check pictures. They are not tests
    // themselves, and you do not need to read or change them.

    /**
     * Creates a picture in which each pixel has the corresponding color
     * @param colors the color of each pixel
     * @return the new picture
     */
    private static Picture makePicture(Color[][] colors)
    {
        Picture picture = new Picture(colors.length, colors[0].length);
        Pixel[][] pixels = picture.getPixels2D();
        for (int row = 0; row < colors.length; row++)
        {
            for (int col = 0; col < colors[0].length; col++)
            {
                pixels[row][col].setColor(colors[row][col]);
            }
        }
        return picture;
    }

    /**
     * Creates a picture in which every pixel is light gray
     * @param numRows the number of rows
     * @param numCols the number of columns
     * @return the new picture
     */
    private static Picture makeLightGrayPicture(int numRows, int numCols)
    {
        Picture picture = new Picture(numRows, numCols);
        picture.setAllPixelsToAColor(Color.LIGHT_GRAY);
        return picture;
    }

    /**
     * Checks that each pixel in the picture has the corresponding expected color
     * @param expected the expected color of each pixel
     * @param picture the picture to check
     */
    private static void checkPicture(Color[][] expected, Picture picture)
    {
        Pixel[][] pixels = picture.getPixels2D();
        for (int row = 0; row < expected.length; row++)
        {
            for (int col = 0; col < expected[0].length; col++)
            {
                assertEquals(expected[row][col], pixels[row][col].getColor(),
                    "pixel at row " + row + ", col " + col);
            }
        }
    }

    /**
     * Checks that a region of the result is the same as that region of the original
     * @param original the picture before the method was called
     * @param result the picture after the method was called
     * @param startRow the first row of the region (inclusive)
     * @param endRow the last row of the region (exclusive)
     * @param startCol the first column of the region (inclusive)
     * @param endCol the last column of the region (exclusive)
     */
    private static void checkRegionUnchanged(Picture original, Picture result,
    int startRow, int endRow, int startCol, int endCol)
    {
        for (int row = startRow; row < endRow; row++)
        {
            for (int col = startCol; col < endCol; col++)
            {
                assertEquals(original.getPixel(col, row).getColor(),
                    result.getPixel(col, row).getColor(),
                    "original should not change: pixel at row " + row + ", col " + col);
            }
        }
    }

    /**
     * Determines if the result has an upside-down copy of a region of the original directly
     *    above or below that region (see checkRegionUnchanged for the parameters)
     * @return true if there is a mirrored copy; false otherwise
     */
    private static boolean hasCopyAboveOrBelow(Picture original, Picture result,
    int startRow, int endRow, int startCol, int endCol)
    {
        int numRows = endRow - startRow;

        // try every possible location for the top of the copy
        for (int top = 0; top + numRows <= result.getHeight(); top++)
        {
            boolean overlaps = top < endRow && top + numRows > startRow;
            boolean matches = !overlaps;
            for (int row = 0; row < numRows && matches; row++)
            {
                for (int col = startCol; col < endCol && matches; col++)
                {
                    matches = original.getBasicPixel(col, endRow - 1 - row)
                        == result.getBasicPixel(col, top + row);
                }
            }
            if (matches)
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines if the result has a backward copy of a region of the original directly to the
     *    right of that region (see checkRegionUnchanged for the parameters)
     * @return true if there is a mirrored copy; false otherwise
     */
    private static boolean hasCopyToRight(Picture original, Picture result,
    int startRow, int endRow, int startCol, int endCol)
    {
        int numCols = endCol - startCol;

        // try every possible location for the left side of the copy
        for (int left = endCol; left + numCols <= result.getWidth(); left++)
        {
            boolean matches = true;
            for (int row = startRow; row < endRow && matches; row++)
            {
                for (int col = 0; col < numCols && matches; col++)
                {
                    matches = original.getBasicPixel(endCol - 1 - col, row)
                        == result.getBasicPixel(left + col, row);
                }
            }
            if (matches)
            {
                return true;
            }
        }
        return false;
    }
}
