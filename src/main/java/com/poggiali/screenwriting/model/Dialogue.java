package com.poggiali.screenwriting.model;

import java.util.Objects;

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

	@Override
	public int hashCode() {
		return Objects.hash(characterId, Integer.valueOf(position), sceneId, text);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Dialogue other = (Dialogue) obj;
		return Objects.equals(characterId, other.characterId) && position == other.position
				&& Objects.equals(sceneId, other.sceneId) && Objects.equals(text, other.text);
	}

	@Override
	public String toString() {
		return "Dialogue [text=" + text + "]";
	}

}
