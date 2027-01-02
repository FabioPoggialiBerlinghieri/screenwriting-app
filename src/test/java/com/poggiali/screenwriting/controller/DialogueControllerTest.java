package com.poggiali.screenwriting.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.ignoreStubs;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import com.poggiali.screenwriting.model.Dialogue;
import com.poggiali.screenwriting.model.Scene;
import com.poggiali.screenwriting.model.SceneCharacter;
import com.poggiali.screenwriting.repository.CharacterRepository;
import com.poggiali.screenwriting.repository.DialogueRepository;
import com.poggiali.screenwriting.repository.SceneRepository;
import com.poggiali.screenwriting.view.CharacterDialogueView;

@RunWith(MockitoJUnitRunner.class)
public class DialogueControllerTest {
	
	@Mock
	private DialogueRepository dialogueRepository;
	
	@Mock
	private CharacterDialogueView dialogueView;
	
	@Mock
	private CharacterRepository characterRepository;
	
	@Mock
	private SceneRepository sceneRepository;
	
	@InjectMocks
	private DialogueController dialogueController;
	
	@Captor
	private ArgumentCaptor<Dialogue> dialogueCaptor;
	
	private Dialogue dialogue;

	private Scene scene;

	@Before
	public void setup() {
		dialogue = new Dialogue("1", "2", "Test dialogue", 1);
		scene = new Scene(dialogue.getSceneId(), "Test", "Test description");
	}
	
	@Test
	public void testGetDialoguesByScene_ExistingScene() {
		when(sceneRepository.findById(dialogue.getSceneId()))
			.thenReturn(scene);
		when(dialogueRepository.findByScene(dialogue.getSceneId()))
			.thenReturn(List.of(dialogue));
		
		dialogueController.getDialoguesByScene(scene);
		
		InOrder inOrder = Mockito.inOrder(dialogueRepository, dialogueView);
		inOrder.verify(dialogueRepository).findByScene(scene.getId());
		inOrder.verify(dialogueView).showDialogues(List.of(dialogue));
	}
	
	@Test
	public void testGetDialoguesByScene_NonExistingScene() {
		when(sceneRepository.findById("10"))
			.thenReturn(null);
		
		dialogueController.getDialoguesByScene(
				new Scene("10", "Non existing scene", "Test description"));
		
		verify(dialogueView).showError("Scene with id 10 does not exist.");
		verifyNoMoreInteractions(ignoreStubs(dialogueRepository));
	}
	
	@Test
	public void testAddDialogue_ExistingSceneAndCharacter() {
		when(sceneRepository.findById(dialogue.getSceneId()))
			.thenReturn(scene);
		
		SceneCharacter character = new SceneCharacter(
				dialogue.getCharacterId(), 
				"Test character", "Test actor name", "Test actor surname");
		when(characterRepository.findById(dialogue.getCharacterId()))
			.thenReturn(character);
		
		int lastPosition = 0;
		when(dialogueRepository.findLastPositionByScene(dialogue.getSceneId()))
			.thenReturn(lastPosition);
		
		dialogueController.addDialogue(dialogue.getSceneId(), 
				dialogue.getCharacterId(), 
				dialogue.getText());
		
		InOrder inOrder = Mockito.inOrder(dialogueRepository, dialogueView);
		inOrder.verify(dialogueRepository).save(dialogueCaptor.capture());
		inOrder.verify(dialogueView).showAddedDialogue(dialogue);
		
		assertThat(dialogueCaptor.getValue())
			.isEqualTo(dialogue);
		assertThat(dialogueCaptor.getValue().getPosition())
			.isEqualTo(lastPosition + 1);
	}
	
	@Test
	public void testAddDialogue_NonExistingScene() {
		when(sceneRepository.findById(dialogue.getSceneId()))
			.thenReturn(null);
		
		dialogueController.addDialogue(
				dialogue.getSceneId(),
				dialogue.getCharacterId(),
				dialogue.getText());
		
		verify(dialogueView).showError("Scene with id " + dialogue.getSceneId() + " does not exist.");
		verifyNoMoreInteractions(ignoreStubs(dialogueRepository));
	}
	
	@Test
	public void testAddDialogue_NonExistingCharacter() {
		when(sceneRepository.findById(dialogue.getSceneId()))
			.thenReturn(scene);
		
		when(characterRepository.findById(dialogue.getCharacterId()))
			.thenReturn(null);
		
		dialogueController.addDialogue(
				dialogue.getSceneId(),
				dialogue.getCharacterId(),
				dialogue.getText());
		
		verify(dialogueView).showError("Character with id " + dialogue.getCharacterId() + " does not exist.");
		verifyNoMoreInteractions(ignoreStubs(dialogueRepository));
	}
	
}
