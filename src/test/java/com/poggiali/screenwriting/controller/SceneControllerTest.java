package com.poggiali.screenwriting.controller;


import static org.assertj.core.api.Assertions.assertThat;
import org.junit.Test;


public class SceneControllerTest {
	
	private SceneController sceneController;
	
	@Test
	public void testSayScene() {
		sceneController = new SceneController();
		assertThat(sceneController.sayScene())
			.isEqualTo("scene");
	}

}
