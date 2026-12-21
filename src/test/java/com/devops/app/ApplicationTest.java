
package com.devops.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ApplicationTest {

    @Test
    void applicationNameShouldBeCorrect() {

        String applicationName = "Jenkins CI/CD Demo";

        assertEquals("Jenkins CI/CD Demo", applicationName);
    }
}

