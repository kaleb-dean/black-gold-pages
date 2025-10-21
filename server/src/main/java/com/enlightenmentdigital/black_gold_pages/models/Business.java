package com.enlightenmentdigital.black_gold_pages.models;

import java.time.OffsetTime;
import java.util.List;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name="business")
public class Business {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    
    @Nullable
    private String description;
    @Nullable
    private String owners;
    @Nullable
    private String location;
    @Nullable
    private String phone;
    @Nullable
    private String email;
    @Nullable 
    private String branding;
    @Nullable
    private List<String> imgs;
    @Nullable
    private String website;
    @Nullable
    private List<String> tags;

    @CreationTimestamp
    @Column(name="created_at")
    OffsetTime createdAt;

    @UpdateTimestamp
    @Column(name="last_updated")
    OffsetTime lastUpdated;
}
