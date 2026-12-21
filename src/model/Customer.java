package model;

import java.time.LocalDate;

public class Customer{
    private int customer_id;
    private String name;
    private LocalDate dob;
    private String mobile;

    public Customer(int customer_id,String name,LocalDate dob,String mobile){
        this.customer_id=customer_id;
        this.name=name;
        this.dob=dob;
        this.mobile=mobile;
    }
    public int getCustomer_id(){
        return this.customer_id;
    }
    public void setCustomer_id(int customer_id){
        this.customer_id=customer_id;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }
    public LocalDate getDob(){
        return this.dob;
    }
    public void setDob(LocalDate dob){
        this.dob = dob;
    }
    public String getMobile(){
        return this.mobile;
    }
    public void setMobile(String mobile){
        this.mobile = mobile;
    }
}