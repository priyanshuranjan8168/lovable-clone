package com.coding.shuttle.lovable_clone.dto.subscritpion;

public record UsageTodayResponse(
       Integer tokensUsed,
       Integer tokensLimit,
       Integer previewsRunning,
       Integer previewsLimit
) {
}
