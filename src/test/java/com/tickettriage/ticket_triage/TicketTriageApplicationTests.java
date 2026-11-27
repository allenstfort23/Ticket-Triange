package com.tickettriage.ticket_triage;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Import(TestDatabaseConfiguration.class)
class TicketTriageApplicationTests {

	@Autowired
	private TicketService ticketService;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void contextLoads() {
	}

	@Test
	void duplicateSubmissionKeepsOneOriginalTicket() {
		TicketRequest first = new TicketRequest("test-duplicate-1", "Original subject", "Original body");
		TicketRequest repeat = new TicketRequest("test-duplicate-1", "Change subject", "Change body");

		ticketService.submit(first);
		ticketService.submit(repeat);

		Long count = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM tickets WHERE external_id = ?",
				Long.class, "test-duplicate-1"
		);

		assertEquals(1L, count);


		String subject = jdbcTemplate.queryForObject(
				"SELECT subject FROM tickets WHERE external_id = ?",
				String.class, "test-duplicate-1"
		);

		assertEquals("Original subject", subject);
	}

}
