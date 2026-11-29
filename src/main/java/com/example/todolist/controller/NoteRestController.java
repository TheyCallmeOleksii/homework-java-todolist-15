package com.example.todolist.controller;

import com.example.todolist.dto.NoteRequestDto;
import com.example.todolist.dto.NoteResponseDto;
import com.example.todolist.entity.Note;
import com.example.todolist.mapper.NoteMapper;
import com.example.todolist.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class NoteRestController {

    private final NoteService noteService;
    private final NoteMapper noteMapper;

    @PostMapping
    public ResponseEntity<NoteResponseDto> createNote(@Valid @RequestBody NoteRequestDto request) {
        Note note = noteMapper.fromDto(request);
        Note created = noteService.add(note);
        return ResponseEntity.status(HttpStatus.CREATED).body(noteMapper.toDto(created));
    }

    @GetMapping
    public ResponseEntity<List<NoteResponseDto>> getAllNotes() {
        List<NoteResponseDto> notes = noteService.listAll().stream()
                .map(noteMapper::toDto)
                .toList();
        return ResponseEntity.ok(notes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteResponseDto> getNoteById(@PathVariable Long id) {
        Note note = noteService.getById(id);
        return ResponseEntity.ok(noteMapper.toDto(note));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponseDto> updateNote(@PathVariable Long id, @Valid @RequestBody NoteRequestDto request) {
        Note note = noteMapper.fromDto(request);
        note.setId(id);
        noteService.update(note);
        return ResponseEntity.ok(noteMapper.toDto(noteService.getById(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        noteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}