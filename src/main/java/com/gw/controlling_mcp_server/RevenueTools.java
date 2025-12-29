package com.gw.controlling_mcp_server;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class RevenueTools {

    private final RevenueRepository revenueRepository;

    public RevenueTools(RevenueRepository revenueRepository) {
        this.revenueRepository = revenueRepository;
    }

    @Tool(name = "sumRevenueBetweenTwoDates",
            description = "Returns the sum of revenue between two dates.")
    public BigDecimal sumRevenueBetweenTwoDates(
            @ToolParam(description = "The start date.") LocalDate fromDate,
            @ToolParam(description = "The end date.") LocalDate endDate
    ) {
        return revenueRepository.getSumRevenueBetweenTwoDates(fromDate, endDate);
    }
}
