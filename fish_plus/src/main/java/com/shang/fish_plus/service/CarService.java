package com.shang.fish_plus.service;

import com.shang.fish_plus.dto.AxlePosition;
import com.shang.fish_plus.dto.CarStatus;

public interface CarService {
    CarStatus getCurrentCarStatus();

    AxlePosition getLatestAxlePosition();
}
