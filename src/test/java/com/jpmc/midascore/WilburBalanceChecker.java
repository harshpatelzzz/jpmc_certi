package com.jpmc.midascore;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WilburBalanceChecker {
    private static final Logger logger = LoggerFactory.getLogger(WilburBalanceChecker.class);
    
    @Autowired
    private UserRepository userRepository;
    
    public void logWilburBalance() {
        UserRecord wilbur = userRepository.findByName("wilbur");
        if (wilbur != null) {
            float balance = wilbur.getBalance();
            int balanceRoundedDown = (int) Math.floor(balance);
            logger.info("==========================================");
            logger.info("WILBUR BALANCE: {} (rounded down: {})", balance, balanceRoundedDown);
            logger.info("==========================================");
        } else {
            logger.warn("Wilbur not found in database");
        }
    }
}

