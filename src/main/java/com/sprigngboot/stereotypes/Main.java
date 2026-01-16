package com.sprigngboot.stereotypes;

import com.sprigngboot.stereotypes.service.PagoService;
import com.sprigngboot.stereotypes.service.PagoServiceAtributo;
import com.sprigngboot.stereotypes.service.PagoServiceSetter;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);

        PagoService pagoService = context.getBean(PagoService.class);
        pagoService.enciendeMotor();

        PagoServiceSetter pagoServiceSetter = context.getBean(PagoServiceSetter.class);
        pagoServiceSetter.encender();


        PagoServiceAtributo pagoServiceAtributo = context.getBean(PagoServiceAtributo.class);
        pagoServiceAtributo.encender();

        context.close();
    }
}