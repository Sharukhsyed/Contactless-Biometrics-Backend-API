package com.example.biometrics.controller;

import com.example.biometrics.dto.ReportDtos;
import com.example.biometrics.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/reports")
public class ReportController {

	private final ReportService reportService;

	public ReportController(ReportService reportService) {
		this.reportService = reportService;
	}

	@GetMapping("/session/{sessionId}")
	public ReportDtos.SessionReport sessionReport(@PathVariable("sessionId") UUID sId) {
		return reportService.sessionReport(sId);
	}
}
