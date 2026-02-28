package com.example.portfolio.controller;

import com.example.portfolio.entity.Portfolio;
import com.example.portfolio.service.PortfolioService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin("*")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    // 1️⃣ Upload CSV
    @PostMapping("/upload")
    public String uploadCSV(@RequestParam("file") MultipartFile file) {

        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(file.getInputStream()))) {

            String line;
            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 5) {

                    Portfolio p = new Portfolio();

                    p.setStockName(data[1].trim());
                    p.setQuantity(Integer.parseInt(data[2].trim()));
                    p.setBuyPrice(Double.parseDouble(data[3].trim()));
                    p.setCurrentPrice(Double.parseDouble(data[4].trim()));

                    service.save(p);
                }
            }

            return "File Uploaded Successfully!";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    // 2️⃣ Get All Records
    @GetMapping
    public List<Portfolio> getAll() {
        return service.getAll();
    }

    // 3️⃣ Get Summary
    @GetMapping("/summary")
    public Map<String, Double> getSummary() {

        List<Portfolio> list = service.getAll();

        double totalInvested = 0;
        double totalCurrent = 0;

        for (Portfolio p : list) {
            totalInvested += p.getQuantity() * p.getBuyPrice();
            totalCurrent += p.getQuantity() * p.getCurrentPrice();
        }

        double totalReturn = totalCurrent - totalInvested;
        double returnPercentage =
                totalInvested == 0 ? 0 : (totalReturn / totalInvested) * 100;

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalInvested", totalInvested);
        summary.put("totalCurrentValue", totalCurrent);
        summary.put("totalReturn", totalReturn);
        summary.put("returnPercentage", returnPercentage);

        return summary;
    }

    // 4️⃣ Get By ID
    @GetMapping("/{id}")
    public Portfolio getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // 5️⃣ Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}