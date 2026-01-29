package dao;

import config.HibernateUtil;
import entity.Status;
import entity.Ticket;
import org.hibernate.Session;
import java.util.List;

public class TicketDAO {

    public void save(Ticket t) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.save(t);
        s.getTransaction().commit();
        s.close();
    }

    public List<Ticket> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Ticket> list = s.createQuery("from Ticket", Ticket.class).list();
        s.close();
        return list;
    }

    public long countAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        long count = s.createQuery("select count(t) from Ticket t", Long.class)
                .getSingleResult();
        s.close();
        return count;
    }

    public long countByStatus(Status status) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        long count = s.createQuery(
                        "select count(t) from Ticket t where t.status = :s", Long.class)
                .setParameter("s", status)
                .getSingleResult();
        s.close();
        return count;
    }

    public List<Ticket> findByStatus(Status status) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Ticket> list = s.createQuery(
                        "from Ticket t where t.status = :st", Ticket.class)
                .setParameter("st", status)
                .getResultList();
        s.close();
        return list;
    }


    public void update(Ticket t) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.update(t);
        s.getTransaction().commit();
        s.close();
    }

    public void delete(Ticket t) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.beginTransaction();
        s.delete(t);
        s.getTransaction().commit();
        s.close();
    }

    public Ticket findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Ticket t = s.get(Ticket.class, id);
        s.close();
        return t;
    }


}
