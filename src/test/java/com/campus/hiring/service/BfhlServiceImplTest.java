package com.campus.hiring.service;

import com.campus.hiring.dto.request.BfhlRequest;
import com.campus.hiring.dto.response.BfhlResponse;
import com.campus.hiring.exception.InvalidInputException;
import com.campus.hiring.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl bfhlService;

    @BeforeEach
    void setUp() {
        bfhlService = new BfhlServiceImpl();
        // Inject configuration property values normally set by @Value in Spring Context
        ReflectionTestUtils.setField(bfhlService, "fullName", "utkarsh_pratap_singh_gurjar");
        ReflectionTestUtils.setField(bfhlService, "dob", "07072002");
        ReflectionTestUtils.setField(bfhlService, "email", "utkarshpratap231041@acropolis.in");
        ReflectionTestUtils.setField(bfhlService, "rollNumber", "0827CI231142");
    }

    @Test
    void testProcessInput_MixedInput() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BfhlResponse response = bfhlService.processInput(request);

        assertTrue(response.isSuccess());
        assertEquals("utkarsh_pratap_singh_gurjar_07072002", response.getUserId());
        assertEquals("utkarshpratap231041@acropolis.in", response.getEmail());
        assertEquals("0827CI231142", response.getRollNumber());

        // Numbers: 1, 334, 4 -> Odd: 1, Even: 334, 4
        assertEquals(List.of("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());

        // Alphabets: a, R -> uppercase: A, R
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());

        // Special: $
        assertEquals(List.of("$"), response.getSpecialCharacters());

        // Sum: 1 + 334 + 4 = 339
        assertEquals("339", response.getSum());

        // Concat: aR -> reversed: Ra -> alt-caps starting with upper: Ra
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    void testProcessInput_EmptyInput() {
        BfhlRequest request = new BfhlRequest(Collections.emptyList());
        BfhlResponse response = bfhlService.processInput(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    void testProcessInput_OnlyNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("2", "11", "98"));
        BfhlResponse response = bfhlService.processInput(request);

        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("2", "98"), response.getEvenNumbers());
        assertEquals(List.of("11"), response.getOddNumbers());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("111", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    void testProcessInput_OnlyAlphabets() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("A", "ABCD", "DOE"));
        BfhlResponse response = bfhlService.processInput(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getOddNumbers().isEmpty());
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    @Test
    void testProcessInput_OnlySpecialCharacters() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("@", "#", "$", "*"));
        BfhlResponse response = bfhlService.processInput(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals(Arrays.asList("@", "#", "$", "*"), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    void testProcessInput_NullRequest() {
        assertThrows(InvalidInputException.class, () -> bfhlService.processInput(null));
    }

    @Test
    void testProcessInput_NullData() {
        BfhlRequest request = new BfhlRequest(null);
        assertThrows(InvalidInputException.class, () -> bfhlService.processInput(request));
    }

    @Test
    void testProcessInput_NullElements() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", null, "3"));
        assertThrows(InvalidInputException.class, () -> bfhlService.processInput(request));
    }

    @Test
    void testProcessInput_BlankElements() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "  ", "3"));
        assertThrows(InvalidInputException.class, () -> bfhlService.processInput(request));
    }
}
