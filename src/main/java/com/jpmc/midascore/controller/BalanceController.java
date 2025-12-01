package com.jpmc.midascore.controller;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BalanceController {
    private static final Logger logger = LoggerFactory.getLogger(BalanceController.class);
    private final UserRepository userRepository;

    public BalanceController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/balance")
    public ResponseEntity<Balance> getBalance(@RequestParam Long userId) {
        logger.info("Balance query requested for userId: {}", userId);
        
        UserRecord user = userRepository.findById(userId.longValue());
        
        if (user == null) {
            logger.info("User not found for userId: {}, returning balance 0", userId);
            return ResponseEntity.ok(new Balance(0.0f));
        }
        
        Balance balance = new Balance(user.getBalance());
        logger.info("Returning balance for userId {}: {}", userId, balance);
        return ResponseEntity.ok(balance);
    }
}

