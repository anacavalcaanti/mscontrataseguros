package mscontrataseguros.com.br.java.adapters.configs;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;

class BeanConfigTest {

    @Test
    void deveCriarRestTemplate() {
        BeanConfig config = new BeanConfig();

        RestTemplate restTemplate = config.restTemplate();

        assertNotNull(restTemplate, "O RestTemplate não deve ser nulo");
        assertEquals(RestTemplate.class, restTemplate.getClass(), "Deve retornar um RestTemplate");
    }
}
