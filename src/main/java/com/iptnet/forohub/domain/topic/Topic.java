package com.iptnet.forohub.domain.topic;

import com.iptnet.forohub.domain.user.User;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topics")
public class Topic {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 200)
  private String title;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String message;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TopicStatus status;

  @Column(nullable = false, length = 120)
  private String course;

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;

  @ManyToOne(optional = false)
  @JoinColumn(name = "author_id")
  private User author;

  public Topic() {}

  public Topic(Long id, String title, String message, TopicStatus status, String course, LocalDateTime createdAt, User author) {
    this.id = id;
    this.title = title;
    this.message = message;
    this.status = status;
    this.course = course;
    this.createdAt = createdAt;
    this.author = author;
  }

  public static Topic of(String title, String message, String course, User author) {
    return new Topic(null, title, message, TopicStatus.OPEN, course, LocalDateTime.now(), author);
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }

  public TopicStatus getStatus() { return status; }
  public void setStatus(TopicStatus status) { this.status = status; }

  public String getCourse() { return course; }
  public void setCourse(String course) { this.course = course; }

  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

  public User getAuthor() { return author; }
  public void setAuthor(User author) { this.author = author; }
}
