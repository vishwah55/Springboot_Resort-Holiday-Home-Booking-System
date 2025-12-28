package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface RoomCategoryService {
    RoomCategory addCategory(RoomCategory category);
    List<RoomCategory> getAllCategories();
    RoomCategory getCategoryById(Long id);
    RoomCategory updateCategory(Long id, RoomCategory category);
    boolean deleteCategory(Long id);
    Page<RoomCategory> getAllCategoriesPaginated(Pageable pageable); // ADD THIS
}