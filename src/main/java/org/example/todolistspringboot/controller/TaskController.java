package org.example.todolistspringboot.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.todolistspringboot.dto.TaskDtoRequest;
import org.example.todolistspringboot.dto.TaskDtoResponse;
import org.example.todolistspringboot.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Tag(name = "Task API", description = "CRUD РѕРїРµСЂР°С†РёРё СЃ Р·Р°РґР°С‡Р°РјРё")
public class TaskController {

    private final TaskService taskService; // final РїРѕР»Рµ, Lombok СЃРѕР·РґР°СЃС‚ РєРѕРЅСЃС‚СЂСѓРєС‚РѕСЂ
    @Operation(summary = "РЎРѕР·РґР°С‚СЊ РЅРѕРІСѓСЋ Р·Р°РґР°С‡Сѓ")
    @PostMapping("/add")
    public ResponseEntity<TaskDtoResponse> createTask(@RequestBody TaskDtoRequest taskDtoRequest) {
        TaskDtoResponse response = taskService.createTask(taskDtoRequest);
        return ResponseEntity.ok(response);
    }
    @Operation(summary = "РџРѕР»СѓС‡РёС‚СЊ СЃРїРёСЃРѕРє РІСЃРµС… Р·Р°РґР°С‡")
    @GetMapping("/findAll")
    public ResponseEntity<List<TaskDtoResponse>> getAllTask() {
        List<TaskDtoResponse> allTask = taskService.findAllTask();
        return ResponseEntity.ok(allTask);
    }
    @Operation(summary = "РїРѕР»СѓС‡РёС‚СЊ Р·Р°РґР°С‡Сѓ РїРѕ id")
    @GetMapping("/findById")
    public ResponseEntity<TaskDtoResponse> findById(@RequestParam Long id) {
        TaskDtoResponse task = taskService.findById(id);
        return ResponseEntity.ok(task);
    }
    @Operation(summary = "РѕР±РЅРѕРІРёС‚СЊ Р·Р°РґР°С‡Сѓ РїРѕ id")
    @PutMapping("/update")
    public ResponseEntity<TaskDtoResponse> updateTask(@RequestParam Long id,
                                                      @RequestBody TaskDtoRequest taskDtoRequest) {
        TaskDtoResponse taskDtoResponse = taskService.updateEntity(id, taskDtoRequest);
        return ResponseEntity.ok(taskDtoResponse);
    }
    @Operation(summary = "СѓРґР°Р»РёС‚СЊ Р·Р°РґР°С‡Сѓ РїРѕ id")
    @DeleteMapping("/delete")
    public ResponseEntity<Void>deleteById(@RequestParam Long id){
        taskService.deleteById(id);
        return ResponseEntity.notFound().build();
    }
}

