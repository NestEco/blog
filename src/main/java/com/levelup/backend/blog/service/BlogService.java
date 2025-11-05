package com.levelup.backend.blog.service;

import com.levelup.backend.blog.model.Blog;
import com.levelup.backend.blog.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BlogService {
    
    @Autowired
    private BlogRepository blogRepository;
    
    // -----------------------------------------------------------------
    // CREATE
    public Blog crearBlog(Blog blog) {
        return blogRepository.save(blog);
    }
    
    // -----------------------------------------------------------------
    // READ
    public List<Blog> obtenerTodosLosBlogs() {
        return blogRepository.findAll();
    }

    public Optional<Blog> obtenerBlogPorId(Long id) {
        return blogRepository.findById(id);
    }
    
    // -----------------------------------------------------------------
    // UPDATE
    public Blog actualizarTitulo(Long id, String nuevoTitulo) {
        return blogRepository.findById(id)
                .map(blog -> {
                    blog.setTitulo(nuevoTitulo);
                    return blogRepository.save(blog);
                })
                .orElseThrow(() -> new RuntimeException("Blog no encontrado con id: " + id));
    }
    public Blog actualizarCuerpo(Long id, String nuevoCuerpo) {
        return blogRepository.findById(id)
                .map(blog -> {
                    blog.setCuerpo(nuevoCuerpo);
                    return blogRepository.save(blog);
                })
                .orElseThrow(() -> new RuntimeException("Blog no encontrado con id: " + id));
    }
    
    // -----------------------------------------------------------------
    // DELETE
    public void eliminarBlog(Long id) {
        if (!blogRepository.existsById(id)) {
            throw new RuntimeException("Blog no encontrado con id: " + id);
        }
        blogRepository.deleteById(id);
    }
    
}