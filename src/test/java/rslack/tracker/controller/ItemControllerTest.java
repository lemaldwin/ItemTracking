package rslack.tracker.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import rslack.tracker.helper.IntegrationTestHelper;
import rslack.tracker.repository.ItemRepository;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ItemControllerTest extends IntegrationTestHelper {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ItemRepository itemRepository;


    @BeforeEach
    void setup() {
        itemRepository.deleteAll();
    }

    @Test
    void addItem() throws Exception {
        String name = "sample";
        String type = "type";
        BigDecimal price = BigDecimal.valueOf(1.00);
        String requestJson = """
                {
                    "name": "sample",
                    "type": "type",
                    "price": 1.00
                }
                """;

        mockMvc.perform(post("/api/v1/item/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").exists())
                .andExpect(jsonPath("$.data.name").value(name))
                .andExpect(jsonPath("$.data.type").value(type))
                .andExpect(jsonPath("$.data.price").value(price));
    }
}
