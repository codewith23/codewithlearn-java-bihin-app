package com.example.bihin.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

@Service
public class TodayService {

	private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy/MM/dd");

	private final Clock clock;

	// Spring が Clock の Bean を渡してくれる（自分で new しない）
	public TodayService(Clock clock) {
		this.clock = clock;
	}

	public LocalDate today() {
		return LocalDate.now(clock);
	}

	public String todayText() {
		return today().format(FORMAT);
	}

}
