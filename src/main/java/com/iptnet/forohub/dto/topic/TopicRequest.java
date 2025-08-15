package com.iptnet.forohub.dto.topic;

import jakarta.validation.constraints.*;

public record TopicRequest(
  @NotBlank @Size(max=200) String title,
  @NotBlank String message,
  @NotBlank @Size(max=120) String course
) {}
