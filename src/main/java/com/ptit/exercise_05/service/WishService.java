package com.ptit.exercise_05.service;

import com.ptit.exercise_05.dto.JobWishRequest;
import com.ptit.exercise_05.dto.WealthWishRequest;
import com.ptit.exercise_05.dto.ItemWishRequest;
import com.ptit.exercise_05.dto.WishResponse;
import com.ptit.exercise_05.entity.WishLog;
import com.ptit.exercise_05.exception.InvalidWishException;
import com.ptit.exercise_05.exception.WishLimitExceededException;
import com.ptit.exercise_05.repository.WishLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class WishService {
    private final WishLogRepository wishLogRepository;
    private final AtomicInteger successWishesCount = new AtomicInteger(0);
    private static final int WISH_LIMIT = 3;

    public WishService(WishLogRepository wishLogRepository) {
        this.wishLogRepository = wishLogRepository;
    }

    private void checkLimitAndThrow(String wishType, String wisherName, String details) {
        if (successWishesCount.get() >= WISH_LIMIT) {
            String errorMsg = "Thần đèn đã hết lượt ước!";
            WishLog log = new WishLog(0, wishType, wisherName, details, "REJECTED", errorMsg, LocalDateTime.now());
            wishLogRepository.save(log);
            throw new WishLimitExceededException(errorMsg);
        }
    }

    public WishResponse makeJobWish(JobWishRequest request) {
        String details = "Công việc mong muốn: " + (request != null ? request.getDesiredJob() : "N/A");
        String wisher = request != null ? request.getWisherName() : "N/A";

        checkLimitAndThrow("Ước công việc", wisher, details);

        if (request == null || isBlank(request.getWisherName()) || isBlank(request.getDesiredJob())) {
            String errorMsg = "Tên người ước và công việc mong muốn không được để trống!";
            WishLog log = new WishLog(0, "Ước công việc", wisher, details, "REJECTED", errorMsg, LocalDateTime.now());
            wishLogRepository.save(log);
            throw new InvalidWishException(errorMsg);
        }

        successWishesCount.incrementAndGet();
        String msg = "Thần đèn chúc " + request.getWisherName() + " sớm tìm được công việc tốt trong ngành " + request.getDesiredJob() + "!";
        WishLog log = new WishLog(0, "Ước công việc", request.getWisherName(), details, "SUCCESS", msg, LocalDateTime.now());
        wishLogRepository.save(log);

        return new WishResponse(msg);
    }

    public WishResponse makeWealthWish(WealthWishRequest request) {
        String details = "Số tiền ước: " + (request != null ? request.getAmount() : "N/A");
        String wisher = request != null ? request.getWisherName() : "N/A";

        checkLimitAndThrow("Ước giàu có", wisher, details);

        if (request == null || isBlank(request.getWisherName()) || request.getAmount() == null) {
            String errorMsg = "Tên người ước và số tiền không được để trống!";
            WishLog log = new WishLog(0, "Ước giàu có", wisher, details, "REJECTED", errorMsg, LocalDateTime.now());
            wishLogRepository.save(log);
            throw new InvalidWishException(errorMsg);
        }

        String forbiddenMsg = "Ước rằng bạn giàu có là một điều ước không hợp lệ, thần đèn chỉ có thể giúp bạn tìm việc tốt hơn qua API /api/wishes/job!";
        WishLog log = new WishLog(0, "Ước giàu có", request.getWisherName(), details, "REJECTED", forbiddenMsg, LocalDateTime.now());
        wishLogRepository.save(log);
        throw new InvalidWishException(forbiddenMsg);
    }

    public WishResponse makeItemWish(ItemWishRequest request) {
        String details = "Bảo bối yêu cầu: " + (request != null ? request.getItemName() : "N/A");
        String wisher = request != null ? request.getWisherName() : "N/A";

        checkLimitAndThrow("Ước bảo bối", wisher, details);

        if (request == null || isBlank(request.getWisherName()) || isBlank(request.getItemName())) {
            String errorMsg = "Tên người ước và tên bảo bối không được để trống!";
            WishLog log = new WishLog(0, "Ước bảo bối", wisher, details, "REJECTED", errorMsg, LocalDateTime.now());
            wishLogRepository.save(log);
            throw new InvalidWishException(errorMsg);
        }

        successWishesCount.incrementAndGet();
        String msg = "Thần đèn đã tạo ra bảo bối " + request.getItemName() + " cho " + request.getWisherName() + "!";
        WishLog log = new WishLog(0, "Ước bảo bối", request.getWisherName(), details, "SUCCESS", msg, LocalDateTime.now());
        wishLogRepository.save(log);

        return new WishResponse(msg);
    }

    public List<WishLog> getHistory() {
        return wishLogRepository.findAll();
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
}
