package com.SpringWorldP.SpringbootTutorial;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CoffeeMaker {
    @Autowired
    Milk milk;

    @Autowired
    Sugar sugar;

    public void makeCoffee(){
        System.out.println("Coffee made by :");
        System.out.println(milk.getCoffee());
        System.out.println(sugar.getMix());
    }
}
