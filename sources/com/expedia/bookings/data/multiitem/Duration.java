package com.expedia.bookings.data.multiitem;

import com.expedia.creditcard.utils.CreditCardTimerFormatter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Duration.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/Duration;", "", CreditCardTimerFormatter.MINUTES_KEY, "", "hours", "<init>", "(II)V", "getMinutes", "()I", "getHours", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Duration {
    private final int hours;
    private final int minutes;

    public Duration(int i14, int i15) {
        this.minutes = i14;
        this.hours = i15;
    }

    public static /* synthetic */ Duration copy$default(Duration duration, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = duration.minutes;
        }
        if ((i16 & 2) != 0) {
            i15 = duration.hours;
        }
        return duration.copy(i14, i15);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMinutes() {
        return this.minutes;
    }

    /* renamed from: component2, reason: from getter */
    public final int getHours() {
        return this.hours;
    }

    @NotNull
    public final Duration copy(int minutes, int hours) {
        return new Duration(minutes, hours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) other;
        return this.minutes == duration.minutes && this.hours == duration.hours;
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public int hashCode() {
        return (Integer.hashCode(this.minutes) * 31) + Integer.hashCode(this.hours);
    }

    @NotNull
    public String toString() {
        return "Duration(minutes=" + this.minutes + ", hours=" + this.hours + ")";
    }
}
