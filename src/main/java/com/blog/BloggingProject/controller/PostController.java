package com.blog.BloggingProject.controller;

import com.blog.BloggingProject.model.Post;
import com.blog.BloggingProject.repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PostController {

    @Autowired
    private PostRepo repo;

    //  HOME PAGE
    @GetMapping("/")
    public String viewHomePage(Model model){
        model.addAttribute("posts", repo.findAll());
        return "index";
    }

    // OPEN CREATE FORM
    @GetMapping("/new")
    public String newPost(Model model){
        model.addAttribute("post", new Post());   // name must be "post"
        return "new_post";
    }

    //  SAVE POST
    @PostMapping("/save")
    public String savePost(@ModelAttribute("post") Post post){
        repo.save(post);
        return "redirect:/";
    }

    //  OPEN EDIT FORM
    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id, Model model){

        Post post = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Post Id: " + id));

        model.addAttribute("post", post);

        return "edit_post";
    }

    //  UPDATE POST
    @PostMapping("/update")
    public String updatePost(@ModelAttribute("post") Post post){
        repo.save(post);
        return "redirect:/";
    }

    //  DELETE POST
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id){
        repo.deleteById(id);
        return "redirect:/";
    }
}
