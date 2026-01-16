package com.sprigngboot.stereotypes.service;

import com.sprigngboot.stereotypes.ds.MotorPago;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private final MotorPago motor;  //con final o sin final funciona

    public PagoService(MotorPago motor) {
        this.motor = motor;
    }
    public void enciendeMotor() {
        System.out.println("Enciendo motor por constructor");
    }
}
