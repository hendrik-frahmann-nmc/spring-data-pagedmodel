package de.newmediacompany;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.BasicJsonTester;
import org.springframework.test.web.servlet.client.RestTestClient;
import tools.jackson.databind.json.JsonMapper;

@AutoConfigureRestTestClient
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        useMainMethod = SpringBootTest.UseMainMethod.ALWAYS
)
class DemoControllerTest {

    @Autowired
    RestTestClient restTestClient;

    @Autowired
    JsonMapper jsonMapper;

    String expected = """
                {
                  "content": ["A", "B", "C", "D", "E", "F", "G", "H", "I", "J"],
                  "page": {
                    "size": 10,
                    "number": 0,
                    "totalElements": 100,
                    "totalPages": 10
                  }
                }
                """;

    @Test
    void testRequest() {
        restTestClient.get().uri("/")
                .exchange()
                .expectBody().json(expected);
    }

    @Test
    void testMapper() {
        String jsonString = this.jsonMapper.writeValueAsString(new DemoController().index());
        BasicJsonTester jsonTester = new BasicJsonTester(getClass());
        Assertions.assertThat(jsonTester.from(jsonString)).isEqualToJson(expected);
    }

}
