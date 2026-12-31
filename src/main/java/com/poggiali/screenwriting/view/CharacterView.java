package com.poggiali.screenwriting.view;

import java.util.List;

import com.poggiali.screenwriting.model.SceneCharacter;

public interface CharacterView {

	void showError(String message, SceneCharacter character);

	void showAddedCharacter(SceneCharacter character);

	void showAllCharacters(List<SceneCharacter> characters);

}
