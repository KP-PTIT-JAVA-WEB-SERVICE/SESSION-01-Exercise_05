package com.ptit.exercise_05.repository;

import com.ptit.exercise_05.entity.WishLog;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class WishLogRepository {
    private final List<WishLog> logs = new CopyOnWriteArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public WishLog save(WishLog log) {
        log.setId(idGenerator.getAndIncrement());
        logs.add(log);
        return log;
    }

    public List<WishLog> findAll() {
        return new ArrayList<>(logs);
    }
}
