package com.sprigngboot.stereotypes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PagoServiceAtributo {

    @Autowired
    private PagoService pagoService;

    public void encender(){
        System.out.println("encender motor por atributo");
    }
}
