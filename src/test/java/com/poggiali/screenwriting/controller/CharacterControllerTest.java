package com.poggiali.screenwriting.controller;

import static org.mockito.Mockito.ignoreStubs;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import com.poggiali.screenwriting.model.SceneCharacter;
import com.poggiali.screenwriting.repository.CharacterRepository;
import com.poggiali.screenwriting.view.CharacterDialogueView;

@RunWith(MockitoJUnitRunner.class)
public class CharacterControllerTest {

	@Mock
	private CharacterRepository characterRepository;
	
	@Mock
	private CharacterDialogueView characterView;
	
	@InjectMocks
	private CharacterController characterController;
	
	private SceneCharacter character;
	
	@Before
	public void setup() {
		character = new SceneCharacter("1", "Test name", "Test actor name", "Test actor surname");
	}
	
	@Test
	public void testAddCharacterWhenCharacterIsNotPresent() {
		when(characterRepository.findById(character.getId()))
			.thenReturn(null);
		
		characterController.addCharacter(character);
		
		InOrder inOrder = Mockito.inOrder(characterRepository, characterView);
		inOrder.verify(characterRepository).save(character);
		inOrder.verify(characterView).showAddedCharacter(character);	
	}
	
	@Test
	public void testAddCharacterWhenCharacterIsAlreadyPresent() {
		when(characterRepository.findById(character.getId()))
			.thenReturn(character);
		
		characterController.addCharacter(character);
		
		verify(characterView)
			.showError("Character with id " +
					character.getId() +
					" already exists");
		verifyNoMoreInteractions(ignoreStubs(characterRepository));
	}
	
	@Test
	public void testGetAllCharacters() {
		List<SceneCharacter> characters = List.of(
				character,
				new SceneCharacter(
						"2", 
						"Test name 2", 
						"Test actor name 2", 
						"Test actor surname2"));
		
		when(characterRepository.findAll())
			.thenReturn(characters);
		
		characterController.getAllCharacters();
		
		verify(characterView)
			.showAllCharacters(characters);
	}

	@Test
	public void testGetAllCharacters_EmptyList() {
		when(characterRepository.findAll())
			.thenReturn(List.of());
		
		characterController.getAllCharacters();
		
		verify(characterView).showAllCharacters(List.of());
	}

}
