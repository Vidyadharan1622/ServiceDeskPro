package com.servicedeskpro.repository;
import com.servicedeskpro.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface TicketRepository extends JpaRepository<Ticket,Long>{List<Ticket> findByRequesterIdOrderByCreatedAtDesc(Long id); List<Ticket> findAllByOrderByCreatedAtDesc(); List<Ticket> findByStatus(TicketStatus status);}
