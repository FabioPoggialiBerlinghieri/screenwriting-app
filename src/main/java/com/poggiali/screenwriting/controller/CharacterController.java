package com.poggiali.screenwriting.controller;

import com.poggiali.screenwriting.model.SceneCharacter;
import com.poggiali.screenwriting.repository.CharacterRepository;
import com.poggiali.screenwriting.view.CharacterView;

public class CharacterController {
	
	private CharacterRepository characterRepository;
	private CharacterView characterView;

	public CharacterController(CharacterRepository characterRepository,CharacterView characterView) {
		this.characterRepository = characterRepository;
		this.characterView = characterView;
	}

	public void addCharacter(SceneCharacter character) {
		if (characterRepository.findById(character.getId()) != null) {
			characterView.showError(
					"Character with id " +  character.getId() + " already exists", 
					character);
			return;
		}
		characterRepository.save(character);
		characterView.showAddedCharacter(character);
	}

	public void getAllCharacters() {
		characterView.showAllCharacters(characterRepository.findAll());
	}

}
