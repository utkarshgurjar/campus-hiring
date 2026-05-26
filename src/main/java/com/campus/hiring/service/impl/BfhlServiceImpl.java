package com.campus.hiring.service.impl;

import com.campus.hiring.dto.request.BfhlRequest;
import com.campus.hiring.dto.response.BfhlResponse;
import com.campus.hiring.exception.InvalidInputException;
import com.campus.hiring.service.BfhlService;
import com.campus.hiring.util.InputProcessorUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${app.bfhl.user.fullname}")
    private String fullName;

    @Value("${app.bfhl.user.dob}")
    private String dob;

    @Value("${app.bfhl.user.email}")
    private String email;

    @Value("${app.bfhl.user.rollnumber}")
    private String rollNumber;

    @Override
    public BfhlResponse processInput(BfhlRequest request) {
        if (request == null || request.getData() == null) {
            throw new InvalidInputException("Request body or 'data' array must not be null");
        }

        List<String> inputData = request.getData();
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<String> allNumbers = new ArrayList<>();

        for (String item : inputData) {
            if (item == null) {
                throw new InvalidInputException("Input data elements must not be null");
            }
            if (item.trim().isEmpty()) {
                throw new InvalidInputException("Input data elements must not be empty or blank");
            }

            if (InputProcessorUtil.isNumber(item)) {
                allNumbers.add(item);
                if (InputProcessorUtil.isEven(item)) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (InputProcessorUtil.isAlphabet(item)) {
                alphabets.add(item);
            } else {
                specialCharacters.add(item);
            }
        }

        // Generate userId. If full name contains spaces, replace them with underscores.
        // Rule: "user_id format: full_name_ddmmyyyy. Rules: Full name must be lowercase."
        String formattedFullName = fullName.trim().toLowerCase().replace(" ", "_");
        String userId = formattedFullName + "_" + dob.trim();

        // Calculate sum
        String sum = InputProcessorUtil.sumNumbers(allNumbers);

        // Build concat_string from alphabets
        String concatString = InputProcessorUtil.buildConcatString(alphabets);

        // Map alphabets to uppercase in response
        List<String> uppercaseAlphabets = alphabets.stream()
                .map(String::toUpperCase)
                .toList();

        return new BfhlResponse(
                true,
                userId,
                email,
                rollNumber,
                oddNumbers,
                evenNumbers,
                uppercaseAlphabets,
                specialCharacters,
                sum,
                concatString
        );
    }
}
