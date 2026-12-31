package com.poggiali.screenwriting.repository;

import java.util.List;

import com.poggiali.screenwriting.model.SceneCharacter;

public interface CharacterRepository {

	SceneCharacter findById(String id);

	void save(SceneCharacter character);

	List<SceneCharacter> findAll();

}
