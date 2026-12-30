package com.poggiali.screenwriting.model;

public class Dialogue {
	
	private String sceneId;
	private String characterId;
	private int position;
	private String text;
	
	public Dialogue(String sceneId, String characterId, String text, int position) {
		this.sceneId = sceneId;
		this.characterId = characterId;
		this.text = text;
		this.position = position;
	}

	public String getSceneId() {
		return sceneId;
	}

	public String getCharacterId() {
		return characterId;
	}

	public String getText() {
		return text;
	}

	public int getPosition() {
		return position;
	}	

}
