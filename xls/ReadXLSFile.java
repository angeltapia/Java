package com.angeltapia.demos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadXLSFile {
	
	public ReadXLSFile(File fName) {
		
		List cellData = new ArrayList<>();
		
		try {
			
			FileInputStream file = new FileInputStream(fName);

	        //Create Workbook instance holding reference to .xlsx file
	        XSSFWorkbook workbook = new XSSFWorkbook(file);

	        //Get first/desired sheet from the workbook
	        XSSFSheet sheet = workbook.getSheetAt(0);

	        //Iterate through each rows one by one
	        Iterator rowIterator = sheet.iterator();
			
	        while(rowIterator.hasNext()) {
	        	
	        	XSSFRow hssfRow = (XSSFRow) rowIterator.next();
	        	Iterator itera = hssfRow.cellIterator();
	        	List cellTemp = new ArrayList<>();
	        	
	        	while(itera.hasNext()) {
	        		
	        		XSSFCell hssfCell = (XSSFCell) itera.next();
	        		cellTemp.add(hssfCell);
	        		
	        	}
	        	
	        	cellData.add(cellTemp);
	        	
	        }
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		getData(cellData);
		
	}
	

	private void getData(List cellDataList) {
		
		for (int i = 0; i < cellDataList.size(); i++) {
			List cellTempList = (List) cellDataList.get(i);
			
			for (int j = 0; j < cellTempList.size(); j++) {
				
				XSSFCell hssfCell = (XSSFCell) cellTempList.get(j);
				String stringCellVal = hssfCell.toString();
				
				System.out.print(stringCellVal+" ");
				
			}
			
			System.out.println();
			
		}
		
	}
	
	public static void main(String[] args) throws IOException {
		
		
		File f = new File("C:\\java\\demos\\subir1.xlsx");
//		System.out.println("ok");
		if(f.exists()) {
//			ReadXLSFile obj = new ReadXLSFile(f);
			
			loadXls(f);
			
		}
		

	}
	
	
	private static void loadXls(File fileX) throws IOException {
		InputStream ExcelFileToRead = new FileInputStream(fileX);
        XSSFWorkbook  wb = new XSSFWorkbook(ExcelFileToRead);

        XSSFWorkbook test = new XSSFWorkbook(); 

        XSSFSheet sheet = wb.getSheetAt(0);
        XSSFRow row; 
        XSSFCell cell;

        Iterator rows = sheet.rowIterator();

        while (rows.hasNext())
        {
            row=(XSSFRow) rows.next();
            Iterator cells = row.cellIterator();
            while (cells.hasNext())
            {
                cell=(XSSFCell) cells.next();
                
                if (cell.getCellType() == XSSFCell.CELL_TYPE_STRING)
                {
                    System.out.print(cell.getStringCellValue()+" ");
                }
                else if(cell.getCellType() == XSSFCell.CELL_TYPE_NUMERIC)
                {
                	if(DateUtil.isCellDateFormatted(cell)) {
                		
                		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                		String s = sdf.format(cell.getDateCellValue());
                		System.out.print(s+" ");
                		
                	}else {
                		System.out.print(cell.getNumericCellValue()+" ");	
                	}
                	
                	
                    
                }
                else
                {
                    //U Can Handel Boolean, Formula, Errors
                }
            }
            System.out.println();
        }
	}
	

}
