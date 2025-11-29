package com.devcodes.projects.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
     Long id;

     String email;
     String passwordHash;
     String name;

     String avatarUrl;
     Instant createdAt; //Instant is absolute UTC timestamp and LocalDateTime is a date-time without a timezone not tied to UTC
     Instant updatedAt;
     Instant deletedAt; // Soft delete
}
