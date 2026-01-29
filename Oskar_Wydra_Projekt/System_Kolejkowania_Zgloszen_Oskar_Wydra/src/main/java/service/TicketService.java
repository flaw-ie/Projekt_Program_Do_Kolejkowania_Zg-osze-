package service;

import dao.TicketDAO;
import entity.Status;
import entity.Ticket;
import java.util.List;

public class TicketService {

    private TicketDAO dao = new TicketDAO();

    public void createTicket(String title, String desc, Status status) {
        Ticket t = new Ticket();
        t.setTitle(title);
        t.setDescription(desc);
        t.setStatus(status);
        dao.save(t);
    }

    public List<Ticket> getAllTickets() {
        return dao.findAll();
    }

    public long countAll() {
        return dao.countAll();
    }

    public long countByStatus(Status status) {
        return dao.countByStatus(status);
    }

    public List<Ticket> getTicketsByStatus(Status status) {
        return dao.findByStatus(status);
    }

    public void updateTicket(Ticket t) {
        dao.update(t);
    }

    public void deleteTicket(Long id) {
        Ticket t = dao.findById(id);
        if (t != null) dao.delete(t);
    }

    public Ticket getById(Long id) {
        return dao.findById(id);
    }


}
