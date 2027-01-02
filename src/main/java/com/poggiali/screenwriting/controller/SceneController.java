package com.poggiali.screenwriting.controller;

import com.poggiali.screenwriting.model.Scene;
import com.poggiali.screenwriting.repository.SceneRepository;
import com.poggiali.screenwriting.view.SceneView;

public class SceneController {

	private SceneRepository sceneRepository;
	private SceneView sceneView;

	public SceneController(SceneRepository sceneRepository, SceneView sceneView) { 
		this.sceneRepository = sceneRepository;
		this.sceneView = sceneView;
	}

	public void addScene(Scene scene) {
		Scene existingScene = sceneRepository.findById(scene.getId());
		if (existingScene !=  null) {
			sceneView.showError("Scene with id " + scene.getId() + " already exists.");
			return;
		}
		sceneRepository.save(scene);
		sceneView.showAddedScene(scene);
	}

	public void getAllScenes() {
		sceneView.showAllScenes(sceneRepository.findAll());
	}

	public void removeScene(Scene scene) {
		if (sceneRepository.findById(scene.getId()) == null) {
			sceneView.showError("No scene exists with id " + scene.getId());
			return;
		}
		sceneRepository.delete(scene.getId());
		sceneView.showRemovedScene(scene);
	}

}
