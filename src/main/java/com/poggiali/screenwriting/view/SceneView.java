package com.poggiali.screenwriting.view;

import java.util.List;

import com.poggiali.screenwriting.model.Scene;

public interface SceneView {

	void showError(String message, Scene scene);

	void showAddedScene(Scene scene);

	void showAllScenes(List<Scene> scenes);

	void showRemovedScene(Scene scene);

}
	