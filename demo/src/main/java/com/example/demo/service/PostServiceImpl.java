package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PostRequestDTO;
import com.example.demo.dto.PostResponseDTO;
import com.example.demo.mapper.PostMapper;
import com.example.demo.model.Post;
import com.example.demo.repo.PostRepository;

@Service
public class PostServiceImpl implements PostService {
	
	@Autowired
	private PostRepository postRepository;
	@Autowired
	private PostMapper mapper;

	@Override
	public PostResponseDTO createPost(PostRequestDTO dto) {
		Post post = mapper.toEntity(dto);
		return mapper.toDTO(postRepository.save(post));
	}

	@Override
	public List<PostResponseDTO> getAllPosts() {
		List<PostResponseDTO> allPosts = postRepository.findAll(Sort.by(Sort.Direction.ASC, "title")).stream().map(mapper::toDTO).toList();
		return allPosts;
	}

	@Override
	public Optional<PostResponseDTO> getPostById(Long id) {
		return postRepository.findById(id).map(mapper::toDTO);
	}

	@Override
	public PostResponseDTO updatePost(Long id, PostRequestDTO dto) {
		Optional<Post> post = postRepository.findById(id);
		if(post.isPresent()) {
			Post newPost = post.get();
			newPost.setTitle(dto.getTitle());
			newPost.setDescription(dto.getDescription());
			newPost.setContent(dto.getContent());
			Post updated = postRepository.save(newPost);
			return mapper.toDTO(newPost);
		}
		return null;
	}

	@Override
	public void deletePost(Long id) {
		postRepository.deleteById(id);		
	}
	
	

}
