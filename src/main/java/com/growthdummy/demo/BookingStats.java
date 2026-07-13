package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class BookingStats {

    private BookingStats() {
    }

    public static int count(List<Booking> items) {
        return items == null ? 0 : items.size();
    }
}
