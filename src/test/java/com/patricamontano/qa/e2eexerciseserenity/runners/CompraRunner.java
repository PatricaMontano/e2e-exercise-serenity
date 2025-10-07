package com.patricamontano.qa.e2eexerciseserenity.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/e2e/compra.feature",
        glue = "com.patricamontano.qa.e2eexerciseserenity.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CompraRunner {
}
