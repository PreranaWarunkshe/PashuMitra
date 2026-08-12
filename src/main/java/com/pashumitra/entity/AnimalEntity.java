
package com.pashumitra.entity;

import jakarta.persistence.*;
        import lombok.*;

@Entity
@Table(name = "animals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String animalName;

    @Column(nullable = false)
    private String animalType;

    @Column(nullable = false)
    private String breed;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private Double weight;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false, unique = true)
    private String tagNumber;

    @Column(nullable = false)
    private String healthStatus;

    private String photoUrl;

    @Column(nullable = false)
    @Builder.Default
    private Boolean deleted = false;

    // Relationship with Farmer (User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    private UserEntity farmer;


}