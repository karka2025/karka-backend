package com.example.karka.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.karka.Entity.PlaylistEntity;
import com.example.karka.Service.PlaylistService;

@RestController
@RequestMapping("Playlist")
public class PlaylistConstacter {
	
	@Autowired
	PlaylistService playerser;
	
	//add vodeos
	@PostMapping("add/{lessId}")
	public ResponseEntity<String> addplaylist(@PathVariable int lessId,@RequestBody PlaylistEntity playlist){
		String message = playerser.addPlaylist(lessId,playlist);
		return ResponseEntity.ok(message);
	}
	
	//get videosplaylist
	@GetMapping("get/{lessId}")
	public ResponseEntity<?> getplaylist(@PathVariable int lessId) {
	    try {
	        List<PlaylistEntity> playlist = playerser.GetPlaylist(lessId);
	        return ResponseEntity.ok(playlist);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body("Internal Error: " + e.getMessage());
	    }
	}
	
	//update videos
	@PutMapping("update/{lessId}/{videoId}")
	public ResponseEntity<?> updatePlaylists(@PathVariable int lessId,@PathVariable int videoId,@RequestBody PlaylistEntity playlist) {
		String message = playerser.updatePlaylist(lessId,videoId,playlist);
		return ResponseEntity.ok(message);
		
	}
	
	@DeleteMapping("/delete/{videoId}")
	public ResponseEntity<?> deletePlaylist(@PathVariable int videoId) {
	    String message = playerser.deletePlaylist(videoId);
	    return ResponseEntity.ok(message);
	}

}
