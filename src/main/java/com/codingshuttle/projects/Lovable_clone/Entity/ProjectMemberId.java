package com.codingshuttle.projects.Lovable_clone.Entity;


import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProjectMemberId {
    Long projectId;
    Long userId;
}
