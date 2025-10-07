package com.patricamontano.qa.e2eexerciseserenity.tasks;

import com.patricamontano.qa.e2eexerciseserenity.model.User;
import com.patricamontano.qa.e2eexerciseserenity.pages.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Login implements Task {
    private final User user;

    public Login(User user) {
        this.user = user;
    }

    public static Login with(User user) {
        return instrumented(Login.class, user);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(user.getUsername()).into(LoginPage.USERNAME_FIELD),
                Enter.theValue(user.getPassword()).into(LoginPage.PASSWORD_FIELD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
