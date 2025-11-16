package com.cubisoft;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SpringBootCiCdDemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testJenkinsCiCdStatusApi() throws Exception {
        mockMvc.perform(get("/api/jenkins/ci-cd/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("Jenkins CI/CD pipeline executed successfully"))
                .andExpect(jsonPath("$.status").value("SUCCESS"));
    }

}
