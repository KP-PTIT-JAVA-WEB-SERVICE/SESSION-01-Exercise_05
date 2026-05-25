package com.ptit.exercise_05.controller;

import com.ptit.exercise_05.dto.JobWishRequest;
import com.ptit.exercise_05.dto.WealthWishRequest;
import com.ptit.exercise_05.dto.ItemWishRequest;
import com.ptit.exercise_05.dto.WishResponse;
import com.ptit.exercise_05.entity.WishLog;
import com.ptit.exercise_05.service.WishService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishes")
public class WishController {

    private final WishService wishService;

    public WishController(WishService wishService) {
        this.wishService = wishService;
    }

    @PostMapping("/job")
    public WishResponse makeJobWish(@RequestBody JobWishRequest request) {
        return wishService.makeJobWish(request);
    }

    @PostMapping("/wealth")
    public WishResponse makeWealthWish(@RequestBody WealthWishRequest request) {
        return wishService.makeWealthWish(request);
    }

    @PostMapping("/item")
    public WishResponse makeItemWish(@RequestBody ItemWishRequest request) {
        return wishService.makeItemWish(request);
    }

    @GetMapping("/history")
    public List<WishLog> getHistory() {
        return wishService.getHistory();
    }
}
