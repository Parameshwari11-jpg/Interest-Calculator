package com.wipro.bank.main;
import com.wipro.bank.service.BankService;
import java.util.Scanner;
public interface MainClass {
    public static void main(String[] args)
    {
    	BankService service=new BankService();
    	service.calculate(1000, 5, 58,"Male");
    	service.calculate(10000, 10, 35,"Male");
    	service.calculate(1000, 5, 48,"female");
    	service.calculate(5000, 10, 26,"female");
    	service.calculate(7000, 5, 60,"Male");

    }
}
