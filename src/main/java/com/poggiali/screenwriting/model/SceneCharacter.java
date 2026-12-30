package com.poggiali.screenwriting.model;

public class SceneCharacter {

	private String id;
	private String name;
	private String actorName;
	private String actorSurname;
	
	public SceneCharacter(String id, String name, String actorName, String actorSurname) {
		this.id = id;
		this.name = name;
		this.actorName = actorName;
		this.actorSurname = actorSurname;
	}
	
	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getActorName() {
		return actorName;
	}

	public String getActorSurname() {
		return actorSurname;
	}
	
}
