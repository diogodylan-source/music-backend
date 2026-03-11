package com.diogo.musicsite.model;

import jakarta.persistence.*;
        import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Music {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;

    @Column(length = 5000)
    private String lyrics;

    @Column(length = 5000)
    private String meaning;

    @Column(length = 5000)
    private String curiosities;
    private String youtubeUrl;

}