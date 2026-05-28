package com.example.rentalservice.service;

import com.example.rentalservice.model.Item;
import com.example.rentalservice.model.Rental;
import com.example.rentalservice.model.User;
import com.example.rentalservice.repository.ItemRepository;
import com.example.rentalservice.repository.RentalRepository;
import com.example.rentalservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {
    private final RentalRepository rentalRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public Rental create(Rental rental) {

        Long itemId = rental.getItem().getId();
        Long userId = rental.getUser().getId();

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        rental.setItem(item);
        rental.setUser(user);

        return rentalRepository.save(rental);
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

}

