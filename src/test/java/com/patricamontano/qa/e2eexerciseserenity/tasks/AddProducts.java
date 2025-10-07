package com.patricamontano.qa.e2eexerciseserenity.tasks;

import com.patricamontano.qa.e2eexerciseserenity.pages.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AddProducts implements Task {

    public static AddProducts toCart() {
        return instrumented(AddProducts.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.FIRST_PRODUCT_ADD),
                Click.on(ProductsPage.SECOND_PRODUCT_ADD),
                Click.on(ProductsPage.CART_BUTTON)
        );
    }
}