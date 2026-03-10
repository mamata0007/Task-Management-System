package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class TaskService {
	
	@Autowired
	private TaskRepository repo;
  public List<Task> getAllTasks(){
	  return repo.findAll();
  }
  public Task createTask(Task task) {
	  return repo.save(task);
  }
  public void deleteTask(Long id) {
	  repo.deleteById(id);
  }
}