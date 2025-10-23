package com.LSM.vue;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

	private final TodoRepository todoRepository;
	public TodoController(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}
	
	//모든할일 조회
	@GetMapping
	public List<Todo> getAlltodos() {
		return todoRepository.findAll();
	}
	
	//할일 추가
	@PostMapping
	public Todo addTodo(@RequestBody Todo todo) {
		return todoRepository.save(todo);
	}
	
	//할일 삭제
	@DeleteMapping("/{id}")
	public void deleteTodo(@PathVariable("id") Long id) {
		todoRepository.deleteById(id);
	}
	
}
