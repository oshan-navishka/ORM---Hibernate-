package lk.my;

import lk.my.config.FactoryConfiguration;
import lk.my.entity.Customer;
import lk.my.entity.NIC;
import lk.my.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

import static lk.my.Main.*;

public class Options {
    public static void call (){
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Customer");
        System.out.println("2 - User");

        int choice = scanner.nextInt();
        switch (choice){
            case 1:
                System.out.println("1 - Save Customer");
                System.out.println("2 - Get Customer");
                System.out.println("3 - Update Customer");
                System.out.println("4 - Delete Customer");
                System.out.println("5 - Get All Customers");
                System.out.print("Enter Option: ");

                switch (choice){

                    case 1:
                        Customer customer1 = new Customer();
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        customer1.setName(scanner.nextLine());

                        System.out.print("Enter Address: ");
                        customer1.setAddress(scanner.nextLine());

                        saveCustomer(customer1);
                        System.out.println("Customer Saved!");
                        break;

                    case 2:
                        System.out.print("Enter Customer ID: ");
                        int id1 = scanner.nextInt();

                        Customer customer2 = getCustomer(id1);
                        System.out.println(customer2);
                        break;

                    case 3:
                        System.out.print("Enter Customer ID to Update: ");
                        int id2 = scanner.nextInt();
                        scanner.nextLine();

                        Customer customer3 = getCustomer(id2);

                        if(customer3 != null){
                            System.out.print("Enter New Name: ");
                            customer3.setName(scanner.nextLine());

                            System.out.print("Enter New Address: ");
                            customer3.setAddress(scanner.nextLine());

                            updateCustomer(customer3);
                            System.out.println("Customer Updated!");
                        }else{
                            System.out.println("Customer Not Found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Customer ID to Delete: ");
                        int id3 = scanner.nextInt();

                        Customer customer4 = getCustomer(id3);

                        if(customer4 != null){
                            deleteCustomer(customer4);
                            System.out.println("Customer Deleted!");
                        }else{
                            System.out.println("Customer Not Found!");
                        }
                        break;

                    case 5:
                        List<Customer> customers5 = getAllCustomers();

                        for(Customer c : customers5){
                            System.out.println(c);
                        }
                        break;

                    default:
                        System.out.println("Invalid Option!");
                }
                scanner.close();

            case 2:
                System.out.println("1 - Save User");
                System.out.println("2 - Get User");
                System.out.println("3 - Update User");
                System.out.println("4 - Delete User");
                System.out.println("5 - Get All User");
                System.out.print("Enter Option: ");

                int num = scanner.nextInt();
                switch (num){

                    case 1:
                        User user1 = new User();
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        user1.setName(scanner.nextLine());

                        System.out.print("Enter Email: ");
                        user1.setEmail(scanner.nextLine());

                        System.out.print("Enter Username: ");
                        user1.setUsername(scanner.nextLine());

                        System.out.print("Enter Password: ");
                        user1.setPassword(scanner.nextLine());

                        System.out.println("Enter User NIC Number: ");
                        NIC nic = new NIC();
                        user1.setNic(nic);
                        nic.setNicNumber(scanner.nextLine());

                        saveUser(user1);
                        System.out.println("User Saved!");
                        break;

                    case 2:
                        System.out.print("Enter User ID: ");
                        int id1 = scanner.nextInt();

                        User user2 = getUser(id1);
                        System.out.println(user2);
                        break;

                    case 3:
                        System.out.print("Enter User ID to Update: ");
                        int id2 = scanner.nextInt();
                        scanner.nextLine();

                        User user3 = getUser(id2);

                        if(user3 != null){
                            System.out.print("Enter New Name: ");
                            user3.setName(scanner.nextLine());

                            System.out.print("Enter New Email: ");
                            user3.setEmail(scanner.nextLine());

                            System.out.print("Enter New Username: ");
                            user3.setUsername(scanner.nextLine());

                            System.out.print("Enter New Password: ");
                            user3.setPassword(scanner.nextLine());

                            updateUser(user3);
                            System.out.println("User Updated!");
                        }else{
                            System.out.println("Customer Not Found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter User ID to Delete: ");
                        int id3 = scanner.nextInt();

                        User user4 = getUser(id3);

                        if(user4 != null){
                            deleteUser(user4);
                            System.out.println("User Deleted!");
                        }else{
                            System.out.println("User Not Found!");
                        }
                        break;

                    case 5:
                        List<User> user5 = getAllUser();

                        for(User c : user5){
                            System.out.println(c);
                        }
                        break;

                    default:
                        System.out.println("Invalid Option!");
                }

                scanner.close();
        }




    }




}
