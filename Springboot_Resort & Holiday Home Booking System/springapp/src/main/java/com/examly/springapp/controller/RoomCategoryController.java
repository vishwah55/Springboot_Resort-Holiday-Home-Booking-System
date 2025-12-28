package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService roomCategoryService;

    @PostMapping
    public ResponseEntity<RoomCategory> addCategory(@RequestBody RoomCategory category) {
        RoomCategory saved = roomCategoryService.addCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories() {
        List<RoomCategory> categories = roomCategoryService.getAllCategories();

        if (categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        RoomCategory category = roomCategoryService.getCategoryById(id);

        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Room category not found");
        }

        return new ResponseEntity<>(category, HttpStatus.OK);
    }
    
    
    // ADD THIS: PutMapping for updating a room category
    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateCategory(@PathVariable Long id, 
                                                      @RequestBody RoomCategory category) {
        RoomCategory updated = roomCategoryService.updateCategory(id, category);
        if (updated == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    
    // ADD THIS: DeleteMapping for deleting a room category
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        boolean deleted = roomCategoryService.deleteCategory(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Room category not found");
        }
        return ResponseEntity.ok("Room category deleted successfully");
    }
    
    // ADD THIS: Pagination endpoint for Day 9 tests
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<RoomCategory>> getCategoriesPaginated(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("categoryName").ascending());
        Page<RoomCategory> page = roomCategoryService.getAllCategoriesPaginated(pageable);
        return ResponseEntity.ok(page);
    }
}