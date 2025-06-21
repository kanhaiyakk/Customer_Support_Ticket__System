package com.kk.Customer.Support.Ticket.System.serviceImpl;

import com.kk.Customer.Support.Ticket.System.entity.Ticket;
import com.kk.Customer.Support.Ticket.System.exception.ResourceNotFoundException;
import com.kk.Customer.Support.Ticket.System.repository.TicketRepo;
import com.kk.Customer.Support.Ticket.System.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketServiceImpl implements TicketService {
    @Autowired
    private TicketRepo ticketRepo;

    @Override
    public Ticket createTicket(Ticket ticket) {
        return ticketRepo.save(ticket);
    }

    @Override
    public List<Ticket> getAllTicket() {
        return ticketRepo.findAll();
    }

    @Override
    public Ticket getTicketById(Long id) {
        Optional<Ticket> ticket=ticketRepo.findById(id);
        if (ticket.isPresent()){
            return ticket.get();
        }
        throw new ResourceNotFoundException("Item  not found at id "+id);
//        return ticketRepo.findById(id)
//                .orElseThrow(()-> new ResourceNotFoundException("Item  not found at id "+id));
    }

    @Override
    public Ticket updateTicket(Long id, Ticket ticket) {
        Ticket exestingTicket=getTicketById(id);
        exestingTicket.setTitle(ticket.getTitle()!=null ? ticket.getTitle() : exestingTicket.getTitle());
        exestingTicket.setDescription(ticket.getDescription()!=null ? ticket.getDescription() : exestingTicket.getDescription());
        exestingTicket.setStatus(ticket.getStatus()!=null ? ticket.getStatus() : exestingTicket.getStatus());
        exestingTicket.setPriority(ticket.getPriority()!=null ? ticket.getPriority() : exestingTicket.getPriority());
        return ticketRepo.save(exestingTicket);
    }

    @Override
    public void deleteById(Long id) {
        ticketRepo.deleteById(id);
    }
}
