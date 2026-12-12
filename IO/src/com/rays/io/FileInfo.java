package com.rays.io;

import java.io.File;
import java.util.Date;

public class FileInfo {

	public static void main(String[] args) {

		File f = new File("/Users/apurvaraut/Desktop/Image/Doc.txt");

		if (f.exists()) {

			System.out.println("Name : " + f.getName());
			System.out.println("Path : " + f.getAbsolutePath());

			System.out.println("Writable : " + f.canWrite());
			System.out.println("Readable : " + f.canRead());

			System.out.println("Is File : " + f.isFile());
			System.out.println("Is Dir : " + f.isDirectory());

			Date d = new Date(f.lastModified());
			System.out.println("Modified Date : " + d);

			System.out.println(f.length());
		} else {
			System.out.println("File does not exist");
		}
	}
}

//Output:
//	Name : Doc.txt
//	Path : /Users/apurvaraut/Desktop/Image/Doc.txt
//	Writable : true
//	Readable : true
//	Is File : true
//	Is Dir : false
//	Modified Date : Sat Dec 12 12:09:49 IST 2026
//	22
