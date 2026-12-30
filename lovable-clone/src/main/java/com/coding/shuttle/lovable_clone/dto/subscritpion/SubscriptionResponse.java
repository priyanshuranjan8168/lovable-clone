package com.coding.shuttle.lovable_clone.dto.subscritpion;

import java.time.Instant;

public record SubscriptionResponse(
      PlanResponse plan,
      String status,
      Instant periodEnd,
      Long tokensUsedThisCycle
) {

}
