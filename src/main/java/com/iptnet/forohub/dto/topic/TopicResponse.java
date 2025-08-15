package com.iptnet.forohub.dto.topic;

import java.time.LocalDateTime;

public record TopicResponse(
  Long id,
  String title,
  String message,
  String course,
  String status,
  LocalDateTime createdAt,
  String author
) {}
