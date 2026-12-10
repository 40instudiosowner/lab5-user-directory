package ru.bmstu.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:directory-test",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
class AppApplicationTests {
    private static final String USER = """
        {"firstname":"Ирина","lastname":"Петрова","username":"I.Petrova",
         "email":"IRINA@example.test","bio":"Тестирование","password":"demo-password-42"}
        """;

    @Autowired MockMvc api;
    @Autowired JdbcTemplate database;

    @Test
    void createsListsAndValidatesUsers() throws Exception {
        api.perform(get("/api/user/all"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(0));
        api.perform(post("/api/user/create").contentType(MediaType.APPLICATION_JSON).content(USER))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNumber())
            .andExpect(jsonPath("$.username").value("i.petrova"))
            .andExpect(jsonPath("$.password").doesNotExist())
            .andExpect(jsonPath("$.passwordHash").doesNotExist());
        api.perform(post("/api/user/create").contentType(MediaType.APPLICATION_JSON).content(USER))
            .andExpect(status().isConflict());
        api.perform(post("/api/user/create").contentType(MediaType.APPLICATION_JSON).content("{}"))
            .andExpect(status().isBadRequest());
        api.perform(get("/api/user/all"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].firstname").value("Ирина"))
            .andExpect(jsonPath("$[0].email").value("irina@example.test"))
            .andExpect(jsonPath("$[0].password").doesNotExist());

        String hash = database.queryForObject("select password_hash from directory_users", String.class);
        assertThat(new BCryptPasswordEncoder().matches("demo-password-42", hash)).isTrue();
    }
}
