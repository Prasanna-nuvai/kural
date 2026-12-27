package io.github.prasannanuvai.kural;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:kural-test")
class KuralApplicationTests {

    @Test
    void applicationStarts() {
    }
}
