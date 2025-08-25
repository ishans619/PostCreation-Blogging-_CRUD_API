package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PostRequestDTO;
import com.example.demo.dto.PostResponseDTO;
import com.example.demo.service.PostService;

@RestController
@RequestMapping("api/posts")
public class PostController {
	
	@Autowired
	private PostService service;
	
	@PostMapping
	public ResponseEntity<PostResponseDTO> create(@RequestBody PostRequestDTO dto){
		PostResponseDTO newDto = service.createPost(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(newDto);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PostResponseDTO> getById(@PathVariable Long id){
		Optional<PostResponseDTO> dto = service.getPostById(id);
		if(dto.isPresent()) {
			return ResponseEntity.ok(dto.get());
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping
	public ResponseEntity<List<PostResponseDTO>> getAll(){
		List<PostResponseDTO> allPosts = service.getAllPosts();
		return ResponseEntity.ok(allPosts);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<PostResponseDTO> update(@PathVariable Long id, @RequestBody PostRequestDTO dto){
		PostResponseDTO newDto = service.updatePost(id, dto);
		return ResponseEntity.ok(newDto);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.deletePost(id);
		return ResponseEntity.noContent().build();
	}
}
