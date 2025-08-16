package com.example.biometrics.dto;

public class ReportDtos {
	public static class SessionReport {
		public long totalCaptures;
		public double averageBlurScore;
		public long brightCaptures;
		public long darkCaptures;
		public long perfectCaptures;
		public double livenessPassRate;
	}
}
