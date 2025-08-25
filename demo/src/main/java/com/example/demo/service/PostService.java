package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.dto.PostRequestDTO;
import com.example.demo.dto.PostResponseDTO;

public interface PostService {
	
	public PostResponseDTO createPost(PostRequestDTO dto);
	public List<PostResponseDTO> getAllPosts();
	public Optional<PostResponseDTO> getPostById(Long id);
	public PostResponseDTO updatePost(Long id, PostRequestDTO dto);
	public void deletePost(Long id);

}
