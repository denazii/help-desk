package ru.oop.practice.service;

import ru.oop.practice.dto.TicketCreateDto;
import ru.oop.practice.model.Ticket;
import java.util.List;

public interface TicketService {

    Ticket createTicket(TicketCreateDto ticketCreateDto);

    List<Ticket> getAllTickets();

    Ticket getTicketById(Long id);
}
