package com.coding.shuttle.lovable_clone.dto.subscritpion;

public record PlanResponse(
  Long id,
  String name,
  Integer maxProjects,
  Integer maxTokensPerDay,
  Boolean unlimitedAi,
  String price
) {
}
