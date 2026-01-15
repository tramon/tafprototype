package core.properties;

import info.macias.kaconf.Property;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import static info.macias.kaconf.KA.aString;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class EnvVariables {

    @Property("base.url")
    public static String BASE_URL = aString();

    @Property("api.url")
    public static String API_URL = aString();

}
