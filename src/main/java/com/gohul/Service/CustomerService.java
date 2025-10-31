package com.gohul.Service;

import com.gohul.data.CustomerData;
import com.gohul.model.Customer;
import com.gohul.model.TransactionDetails;

import java.util.List;

public class CustomerService {

    private final CustomerData data;
    private final ATMService atmService;

    public CustomerService(ATMService service){
        data = new CustomerData();
        atmService = service;
        addCustomer(new Customer(101, "Suresh", 2343, "25,234 $"));
        addCustomer(new Customer(102, "Ganesh", 5432, "34,123 $"));
        addCustomer(new Customer(103, "Magesh", 7854, "26,100 $"));
        addCustomer(new Customer(104, "Naresh", 2345, "80,000 $"));
        addCustomer(new Customer(105, "Harish", 1907, "1,01,400 $"));
    }

    public void addCustomer(Customer customer){
        data.customers.add(customer);
    }

    public boolean authenticateCustomer(int accNo, int pin){
        for(Customer customer: data.customers){
            if(customer.getAccNo() == accNo && customer.getPinNumber() == pin)
                return true;
        }
        return false;
    }

    public void displayCustomerDetails(int accNum){
        for(Customer customer: data.customers){
            if(customer.getAccNo() == accNum) {
                System.out.println();
                System.out.println("Account Number: " + customer.getAccNo());
                System.out.println("Account Holder: "+customer.getAccHolder());
                System.out.println("Account Balance: "+customer.getAccBalance());
                System.out.println();
            }
            }

    }

    public void displayCustomerList(){
        System.out.println();
        System.out.println("Acc No\tAccount Holder\tPin Number\tAccount Balance");
        for(Customer customer: data.customers){
            System.out.println(customer.getAccNo()+"\t\t"+customer.getAccHolder()+"\t\t\t"+customer.getPinNumber()+"\t\t"+customer.getAccBalance());
        }
        System.out.println();
    }

    public Customer getCustomer(int accNum){
        for(Customer customer: data.customers){
            if(customer.getAccNo() == accNum) {
                return customer;
            }
        }
        return null;
    }


    public void withDrawAmount(int accNum, long withdrawAmt) throws Exception {

        if(withdrawAmt < 100 || withdrawAmt > 10_000) throw new Exception("WithDraw Amount should be greater than 100 and less than 10,000");
        if(withdrawAmt > atmService.getExistingAmount()) throw new Exception("Atm not has enough money!");

        Customer customer = getCustomer(accNum);
        if(customer == null) throw new Exception("Customer not exist with the given account number: "+accNum);

        long existingCusBal = parseToLongAmount(customer.getAccBalance());
        if(existingCusBal < withdrawAmt) throw new Exception("You don't have enough balance");

        long futureUse = withdrawAmt;
        long baseThousand = 0;
        long baseFiveHundred = 0;
        long baseHundred = 0;

        if(withdrawAmt > 5000) {
            baseThousand = 1000 * ATMService.baseDenomination * 3;
            baseFiveHundred = 500 * ATMService.baseDenomination * 2;
            baseHundred = 100 * ATMService.baseDenomination * 10;
        }
        else{
            baseThousand = 1000 * ATMService.baseDenomination ;
            baseFiveHundred = 500 * ATMService.baseDenomination * 6;
            baseHundred = 100 * ATMService.baseDenomination * 10;
        }

           long thCount = withdrawAmt / 1000;
           withdrawAmt-=thCount*1000;

           long fcCount = withdrawAmt / 500;
           withdrawAmt-=fcCount*500;

           long hunCount = withdrawAmt / 100;
           withdrawAmt-=hunCount*100;

           if(withdrawAmt > 0) throw new Exception("Withdraw amount should be divisible by 100!");

           atmService.updateATMAmount(thCount, fcCount, hunCount);
           long updatedCusAmt = parseToLongAmount(customer.getAccBalance()) - futureUse;
           customer.setAccBalance(parseStrAmount(updatedCusAmt));
           data.details.add(new TransactionDetails(accNum, "Withdraw "+futureUse+" $ amount","Debit",futureUse+" $"));

    }

    public void transferAmount(int fromAcc, int toAcc, long amount) throws Exception {

        Customer from = getCustomer(fromAcc);
        Customer to = getCustomer(toAcc);
        if(from == null) throw new Exception("Customer not exist with the given account number: "+fromAcc);
        if(to == null) throw new Exception("Customer not exist with the given account number: "+toAcc);



        long fromBal = parseToLongAmount(from.getAccBalance());
        long toAccBal = parseToLongAmount(to.getAccBalance());

        System.out.println("From bal:: "+fromBal);
        if(amount > fromAcc) throw new Exception("You don't have enough money!, ur balance:: "+fromBal);

        String updatedFromBal = parseStrAmount(fromBal - amount);
        String updatedToBal = parseStrAmount(toAccBal + amount);

        from.setAccBalance(updatedFromBal);
        to.setAccBalance(updatedToBal);

        data.details.add(new TransactionDetails(fromAcc, "debited "+amount+" $ to Account Number: "+ toAcc,"Debit",amount+" $"));
        data.details.add(new TransactionDetails(toAcc, "credited "+amount+" $ from Account Number: "+ fromAcc,"Credit",amount+" $"));

    }

    public void displayStatements(int accNum){
        System.out.println();
        System.out.println("TransactionID\tTransaction Remark\tTrasaction Type\tTransaction Amount");
        for(TransactionDetails details: data.details){
            if(details.getAccNum() == accNum){
                System.out.println(details.getId()+"\t"+details.getRemark()+"\t"+details.getType()+"\t"+details.getAmount());
            }
        }
        System.out.println();
    }



    private long parseToLongAmount(String strAmt){
        return Integer.parseInt(strAmt.substring(0,strAmt.length() - 2).replace(",", ""));
    }

    private String parseStrAmount(long amt){
        int i = String.valueOf(amt).length() - 3;
        StringBuilder strAmt = new StringBuilder(String.valueOf(amt));
        while (i >= 0){
            strAmt.insert(i, ",");
            i-=2;
        }
        if(strAmt.charAt(0) == ',') return strAmt.substring(1)+" $";
        return strAmt.toString()+" $";
    }
}
