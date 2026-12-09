package assign10;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;


public class ImageProcessorFrame extends JFrame implements ActionListener, ChangeListener, MouseListener, MouseMotionListener{
	
	private static final long serialVersionUID = 1L;
	private JMenuItem crop = new JMenuItem("Crop");
	private JMenuItem brightness = new JMenuItem("Brightness");
	private JMenuItem redGreen = new JMenuItem("Red-green swap");
	private JMenuItem rotate = new JMenuItem("Rotate");
	private JMenuItem blur = new JMenuItem("Blur Image");
	private JMenuItem open = new JMenuItem("Open New Image File");
	private JMenuItem save = new JMenuItem("Save New Image File");
	private JMenuItem flip = new JMenuItem("Flip Image");
	private JMenuItem darken = new JMenuItem("Darken Image");
	private JMenu file = new JMenu("File");
	private JMenu filterMenu = new JMenu("Filters");
	private JMenuBar menuBar = new JMenuBar();
	private Image currentImage;
	private JSlider brightnessSlider = new JSlider(-200, 200);
	private int pressX;
	private int pressY;
	private int releaseX;
	private int releaseY;
	private int topEdge;
	private int leftEdge;
	private int height;
	private int width;
	
	
	public ImageProcessorFrame() {
		JPanel imagePanel = new JPanel();
		this.add(imagePanel);
		Dimension frameSize = new Dimension(500, 500);
		this.crop.addActionListener(this);
		this.brightness.addActionListener(this);
		this.redGreen.addActionListener(this);
		this.rotate.addActionListener(this);
		this.open.addActionListener(this);
		this.save.addActionListener(this);
		this.blur.addActionListener(this);
		this.flip.addActionListener(this);
		this.darken.addActionListener(this);
		this.brightnessSlider.setMajorTickSpacing(50);
		this.brightnessSlider.setPaintTicks(true);
		this.brightnessSlider.setPaintLabels(true);
		this.brightnessSlider.addChangeListener(this);
		
		this.file.add(open);
		this.file.add(save);
		this.save.setEnabled(false);
		
		
		this.filterMenu.add(crop);
		this.filterMenu.add(brightness);
		this.filterMenu.add(redGreen);
		this.filterMenu.add(rotate);
		this.filterMenu.add(blur);
		this.filterMenu.add(flip);
		this.filterMenu.add(darken);
		this.filterMenu.setEnabled(false);
		
		this.menuBar.add(file);
		this.menuBar.add(filterMenu);
		
		this.setJMenuBar(menuBar);
	 	this.revalidate();
		
		this.setPreferredSize(frameSize);
		this.pack();
	}
	
	public void actionPerformed (ActionEvent event) {
		if (this.open == event.getSource()) {
			FileFilter filter = new FileNameExtensionFilter("Image file", "jpg", "jpeg", "png", "bmp", "gif");
			JFileChooser fileChooser = new JFileChooser(); 
			fileChooser.setFileFilter(filter);
			int result = fileChooser.showOpenDialog(this);
			if (result == JFileChooser.APPROVE_OPTION) {
				File selectedFile = fileChooser.getSelectedFile();
				 this.currentImage = new Image(selectedFile.getAbsolutePath());
				 ImagePanel panel = new ImagePanel(this.currentImage);
				 panel.addMouseListener(this);
				 panel.addMouseMotionListener(this);
				 
				 this.filterMenu.setEnabled(true);
				 this.crop.setEnabled(false);
				 
				 this.setContentPane(panel);
				 this.revalidate();
			}
			else {
				JOptionPane.showMessageDialog(this, "Canceled");
			}
		}
		if (this.redGreen == event.getSource()) {
			this.currentImage = currentImage.swapRedGreen();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 panel.addMouseListener(this);
			 panel.addMouseMotionListener(this);
			 this.save.setEnabled(true);
			 this.setContentPane(panel);
			 this.revalidate();

		}
		if (this.flip == event.getSource()) {
			this.currentImage = currentImage.flip();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 panel.addMouseListener(this);
			 panel.addMouseMotionListener(this);
			 this.save.setEnabled(true);
			 this.setContentPane(panel);
			 this.revalidate();

		}
		if (this.blur == event.getSource()) {
			this.currentImage = currentImage.blur();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 panel.addMouseListener(this);
			 panel.addMouseMotionListener(this);
			 this.save.setEnabled(true);
			 this.setContentPane(panel);
			 this.revalidate();

		}
		if (this.darken == event.getSource()) {
			this.currentImage = currentImage.darken();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 panel.addMouseListener(this);
			 panel.addMouseMotionListener(this);
			 this.save.setEnabled(true);
			 this.setContentPane(panel);
			 this.revalidate();

		}
		if (this.brightness == event.getSource()) {
			JPanel slider = new JPanel();
			JLabel brightness = new JLabel("Brightness");
			slider.add(brightness);
			slider.add(brightnessSlider);
			this.add(slider);
			this.save.setEnabled(true);
			this.revalidate();
			this.repaint();

		}
		if (this.crop == event.getSource()) {
			this.currentImage = currentImage.crop(leftEdge, topEdge, width, height);
			ImagePanel panel = new ImagePanel(this.currentImage);
			 panel.addMouseListener(this);
			 panel.addMouseMotionListener(this);
			 this.crop.setEnabled(false);
			 this.brightness.setEnabled(true);
			 this.redGreen.setEnabled(true);
			 this.rotate.setEnabled(true);
			 this.blur.setEnabled(true);
			 this.flip.setEnabled(true);
			 this.darken.setEnabled(true);
			 this.save.setEnabled(true);
			 this.setContentPane(panel);
			 this.revalidate();
		}	
	}
	

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		pressX = e.getX();
		pressY = e.getY();
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		releaseX = e.getX();
		releaseY = e.getY();
		leftEdge = Math.min(releaseX, pressX);
		topEdge = Math.min(pressY, releaseY);
		height = Math.max(pressY, releaseY) - topEdge;
		width = Math.max(releaseX, pressX) - leftEdge;
		ImagePanel releasedPanel;
		releasedPanel = (ImagePanel) e.getSource();
		releasedPanel.setSelectionBounds(leftEdge, topEdge, width, height);
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		releaseX = e.getX();
		releaseY = e.getY();
		leftEdge = Math.min(releaseX, pressX);
		topEdge = Math.min(pressY, releaseY);
		height = Math.max(pressY, releaseY) - topEdge;
		width = Math.max(releaseX, pressX) - leftEdge;
		ImagePanel draggedPanel;
		draggedPanel = (ImagePanel) e.getSource();
		draggedPanel.setSelectionBounds(leftEdge, topEdge, width, height);
	
		this.crop.setEnabled(true);
		this.brightness.setEnabled(false);
		this.redGreen.setEnabled(false);
		this.rotate.setEnabled(false);
		this.blur.setEnabled(false);
		this.flip.setEnabled(false);
		this.darken.setEnabled(false);
		
	 	this.revalidate();
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	

	
	public void stateChanged (ChangeEvent e) {
		JSlider src = (JSlider)e.getSource();
		if (!src.getValueIsAdjusting()) {
			this.currentImage = currentImage.brightness((int)src.getValue());
			ImagePanel panel = new ImagePanel(this.currentImage);
			 this.setContentPane(panel);
			 this.revalidate();
		}
	}
}
