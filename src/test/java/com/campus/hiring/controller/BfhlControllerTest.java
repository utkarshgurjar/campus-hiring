package com.campus.hiring.controller;

import com.campus.hiring.dto.request.BfhlRequest;
import com.campus.hiring.dto.response.BfhlResponse;
import com.campus.hiring.exception.InvalidInputException;
import com.campus.hiring.service.BfhlService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BfhlController.class)
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BfhlService bfhlService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetOperationCode() throws Exception {
        mockMvc.perform(get("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation_code").value(1));
    }

    @Test
    void testProcessArray_Success() throws Exception {
        BfhlResponse response = new BfhlResponse(
                true,
                "utkarsh_pratap_singh_gurjar_07072002",
                "utkarshpratap231041@acropolis.in",
                "0827CI231142",
                Collections.singletonList("1"),
                Arrays.asList("334", "4"),
                Arrays.asList("A", "R"),
                Collections.singletonList("$"),
                "339",
                "Ra"
        );

        when(bfhlService.processInput(any(BfhlRequest.class))).thenReturn(response);

        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "1", "334", "4", "R", "$"));

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.user_id").value("utkarsh_pratap_singh_gurjar_07072002"))
                .andExpect(jsonPath("$.email").value("utkarshpratap231041@acropolis.in"))
                .andExpect(jsonPath("$.roll_number").value("0827CI231142"))
                .andExpect(jsonPath("$.odd_numbers[0]").value("1"))
                .andExpect(jsonPath("$.even_numbers[0]").value("334"))
                .andExpect(jsonPath("$.even_numbers[1]").value("4"))
                .andExpect(jsonPath("$.alphabets[0]").value("A"))
                .andExpect(jsonPath("$.alphabets[1]").value("R"))
                .andExpect(jsonPath("$.special_characters[0]").value("$"))
                .andExpect(jsonPath("$.sum").value("339"))
                .andExpect(jsonPath("$.concat_string").value("Ra"));
    }

    @Test
    void testProcessArray_ValidationError_NullData() throws Exception {
        BfhlRequest request = new BfhlRequest(null);

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false))
                .andExpect(jsonPath("$.error_message").value(org.hamcrest.Matchers.containsString("Validation Failed")));
    }

    @Test
    void testProcessArray_ServiceException() throws Exception {
        when(bfhlService.processInput(any(BfhlRequest.class)))
                .thenThrow(new InvalidInputException("Input data elements must not be null"));

        BfhlRequest request = new BfhlRequest(Arrays.asList("a", null));

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false))
                .andExpect(jsonPath("$.error_message").value("Input data elements must not be null"));
    }

    @Test
    void testProcessArray_MalformedJson() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid-json}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false))
                .andExpect(jsonPath("$.error_message").value("Malformed JSON request body"));
    }
}
