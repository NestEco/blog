package com.levelup.backend.blog.repository;

import com.levelup.backend.blog.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    // JpaRepository ya proporciona los métodos CRUD básicos:
    // - save(Blog blog) - para crear y actualizar
    // - findById(Long id) - para buscar por ID
    // - findAll() - para listar todos
    // - deleteById(Long id) - para eliminar
    // - existsById(Long id) - para verificar existencia
}