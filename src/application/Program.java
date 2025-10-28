package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Itens;

public class Program {

	public static void main(String[] args) { //C:\temp\ws-eclipse\arquivos_ex01\in.csv
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Itens> list = new ArrayList<>();
		
		System.out.print("Enter file path: ");
		String pathIn = sc.next();
		
		File file = new File(pathIn);
		String folder = file.getParent();
		
		new File(folder + "\\out").mkdir();
		
		String pathOut = folder + "\\out\\out.csv";
		
		try (BufferedReader br = new BufferedReader (new FileReader (pathIn))) {
			
			String itemCsv = br.readLine();
			while (itemCsv != null) {
				
				String[] fields = itemCsv.split(",");
				String name = fields[0];
				double price = Double.parseDouble(fields[1]);
				int quantity = Integer.parseInt(fields[2]);
				list.add(new Itens(name, price, quantity));
				
				itemCsv = br.readLine();
			}
			
			try (BufferedWriter bw = new BufferedWriter (new FileWriter(pathOut))) {
				
				for (Itens c : list) {
					bw.write(c.getName() + "," + String.format("%.2f", c.getTotal()));
					bw.newLine();
				}
				
				System.out.println(pathOut + " created");
				
			} catch (IOException e) {
				System.out.println("Error: " + e.getMessage());
			}
			
		} catch(IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		sc.close();
	}

}
