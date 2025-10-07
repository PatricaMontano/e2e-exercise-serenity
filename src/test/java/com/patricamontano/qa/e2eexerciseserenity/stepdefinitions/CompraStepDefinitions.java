package com.patricamontano.qa.e2eexerciseserenity.stepdefinitions;

import com.patricamontano.qa.e2eexerciseserenity.model.User;
import com.patricamontano.qa.e2eexerciseserenity.questions.OrderConfirmationMessage;
import com.patricamontano.qa.e2eexerciseserenity.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;
import net.serenitybdd.annotations.Managed;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;



public class CompraStepDefinitions {

    @Managed()
    WebDriver driver;

    private final Actor usuario = Actor.named("Patricia");

    @Before
    public void setUp() {
        usuario.can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario abre la página de SauceDemo")
    public void abrirPaginaSauceDemo() {
        usuario.attemptsTo(Open.url("https://www.saucedemo.com/"));

    }

    @When("inicia sesión con credenciales válidas")
    public void iniciarSesion() {
        User user = new User("standard_user", "secret_sauce");
        usuario.attemptsTo(Login.with(user));
    }

    @When("agrega dos productos al carrito")
    public void agregarProductosAlCarrito() {
        usuario.attemptsTo(AddProducts.toCart());
    }

    @When("realiza el proceso de checkout")
    public void realizarCheckout() {
        usuario.attemptsTo(
                Checkout.now(),
                CompletePurchase.withData("Patricia", "Montano", "12345")
        );
    }

    @Then("debe ver el mensaje {string}")
    public void verificarMensajeDeConfirmacion(String mensajeEsperado) {
        usuario.should(seeThat(OrderConfirmationMessage.value(), equalTo(mensajeEsperado)));
        driver.quit();
    }
}
