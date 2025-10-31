package com.gohul.console;

import com.gohul.Service.ATMService;
import com.gohul.Service.CustomerService;

import java.util.Scanner;

public class App {

    private static ATMService atmService;
    private static CustomerService customerService;

    public static void main(String[] args) throws Exception {

        Scanner s = new Scanner(System.in);
        atmService = new ATMService();
        customerService = new CustomerService(atmService);

        System.out.print("Enter The Initial Amount: ");
        long initialAmount = s.nextLong();

        boolean isSet = atmService.setAmountOnATM(initialAmount);
        if(!isSet) throw new Exception("Enter a Valid Amount Details!");

        atmService.displayDenominationCount();
        customerService.displayCustomerList();
        int accNumber;
        int pinNumber;
        while(true){
            System.out.print("Enter Your Account Number: ");
            accNumber = s.nextInt();
            System.out.println();
            System.out.print("Enter Your Pin Number: ");
            pinNumber = s.nextInt();

            if(!customerService.authenticateCustomer(accNumber, pinNumber)){
                System.out.println();
                System.out.print("Invalid Customer Credentials!");
                System.out.println();
                continue;
            }

            System.out.println("You are successfully authenticated!");

            customerService.displayCustomerDetails(accNumber);
            inner:
            while(true){
                System.out.println();
                System.out.println("1. Check Balance");
                System.out.println("2. Withdraw Money");
                System.out.println("3. Transfer Money");
                System.out.println("4. Mini Statement");
                System.out.println("5. Logout");
                System.out.println("5. Exit");
                System.out.println();
                System.out.print("Enter Your Choice: ");
                int choice = s.nextInt();
                try{
                    switch (choice){
                        case 1 -> {
                            customerService.displayCustomerDetails(accNumber);
                        }
                        case 2 -> {
                            System.out.println();
                            System.out.print("Enter the withdraw amount: ");
                            long withdraw = s.nextLong();
                            System.out.println();
                            System.out.print("Enter Your Pin Number: ");
                            pinNumber = s.nextInt();
                            if(!customerService.authenticateCustomer(accNumber, pinNumber)){
                                System.out.println();
                                System.out.print("Invalid Customer Credentials!");
                                System.out.println();
                                continue;
                            }
                            customerService.withDrawAmount(accNumber, withdraw);
                            System.out.println("Amount: "+withdraw+" has withdraw successfully!");
                        }
                        case 3 -> {
                            System.out.println();
                            System.out.print("Enter the account number to transfer: ");
                            int transferAccNo = s.nextInt();
                            System.out.println();
                            System.out.print("Enter the Amount to transfer: ");
                            long amt = s.nextLong();
                            System.out.println();
                            System.out.print("Enter Your Pin Number: ");
                            pinNumber = s.nextInt();
                            if(!customerService.authenticateCustomer(accNumber, pinNumber)){
                                System.out.println();
                                System.out.print("Invalid Customer Credentials!");
                                System.out.println();
                                continue;
                            }
                            customerService.transferAmount(accNumber, transferAccNo, amt);
                            System.out.println("Amount: "+amt+" has transferred successfully!");

                        }
                        case 4 -> {
                            customerService.displayStatements(accNumber);
                        }
                        case 5 -> {
                            break inner;
                        }
                        case 6 -> System.exit(0);
                        default -> System.out.println("Invalid Choice!");
                    }
                }catch (Exception e){
                    System.out.println("Error occurred: "+e.getMessage());
                    continue;
                }
            }

        }




    }
}
