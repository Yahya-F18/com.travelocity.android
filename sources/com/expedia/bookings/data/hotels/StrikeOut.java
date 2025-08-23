package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StickyBar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/StrikeOut;", "", "amount", "", "formatted", "", "<init>", "(DLjava/lang/String;)V", "getAmount", "()D", "getFormatted", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StrikeOut {
    private final double amount;

    @NotNull
    private final String formatted;

    public StrikeOut(double d14, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.amount = d14;
        this.formatted = formatted;
    }

    public static /* synthetic */ StrikeOut copy$default(StrikeOut strikeOut, double d14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = strikeOut.amount;
        }
        if ((i14 & 2) != 0) {
            str = strikeOut.formatted;
        }
        return strikeOut.copy(d14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    @NotNull
    public final StrikeOut copy(double amount, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new StrikeOut(amount, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrikeOut)) {
            return false;
        }
        StrikeOut strikeOut = (StrikeOut) other;
        return Double.compare(this.amount, strikeOut.amount) == 0 && Intrinsics.m123810e(this.formatted, strikeOut.formatted);
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getFormatted() {
        return this.formatted;
    }

    public int hashCode() {
        return (Double.hashCode(this.amount) * 31) + this.formatted.hashCode();
    }

    @NotNull
    public String toString() {
        return "StrikeOut(amount=" + this.amount + ", formatted=" + this.formatted + ")";
    }
}
