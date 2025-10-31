package com.gohul.Service;

import com.gohul.model.ATMMachine;

public class ATMService {

    private ATMMachine machine;
    public static long baseDenomination;

    public ATMService(){
        this.machine = new ATMMachine();
    }


    public boolean setAmountOnATM(long total){
        String temp = String.valueOf(total);
        int n = Integer.parseInt(temp.substring(0,temp.length() - 5));
        baseDenomination = n;
        try{
            if (total < 1_00_000) throw new Exception("Initial amount should be greater or equal to 1,00,000");

            long thousand = 20L * n;
            long fiveHundred = 100L * n;
            long hundred = 300L * n;
            machine.setAmountOnATM(total, thousand, fiveHundred, hundred);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public boolean updateATMAmount(long thousand, long fiveHundred, long hundred){
        try{
            machine.setThousandRupeeCount(machine.getThousandRupeeCount() - thousand);
            machine.setFiveHundredRupeeCount(machine.getFiveHundredRupeeCount() - fiveHundred);
            machine.setHundredRupeeCount(machine.getHundredRupeeCount() - hundred);

            long sub =  (1000 * thousand + 500 * fiveHundred + 100 * hundred);
            long updatedAmt = machine.getExistingAmount() - sub;

            machine.setExistingAmount(updatedAmt);
            return true;
        }catch (Exception e){
            return false;
        }


    }

    public void displayDenominationCount(){

        System.out.println();
        System.out.println("ATM amount information:");
        System.out.println("Existing Amount: "+machine.getExistingAmount());
        System.out.println("1000 * "+machine.getThousandRupeeCount()+" = "+(1000* machine.getThousandRupeeCount()));
        System.out.println("500 * "+machine.getFiveHundredRupeeCount()+" = "+(500* machine.getFiveHundredRupeeCount()));
        System.out.println("100 * "+machine.getHundredRupeeCount()+" = "+(1000* machine.getHundredRupeeCount()));
        System.out.println();

    }

    public long getExistingAmount(){
        return machine.getExistingAmount();
    }




}
