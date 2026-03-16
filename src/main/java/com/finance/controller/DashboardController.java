package com.finance.controller;

import com.finance.model.FinancialSummary;
import com.finance.model.Transaction;
import com.finance.service.CsvReaderService;
import com.finance.service.FinancialAnalyticsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
public class DashboardController {

    private final CsvReaderService csvReaderService;
    private final FinancialAnalyticsService analyticsService;

    public DashboardController(CsvReaderService csvReaderService,
                               FinancialAnalyticsService analyticsService) {
        this.csvReaderService = csvReaderService;
        this.analyticsService = analyticsService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        try {
            List<Transaction> transactions = csvReaderService.readFromClasspath("Example1.csv");
            FinancialSummary summary = analyticsService.analyze(transactions);
            model.addAttribute("summary", summary);
            model.addAttribute("dataSource", "Example1.csv (default)");
        } catch (IOException e) {
            model.addAttribute("error", "Failed to load default CSV: " + e.getMessage());
        }
        return "dashboard";
    }

    @PostMapping("/upload")
    public String uploadCsv(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Please select a CSV file to upload.");
            return "dashboard";
        }
        try {
            List<Transaction> transactions = csvReaderService.readFromUpload(file);
            if (transactions.isEmpty()) {
                model.addAttribute("error", "No valid transactions found in the uploaded file.");
                return "dashboard";
            }
            FinancialSummary summary = analyticsService.analyze(transactions);
            model.addAttribute("summary", summary);
            model.addAttribute("dataSource", file.getOriginalFilename());
        } catch (IOException e) {
            model.addAttribute("error", "Failed to read uploaded file: " + e.getMessage());
        }
        return "dashboard";
    }
}
