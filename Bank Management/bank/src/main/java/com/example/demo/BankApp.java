package com.example.demo;

import com.bank.model.Customer;
import com.bank.service.CustomerService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class BankApp {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		CustomerService service = (CustomerService) context.getBean("customerService");

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n--- BANK MENU ---");
			System.out.println("1. Add Customer");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Transfer");
			System.out.println("5. Show All Customers");
			System.out.println("6. Enquire Customer");
			System.out.println("7. Exit");

			int choice = sc.nextInt();

			switch (choice) {

				case 1:
					Customer c = new Customer();
					System.out.print("ID: ");
					c.setId(sc.nextInt());
					System.out.print("Name: ");
					c.setName(sc.next());
					System.out.print("Account No: ");
					c.setAccountNumber(sc.nextLong());
					System.out.print("Balance: ");
					c.setBalance(sc.nextDouble());
					service.addCustomer(c);
					break;

				case 2:
					System.out.print("ID: ");
					service.deposit(sc.nextInt(), sc.nextDouble());
					break;

				case 3:
					System.out.print("ID: ");
					service.withdraw(sc.nextInt(), sc.nextDouble());
					break;

				case 4:
					System.out.print("From ID: ");
					int f = sc.nextInt();
					System.out.print("To ID: ");
					int t = sc.nextInt();
					System.out.print("Amount: ");
					service.transfer(f, t, sc.nextDouble());
					break;

				case 5:
					service.getAllCustomers().forEach(System.out::println);
					break;

				case 6:
					System.out.print("ID: ");
					System.out.println(service.getCustomer(sc.nextInt()));
					break;

				case 7:
					System.exit(0);
			}
		}
	}
}