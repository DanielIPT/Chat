package com.iptnet.forohub.web;

import com.iptnet.forohub.dto.topic.*;
import com.iptnet.forohub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicController {
  private final TopicService service;
  public TopicController(TopicService service) { this.service = service; }

  @GetMapping
  public List<TopicResponse> all() { return service.findAll(); }

  @GetMapping("/{id}")
  public TopicResponse one(@PathVariable Long id) { return service.findById(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @PreAuthorize("isAuthenticated()")
  public TopicResponse create(@AuthenticationPrincipal UserDetails me, @RequestBody @Valid TopicRequest req) {
    return service.create(me.getUsername(), req);
  }

  @PutMapping
  @PreAuthorize("hasAnyRole('ADMIN','USER')")
  public TopicResponse update(@RequestBody @Valid TopicUpdateRequest req) { return service.update(req); }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @PreAuthorize("hasRole('ADMIN')")
  public void delete(@PathVariable Long id) { service.delete(id); }
}
