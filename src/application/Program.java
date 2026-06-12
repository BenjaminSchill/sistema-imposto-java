package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.LegalEntity;
import entities.NaturalPerson;
import entities.Person;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Person> personList = new ArrayList<>();
		
		System.out.print("how many taxpayers will be entered? ");
		int N = sc.nextInt(); 
		
		for (int i = 1; i <= N; i++) { 
			System.out.println("Taxpayer #" + i + " data:");
			
			System.out.print("Individual or company (i/c)? ");
			char resp = sc.next().toLowerCase().charAt(0);
			sc.nextLine();
			
			System.out.print("Name: ");
			String name = sc.nextLine();
			
			System.out.print("Annual income: ");
			Double annualIncome = sc.nextDouble();
			sc.nextLine();
			
			if (resp == 'i') { 
				System.out.print("Health expenditures: ");
				Double healthcareExpenses = sc.nextDouble();
				
				personList.add(new NaturalPerson(name, annualIncome, healthcareExpenses));
			}
			else if (resp == 'c') { 
				System.out.print("Number of employees: ");
				Integer employeesNumber = sc.nextInt();
				
				personList.add(new LegalEntity(name, annualIncome, employeesNumber));
			}
		}
		
		System.out.println();
		System.out.println("TAXES PAID:");
		for (Person p : personList) { 
			System.out.println(p.getName() + ": $" + String.format("%.2f", p.taxPaid()));
		}
		
		Double totalTaxes = 0.0;
		for (Person p : personList) { 
			totalTaxes += p.taxPaid();
		}
		System.out.println();
		System.out.println("TOTAL TAXES: $" + String.format("%.2f", totalTaxes));
		
		sc.close();
	}

}
