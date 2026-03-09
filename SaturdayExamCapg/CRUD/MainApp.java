package CRUD;

import jakarta.persistence.*;
import java.time.LocalDate;

public class MainApp {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("my-persistence-unit");

        EntityManager em = emf.createEntityManager();

        CustomerDAOImpl customerDAO = new CustomerDAOImpl(em);
        OrderDAOImpl orderDAO = new OrderDAOImpl(em);

        Customer c = new Customer();
        c.setId(1);
        c.setCustomerName("Rahul");
        c.setEmail("rahul@gmail.com");
        c.setGender("Male");
        c.setPhone(9876543210L);
        c.setRegistrationDate(LocalDate.now());

        Order o = new Order();
        o.setId(101);
        o.setOrderNumber("ORD1001");
        o.setProductName("Laptop");
        o.setQuantity(1);
        o.setPrice(75000);
        o.setOrderDate(LocalDate.now());

        c.setOrder(o);
        o.setCustomer(c);

        customerDAO.insertCustomer(c);

        Customer fetched = customerDAO.getCustomerById(1);
        System.out.println(fetched.getCustomerName());

        em.close();
        emf.close();
    }

