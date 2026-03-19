package com.orquest.turnticket;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketDispenserTest {

    @Nested
    class BasicBehavior {

        @Test
        void should_return_a_ticket() {
            // Given
            TicketDispenser dispenser = new TicketDispenser();

            // When
            TurnTicket ticket = dispenser.getTurnTicket();

            // Then
            assertNotNull(ticket);
        }

        @Test
        void should_start_from_a_known_turn_number() {
            // Given
            TicketDispenser dispenser = new TicketDispenser();

            // When
            TurnTicket ticket = dispenser.getTurnTicket();

            // Then
            assertEquals(1, ticket.getTurnNumber());
        }

        @Test
        void should_increment_turn_number_on_each_ticket() {
            // Given
            TicketDispenser dispenser = new TicketDispenser();

            // When
            TurnTicket first = dispenser.getTurnTicket();
            TurnTicket second = dispenser.getTurnTicket();
            TurnTicket third = dispenser.getTurnTicket();

            // Then
            assertTrue(first.getTurnNumber() < second.getTurnNumber());
            assertTrue(second.getTurnNumber() < third.getTurnNumber());
        }
    }

    @Nested
    class MultipleDispensers {

        @Test
        void should_not_issue_the_same_turn_number_from_two_dispensers() {
            throw new UnsupportedOperationException("Not implemented yet");
        }

        @Test
        void should_keep_consistent_order_when_alternating_dispensers() {
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }

    @Nested
    class Concurrency {

        @Test
        void should_never_issue_the_same_turn_number_under_concurrent_requests() {
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }
}
