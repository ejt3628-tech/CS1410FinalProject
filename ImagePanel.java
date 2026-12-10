package assign10;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

/**
 * This class represents a GUI component for displaying an image.
 * 
 * @author Prof. Parker, Leonorah Pierre Jerome
 * @version April 1, 2026
 */
public class ImagePanel extends JPanel {
	private BufferedImage bufferedImg;
	private int leftEdge;
	private int topEdge;
	private int height;
	private int width;

	
	/**
	 * Creates a new ImagePanel to display the given image.
	 * 
	 * @param img - the given image
	 */
	public ImagePanel(Image img) {
		int rowCount = img.getNumberOfRows();
		int colCount = img.getNumberOfColumns();
		
		this.bufferedImg = new BufferedImage(colCount, rowCount, BufferedImage.TYPE_INT_RGB);
		
		for(int i = 0; i < rowCount; i++)
			for(int j = 0; j < colCount; j++) 
				this.bufferedImg.setRGB(j, i, img.getPixel(i, j).packRGB());
		
		this.setPreferredSize(new Dimension(colCount, rowCount));
	}
	
	/**
	 * Creates the set boundaries for the rectangle the in the crop filter
	 *
	 * @param left - int value that takes in the left side of the rectangle
	 * @param top - int value that takes in the top length of the rectangle
	 * @param width - int value that calculates the width of the square
	 * @param height - int value that calculates the height of the square
	 */

	public void setSelectionBounds(int left, int top, int width, int height) {
		this.leftEdge = left;
		this.topEdge = top;
		this.width = width;
		this.height = height;
		repaint();
	}
	
	/**
	 * This method is called by the system when a component needs to be painted.
	 * Which can be at one of three times:
	 *    --when the component first appears
	 *    --when the size of the component changes (including resizing by the user)
	 *    --when repaint() is called
	 *    
	 * Partially overrides the paintComponent method of JPanel.
	 * 
	 * @param g - graphics context onto which we can draw
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Color gray = new Color(100, 100, 100, 100);
		g.drawImage(this.bufferedImg, 0, 0, this);
		g.setColor(gray);
		g.fillRect(leftEdge, topEdge, width, height);
	}
	
	// Required by a serializable class (ignore for now)
	private static final long serialVersionUID = 1L;

}
