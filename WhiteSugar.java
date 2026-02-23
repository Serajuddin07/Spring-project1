package com.SpringWorldP.SpringbootTutorial;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class WhiteSugar implements Sugar{
    @Override
    public String getMix() {
        return "White Sugar";
    }
}
