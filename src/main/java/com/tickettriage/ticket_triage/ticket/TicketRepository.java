package com.tickettriage.ticket_triage.ticket;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Transactional
    @Modifying
    @Query(value = """
        INSERT INTO tickets (external_id, subject, body)
        VALUES (:externalId, :subject, :body)
        ON CONFLICT ON CONSTRAINT uq_tickets_external_id DO NOTHING
        """, nativeQuery = true)
    int insertIfAbsent(
            @Param("externalId") String externalId,
            @Param("subject") String subject,
            @Param("body") String body
    );
}