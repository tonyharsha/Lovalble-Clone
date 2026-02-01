package com.codingshuttle.projects.Lovable_clone.Entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Plan {
    Long id;
    String name;

    String stripPriceId;
    Integer maxProjects;
    Integer maxTokensPerDay;
    Integer maxPreviews;  //max no of previews allowed per plan
    Boolean unlimitedAi; //unlimited access to LLM ignore maxTokensPerDay if true.
    Boolean active;

}
