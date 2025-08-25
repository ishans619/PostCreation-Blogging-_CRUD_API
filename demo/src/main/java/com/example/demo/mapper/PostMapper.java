package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.PostRequestDTO;
import com.example.demo.dto.PostResponseDTO;
import com.example.demo.model.Post;

@Component
public class PostMapper {
	
	public Post toEntity(PostRequestDTO dto) {
		Post post = new Post();
		post.setTitle(dto.getTitle());
		post.setDescription(dto.getDescription());
		post.setContent(dto.getContent());
		return post;
	}
	
	public PostResponseDTO toDTO(Post post) {
		PostResponseDTO dto = new PostResponseDTO();
		dto.setId(post.getId());
		dto.setTitle(post.getTitle());
		dto.setDescription(post.getDescription());
		dto.setContent(post.getContent());
		return dto;
	}

}
