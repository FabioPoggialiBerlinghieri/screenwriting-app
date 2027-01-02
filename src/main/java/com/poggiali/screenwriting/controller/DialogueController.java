package com.poggiali.screenwriting.controller;

import com.poggiali.screenwriting.model.Dialogue;

import com.poggiali.screenwriting.model.Scene;
import com.poggiali.screenwriting.repository.CharacterRepository;
import com.poggiali.screenwriting.repository.DialogueRepository;
import com.poggiali.screenwriting.repository.SceneRepository;
import com.poggiali.screenwriting.view.CharacterDialogueView;

public class DialogueController {
	
	private DialogueRepository dialogueRepository;
	private CharacterDialogueView dialogueView;
	private CharacterRepository characterRepository;
	private SceneRepository sceneRepository;

	public DialogueController(DialogueRepository dialogueRepository, CharacterDialogueView dialogueView,
			CharacterRepository characterRepository, SceneRepository sceneRepository) {
		this.dialogueRepository = dialogueRepository;
		this.dialogueView = dialogueView;
		this.characterRepository = characterRepository;
		this.sceneRepository = sceneRepository;
	}

	public void getDialoguesByScene(Scene scene){
		if (sceneRepository.findById(scene.getId()) == null) {
			dialogueView.showError("Scene with id " + scene.getId() + " does not exist.");
			return;
		}
		dialogueView.showDialogues(
					dialogueRepository.findByScene(scene.getId()));
	}

	public void addDialogue(String sceneId, String characterId, String text) {
		if (sceneRepository.findById(sceneId) == null) {
			dialogueView.showError("Scene with id " + sceneId + " does not exist.");
			return;
		}
		if (characterRepository.findById(characterId) == null) {
			dialogueView.showError("Character with id " + characterId + " does not exist.");
			return;
		}
		Dialogue dialogue = new Dialogue(
				sceneId, 
				characterId, 
				text, 
				dialogueRepository.findLastPositionByScene(sceneId) + 1);
		dialogueRepository.save(dialogue);
		dialogueView.showAddedDialogue(dialogue);
	}

}

