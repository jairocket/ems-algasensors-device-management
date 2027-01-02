package com.algaworks.algasensors.device.management.domain.model;

import io.hypersistence.tsid.TSID;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SensorId implements Serializable {
    private TSID tsid;

    public SensorId(TSID tsid) {
        Objects.requireNonNull(tsid);
        this.tsid = tsid;
    }

    public SensorId(Long tsid) {
        Objects.requireNonNull(tsid);
        this.tsid = TSID.from(tsid);
    }

    public SensorId(String tsid) {
        Objects.requireNonNull(tsid);
        this.tsid = TSID.from(tsid);
    }

    @Override
    public String toString() {
        return tsid.toString();
    }
}
