package runners;

import com.intuit.karate.junit5.Karate;

public class EchoTestRunner {
    @Karate.Test
    Karate testEcho() {
        return Karate.run("classpath:features/echo.feature");
    }
}