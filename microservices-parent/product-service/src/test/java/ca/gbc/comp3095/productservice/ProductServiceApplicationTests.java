package ca.gbc.comp3095.productservice;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.testcontainers.mongodb.MongoDBContainer;

@SpringBootTest(webEnvironment =  SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductServiceApplicationTests {

    static MongoDBContainer mongoDbContainer = new MongoDBContainer("mongo:latest");

    @LocalServerPort
    private int port;

    private WebTestClient webTestClient;


    static {
        mongoDbContainer.start();
    }

    @BeforeEach
    void setUp() {
       webTestClient = WebTestClient.bindToServer()
               .baseUrl("http://localhost:" + port)
               .build();
    }


    //CREATE TEST
    //GET TEST
    //PUT TEST
    //DELETE TEST


}
