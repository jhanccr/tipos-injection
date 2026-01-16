package com.sprigngboot.stereotypes.service;

import com.sprigngboot.stereotypes.ds.MotorPago;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PagoServiceSetter {
    private MotorPago motor;

    @Autowired
    public void setMotor(MotorPago motor) {
        this.motor = motor;
    }

    public void encender(){
        System.out.println("encender motor por setter");
    }
}
