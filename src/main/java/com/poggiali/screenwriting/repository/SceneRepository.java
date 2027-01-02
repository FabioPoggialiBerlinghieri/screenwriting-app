package com.poggiali.screenwriting.repository;

import java.util.List;

import com.poggiali.screenwriting.model.Scene;

public interface SceneRepository {

	Scene findById(String id);

	void save(Scene scene);

	List<Scene> findAll();

	void delete(String id);

}
