package core.properties;

import core.properties.endpoints.Endpoints;
import info.macias.kaconf.Configurator;
import info.macias.kaconf.ConfiguratorBuilder;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;


import java.io.File;


import static com.google.common.base.Preconditions.checkArgument;
import static info.macias.kaconf.sources.JavaUtilPropertySource.from;

/**
 * Configuration manager helps to set up environment property files and init them during init phase
 * of test automation framework start
 * If there is a need to introduce new property files like endpoints EnvVariables, you should add them here
 * iin the loadEnvProperties method like configurator.configure(Endpoints.class);
 *
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConfigurationManager {

    private static final String ENV_PROPERTY = "env";

    private static final String PATH_TO_PROPERTIES = "src/main/resources/properties/";
    private static final String PATH_TO_PROPERTIES_MASK = "environments/%s.properties";
    private static final String PATH_TO_ENVIRONMENTS_MASK = PATH_TO_PROPERTIES + PATH_TO_PROPERTIES_MASK;
    private static final String ERROR_MESSAGE_CONFIGURATION = "Configuration file '%s' does not exist!";


    public static void loadEnvProperties() {
        log.info("Loading Environment variables properties");
        String urlProperties = System.getProperty(ENV_PROPERTY);
        log.info("Environment is '{}'", urlProperties);

        File mainConfigFile = new File(String.format(PATH_TO_ENVIRONMENTS_MASK, urlProperties));
        checkArgument(mainConfigFile.exists(),
                String.format(ERROR_MESSAGE_CONFIGURATION, mainConfigFile.getAbsolutePath()));

        Configurator configurator = new ConfiguratorBuilder().addSource(from(mainConfigFile)).build();
        configurator.configure(EnvVariables.class);
        configurator.configure(Endpoints.class);
    }

}