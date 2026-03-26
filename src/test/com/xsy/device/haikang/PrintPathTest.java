package com.xsy.device.haikang;

import java.io.File;

/**
 * @author Q1sj
 * @date 2026/3/26 上午9:35
 */
public class PrintPathTest {
	public static void main(String[] args) {
		File dir = new File("D:\\Code\\haikang-sdk\\src\\main\\resources\\linux-arm64");
		for (File file : dir.listFiles()) {
			if (file.isFile()) {
				System.out.println("/" + file.getName());
			} else if (file.isDirectory()) {
				for (File f : file.listFiles()) {
					System.out.println("/" + file.getName() + "/" + f.getName());
				}
			}
		}

	}
}
