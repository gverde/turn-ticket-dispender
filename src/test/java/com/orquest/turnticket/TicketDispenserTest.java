package com.orquest.turnticket;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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
            // Given
            TicketDispenser dispenserA = new TicketDispenser();
            TicketDispenser dispenserB = new TicketDispenser();

            // When
            TurnTicket ticketA = dispenserA.getTurnTicket();
            TurnTicket ticketB = dispenserB.getTurnTicket();

            // Then
            assertNotEquals(ticketA.getTurnNumber(), ticketB.getTurnNumber());
        }

        @Test
        void should_keep_consistent_order_when_alternating_dispensers() {
            // Given
            TicketDispenser dispenserA = new TicketDispenser();
            TicketDispenser dispenserB = new TicketDispenser();

            // When
            TurnTicket first  = dispenserA.getTurnTicket();
            TurnTicket second = dispenserB.getTurnTicket();
            TurnTicket third  = dispenserA.getTurnTicket();
            TurnTicket fourth = dispenserB.getTurnTicket();

            // Then
            assertTrue(first.getTurnNumber() < second.getTurnNumber());
            assertTrue(second.getTurnNumber() < third.getTurnNumber());
            assertTrue(third.getTurnNumber() < fourth.getTurnNumber());
        }
    }

    @Nested
    class Concurrency {

        @Test
        void should_never_issue_the_same_turn_number_under_concurrent_requests() throws Exception {
            // Given
            int threadCount = 10;
            int ticketsPerThread = 100;
            TicketDispenser dispenser = new TicketDispenser();
            Set<Integer> turnNumbers = ConcurrentHashMap.newKeySet();
            ExecutorService executor = Executors.newFixedThreadPool(threadCount);

            // When
            List<Future<?>> futures = new ArrayList<>();
            for (int i = 0; i < threadCount; i++) {
                futures.add(executor.submit(() -> {
                    for (int j = 0; j < ticketsPerThread; j++) {
                        turnNumbers.add(dispenser.getTurnTicket().getTurnNumber());
                    }
                }));
            }
            for (Future<?> future : futures) {
                future.get();
            }
            executor.shutdown();

            // Then: 10 threads x 100 tickets = 1000 total turns issued.
            // If there are no duplicates, the Set will contain exactly 1000 unique turn numbers.
            assertEquals(threadCount * ticketsPerThread, turnNumbers.size());
        }
    }
}
