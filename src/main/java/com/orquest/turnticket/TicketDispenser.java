package com.orquest.turnticket;

import java.util.concurrent.atomic.AtomicInteger;

public class TicketDispenser {

    private static final AtomicInteger counter = new AtomicInteger(0);

    public TurnTicket getTurnTicket() {
        return new TurnTicket(counter.incrementAndGet());
    }
}
