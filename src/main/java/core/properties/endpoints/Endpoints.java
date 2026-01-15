package core.properties.endpoints;

import info.macias.kaconf.Property;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import static info.macias.kaconf.KA.aString;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Endpoints {

    @Property("api.version")
    public static String API_VERSION = aString();

    @Property("get.dataflows")
    public static String GET_DATAFLOWS = aString();

}
