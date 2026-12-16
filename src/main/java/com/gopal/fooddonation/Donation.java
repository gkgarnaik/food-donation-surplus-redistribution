package com.gopal.fooddonation;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity public class Donation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String donor;
 public String food, address, notes, claimant;
 public int servings;
 public LocalDateTime expiresAt;
 public String status="AVAILABLE";
 @Version public Long version;
}
