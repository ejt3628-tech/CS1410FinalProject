package assign10;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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


public class ImageProcessorFrame extends JFrame implements ActionListener, ChangeListener{
	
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
	private Image currentImage;
	private JSlider brightnessSlider = new JSlider(-200, 200);
	
	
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
		
		JMenu file = new JMenu("File");
		file.add(open);
		file.add(save);
		
		JMenu filter = new JMenu("Filters");
		filter.add(crop);
		filter.add(brightness);
		filter.add(redGreen);
		filter.add(rotate);
		filter.add(blur);
		filter.add(flip);
		filter.add(darken);
		
		JMenuBar menuBar = new JMenuBar();
		
		menuBar.add(file);
		menuBar.add(filter);
		
		this.setJMenuBar(menuBar);
		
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
			 this.setContentPane(panel);
			 this.revalidate();
		}
		if (this.flip == event.getSource()) {
			this.currentImage = currentImage.flip();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 this.setContentPane(panel);
			 this.revalidate();
		}
		if (this.blur == event.getSource()) {
			this.currentImage = currentImage.blur();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 this.setContentPane(panel);
			 this.revalidate();
		}
		if (this.darken == event.getSource()) {
			this.currentImage = currentImage.darken();
			ImagePanel panel = new ImagePanel(this.currentImage);
			 this.setContentPane(panel);
			 this.revalidate();
		}
		if (this.brightness == event.getSource()) {
			JPanel slider = new JPanel();
			JLabel brightness = new JLabel("Brightness");
			slider.add(brightness);
			slider.add(brightnessSlider);
			this.add(slider);
			this.revalidate();
			this.repaint();
		}
	
		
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
