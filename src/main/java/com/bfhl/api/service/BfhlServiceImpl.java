package com.bfhl.api.service;

import com.bfhl.api.dto.BfhlRequest;
import com.bfhl.api.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String FULL_NAME = "sneha";
    private static final String DOB = "06042005";
    private static final String EMAIL = "snehagaba233@gmail.com";
    private static final String ROLL_NUMBER = "2310992532";

    @Override
    public BfhlResponse processRequest(BfhlRequest request) {
        List<String> data = request.getData();
        if (data == null) {
            data = new ArrayList<>();
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        
        long sum = 0;
        List<Character> allAlphabets = new ArrayList<>();

        for (String item : data) {
            if (item == null || item.isEmpty()) continue;
            
            if (isNumber(item)) {
                try {
                    long num = Long.parseLong(item);
                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                    sum += num;
                } catch (NumberFormatException e) {
                    // Ignore very large numbers
                }
            } else if (isSingleAlphabet(item)) {
                alphabets.add(item.toUpperCase());
                allAlphabets.add(item.charAt(0));
            } else if (isAlphaString(item)) {
                alphabets.add(item.toUpperCase());
                for (char c : item.toCharArray()) {
                    allAlphabets.add(c);
                }
            } else if (isSpecialCharacter(item)) {
                specialCharacters.add(item);
            } 
        }

        String concatString = generateConcatString(allAlphabets);

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(FULL_NAME + "_" + DOB)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(sum))
                .concatString(concatString)
                .build();
    }

    private boolean isNumber(String str) {
        return str.matches("-?\\d+");
    }

    private boolean isSingleAlphabet(String str) {
        return str.length() == 1 && Character.isLetter(str.charAt(0));
    }
    
    private boolean isAlphaString(String str) {
        return str.chars().allMatch(Character::isLetter);
    }

    private boolean isSpecialCharacter(String str) {
        return str.length() == 1 && !Character.isLetterOrDigit(str.charAt(0));
    }

    private String generateConcatString(List<Character> chars) {
        if (chars.isEmpty()) return "";
        StringBuilder reversed = new StringBuilder();
        for (int i = chars.size() - 1; i >= 0; i--) {
            reversed.append(chars.get(i));
        }
        
        StringBuilder result = new StringBuilder();
        boolean isUpper = true;
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (isUpper) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
            isUpper = !isUpper;
        }
        return result.toString();
    }
}
