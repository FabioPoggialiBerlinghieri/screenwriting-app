package com.poggiali.screenwriting.repository;

import java.util.List;

import com.poggiali.screenwriting.model.Dialogue;

public interface DialogueRepository {

	List<Dialogue> findByScene(String sceneId);

	void save(Dialogue dialogue);

	int findLastPositionByScene(String sceneId);

}
