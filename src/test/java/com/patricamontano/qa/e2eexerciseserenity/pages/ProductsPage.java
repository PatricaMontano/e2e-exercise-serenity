package com.patricamontano.qa.e2eexerciseserenity.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {
    public static final Target FIRST_PRODUCT_ADD = Target.the("botón para agregar primer producto")
            .located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target SECOND_PRODUCT_ADD = Target.the("botón para agregar segundo producto")
            .located(By.id("add-to-cart-sauce-labs-bike-light"));
    public static final Target CART_BUTTON = Target.the("botón del carrito").located(By.className("shopping_cart_link"));

}
