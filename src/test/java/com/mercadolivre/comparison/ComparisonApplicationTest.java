package com.mercadolivre.comparison;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ComparisonApplicationTest {

    @Test
    void contextLoads() {
    }

    @Test
    void main() {
        ComparisonApplication.main(new String[]{"--server.port=0"});
    }
}
