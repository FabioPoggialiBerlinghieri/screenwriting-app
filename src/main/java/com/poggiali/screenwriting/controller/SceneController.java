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
			sceneView.showError("Already existing scene with id " + scene.getId(), existingScene);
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
			sceneView.showError("No scene exists with id " + scene.getId(), scene);
			return;
		}
		sceneRepository.delete(scene.getId());
		sceneView.showRemovedScene(scene);
	}

}
