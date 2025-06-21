package com.kk.Customer.Support.Ticket.System.controller;

import com.kk.Customer.Support.Ticket.System.entity.Ticket;
import com.kk.Customer.Support.Ticket.System.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets(Ticket ticket){
        List<Ticket> getAll=ticketService.getAllTicket();
        return new ResponseEntity<>(getAll, HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<Ticket> createTicket(@RequestBody Ticket ticket){
        Ticket ticket1=ticketService.createTicket(ticket);
        return new ResponseEntity<>(ticket1,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id){
        Ticket getTicket=ticketService.getTicketById(id);
        return new ResponseEntity<>(getTicket,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable Long id,@RequestBody Ticket ticket){
         Ticket updateTicket1= ticketService.updateTicket(id,ticket);
         return new ResponseEntity<>(updateTicket1,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String > deleteById(@PathVariable Long id){
        ticketService.deleteById(id);
        return  ResponseEntity.ok("Ticket deleted successfully");
    }
}
