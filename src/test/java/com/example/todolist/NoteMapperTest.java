package com.example.todolist;

import com.example.todolist.dto.NoteRequestDto;
import com.example.todolist.dto.NoteResponseDto;
import com.example.todolist.entity.Note;
import com.example.todolist.mapper.NoteMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NoteMapperTest {

    private final NoteMapper noteMapper = new NoteMapper();

    @Test
    void testToDto() {
        Note note = new Note();
        note.setId(1L);
        note.setTitle("Test Title");
        note.setContent("Test Content");

        NoteResponseDto dto = noteMapper.toDto(note);

        assertEquals(1L, dto.getId());
        assertEquals("Test Title", dto.getTitle());
        assertEquals("Test Content", dto.getContent());
    }

    @Test
    void testFromDto() {
        NoteRequestDto request = new NoteRequestDto();
        request.setTitle("Request Title");
        request.setContent("Request Content");

        Note note = noteMapper.fromDto(request);

        assertEquals("Request Title", note.getTitle());
        assertEquals("Request Content", note.getContent());
    }
}