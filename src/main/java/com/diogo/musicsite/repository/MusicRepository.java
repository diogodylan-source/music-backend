package com.diogo.musicsite.repository;

import com.diogo.musicsite.model.Music;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicRepository extends JpaRepository<Music, Long> {
}