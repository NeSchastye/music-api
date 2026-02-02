package com.music.musicapi;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MusicController {

    private ArtistDAO artistDAO = new ArtistDAO();
    private SongDAO songDAO = new SongDAO();

    @GetMapping("/artists")
    public List<Map<String, Object>> getAllArtists() {
        List<Map<String, Object>> result = new ArrayList<>();
        ArrayList<Artist> artists = artistDAO.getAllArtists();

        for (Artist artist : artists) {
            Map<String, Object> artistMap = new HashMap<>();
            int id = artistDAO.getArtistId(artist.getName(), artist.getCountry());
            artistMap.put("id", id);
            artistMap.put("name", artist.getName());
            artistMap.put("country", artist.getCountry());
            result.add(artistMap);
        }

        return result;
    }

    @GetMapping("/songs")
    public List<Map<String, Object>> getAllSongs() {
        List<Map<String, Object>> result = new ArrayList<>();
        ArrayList<Song> songs = songDAO.getAllSongs();

        for (Song song : songs) {
            Map<String, Object> songMap = new HashMap<>();
            songMap.put("id", song.getId());
            songMap.put("title", song.getTitle());
            songMap.put("artist", song.getArtist().getName());
            songMap.put("duration", song.getDuration());
            songMap.put("genre", song.getGenre());
            songMap.put("year", song.getYear());
            result.add(songMap);
        }

        return result;
    }

    @GetMapping("/songs/search")
    public List<Map<String, Object>> searchSongs(@RequestParam String title) {
        List<Map<String, Object>> result = new ArrayList<>();
        ArrayList<Song> songs = songDAO.searchByTitle(title);

        for (Song song : songs) {
            Map<String, Object> songMap = new HashMap<>();
            songMap.put("id", song.getId());
            songMap.put("title", song.getTitle());
            songMap.put("artist", song.getArtist().getName());
            songMap.put("duration", song.getDuration());
            songMap.put("genre", song.getGenre());
            songMap.put("year", song.getYear());
            result.add(songMap);
        }

        return result;
    }

    @PostMapping("/artists")
    public Map<String, Object> createArtist(@RequestBody Map<String, String> request) {
        String name = request.get("name");
        String country = request.get("country");

        Artist artist = new Artist(name, country);
        int id = artistDAO.insertArtist(artist);

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("name", name);
        response.put("country", country);
        response.put("message", "Artist created successfully");

        return response;
    }

    @PostMapping("/songs")
    public Map<String, Object> createSong(@RequestBody Map<String, Object> request) {
        String title = (String) request.get("title");
        String artistName = (String) request.get("artistName");
        String artistCountry = (String) request.get("artistCountry");
        int duration = (Integer) request.get("duration");
        String genre = (String) request.get("genre");
        int year = (Integer) request.get("year");

        Artist artist = new Artist(artistName, artistCountry);
        Song song = new Song(title, artist, duration, genre, year);
        int id = songDAO.insertSong(song);

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("title", title);
        response.put("artist", artistName);
        response.put("duration", duration);
        response.put("genre", genre);
        response.put("year", year);
        response.put("message", "Song created successfully");

        return response;
    }

    @PutMapping("/artists/{id}")
    public Map<String, Object> updateArtist(@PathVariable int id,
                                            @RequestBody Map<String, String> request) {
        String name = request.get("name");
        String country = request.get("country");

        boolean updated = artistDAO.updateArtist(id, name, country);

        Map<String, Object> response = new HashMap<>();
        if (updated) {
            response.put("id", id);
            response.put("name", name);
            response.put("country", country);
            response.put("message", "Artist updated successfully");
        } else {
            response.put("message", "Artist not found");
        }

        return response;
    }

    @PutMapping("/songs/{id}")
    public Map<String, Object> updateSong(@PathVariable int id,
                                          @RequestBody Map<String, Object> request) {
        String title = (String) request.get("title");
        int duration = (Integer) request.get("duration");
        String genre = (String) request.get("genre");
        int year = (Integer) request.get("year");

        boolean updated = songDAO.updateSong(id, title, duration, genre, year);

        Map<String, Object> response = new HashMap<>();
        if (updated) {
            response.put("id", id);
            response.put("title", title);
            response.put("duration", duration);
            response.put("genre", genre);
            response.put("year", year);
            response.put("message", "Song updated successfully");
        } else {
            response.put("message", "Song not found");
        }

        return response;
    }

    @DeleteMapping("/artists/{id}")
    public Map<String, Object> deleteArtist(@PathVariable int id) {
        boolean deleted = artistDAO.deleteArtist(id);

        Map<String, Object> response = new HashMap<>();
        if (deleted) {
            response.put("message", "Artist deleted successfully");
        } else {
            response.put("message", "Artist not found");
        }

        return response;
    }

    @DeleteMapping("/songs/{id}")
    public Map<String, Object> deleteSong(@PathVariable int id) {
        boolean deleted = songDAO.deleteSong(id);

        Map<String, Object> response = new HashMap<>();
        if (deleted) {
            response.put("message", "Song deleted successfully");
        } else {
            response.put("message", "Song not found");
        }

        return response;
    }
}