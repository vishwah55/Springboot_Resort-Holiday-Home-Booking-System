package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;
import java.util.List;

@Service
public class GuestServiceImpl implements GuestService {
    
    @Autowired
    private GuestRepo guestRepo;
    
    @Override
    public Guest addGuest(Guest guest) {
        return guestRepo.save(guest);
    }
    
    @Override
    public List<Guest> getAllGuests() {
        return guestRepo.findAll();
    }
    
    @Override
    public Guest getGuestById(Long id) {
        return guestRepo.findById(id).orElse(null);
    }
    
    @Override
    public Guest updateGuest(Long id, Guest guest) {
        Guest existing = guestRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(guest.getName());
        existing.setPhone(guest.getPhone());
        existing.setEmail(guest.getEmail());
        return guestRepo.save(existing);
    }
    
    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return guestRepo.findByPhone(phone);
    }
    
    @Override
    public List<Guest> getGuestsByEmail(String email) {
        return guestRepo.findByEmail(email);
    }
}
