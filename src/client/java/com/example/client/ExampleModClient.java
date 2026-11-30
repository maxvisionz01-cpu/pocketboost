package com.example;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleModClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("pocketboost");

    @Override
    public void onInitializeClient() {
        Runtime rt = Runtime.getRuntime();
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / 1048576L;
        long maxMb = rt.maxMemory() / 1048576L;
        LOGGER.info("PocketBoost loaded. RAM {} of {} MB, CPU cores {}",
                usedMb, maxMb, rt.availableProcessors());
    }
}