package com.expedia.bookings.data.multiitem;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellationPolicy.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/Time;", "", "raw", "", "epochSeconds", "", "timeZon", "localizedShortDate", "localizedMediumDate", "localizedFullDate", "localizedLongDate", "localizedShortTime", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "getEpochSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimeZon", "getLocalizedShortDate", "getLocalizedMediumDate", "getLocalizedFullDate", "getLocalizedLongDate", "getLocalizedShortTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/multiitem/Time;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Time {
    private final Long epochSeconds;
    private final String localizedFullDate;
    private final String localizedLongDate;
    private final String localizedMediumDate;
    private final String localizedShortDate;
    private final String localizedShortTime;
    private final String raw;
    private final String timeZon;

    public Time(String str, Long l14, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.raw = str;
        this.epochSeconds = l14;
        this.timeZon = str2;
        this.localizedShortDate = str3;
        this.localizedMediumDate = str4;
        this.localizedFullDate = str5;
        this.localizedLongDate = str6;
        this.localizedShortTime = str7;
    }

    public static /* synthetic */ Time copy$default(Time time, String str, Long l14, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = time.raw;
        }
        if ((i14 & 2) != 0) {
            l14 = time.epochSeconds;
        }
        if ((i14 & 4) != 0) {
            str2 = time.timeZon;
        }
        if ((i14 & 8) != 0) {
            str3 = time.localizedShortDate;
        }
        if ((i14 & 16) != 0) {
            str4 = time.localizedMediumDate;
        }
        if ((i14 & 32) != 0) {
            str5 = time.localizedFullDate;
        }
        if ((i14 & 64) != 0) {
            str6 = time.localizedLongDate;
        }
        if ((i14 & 128) != 0) {
            str7 = time.localizedShortTime;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return time.copy(str, l14, str2, str3, str10, str11, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getEpochSeconds() {
        return this.epochSeconds;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTimeZon() {
        return this.timeZon;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLocalizedShortDate() {
        return this.localizedShortDate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLocalizedMediumDate() {
        return this.localizedMediumDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLocalizedFullDate() {
        return this.localizedFullDate;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLocalizedLongDate() {
        return this.localizedLongDate;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLocalizedShortTime() {
        return this.localizedShortTime;
    }

    @NotNull
    public final Time copy(String raw, Long epochSeconds, String timeZon, String localizedShortDate, String localizedMediumDate, String localizedFullDate, String localizedLongDate, String localizedShortTime) {
        return new Time(raw, epochSeconds, timeZon, localizedShortDate, localizedMediumDate, localizedFullDate, localizedLongDate, localizedShortTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Time)) {
            return false;
        }
        Time time = (Time) other;
        return Intrinsics.m123810e(this.raw, time.raw) && Intrinsics.m123810e(this.epochSeconds, time.epochSeconds) && Intrinsics.m123810e(this.timeZon, time.timeZon) && Intrinsics.m123810e(this.localizedShortDate, time.localizedShortDate) && Intrinsics.m123810e(this.localizedMediumDate, time.localizedMediumDate) && Intrinsics.m123810e(this.localizedFullDate, time.localizedFullDate) && Intrinsics.m123810e(this.localizedLongDate, time.localizedLongDate) && Intrinsics.m123810e(this.localizedShortTime, time.localizedShortTime);
    }

    public final Long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final String getLocalizedFullDate() {
        return this.localizedFullDate;
    }

    public final String getLocalizedLongDate() {
        return this.localizedLongDate;
    }

    public final String getLocalizedMediumDate() {
        return this.localizedMediumDate;
    }

    public final String getLocalizedShortDate() {
        return this.localizedShortDate;
    }

    public final String getLocalizedShortTime() {
        return this.localizedShortTime;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final String getTimeZon() {
        return this.timeZon;
    }

    public int hashCode() {
        String str = this.raw;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l14 = this.epochSeconds;
        int iHashCode2 = (iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31;
        String str2 = this.timeZon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.localizedShortDate;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.localizedMediumDate;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.localizedFullDate;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.localizedLongDate;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.localizedShortTime;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Time(raw=" + this.raw + ", epochSeconds=" + this.epochSeconds + ", timeZon=" + this.timeZon + ", localizedShortDate=" + this.localizedShortDate + ", localizedMediumDate=" + this.localizedMediumDate + ", localizedFullDate=" + this.localizedFullDate + ", localizedLongDate=" + this.localizedLongDate + ", localizedShortTime=" + this.localizedShortTime + ")";
    }
}
