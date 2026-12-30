package com.poggiali.screenwriting.model;

import java.util.Objects;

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

	@Override
	public int hashCode() {
		return Objects.hash(actorName, actorSurname, id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SceneCharacter other = (SceneCharacter) obj;
		return Objects.equals(actorName, other.actorName) && Objects.equals(actorSurname, other.actorSurname)
				&& Objects.equals(id, other.id) && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Character [id=" + id + ", name=" + name + ", actorName=" + actorName + ", actorSurname="
				+ actorSurname + "]";
	}

}
