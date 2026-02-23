package com.SpringWorldP.SpringbootTutorial;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Primary
@Component
public class BrownSugar implements Sugar{
    @Override
    public String getMix() {
        return "Brown Sugar";
    }
}
