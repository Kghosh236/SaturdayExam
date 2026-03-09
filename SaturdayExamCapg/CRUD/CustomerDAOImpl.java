import jakarta.persistence.*;
import java.util.List;

public class CustomerDAOImpl {

    private EntityManager em;

    public CustomerDAOImpl(EntityManager em) {
        this.em = em;
    }

    public void insertCustomer(Customer customer) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(customer);
        tx.commit();
    }

    public void updateCustomer(Customer customer) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.merge(customer);
        tx.commit();
    }

    public void deleteCustomer(int id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Customer customer = em.find(Customer.class, id);
        if(customer != null) {
            em.remove(customer);
        }

        tx.commit();
    }

    public Customer getCustomerById(int id) {
        return em.find(Customer.class, id);
    }

    public List<Customer> getAllCustomers() {

        TypedQuery<Customer> query =
                em.createQuery("SELECT c FROM Customer c", Customer.class);

        return query.getResultList();
    }

    public Customer getCustomerByEmail(String email) {

        TypedQuery<Customer> query =
                em.createQuery("SELECT c FROM Customer c WHERE c.email = :email",
                        Customer.class);

        query.setParameter("email", email);

        return query.getSingleResult();
    }
}