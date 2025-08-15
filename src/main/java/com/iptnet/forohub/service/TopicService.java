package com.iptnet.forohub.service;

import com.iptnet.forohub.domain.topic.*;
import com.iptnet.forohub.domain.user.User;
import com.iptnet.forohub.dto.topic.*;
import com.iptnet.forohub.repository.TopicRepository;
import com.iptnet.forohub.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TopicService {
  private final TopicRepository topics;
  private final UserRepository users;

  public TopicService(TopicRepository topics, UserRepository users) {
    this.topics = topics; this.users = users; }

  public List<TopicResponse> findAll() {
    return topics.findAll().stream().map(this::toResponse).toList();
  }

  public TopicResponse findById(Long id) {
    return topics.findById(id).map(this::toResponse)
        .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
  }

  @Transactional
  public TopicResponse create(String username, TopicRequest req) {
    User author = users.findByUsername(username)
        .orElseThrow(() -> new IllegalArgumentException("Autor no existe"));
    Topic t = Topic.of(req.title(), req.message(), req.course(), author);
    return toResponse(topics.save(t));
  }

  @Transactional
  public TopicResponse update(TopicUpdateRequest req) {
    Topic t = topics.findById(req.id())
        .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
    t.setTitle(req.title());
    t.setMessage(req.message());
    t.setCourse(req.course());
    t.setStatus(TopicStatus.valueOf(req.status().toUpperCase()));
    return toResponse(t);
  }

  @Transactional
  public void delete(Long id) { topics.deleteById(id); }

  private TopicResponse toResponse(Topic t) {
    return new TopicResponse(
        t.getId(), t.getTitle(), t.getMessage(), t.getCourse(),
        t.getStatus().name(), t.getCreatedAt(), t.getAuthor().getUsername());
  }
}
