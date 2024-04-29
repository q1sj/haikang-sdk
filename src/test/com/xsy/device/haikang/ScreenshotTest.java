package com.xsy.device.haikang;

import com.xsy.device.haikang.sdk.Image;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Date;

/**
 * @author Q1sj
 * @date 2024.4.28 10:31
 */
public class ScreenshotTest {
	public static void main(String[] args) throws IOException {
		String filename = "C:\\Users\\Q1sj\\Pictures\\ea211c3835a2738e4946e28c308b410.jpg";
		com.xsy.device.haikang.sdk.Image image = new com.xsy.device.haikang.sdk.Image(new FileInputStream(filename));
		Image screenshot = image.screenshot(100, 100, 100, 100);
		image.overlayImage(new FileInputStream("C:\\Users\\Q1sj\\Pictures\\v2-5dc3552bdd7492dee2d6b897d77f8121_b.jpg"), 0, 0);
		image.overlayImage(screenshot, 0, 0);
		image.writeText("aaa哈哈哈", 100, 100);
		image.writeText("bbb啊啊啊", new Font("宋体", Font.BOLD, 24), Color.RED, 100, 200);
		image.writeText(new Date().toString(), 100, 300);
		image.output(new FileOutputStream(filename + ".output.jpg"));
	}
}
