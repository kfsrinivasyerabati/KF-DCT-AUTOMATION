package com.kfdct.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	
	List<String> webTable_list  = new ArrayList<String>();

	public  List<String> excelread() throws IOException {		
		String inputStream = System.getProperty("user.dir") + "/externalFiles/downloadFiles";
		File directory = new File(inputStream);
		File[] files = directory.listFiles(File::isFile);
		long lastModifiedTime = Long.MIN_VALUE;
		File chosenFile = null;

		if (files != null) {
			for (File file : files) {
				if (file.lastModified() > lastModifiedTime) {
					chosenFile = file;
					lastModifiedTime = file.lastModified();
				}
			}
		}
		System.out.println(chosenFile);
		System.out.println("s");
		FileInputStream fis = new FileInputStream(chosenFile);
		System.out.println(fis);
		Workbook workbook = new XSSFWorkbook(fis);
		
		Sheet firstSheet = workbook.getSheetAt(2);
		Iterator<Row> iterator = firstSheet.iterator();
		webTable_list.clear();
		while (iterator.hasNext()) {
			Row nextRow = firstSheet.getRow(4);
			Iterator<Cell> cellIterator = nextRow.cellIterator();
			while (cellIterator.hasNext()) {
				Cell cell = cellIterator.next();
				switch (cell.getCellType()) {
				case STRING:					
					 webTable_list.add(cell.getStringCellValue());
					break;				
				case NUMERIC:					
					String str = NumberToTextConverter.toText(cell.getNumericCellValue());					
					webTable_list.add(str);
					break;
				}				
			}		
			break;
		}
		workbook.close();
		//inputStream.close();		
		System.out.println("List : "+ webTable_list.toString());
		return webTable_list;
	}
	
	
	public  List<String> excelreadFpage() throws IOException {		
		String inputStream = System.getProperty("user.dir") + "/externalFiles/downloadFiles";
		File directory = new File(inputStream);
		File[] files = directory.listFiles(File::isFile);
		long lastModifiedTime = Long.MIN_VALUE;
		File chosenFile = null;

		if (files != null) {
			for (File file : files) {
				if (file.lastModified() > lastModifiedTime) {
					chosenFile = file;
					lastModifiedTime = file.lastModified();
				}
			}
		}
		System.out.println(chosenFile);
		FileInputStream fis = new FileInputStream(chosenFile);
		//System.out.println(fis);
		Workbook workbook = new XSSFWorkbook(fis);
		System.out.println(workbook.getNumberOfSheets());
		
		Sheet firstSheet = workbook.getSheet("Sheet1");
		Iterator<Row> iterator = firstSheet.iterator();
		webTable_list.clear();
		while (iterator.hasNext()) {
			Row nextRow = firstSheet.getRow(3);
			Iterator<Cell> cellIterator = nextRow.cellIterator();
			while (cellIterator.hasNext()) {
				Cell cell = cellIterator.next();
				switch (cell.getCellType()) {
				case STRING:					
					 webTable_list.add(cell.getStringCellValue());
					break;				
				case NUMERIC:					
					String str = NumberToTextConverter.toText(cell.getNumericCellValue());					
					webTable_list.add(str);
					break;
				}				
			}		
			break;
		}
		workbook.close();
		//inputStream.close();		
		System.out.println("List : "+ webTable_list.toString());
		return webTable_list;
	}
	
	
	public  List<String> excelreadempallpage() throws IOException {		
		String inputStream = System.getProperty("user.dir") + "/externalFiles/downloadFiles";
		File directory = new File(inputStream);
		File[] files = directory.listFiles(File::isFile);
		long lastModifiedTime = Long.MIN_VALUE;
		File chosenFile = null;

		if (files != null) {
			for (File file : files) {
				if (file.lastModified() > lastModifiedTime) {
					chosenFile = file;
					lastModifiedTime = file.lastModified();
				}
			}
		}
		System.out.println(chosenFile);
		FileInputStream fis = new FileInputStream(chosenFile);
		//System.out.println(fis);
		Workbook workbook = new XSSFWorkbook(fis);
		System.out.println(workbook.getNumberOfSheets());
		
		Sheet firstSheet = workbook.getSheet("Sheet1");
		Iterator<Row> iterator = firstSheet.iterator();
		webTable_list.clear();
		while (iterator.hasNext()) {
			Row nextRow = firstSheet.getRow(5);
			Iterator<Cell> cellIterator = nextRow.cellIterator();
			while (cellIterator.hasNext()) {
				Cell cell = cellIterator.next();
				switch (cell.getCellType()) {
				case STRING:					
					 webTable_list.add(cell.getStringCellValue());
					break;				
				case NUMERIC:					
					String str = NumberToTextConverter.toText(cell.getNumericCellValue());					
					webTable_list.add(str);
					break;
				}				
			}		
			break;
		}
		workbook.close();
		//inputStream.close();		
		System.out.println("List : "+ webTable_list.toString());
		return webTable_list;
	}
	
	
	public  List<String> excelPayperformance() throws IOException {		
		
		File chosenFile = recentFile();
		FileInputStream fis = new FileInputStream(chosenFile);
		System.out.println(fis);
		Workbook workbook = new XSSFWorkbook(fis);
		System.out.println(workbook.getNumberOfSheets());
		
		Sheet firstSheet = workbook.getSheet("Sheet1");
		Iterator<Row> iterator = firstSheet.iterator();
		webTable_list.clear();
		while (iterator.hasNext()) {
			Row nextRow = firstSheet.getRow(4);
			Iterator<Cell> cellIterator = nextRow.cellIterator();
			while (cellIterator.hasNext()) {
				Cell cell = cellIterator.next();
				switch (cell.getCellType()) {
				case STRING:					
					 webTable_list.add(cell.getStringCellValue());
					break;				
				case NUMERIC:					
					String str = NumberToTextConverter.toText(cell.getNumericCellValue());					
					webTable_list.add(str);
					break;
				}				
			}		
			break;
		}
		workbook.close();
		//inputStream.close();		
		System.out.println("List : "+ webTable_list.toString());
		return webTable_list;
	}
	
	
	public File recentFile()
	{
		
		String inputStream = System.getProperty("user.dir") + "/externalFiles/downloadFiles";
		File directory = new File(inputStream);
		File[] files = directory.listFiles(File::isFile);
		long lastModifiedTime = Long.MIN_VALUE;
		File chosenFile = null;

		if (files != null) {
			for (File file : files) {
				if (file.lastModified() > lastModifiedTime) {
					chosenFile = file;
					lastModifiedTime = file.lastModified();
				}
			}
		}
		System.out.println(chosenFile);
		return chosenFile;
	}
	
	
}
