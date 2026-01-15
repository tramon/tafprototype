package core.cucumber;

import core.properties.ConfigurationManager;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.Plugin;
import io.cucumber.plugin.event.EventHandler;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestRunStarted;
import lombok.extern.slf4j.Slf4j;


/**
 * This plugin provides cucumber with environment variables that can possibly be passed
 * via -D parameters like -Denv=uat
 * This is mainly required for Macias KA conf library to provide environment variables
 * (like EnvVariables.java that contains @Property("base.url") String BASE_URL etc.
 * during the init phase of taf start
 */
@Slf4j
public class FrameworkListener implements Plugin, ConcurrentEventListener {

    private final EventHandler<TestRunStarted> setup =
            e -> {
                log.info("Loading environment configuration");
                ConfigurationManager.loadEnvProperties();
            };
    @Override

    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestRunStarted.class, setup);
    }

}
