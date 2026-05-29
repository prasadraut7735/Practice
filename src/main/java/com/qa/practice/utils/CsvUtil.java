package com.qa.practice.utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class CsvUtil {

	private static final String CSV_TEST_DATA_PATH = "./src/test/resources/testdata/product";
	private List<String[]> row;

	public Object[][] csvData(String csvName) {
		String csvFile = CSV_TEST_DATA_PATH + csvName + ".csv";
		CSVReader reader;
		try {
			reader = new CSVReader(new FileReader(csvFile));
			row = reader.readAll();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (CsvException e) {
			e.printStackTrace();
		}

		Object[][] data = new Object[row.size()][];
		for (int i = 0; i < row.size(); i++) {
			data[i] = row.get(i);
		}
		return data;
	}
}
