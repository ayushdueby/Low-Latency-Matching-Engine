package net.engineeringdigest.journalApp.entity;

import net.engineeringdigest.journalApp.sevice.TradeSaver;
import net.engineeringdigest.journalApp.sevice.UserSaver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EngineBootstrap implements CommandLineRunner {

    @Autowired
    private MatchingEngine matchingEngine;
    @Autowired private TradeSaver tradeSaver;
    @Autowired private Trader trader;
    @Autowired private UserSaver userSaver;

    @Override
    public void run(String... args) {

        new Thread(matchingEngine, "MATCHER").start();
        new Thread(tradeSaver, "TRADE-SAVER").start();

        new Thread(userSaver, "USER-SAVER").start();

        new Thread(trader, "TRADER-1").start();
        new Thread(trader, "TRADER-2").start();
        new Thread(trader, "TRADER-3").start();
    }
}
