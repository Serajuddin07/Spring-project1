package com.SpringWorldP.SpringbootTutorial;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Primary
@Component
public class AlmondMilk implements Milk{
    @Override
    public String getCoffee() {
        return "Almond Milk";
    }
}
