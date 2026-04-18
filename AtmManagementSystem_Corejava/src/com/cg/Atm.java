package com.cg;
import java.util.Scanner;

public class Atm {
	

		public static void main(String[] args) throws InvalidPinException {
			
		Scanner scanner = new Scanner(System.in);
		UserServiceImp userService = new UserServiceImp();
		System.out.println("====== Welcome to Kotak bank Atm ======");
		System.out.println("Enter User ID: ");
		String userID = scanner.nextLine();
		System.out.println("Enter PIN:  ");
		String  pin = scanner.nextLine();
				

		        try {
					User user = userService.login(userID,pin);
		            AtmOperation atm = new AtmOperationImp(user);
		            int option;

		            do {
		                System.out.println("\n--- Menu ---");
		                System.out.println("1. Check Balance");
		                System.out.println("2. Deposit");
		                System.out.println("3. Withdraw");
		                System.out.println("4. Mini Statement");
		                System.out.println("5. Exit");
		                System.out.print("Choose option: ");
		                option = scanner.nextInt();

		                switch (option) {
		                    case 1:
		                        atm.check_balance();
		                        break;
		                    case 2:
		                        System.out.print("Enter deposit amount: ");
		                        double deposit = scanner.nextDouble();
		                        atm.deposit(deposit);
		                        break;
		                    case 3:
		                        System.out.print("Enter withdrawal amount: ");
		                        double withdraw = scanner.nextDouble();
		                        try {
		                            atm.withdraw(withdraw);
		                        } catch (insufficientFundException e) {
		                            System.out.println(e.getMessage());
		                        }
		                        break;
		                    case 4:
		                        atm.mini_Statement();
		                        break;
		                    case 5:
		                        System.out.println("Thank you for using our ATM!");
		                        break;
		                    default:
		                        System.out.println("Invalid option.");
		                }
		            } while (option != 5);

		        } catch (InvalidPinException e) {
		            System.out.println(e.getMessage());
		        }

		        scanner.close();
		    }
	    
	    
	    
	    
		
		
		}




