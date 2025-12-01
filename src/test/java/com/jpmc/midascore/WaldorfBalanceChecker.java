package com.jpmc.midascore;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WaldorfBalanceChecker {
    private static final Logger logger = LoggerFactory.getLogger(WaldorfBalanceChecker.class);
    
    @Autowired
    private UserRepository userRepository;
    
    public void logWaldorfBalance() {
        UserRecord waldorf = userRepository.findByName("waldorf");
        if (waldorf != null) {
            float balance = waldorf.getBalance();
            int balanceRoundedDown = (int) Math.floor(balance);
            logger.info("==========================================");
            logger.info("WALDORF BALANCE: {} (rounded down: {})", balance, balanceRoundedDown);
            logger.info("==========================================");
        } else {
            logger.warn("Waldorf not found in database");
        }
    }
}

