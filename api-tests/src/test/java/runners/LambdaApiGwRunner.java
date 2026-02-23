package runners;

import com.intuit.karate.junit5.Karate;

public class LambdaApiGwRunner {
    @Karate.Test
    Karate testLambda() {
        return Karate.run("classpath:features/lambda-apigw.feature");
    }
}