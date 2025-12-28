package com.examly.springapp.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {
    @Autowired
    private RoomCategoryRepo roomCategoryRepo;

    @Override
    public RoomCategory addCategory(RoomCategory category) {
        return roomCategoryRepo.save(category);
    }

    @Override
    public List<RoomCategory> getAllCategories() {
        return roomCategoryRepo.findAll();
    }

    @Override
    public RoomCategory getCategoryById(Long id) {
        return roomCategoryRepo.findById(id.intValue()).orElse(null);
    }

    @Override
    public RoomCategory updateCategory(Long id, RoomCategory category) {
        RoomCategory existing = roomCategoryRepo.findById(id.intValue()).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setCategoryName(category.getCategoryName());
        return roomCategoryRepo.save(existing);
    }

    @Override
    public boolean deleteCategory(Long id) {
        if (roomCategoryRepo.existsById(id.intValue())) {
            roomCategoryRepo.deleteById(id.intValue());
            return true;
        }
        return false;
    }

    @Override
    public Page<RoomCategory> getAllCategoriesPaginated(Pageable pageable) {
        return roomCategoryRepo.findAll(pageable);
    }
}
