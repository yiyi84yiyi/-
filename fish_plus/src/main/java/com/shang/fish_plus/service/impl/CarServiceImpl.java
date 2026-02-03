package com.shang.fish_plus.service.impl;

import com.shang.fish_plus.dto.AxlePosition;
import com.shang.fish_plus.dto.CarStatus;
import com.shang.fish_plus.service.CarService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class CarServiceImpl implements CarService {
    @Override
    public CarStatus getCurrentCarStatus() {
        CarStatus status = new CarStatus();
        status.setOnline(true);
        status.setRunning(false);
        status.setFeedPercent(80);
        status.setLastHeartbeatTime(LocalDateTime.now());
        return status;
    }

    @Override
    public AxlePosition getLatestAxlePosition() {
        AxlePosition pos = new AxlePosition();
        pos.setX(10.5);
        pos.setY(3.2);
        pos.setUpdateTime(LocalDateTime.now());
        return pos;
    }
}
