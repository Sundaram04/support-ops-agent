package com.aeravt.supportops.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aeravt.supportops.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

}
