package com.example.SpringLearnAug;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Song {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;
    private String filePath;  // e.g. "C:/Users/Karmugilan/Downloads/song1.mp3"

    public String getFilePath() {
return "/Users/karmugilanst/Downloads/Sri-Ranga-Ranganathanin.mp3";
    }
}
