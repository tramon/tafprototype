package steps.api;

import core.properties.EnvVariables;
import core.properties.endpoints.Endpoints;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.thucydides.core.steps.ScenarioSteps;
import org.apache.http.HttpStatus;
import org.hamcrest.MatcherAssert;
import steps.api.responseclasses.Dataflow;
import utils.SerenitySessionVariables;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.Matchers.*;

public class ApiSteps extends ScenarioSteps {


    @Step
    public void getAllDataflows() {
        Response dataflows = given()
                .pathParam("version", Endpoints.API_VERSION)
                .spec(getRequestSPecification())
                .when()
                .get(Endpoints.GET_DATAFLOWS)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body("data", not(is(empty())))
                .extract()
                .response();

        Serenity.setSessionVariable(SerenitySessionVariables.DATAFLOWS).to(dataflows);
    }

    @Step
    public void responseShouldContainDataflows() {
        Response response = Serenity.sessionVariableCalled(SerenitySessionVariables.DATAFLOWS);

        List<Dataflow> dataflows = response
                .jsonPath()
                .getList("data.dataflows.names", Dataflow.class);

        MatcherAssert.assertThat("List of Loan Officers is small or empty",
                dataflows.size(), greaterThan(0));
    }

    private RequestSpecification getRequestSPecification() {
        return new RequestSpecBuilder()
                .setBaseUri(EnvVariables.API_URL)
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build()
                .urlEncodingEnabled(false);
    }

}
