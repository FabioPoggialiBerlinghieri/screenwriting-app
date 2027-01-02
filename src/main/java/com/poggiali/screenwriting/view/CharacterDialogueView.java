package com.poggiali.screenwriting.view;

import java.util.List;

import com.poggiali.screenwriting.model.Dialogue;
import com.poggiali.screenwriting.model.SceneCharacter;

public interface CharacterDialogueView {

	void showError(String message);

	void showAddedCharacter(SceneCharacter character);

	void showAllCharacters(List<SceneCharacter> characters);

	void showDialogues(List<Dialogue> dialogues);

	void showAddedDialogue(Dialogue dialogue);

}
