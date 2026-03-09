package CRUD;
import jakarta.persistence.*;

public class OrderDAOImpl {

    private EntityManager em;

    public OrderDAOImpl(EntityManager em) {
        this.em = em;
    }

    public void updateOrder(Order order) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        em.merge(order);

        tx.commit();
    }

    public Order getOrderById(int id) {
        return em.find(Order.class, id);
    }
}