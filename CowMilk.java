package com.SpringWorldP.SpringbootTutorial;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
public class CowMilk implements Milk{
    @Override
    public String getCoffee() {
        return "Milk Coffee";
    }
}
