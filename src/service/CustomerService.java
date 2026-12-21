package service;
import model.Customer;

import java.time.LocalDate;
import java.time.Period;

import DataAccessObject.CustomerDOA;

public class CustomerService{
    CustomerDOA dao=new CustomerDOA();
    public boolean registerCustomer(Customer c){
        if(c.getName()==null||c.getName().trim().isEmpty()){
            System.out.println("Name cannot be empty.");
            return false;
        }
        if(c.getMobile()==null||!c.getMobile().matches("[0-9]{10}")){
            System.out.println("Mobile number must contain 10 digits");
            return false;
        }
        if(c.getDob()==null||c.getDob().isAfter(LocalDate.now())){
            System.out.println("Invalid date of birth");
            return false;
        }
        int age=Period.between(c.getDob(),LocalDate.now()).getYears();
        if(age<21||age>60){
            System.out.println("Customer age must be between 21 and 60!");
            return false;
        }
        return dao.addCustomer(c);
    }
}
