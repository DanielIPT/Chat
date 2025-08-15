package com.iptnet.forohub.dto.topic;

import jakarta.validation.constraints.*;

public record TopicUpdateRequest(
  @NotNull Long id,
  @NotBlank @Size(max=200) String title,
  @NotBlank String message,
  @NotBlank @Size(max=120) String course,
  @NotBlank String status
) {}
