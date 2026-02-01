package com.codingshuttle.projects.Lovable_clone.Entity;

import com.codingshuttle.projects.Lovable_clone.Enums.SubscriptionStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Subscription {
    Long id;
    User user;
    Plan plan;

    SubscriptionStatus status;

    String stripCustomerId;
    String stripSubscriptionId;

    Instant currentPeriodStart;
    Instant currentPeriodEnd;
    Boolean cancelAtPeriodEnd=false;

    Instant createdAt;
    Instant updatedAt;


}
