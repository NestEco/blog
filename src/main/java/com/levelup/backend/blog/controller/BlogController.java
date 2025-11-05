package com.levelup.backend.blog.controller;

import com.levelup.backend.blog.model.Blog;
import com.levelup.backend.blog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = "*")
public class BlogController {
    
    @Autowired
    private BlogService blogService;
    
    // -----------------------------------------------------------------
    // CREATE
    @PostMapping
    public ResponseEntity<Blog> crearBlog(@RequestBody Blog blog) {
        try {
            Blog nuevoBlog = blogService.crearBlog(blog);
            return new ResponseEntity<>(nuevoBlog, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // -----------------------------------------------------------------
    // READ
    @GetMapping
    public ResponseEntity<List<Blog>> obtenerTodosLosBlogs() {
        try {
            List<Blog> blogs = blogService.obtenerTodosLosBlogs();
            if (blogs.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(blogs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Blog> obtenerBlogPorId(@PathVariable Long id) {
        return blogService.obtenerBlogPorId(id)
                .map(blog -> new ResponseEntity<>(blog, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // -----------------------------------------------------------------
    // UPDATE
    @PatchMapping("/{id}/titulo")
    public ResponseEntity<Blog> actualizarTitulo(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String nuevoTitulo = body.get("titulo");
            if (nuevoTitulo == null || nuevoTitulo.trim().isEmpty()) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            Blog blogActualizado = blogService.actualizarTitulo(id, nuevoTitulo);
            return new ResponseEntity<>(blogActualizado, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PatchMapping("/{id}/cuerpo")
    public ResponseEntity<Blog> actualizarCuerpo(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String nuevoCuerpo = body.get("cuerpo");
            if (nuevoCuerpo == null || nuevoCuerpo.trim().isEmpty()) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            Blog blogActualizado = blogService.actualizarCuerpo(id, nuevoCuerpo);
            return new ResponseEntity<>(blogActualizado, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // -----------------------------------------------------------------
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> eliminarBlog(@PathVariable Long id) {
        try {
            blogService.eliminarBlog(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}