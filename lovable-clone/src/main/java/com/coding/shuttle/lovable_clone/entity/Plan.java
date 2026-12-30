package com.coding.shuttle.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Plan {
    Long id;
    String name;
    String stripePriceId;  //Wrapper when not defined stores null values unlike int that gives error
    Integer maxProjects;
    Integer maxTokensPerDay;
    Integer maxPreviews;

    Boolean unlimitedAi;//Unlimited access to the LLM,ignore maxTokensPerDay if true

    Boolean active;
}
