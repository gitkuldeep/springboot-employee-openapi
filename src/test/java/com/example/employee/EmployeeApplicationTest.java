package com.example.employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class EmployeeApplicationTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @Test void crud() throws Exception {
        String body="""
            {"name":"John Smith","email":"test@example.com","department":"IT","salary":85000}
            """;
        String result=mvc.perform(post("/api/employees").contentType("application/json").content(body)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long id=mapper.readTree(result).get("id").asLong();
        mvc.perform(post("/api/employees").contentType("application/json").content(body)).andExpect(status().isConflict());
        mvc.perform(get("/api/employees")).andExpect(status().isOk());
        mvc.perform(get("/api/employees/{id}",id)).andExpect(status().isOk());
        mvc.perform(put("/api/employees/{id}",id).contentType("application/json").content(body.replace("85000","90000"))).andExpect(status().isOk()).andExpect(jsonPath("$.salary").value(90000));
        mvc.perform(delete("/api/employees/{id}",id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/employees/{id}",id)).andExpect(status().isNotFound());
        mvc.perform(post("/api/employees").contentType("application/json").content("{}")).andExpect(status().isBadRequest());
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk()).andExpect(jsonPath("$.openapi").exists());
    }
}
