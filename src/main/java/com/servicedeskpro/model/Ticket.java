package com.servicedeskpro.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="tickets") public class Ticket {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(nullable=false,columnDefinition="TEXT") private String description;
 @Enumerated(EnumType.STRING) private TicketCategory category;
 @Enumerated(EnumType.STRING) private TicketPriority priority;
 @Enumerated(EnumType.STRING) private TicketStatus status=TicketStatus.OPEN;
 @ManyToOne(optional=false) private AppUser requester;
 @ManyToOne private AppUser assignee;
 private LocalDateTime createdAt=LocalDateTime.now(); private LocalDateTime updatedAt=LocalDateTime.now();
 protected Ticket(){} public Ticket(String t,String d,TicketCategory c,TicketPriority p,AppUser u){title=t;description=d;category=c;priority=p;requester=u;}
 @PreUpdate void touch(){updatedAt=LocalDateTime.now();} public void status(TicketStatus s){status=s;} public void priority(TicketPriority p){priority=p;} public void assign(AppUser u){assignee=u;}
 public Long getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;} public TicketCategory getCategory(){return category;} public TicketPriority getPriority(){return priority;} public TicketStatus getStatus(){return status;} public AppUser getRequester(){return requester;} public AppUser getAssignee(){return assignee;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
