import java.awt.*;
import java.awt.font.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.text.*;
import java.util.*;
import java.util.List; // resolves problem with java.awt.List and java.util.List

/**
 * A class that represents a picture.  This class inherits from 
 * SimplePicture and allows the student to add functionality to
 * the Picture class.  
 * 
 * @author Barbara Ericson ericson@cc.gatech.edu
 */
public class Picture extends SimplePicture 
{
    ///////////////////// constructors //////////////////////////////////

    /**
     * Constructor that takes no arguments 
     */
    public Picture ()
    {
        /* not needed but use it to show students the implicit call to super()
         * child constructors always call a parent constructor 
         */
        super();  
    }

    /**
     * Constructor that takes a file name and creates the picture 
     * @param fileName the name of the file to create the picture from
     */
    public Picture(String fileName)
    {
        // let the parent class handle this fileName
        super(fileName);
    }

    /**
     * Constructor that takes the width and height
     * @param height the height of the desired picture
     * @param width the width of the desired picture
     */
    public Picture(int height, int width)
    {
        // let the parent class handle this width and height
        super(width,height);
    }

    /**
     * Constructor that takes a picture and creates a 
     * copy of that picture
     * @param copyPicture the picture to copy
     */
    public Picture(Picture copyPicture)
    {
        // let the parent class do the copy
        super(copyPicture);
    }

    /**
     * Constructor that takes a buffered image
     * @param image the buffered image to use
     */
    public Picture(BufferedImage image)
    {
        super(image);
    }

    ////////////////////// methods ///////////////////////////////////////

    /**
     * Method to return a string with information about this picture.
     * @return a string with information about the picture such as fileName,
     * height and width.
     */
    public String toString()
    {
        String output = "Picture, filename " + getFileName() + 
            " height " + getHeight() 
            + " width " + getWidth();
        return output;

    }

    /** Method to set the blue to 0 */
    public void zeroBlue()
    {
        Pixel[][] pixels = this.getPixels2D();
        for (Pixel[] rowArray : pixels)
        {
            for (Pixel pixelObj : rowArray)
            {
                pixelObj.setBlue(0);
            }
        }
    }

    /** 
     * A5: Exercise 3
     * Method to keep only the blue in the picture: each pixel's blue value is unchanged,
     *    and its red and green values are set to 0
     */
    public void keepOnlyBlue()
    {
        // TODO: write this method
    }

    /** 
     * A5: Exercise 4
     * Method to negate the picture: each pixel's red, green, and blue values are each
     *    replaced with 255 minus that value
     */
    public void negate()
    {
        // TODO: write this method
    }

    /** 
     * A5: Exercise 5
     * Method to convert the picture to shades of gray: each pixel's red, green, and blue values
     *    are all set to the average of that pixel's three original values
     */
    public void grayscale()
    {
        // TODO: write this method
    }

    /** 
     * A5: Extension 1
     * Method to make the fish in water.jpg easier to see, based on how the red, green, and blue
     *    values of the fish differ from those of the water around them
     */
    public void fixUnderwater()
    {
        // TODO: write this method
    }

    /** 
     * A5: Extension 2
     * Method to make one color in the picture stand out: each pixel whose color is close to the
     *    specified color is unchanged, and every other pixel is converted to a shade of gray
     * @param keepColor the color to keep
     * @param maxDistance the largest distance from keepColor at which a pixel keeps its color
     *                       (see the colorDistance method in the Pixel class)
     */
    public void colorSplash(Color keepColor, int maxDistance)
    {
        // TODO: write this method
    }

    /** Method that mirrors the picture around a 
     * vertical mirror in the center of the picture
     * from left to right */
    public void mirrorVertical()
    {
        Pixel[][] pixels = this.getPixels2D();
        Pixel leftPixel = null;
        Pixel rightPixel = null;
        int width = pixels[0].length;
        for (int row = 0; row < pixels.length; row++)
        {
            for (int col = 0; col < width / 2; col++)
            {
                leftPixel = pixels[row][col];
                rightPixel = pixels[row][width - 1 - col];
                rightPixel.setColor(leftPixel.getColor());
            }
        } 
    }

    /** 
     * A6: Exercise 1
     * Method that mirrors the picture around a vertical mirror in the center of the picture
     *    from right to left
     */
    public void mirrorVerticalRightToLeft()
    {
        // TODO: write this method
    }

    /** 
     * A6: Exercise 2
     * Method that mirrors the picture around a horizontal mirror in the center of the picture
     *    from top to bottom
     */
    public void mirrorHorizontal()
    {
        // TODO: write this method
    }

    /** 
     * A6: Exercise 3
     * Method that mirrors the picture around a horizontal mirror in the center of the picture
     *    from bottom to top
     */
    public void mirrorHorizontalBotToTop()
    {
        // TODO: write this method
    }

    /** 
     * A6: Exercise 4
     * Method that mirrors a square part of the picture around the diagonal where the row index
     *    equals the column index, from below and left of the diagonal to above and right of it.
     *    The square is the largest one that fits in the picture and includes its upper-left
     *    corner. Pixels outside of the square are unchanged.
     */
    public void mirrorDiagonal()
    {
        // TODO: write this method
    }

    /** 
     * A6: Extension 1
     * Method that mirrors the picture around a vertical mirror at the specified column from left
     *    to right. The mirror does not have to be in the center of the picture. The pixels in the
     *    mirror column, and any pixels without a matching pixel on the other side of the mirror,
     *    are unchanged.
     * @param mirrorCol the index of the column at which to place the mirror
     * 
     * @precondition mirrorCol is a valid column index in the picture
     */
    public void mirrorVerticalAt(int mirrorCol)
    {
        // TODO: write this method
    }

    /** 
     * A6: Extension 2
     * Method that makes the picture look like the view through a kaleidoscope. First, the
     *    picture is mirrored around its diagonal (as in mirrorDiagonal). Then, the upper-left
     *    quarter of the result is mirrored onto the other three quarters.
     */
    public void kaleidoscope()
    {
        // TODO: write this method
    }

    /** 
     * A7: Exercise 1 (count the number of times that the inner loop body runs)
     * Mirror just part of a picture of a temple
     */
    public void mirrorTemple()
    {
        int mirrorPoint = 276;
        Pixel leftPixel = null;
        Pixel rightPixel = null;
        Pixel[][] pixels = this.getPixels2D();

        // loop through the rows
        for (int row = 27; row < 97; row++)
        {
            // loop from 13 to just before the mirror point
            for (int col = 13; col < mirrorPoint; col++)
            {

                leftPixel = pixels[row][col];      
                rightPixel = pixels[row][mirrorPoint - col + mirrorPoint];
                rightPixel.setColor(leftPixel.getColor());
            }
        }
    }

    /** 
     * A7: Exercise 2
     * Method that mirrors the arms of the snowman in snowman.jpg around a horizontal mirror, so
     *    that the snowman has four arms
     */
    public void mirrorArms()
    {
        // TODO: write this method
    }

    /** 
     * A7: Exercise 3
     * Method that mirrors the seagull in seagull.jpg to the right around a vertical mirror, so
     *    that two seagulls stand near each other on the beach
     */
    public void mirrorGull()
    {
        // TODO: write this method
    }

    /** Method to show large changes in color 
     * @param edgeDist the distance for finding edges
     */
    public void edgeDetection(int edgeDist)
    {
        Pixel leftPixel = null;
        Pixel rightPixel = null;
        Pixel[][] pixels = this.getPixels2D();
        Color rightColor = null;
        for (int row = 0; row < pixels.length; row++)
        {
            for (int col = 0; 
            col < pixels[0].length-1; col++)
            {
                leftPixel = pixels[row][col];
                rightPixel = pixels[row][col+1];
                rightColor = rightPixel.getColor();
                if (leftPixel.colorDistance(rightColor) > 
                edgeDist)
                    leftPixel.setColor(Color.BLACK);
                else
                    leftPixel.setColor(Color.WHITE);
            }
        }
    }

    /** 
     * Optional extension: Edge detection, Exercise 1
     * Method to show large changes in color, both from left to right and from top to bottom. Each
     *    pixel is compared with the pixel to its right and the pixel below it. If either color
     *    distance is greater than edgeDist, the pixel becomes black; otherwise, it becomes white.
     *    Pixels in the last column have no pixel to the right, and pixels in the last row have no
     *    pixel below, so those comparisons are skipped.
     * @param edgeDist the distance for finding edges
     */
    public void edgeDetection2(int edgeDist)
    {
        // TODO: write this method
    }

    /** 
     * Optional extension: Edge detection, Exercise 2
     * Method to show edges using an algorithm of your own design
     * 
     * TODO: describe your algorithm here, and add any parameters that it needs
     */
    public void edgeDetection3()
    {
        // TODO: write this method
    }

    /**
     * Sets each pixel in this picture to the average of the corresponding pixels in the specified
     *      list of pictures.
     *      
     * @param pictures the specifies list of pictures to average
     * 
     * @precondition this picture and all pictures in the list have the same number of rows and cols
     */
    public void averagePics(ArrayList<Picture> pictures)
    {
        
    }

    /**
     * Method to copy all of the specified picture into this picture at the specified location.
     *    Any part of the specified picture that does not fit in this picture is not copied.
     *
     * @param fromPic the picture from which to copy
     * @param startRow the row in this picture into which to start copying
     * @param startCol the column in this picture into which to start copying
     */
    public void copy(Picture fromPic, int startRow, int startCol)
    {
        Pixel fromPixel = null;
        Pixel toPixel = null;
        Pixel[][] toPixels = this.getPixels2D();
        Pixel[][] fromPixels = fromPic.getPixels2D();
        for (int fromRow = 0, toRow = startRow;
             fromRow < fromPixels.length && toRow < toPixels.length;
             fromRow++, toRow++)
        {
            for (int fromCol = 0, toCol = startCol;
                 fromCol < fromPixels[0].length && toCol < toPixels[0].length;
                 fromCol++, toCol++)
            {
                fromPixel = fromPixels[fromRow][fromCol];
                toPixel = toPixels[toRow][toCol];
                toPixel.setColor(fromPixel.getColor());
            }
        }
    }

    /**
     * A8: Part 1
     * Method to copy a region of the specified source Picture object into this Picture object
     *    at the specified location.
     *    
     * @param sourcePicture the picture from which to copy 
     * @param startSourceRow the row in the source picture from which to start copying (inclusive)
     * @param endSourceRow the row in the source picture at which to stop copying (exclusive)
     * @param startSourceCol the column in the source picture from which to start copying (inclusive)
     * @param endSourceCol the column in the source picture at which to stop copying (exclusive)
     * @param startDestRow the row in the destination picture (this picture) into which to start
     *                        copying (inclusive)
     * @param startDestCol the column in the destination picture (this picture) into which to start
     *                        copying (inclusive)
     *    
     * @precondition The destination Picture object must be large enough to fit the copied region.
     */
    public void cropAndCopy(Picture sourcePicture,
        int startSourceRow, int endSourceRow,
        int startSourceCol, int endSourceCol,
        int startDestRow, int startDestCol)
    {
        // TODO: write this method
    }

    /**
     * Method to create a scaled copy of this picture; this picture is not changed.
     *    Each pixel in the new picture is copied from the nearest corresponding pixel in this one.
     *
     * @param xFactor the amount to scale the width (e.g., 0.25 for one quarter of the width)
     * @param yFactor the amount to scale the height (e.g., 2.0 for twice the height)
     * @return a new picture of the scaled size (at least 1 pixel in each dimension)
     *
     * @precondition xFactor > 0 and yFactor > 0
     */
    public Picture scale(double xFactor, double yFactor)
    {
        int newHeight = Math.max(1, (int)(this.getHeight() * yFactor));
        int newWidth = Math.max(1, (int)(this.getWidth() * xFactor));
        Picture scaled = new Picture(newHeight, newWidth);

        Pixel[][] sourcePixels = this.getPixels2D();
        Pixel[][] scaledPixels = scaled.getPixels2D();
        for (int row = 0; row < newHeight; row++)
        {
            // multiply before dividing so that integer division doesn't lose precision
            int sourceRow = row * sourcePixels.length / newHeight;
            for (int col = 0; col < newWidth; col++)
            {
                int sourceCol = col * sourcePixels[0].length / newWidth;
                scaledPixels[row][col].setColor(sourcePixels[sourceRow][sourceCol].getColor());
            }
        }

        return scaled;
    }

    /* Main method for testing - each class in Java can have a main 
     * method 
     */
    public static void main(String[] args) 
    {
        Picture beach = new Picture("beach.jpg");
        beach.explore();
        beach.zeroBlue();
        beach.explore();
    }

} // this } is the end of class Picture, put all new methods before this
