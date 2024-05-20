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
		test2();
	}

	private static void test1() throws IOException {
		String filename = "C:\\Users\\Q1sj\\Pictures\\ea211c3835a2738e4946e28c308b410.jpg";
		Image image = new Image(new FileInputStream(filename));
		Image screenshot = image.screenshot(100, 100, 100, 100);
		image.overlayImage(new FileInputStream("C:\\Users\\Q1sj\\Pictures\\v2-5dc3552bdd7492dee2d6b897d77f8121_b.jpg"), 0, 0);
		image.overlayImage(screenshot, 0, 0);
		image.writeText("aaa哈哈哈", 100, 100);
		image.writeText("bbb啊啊啊", new Font("宋体", Font.BOLD, 24), Color.RED, 100, 200);
		image.writeText(new Date().toString(), 100, 300);
		image.output(new FileOutputStream(filename + ".output.jpg"));
	}

	private static void test2() throws IOException {
		String filename = "D:\\收费站\\叠加\\4k.jpg";
		Image background = new Image(new FileInputStream(filename));
		background = background.resize(1920, 1080);
		Image licensePlate = new Image(new FileInputStream("D:\\收费站\\叠加\\黑A1Q7331709177101315142848.jpg"));
		background.overlayImage(licensePlate, background.getWidth() - licensePlate.getWidth(), background.getHeight() - licensePlate.getHeight());
		int fontX = background.getWidth() - 500;
		int fontSize = 32;
		Font font = new Font("黑体", Font.BOLD, fontSize);
		background.writeText("点位IP:222.222.222.222", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 8);
		background.writeText("事件类型:危化车", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 7);
		background.writeText("位置:车道", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 6);
		background.writeText("车牌:浙A88888", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 5);
		background.writeText("车牌颜色:蓝色", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 4);
		background.writeText("开始时间:2024-05-07 00:00:00", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 3);
		background.writeText("结束时间:2024-05-07 00:00:00", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize * 2);
		background.writeText("是否结束:是", font, Color.GREEN, fontX, background.getHeight() - licensePlate.getHeight() - fontSize);
		background.output(new FileOutputStream(filename + ".output.jpg"));
	}

	private static void test3() throws IOException {
		String filename = "D:\\收费站\\叠加\\1.jpg";
		Image image = new Image(new FileInputStream(filename));
		image = image.resize(1920, 1080);
		image.writeText(new Date().toString(), 100, 300);
		image.output(new FileOutputStream(filename + ".output.jpg"));
	}
}
