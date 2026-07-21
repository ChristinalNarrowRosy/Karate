package com.sgl.swgTest;

import com.intuit.karate.junit5.Karate;

public class HelloRunner {

	@Karate.Test
    Karate runAllTests() {
		
		
        return Karate.run("classpath:swgTest/sample.feature").outputCucumberJson(true).relativeTo(getClass());
        

    }
}
