package com.servicedeskpro.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity public class TicketComment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Ticket ticket; @ManyToOne(optional=false) private AppUser author;
 @Column(nullable=false,columnDefinition="TEXT") private String message; private LocalDateTime createdAt=LocalDateTime.now();
 protected TicketComment(){} public TicketComment(Ticket t,AppUser a,String m){ticket=t;author=a;message=m;}
 public Long getId(){return id;} public Ticket getTicket(){return ticket;} public AppUser getAuthor(){return author;} public String getMessage(){return message;} public LocalDateTime getCreatedAt(){return createdAt;}
}
