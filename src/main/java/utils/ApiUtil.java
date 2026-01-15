package utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.restassured.http.Cookie;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiUtil {
    public static List<Cookie> convertSeleniumCookies(Set<org.openqa.selenium.Cookie> seleniumCookies) {
        List<Cookie> restAssuredCookies = new ArrayList<>();

        for (org.openqa.selenium.Cookie cookie : seleniumCookies) {
            restAssuredCookies.add(new Cookie.Builder(cookie.getName(), cookie.getValue()).build());
        }
        return restAssuredCookies;
    }

    public static List<org.openqa.selenium.Cookie> convertRestAssuredCookies(List<Cookie> restAssuredCookies) {
        List<org.openqa.selenium.Cookie> seleniumCookies = new ArrayList<>();

        for (Cookie cookie : restAssuredCookies) {
            seleniumCookies.add(new org.openqa.selenium.Cookie.Builder(cookie.getName(), cookie.getValue()).build());
        }
        return seleniumCookies;
    }

}
