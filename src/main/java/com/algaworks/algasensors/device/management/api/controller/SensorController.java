package com.algaworks.algasensors.device.management.api.controller;

import com.algaworks.algasensors.device.management.api.model.SensorInput;
import com.algaworks.algasensors.device.management.common.IdGenerator;
import com.algaworks.algasensors.device.management.domain.model.Sensor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sensor create(@RequestBody SensorInput input) {
        return Sensor
                .builder()
                .id(IdGenerator.generateTSID())
                .enabled(false)
                .location(input.getLocation())
                .ip(input.getIp())
                .model(input.getModel())
                .name(input.getName())
                .protocol(input.getProtocol())
                .build();
    }
}
