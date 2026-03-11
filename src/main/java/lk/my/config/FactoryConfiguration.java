package lk.my.config;

import lk.my.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**-----------------------------------------
 *Create at - 2026/02/25
 *Project - JDBC
 * Author - Oshan Navishka
 * Description - Hibrenate
*-----------------------------------------*/


public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory;

    //heavyweight
    //tread-safe

    public FactoryConfiguration(){
        //hibernate bootstrapping & Schema Strategies

        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");

//                configuration.addAnnotatedClass(Customer.class);
//                configuration.addAnnotatedClass(User.class);
//                configuration.addAnnotatedClass(NIC.class);

                configuration.addAnnotatedClass(Person.class);
                configuration.addAnnotatedClass(Orders.class);

                sessionFactory = configuration.buildSessionFactory();
    }

    public static FactoryConfiguration getInstance(){
        return factoryConfiguration == null ? factoryConfiguration = new FactoryConfiguration() : factoryConfiguration;
    }

    public Session getSession(){
        return sessionFactory.openSession();
    }


}
