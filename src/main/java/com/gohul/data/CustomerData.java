package com.gohul.data;

import com.gohul.model.Customer;
import com.gohul.model.TransactionDetails;

import java.util.LinkedList;
import java.util.List;

public class CustomerData {
    public List<Customer> customers;
    public List<TransactionDetails> details;

    public CustomerData(){
        customers = new LinkedList<>();
        details = new LinkedList<>();
    }
}
