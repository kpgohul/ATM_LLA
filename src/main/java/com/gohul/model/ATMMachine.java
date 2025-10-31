package com.gohul.model;

public class ATMMachine {

    private long existingAmount;
    private long thousandRupeeCount;
    private long fiveHundredRupeeCount;
    private long hundredRupeeCount;

    public ATMMachine(){
        this.existingAmount  = this.thousandRupeeCount = this.fiveHundredRupeeCount = this.hundredRupeeCount = 0;
    }

    public void setAmountOnATM(long total, long thousand, long fiveHundred, long hundred) throws Exception {
        long obtainedTot = (1000 * thousand) + (500 * fiveHundred) + (100 * hundred);
        if(obtainedTot == total){
            existingAmount = total;
            this.thousandRupeeCount = thousand;
            this.fiveHundredRupeeCount = fiveHundred;
            this.hundredRupeeCount = hundred;
        }
        else {
            throw new Exception("Invalid amount has given!");
        }
    }

    public long getExistingAmount() {
        return existingAmount;
    }

    public void setExistingAmount(long existingAmount) {
        this.existingAmount = existingAmount;
    }

    public long getThousandRupeeCount() {
        return thousandRupeeCount;
    }

    public void setThousandRupeeCount(long thousandRupeeCount) {
        this.thousandRupeeCount = thousandRupeeCount;
    }

    public long getFiveHundredRupeeCount() {
        return fiveHundredRupeeCount;
    }

    public void setFiveHundredRupeeCount(long fiveHundredRupeeCount) {
        this.fiveHundredRupeeCount = fiveHundredRupeeCount;
    }

    public long getHundredRupeeCount() {
        return hundredRupeeCount;
    }

    public void setHundredRupeeCount(long hundredRupeeCount) {
        this.hundredRupeeCount = hundredRupeeCount;
    }
}
