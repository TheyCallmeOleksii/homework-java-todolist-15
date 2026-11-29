package com.example.todolist.mapper;

import com.example.todolist.dto.NoteRequestDto;
import com.example.todolist.dto.NoteResponseDto;
import com.example.todolist.entity.Note;
import org.springframework.stereotype.Component;

@Component
public class NoteMapper {

    public NoteResponseDto toDto(Note note) {
        return new NoteResponseDto(
                note.getId(),
                note.getTitle(),
                note.getContent()
        );
    }

    public Note fromDto(NoteRequestDto dto) {
        Note note = new Note();
        note.setTitle(dto.getTitle());
        note.setContent(dto.getContent());
        return note;
    }
}