package com.blinders.blinders.entity;

import com.blinders.blinders.enums.LevelType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "levels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Level {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "name", nullable = false, unique = true)
    private LevelType name;

    @Column(name = "level_order", nullable = false)
    private Integer order;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "passing_score", nullable = false)
    private Integer passingScore = 70;

    @OneToMany(mappedBy = "level", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Skill> skills;
}
