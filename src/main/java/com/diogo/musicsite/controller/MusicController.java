package com.diogo.musicsite.controller;

import com.diogo.musicsite.model.Music;
import com.diogo.musicsite.repository.MusicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musics")
@CrossOrigin(origins = "*")
public class MusicController {

    @Autowired
    private MusicRepository musicRepository;

    @GetMapping
    public List<Music> listAll() {
        return musicRepository.findAll();
    }

    @GetMapping("/{id}")
    public Music getById(@PathVariable Long id) {
        return musicRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Music create(@RequestBody Music music) {
        return musicRepository.save(music);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        musicRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Music update(@PathVariable Long id, @RequestBody Music updatedMusic) {
        Music music = musicRepository.findById(id).orElseThrow();

        music.setTitle(updatedMusic.getTitle());
        music.setArtist(updatedMusic.getArtist());
        music.setLyrics(updatedMusic.getLyrics());
        music.setMeaning(updatedMusic.getMeaning());
        music.setCuriosities(updatedMusic.getCuriosities());
        music.setYoutubeUrl(updatedMusic.getYoutubeUrl());

        return musicRepository.save(music);
    }
}