package com.example.karka.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.karka.Entity.LessonEntity;
import com.example.karka.Entity.PlaylistEntity;
import com.example.karka.Repository.LessonEntityRepository;
import com.example.karka.Repository.PlaylistRepositry;

@Service
public class PlaylistService {

	@Autowired
	PlaylistRepositry PlaylistRepo;

	@Autowired
	LessonEntityRepository Lessonrepo;

	public String addPlaylist(int lessId, PlaylistEntity playlist) {
		Optional<LessonEntity> lessons = Lessonrepo.findById(lessId);
		if (lessons.isEmpty()) {
			return "lesson not Found";
		}
		LessonEntity lesson = lessons.get();
		playlist.setLessonEntity(lesson);

		PlaylistRepo.save(playlist);
		return "Video added successfully to lesson: " + lesson.getTitle();
	}

	// getplaylist
	public List<PlaylistEntity> GetPlaylist(int lessId) {
		Optional<LessonEntity> lessons = Lessonrepo.findById(lessId);
		if (lessons.isEmpty()) {
			throw new RuntimeException("Lesson not found for ID:" + lessId);
		}

		List<PlaylistEntity> list = PlaylistRepo.findByLessonEntity_Id(lessId);
		System.out.println("Found playlist count: " + list.size());
		return list;
	}

	// update videos
	public String updatePlaylist(int lessId, int videoId,PlaylistEntity playlist) {
		Optional<LessonEntity> lessons = Lessonrepo.findById(lessId);
		if (lessons.isEmpty()) {
			throw new RuntimeException("Lesson not found");
		}
		Optional<PlaylistEntity> playlists = PlaylistRepo.findById(videoId);
		if (lessons.isEmpty()) {
			throw new RuntimeException("No videos Avalable");
		}
		PlaylistEntity videos = playlists.get();
		videos.setSrc(playlist.getSrc());
		videos.setTitle(playlist.getTitle());
		PlaylistRepo.save(videos);
		
		return "Video Update Successfully";
	}

	// Delete videos	
	public String deletePlaylist(int videoId) {
	    Optional<PlaylistEntity> playlistOpt = PlaylistRepo.findById(videoId);
	    if (playlistOpt.isEmpty()) {
	        throw new RuntimeException("Video not found");
	    }
	    PlaylistRepo.deleteById(videoId);
	    return "Video deleted successfully";
	}


}
