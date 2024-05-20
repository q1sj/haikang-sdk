package com.xsy.device.haikang.sdk;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;

/**
 * @author Q1sj
 * @date 2024.4.28 13:52
 */
public class Image {
	private static final Font DEFAULT_FONT = new Font("黑体", Font.BOLD, 24);
	private static final Color DEFAULT_FONT_COLOR = Color.GREEN;
	private final BufferedImage image;

	public Image(InputStream inputStream) throws IOException {
		try {
			this.image = ImageIO.read(inputStream);
		} finally {
			inputStream.close();
		}
	}

	private Image(BufferedImage image) {
		this.image = image;
	}

	public int getWidth() {
		return this.image.getWidth();
	}

	public int getHeight() {
		return this.image.getHeight();
	}

	/**
	 * 缩放
	 *
	 * @param width
	 * @param height
	 * @return
	 */
	public Image resize(int width, int height) {
		BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		// 对原始图片进行缩放
		Graphics2D g2d = resizedImage.createGraphics();
		java.awt.Image scaledImage = image.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
		g2d.drawImage(scaledImage, 0, 0, null);
		g2d.dispose();
		return new Image(resizedImage);
	}

	/**
	 * 截图
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 * @return
	 */
	public Image screenshot(int x, int y, int width, int height) {
		// 创建一个新的缓冲图像，用于存储截取的部分
		BufferedImage croppedImage = new BufferedImage(width, height, image.getType());
		// 创建Graphics2D对象，用于绘制截取的图像
		Graphics2D g2d = croppedImage.createGraphics();
		// 截取原始图像的一部分并绘制到新的图像上
		g2d.drawImage(image, 0, 0, width, height, x, y, x + width, y + height, null);
		g2d.dispose();
		return new Image(croppedImage);
	}

	/**
	 * 叠加图片
	 * @param overlay
	 * @param x
	 * @param y
	 */
	public void overlayImage(Image overlay, int x, int y) {
		// 创建Graphics2D对象，用于绘制叠加图片
		Graphics2D g2d = image.createGraphics();
		g2d.drawImage(overlay.image, x, y, null);
		g2d.dispose();
	}

	/**
	 * 叠加图片
	 * @param overlayImage
	 * @param x
	 * @param y
	 * @throws IOException
	 */
	public void overlayImage(InputStream overlayImage, int x, int y) throws IOException {
		// 读取叠加图片
		BufferedImage overlay = ImageIO.read(overlayImage);
		// 创建Graphics2D对象，用于绘制叠加图片
		Graphics2D g2d = image.createGraphics();
		g2d.drawImage(overlay, x, y, null);
		g2d.dispose();
	}

	/**
	 * 叠加文字
	 * @param text
	 * @param x
	 * @param y
	 */
	public void writeText(String text, int x, int y) {
		writeText(text, DEFAULT_FONT, DEFAULT_FONT_COLOR, x, y);
	}

	/**
	 * 叠加文字
	 * @param text
	 * @param font
	 * @param color
	 * @param x
	 * @param y
	 */
	public void writeText(String text, Font font, Color color, int x, int y) {
		Graphics2D g2d = image.createGraphics();
		// 设置字体和颜色
		g2d.setFont(font);
		g2d.setColor(color);
		// 在指定坐标上绘制文字
		g2d.drawString(text, x, y);
		// 释放资源
		g2d.dispose();
	}

	/**
	 * 输出图片
	 * @param outputStream
	 * @throws IOException
	 */
	public void output(OutputStream outputStream) throws IOException {
		Iterator<ImageWriter> iter = ImageIO.getImageWritersByFormatName("jpg");
		if (iter.hasNext()) {
			ImageWriter writer = iter.next();
			ImageWriteParam param = writer.getDefaultWriteParam();

			param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
			param.setCompressionQuality(0.9f);
			try {
				writer.setOutput(ImageIO.createImageOutputStream(outputStream));
				writer.write(null, new IIOImage(image, null, null), param);
			} finally {
				outputStream.close();
				writer.dispose();
			}
		}
	}
}

