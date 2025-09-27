package com.example.blog_app_apis.Services;

import com.example.blog_app_apis.Entity.Category;
import com.example.blog_app_apis.Entity.Post;
import com.example.blog_app_apis.Entity.User;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.PostDTO;
import com.example.blog_app_apis.Payloads.PostResponse;
import com.example.blog_app_apis.Repository.CategoryRepo;
import com.example.blog_app_apis.Repository.PostRepo;
import com.example.blog_app_apis.Repository.UserRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    private PostRepo postRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private UserRepo userRepository;

    public PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortby, String sortDir) {
        Sort sort=null;
        if(sortDir.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortby).ascending();
        } else {
            sort = Sort.by(sortby).descending();
        }
        PageRequest page = PageRequest.of(pageNumber, pageSize, sort);
        Page<Post> Pagepostpost  = postRepo.findAll(page);
        List<Post> content = Pagepostpost.getContent();
        PostResponse postResponse = new PostResponse();
        List<PostDTO> collect = content.stream().map(post -> modelMapper.map(post, PostDTO.class)).collect(Collectors.toList());
        postResponse.setContent(collect);
        postResponse.setLastPage(Pagepostpost.isLast());
        postResponse.setPageNumber(Pagepostpost.getNumber());
        postResponse.setPageSize(Pagepostpost.getSize());
        postResponse.setTotalElements(Pagepostpost.getTotalElements());
        postResponse.setTotalPages(Pagepostpost.getTotalPages());
        return postResponse;
    }
    public PostDTO createPost(PostDTO postDTO, Integer userId, Integer categoryId) throws ResourcenotfoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourcenotfoundException("User", "id", userId));
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourcenotfoundException("Category", "id", categoryId));

        Post post1 = modelMapper.map(postDTO, Post.class);
        post1.setImageName("default.png");
        post1.setAddedDate(new Date());
        post1.setCategory(category);
        post1.setUser(user);

        Post savedPost = postRepo.save(post1);

        return modelMapper.map(savedPost, PostDTO.class);
    }
    public PostDTO getPostById(Integer postId) throws ResourcenotfoundException {
        Post post = postRepo.findById(postId).orElseThrow(() -> new ResourcenotfoundException("Post", "id", postId));
        return modelMapper.map(post, PostDTO.class);
    }
    public List<PostDTO> getPostByCategory(Integer categoryid) throws ResourcenotfoundException {
        Category category = categoryRepo.findById(categoryid).orElseThrow(() -> new ResourcenotfoundException("Category", "id", categoryid));
        List<Post> byCategory = postRepo.findByCategory(category);
        return  byCategory.stream().map(post -> modelMapper.map(post, PostDTO.class)).collect(Collectors.toList());
    }
    public List<PostDTO> getPostByUser(Integer userId) throws ResourcenotfoundException {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourcenotfoundException("User", "id", userId));
        List<Post> byUser = postRepo.findByUser(user);
        return byUser.stream().map(post -> modelMapper.map(post, PostDTO.class)).collect(Collectors.toList());
    }
    public void deletePost(Integer postId) throws ResourcenotfoundException {
        Post post = postRepo.findById(postId).orElseThrow(() -> new ResourcenotfoundException("Post", "id", postId));
        postRepo.delete(post);
    }
    public PostDTO updatePost(PostDTO postDTO,Integer pid) throws ResourcenotfoundException {
        Post post1 = postRepo.findById(pid).orElseThrow(() -> new ResourcenotfoundException("Post", "id", pid));
        Post post = modelMapper.map(postDTO, Post.class);
        post1.setTitle(post.getTitle());
        post1.setContent(post.getContent());
        post1.setImageName(post.getImageName());
        Post updatedPost = postRepo.save(post1);
        return modelMapper.map(updatedPost, PostDTO.class);
    }
    public List<PostDTO> searchPosts(String keyword) {
        List<Post> posts = postRepo.searchByTitleContaining("%"+keyword+"%");
        return posts.stream().map(post -> modelMapper.map(post, PostDTO.class)).collect(Collectors.toList());
    }

}
