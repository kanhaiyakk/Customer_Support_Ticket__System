package com.kk.Customer.Support.Ticket.System.service;

import com.kk.Customer.Support.Ticket.System.entity.Ticket;

import java.util.List;
import java.util.Optional;

public interface TicketService {
    public Ticket createTicket(Ticket ticket);
    public List<Ticket> getAllTicket();
    public Ticket getTicketById(Long id);
    public Ticket updateTicket(Long id, Ticket ticket);
    public void deleteById(Long id);
}
