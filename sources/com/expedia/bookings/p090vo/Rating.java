package com.expedia.bookings.p090vo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Rating.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/vo/Rating;", "", "raw", "", "formatted", "", "<init>", "(DLjava/lang/String;)V", "getRaw", "()D", "getFormatted", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Rating {
    public static final int $stable = 0;

    @NotNull
    private final String formatted;
    private final double raw;

    public Rating(double d14, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.raw = d14;
        this.formatted = formatted;
    }

    public static /* synthetic */ Rating copy$default(Rating rating, double d14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = rating.raw;
        }
        if ((i14 & 2) != 0) {
            str = rating.formatted;
        }
        return rating.copy(d14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final double getRaw() {
        return this.raw;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    @NotNull
    public final Rating copy(double raw, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new Rating(raw, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rating)) {
            return false;
        }
        Rating rating = (Rating) other;
        return Double.compare(this.raw, rating.raw) == 0 && Intrinsics.m123810e(this.formatted, rating.formatted);
    }

    @NotNull
    public final String getFormatted() {
        return this.formatted;
    }

    public final double getRaw() {
        return this.raw;
    }

    public int hashCode() {
        return (Double.hashCode(this.raw) * 31) + this.formatted.hashCode();
    }

    @NotNull
    public String toString() {
        return "Rating(raw=" + this.raw + ", formatted=" + this.formatted + ")";
    }
}
