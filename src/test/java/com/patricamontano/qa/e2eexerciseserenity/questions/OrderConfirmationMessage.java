package com.patricamontano.qa.e2eexerciseserenity.questions;

import com.patricamontano.qa.e2eexerciseserenity.pages.CheckoutPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;


public class OrderConfirmationMessage {
    public static Question<String> value() {
        return actor -> Text.of(CheckoutPage.CONFIRMATION_MESSAGE).answeredBy(actor);
    }
}
