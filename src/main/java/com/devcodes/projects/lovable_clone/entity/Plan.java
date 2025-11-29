package com.devcodes.projects.lovable_clone.entity;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class Plan {
    Long id;

    String name;
    String stripePriceId;
    Integer max̦Projects;
    Integer maxTokensPerDay;
    Integer maxPreviews; // Number of times user can run the application in present plan => using the pod
    Boolean unlimitedAi; // unlimited access to LLM, ignore maxTokensPerDay if true

    Boolean active;
}
