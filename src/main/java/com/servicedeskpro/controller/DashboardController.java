package com.servicedeskpro.controller;
import com.servicedeskpro.model.TicketStatus; import com.servicedeskpro.repository.TicketRepository; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/dashboard") public class DashboardController {
 private final TicketRepository tickets;public DashboardController(TicketRepository t){tickets=t;}
 @GetMapping @PreAuthorize("hasAnyRole('ADMIN','AGENT')") public Map<String,Long> summary(){Map<String,Long> m=new LinkedHashMap<>();m.put("total",tickets.count());for(TicketStatus s:TicketStatus.values())m.put(s.name().toLowerCase(),(long)tickets.findByStatus(s).size());return m;}
}
