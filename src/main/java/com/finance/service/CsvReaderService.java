package com.finance.service;

import com.finance.model.Transaction;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvReaderService {

    public List<Transaction> readFromClasspath(String resourceName) throws IOException {
        ClassPathResource resource = new ClassPathResource(resourceName);
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            return parseLines(reader);
        }
    }

    public List<Transaction> readFromUpload(MultipartFile file) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            return parseLines(reader);
        }
    }

    private List<Transaction> parseLines(BufferedReader reader) throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        String line;
        boolean headerSkipped = false;

        while ((line = reader.readLine()) != null) {
            line = line.replace("\uFEFF", "").trim();
            if (line.startsWith("\"") && line.endsWith("\"")) {
                line = line.substring(1, line.length() - 1);
            }
            if (line.isEmpty()) {
                continue;
            }
            if (!headerSkipped) {
                if (line.toLowerCase().contains("date") && line.toLowerCase().contains("category")) {
                    headerSkipped = true;
                    continue;
                }
                headerSkipped = true;
            }

            String[] parts = line.split(",");
            if (parts.length != 3) {
                continue;
            }

            try {
                LocalDate date = LocalDate.parse(parts[0].trim());
                String category = parts[1].trim();
                double amount = Double.parseDouble(parts[2].trim());
                transactions.add(new Transaction(date, category, amount));
            } catch (Exception e) {
                // skip malformed lines
            }
        }
        return transactions;
    }
}
