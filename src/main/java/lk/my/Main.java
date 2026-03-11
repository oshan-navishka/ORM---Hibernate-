package lk.my;

import lk.my.config.FactoryConfiguration;
import lk.my.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;

import java.sql.Date;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Person person = new Person();
        person.setName("saman");
        person.setAddress("colombo");

        Orders  order1 = new Orders();
        order1.setDate(Date.valueOf(LocalDate.now()));
        order1.setPerson(person);

        Orders  order2 = new Orders();
        order2.setDate(Date.valueOf(LocalDate.now()));
        order2.setPerson(person);

        Orders  order3 = new Orders();
        order3.setDate(Date.valueOf(LocalDate.now()));
        order3.setPerson(person);

        Orders  order4 = new Orders();
        order4.setDate(Date.valueOf(LocalDate.now()));
        order4.setPerson(person);

        Orders  order5 = new Orders();
        order5.setDate(Date.valueOf(LocalDate.now()));
        order5.setPerson(person);

        List<Orders> list = new ArrayList<>();
        list.add(order1);
        list.add(order2);
        list.add(order3);
        list.add(order4);
        list.add(order5);

        person.setOrders(list);

        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        try{
            session.persist(person);
            transaction.commit();
        }catch(Exception e){
            transaction.rollback();
        }finally {
            session.close();
        }






        /*User user = new User();
        user.setName("Sadun");
        user.setEmail("sadun@gmail.com");
        user.setPassword("12345");

        NIC nic = new NIC();
        nic.setNicNumber("2005414245");

        user.setNic(nic);
        nic.setUser(user);

        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        try{
            session.persist(user);
            transaction.commit();
        }catch(Exception e){
            transaction.rollback();
        }finally{
            session.close();
        }*/




        /*SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Customer.class)
                .buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Customer customer = new Customer();
        customer.setName("William");
        customer.setAddress("California");

        session.save(customer);
        transaction.commit();

        session.close();
        sessionFactory.close();


    ===========================================================================================================
        */


        /*Customer customer1 = new Customer();
        customer1.setName("Sadun");
        customer1.setAddress("Galle");

        saveCustomer(customer1);*/

       /* Customer customer2 = getCustomer(1);
        System.out.println(customer2.toString());*/


        /*Customer customer3 = getCustomer(1);
        if(customer3 != null){
            customer3.setName("Navi");
            updateCustomer(customer3);
        }*/

        /*Customer customer4 = getCustomer(2);
        if(customer4 != null){
            deleteCustomer(customer4);
        }*/

        /*List<Customer> customers5 = getAllCustomers();
        for(Customer c : customers5){
            System.out.println(c);
        }*/

            Options.call();

        }



    public static void saveCustomer(Customer customer){
        Session session = FactoryConfiguration.getInstance().getSession();
        // no tread - safe
        //Lightweight
        //performing database operation (unit of work)
        //First-Level Cache (one cache for one session)

        //Second level caching (self-study for coursework)

        Transaction transaction = session.beginTransaction();

        try {

            session.save(customer); // no DB update [session ekakth ekka karana changers tempary meya thoyagannawa]

            transaction.commit(); // DB updated

        }catch (Exception e){
            transaction.rollback();
            e.printStackTrace();

        }finally {
            session.close();
        }
    }
    public static void updateCustomer(Customer customer){
        Session session = FactoryConfiguration.getInstance().getSession();
        try {
            Transaction transaction = session.beginTransaction();
            session.update(customer);
            transaction.commit();

        }catch (Exception e){
            e.printStackTrace();

        }finally {
            session.close();
        }

    }
    public static void deleteCustomer(Customer customer){
        Session session = FactoryConfiguration.getInstance().getSession();
        try {
            Transaction transaction = session.beginTransaction();
            session.delete(customer);
            transaction.commit();

        }catch (Exception e){
            e.printStackTrace();

        }finally {
            session.close();
        }
    }
    public static Customer getCustomer(int id){
        Session session = FactoryConfiguration.getInstance().getSession();

        Customer customer = session.get(Customer.class, id);
        session.close();
        return customer;

    }
    public static List<Customer> getAllCustomers(){
        Session session = FactoryConfiguration.getInstance().getSession();

        List<Customer> customers = session.createQuery("FROM Customer",Customer.class).list();
        session.close();
        return customers;
    }

//    ====================== user ===========================

    public static void saveUser(User user){
        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.persist(user);
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }finally {
            session.close();
        }
    }

    public static User getUser(int id){
        Session session = FactoryConfiguration.getInstance().getSession();

        User user = session.get(User.class,id);
        session.close();
        return user;

    }

    public static void updateUser(User user){
        Session session = FactoryConfiguration.getInstance().getSession();
        try {
            Transaction transaction = session.beginTransaction();
            session.update(user);
            transaction.commit();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }
    }

    public static void deleteUser(User user){
        Session session = FactoryConfiguration.getInstance().getSession();
        try {
            Transaction transaction = session.beginTransaction();
            session.delete(user);
            transaction.commit();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }
    }

    public static List<User> getAllUser(){
        Session session = FactoryConfiguration.getInstance().getSession();
        List<User> userList = session.createQuery("from User",User.class).list();
        session.close();
        return userList;
    }
}