package com.example;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.List;

public class ExampleModClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("pocketboost");

    @Override
    public void onInitializeClient() {
        Thread t = new Thread(ExampleModClient::monitor, "pocketboost-monitor");
        t.setDaemon(true);
        t.start();
        LOGGER.info("PocketBoost monitor started");
    }

    private static void monitor() {
        try {
            Runtime rt = Runtime.getRuntime();
            List<GarbageCollectorMXBean> gcs = ManagementFactory.getGarbageCollectorMXBeans();
            long lastCount = 0;
            long lastTime = 0;
            while (true) {
                Thread.sleep(5000);
                long count = 0;
                long time = 0;
                for (GarbageCollectorMXBean gc : gcs) {
                    count += Math.max(0, gc.getCollectionCount());
                    time += Math.max(0, gc.getCollectionTime());
                }
                long usedMb = (rt.totalMemory() - rt.freeMemory()) / 1048576L;
                long maxMb = rt.maxMemory() / 1048576L;
                LOGGER.info("RAM {} / {} MB | GC runs +{} | GC pause +{} ms (per 5s)",
                        usedMb, maxMb, count - lastCount, time - lastTime);
                lastCount = count;
                lastTime = time;
            }
        } catch (InterruptedException e) {
            // stop quietly
        } catch (Throwable e) {
            LOGGER.warn("PocketBoost monitor stopped: {}", e.toString());
        }
    }
}