package com.poggiali.screenwriting.controller;


import org.junit.Test;

import static org.mockito.Mockito.ignoreStubs;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.Before;
import org.junit.runner.RunWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import org.mockito.junit.MockitoJUnitRunner;

import com.poggiali.screenwriting.model.Scene;
import com.poggiali.screenwriting.repository.SceneRepository;
import com.poggiali.screenwriting.view.SceneView;

@RunWith(MockitoJUnitRunner.class)
public class SceneControllerTest {

	@Mock
	private SceneRepository sceneRepository;
	
	@Mock
	private SceneView sceneView;
	
	@InjectMocks
	private SceneController sceneController;
	
	private Scene scene;
	
	@Before
	public void setup() {
		scene = new Scene("1", "Test", "Test description");
	}
	
	@Test
	public void testAddSceneWheneSceneDoesNotExists() {
		when(sceneRepository.findById(scene.getId()))
			.thenReturn(null);
		
		sceneController.addScene(scene);
		
		InOrder inOrder = Mockito.inOrder(sceneRepository, sceneView);
		inOrder.verify(sceneRepository).save(scene);
		inOrder.verify(sceneView).showAddedScene(scene);
	}
	
	@Test
	public void testAddSceneWhenSceneAlredyExists() {
		Scene existingScene = new Scene(scene.getId(), 
				scene.getTitle(), 
				scene.getDescription());
		when(sceneRepository.findById(existingScene.getId()))
			.thenReturn(existingScene);
		
		sceneController.addScene(scene);
		verify(sceneView).showError("Already existing scene with id " + scene.getId(), existingScene);
		verifyNoMoreInteractions(ignoreStubs(sceneRepository));
	}
	
	@Test
	public void testGetAllScenes() {
		List<Scene> scenes = List.of(scene, new Scene("2", "Test 2", "A description"));
		when(sceneRepository.findAll()).thenReturn(scenes);
		
		sceneController.getAllScenes();
		
		verify(sceneView).showAllScenes(scenes);	
	}
	
	@Test
	public void testRemoveSceneWhenSceneIsPresent() {
		when(sceneRepository.findById(scene.getId()))
			.thenReturn(scene);
		
		sceneController.removeScene(scene);
		InOrder inOrder = Mockito.inOrder(sceneRepository, sceneView);
		inOrder.verify(sceneRepository).delete(scene.getId());
		inOrder.verify(sceneView).showRemovedScene(scene);
	}
	
	@Test
	public void testRemoveSceneWhenSceneIsNotPresent() {
		when(sceneRepository.findById(scene.getId()))
			.thenReturn(null);
		
		sceneController.removeScene(scene);
		
		verify(sceneView).showError("No scene exists with id " + scene.getId(), scene);
		verifyNoMoreInteractions(ignoreStubs(sceneRepository));
	}

}
