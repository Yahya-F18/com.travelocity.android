package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Time.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJn\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\fHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Time;", "", "raw", "", "localized", "localizedShortDate", "localizedMediumDate", "localizedFullDate", "localizedLongDate", "epochSeconds", "", "timeZoneOffsetSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)V", "getRaw", "()Ljava/lang/String;", "getLocalized", "getLocalizedShortDate", "getLocalizedMediumDate", "getLocalizedFullDate", "getLocalizedLongDate", "getEpochSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimeZoneOffsetSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/expedia/bookings/itin/tripstore/data/Time;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Time {
    private final Long epochSeconds;
    private final String localized;
    private final String localizedFullDate;
    private final String localizedLongDate;
    private final String localizedMediumDate;
    private final String localizedShortDate;
    private final String raw;
    private final Integer timeZoneOffsetSeconds;

    public Time(String str, String str2, String str3, String str4, String str5, String str6, Long l14, Integer num) {
        this.raw = str;
        this.localized = str2;
        this.localizedShortDate = str3;
        this.localizedMediumDate = str4;
        this.localizedFullDate = str5;
        this.localizedLongDate = str6;
        this.epochSeconds = l14;
        this.timeZoneOffsetSeconds = num;
    }

    public static /* synthetic */ Time copy$default(Time time, String str, String str2, String str3, String str4, String str5, String str6, Long l14, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = time.raw;
        }
        if ((i14 & 2) != 0) {
            str2 = time.localized;
        }
        if ((i14 & 4) != 0) {
            str3 = time.localizedShortDate;
        }
        if ((i14 & 8) != 0) {
            str4 = time.localizedMediumDate;
        }
        if ((i14 & 16) != 0) {
            str5 = time.localizedFullDate;
        }
        if ((i14 & 32) != 0) {
            str6 = time.localizedLongDate;
        }
        if ((i14 & 64) != 0) {
            l14 = time.epochSeconds;
        }
        if ((i14 & 128) != 0) {
            num = time.timeZoneOffsetSeconds;
        }
        Long l15 = l14;
        Integer num2 = num;
        String str7 = str5;
        String str8 = str6;
        return time.copy(str, str2, str3, str4, str7, str8, l15, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLocalized() {
        return this.localized;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocalizedShortDate() {
        return this.localizedShortDate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLocalizedMediumDate() {
        return this.localizedMediumDate;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLocalizedFullDate() {
        return this.localizedFullDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLocalizedLongDate() {
        return this.localizedLongDate;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getEpochSeconds() {
        return this.epochSeconds;
    }

    /* renamed from: component8, reason: from getter */
    public final Integer getTimeZoneOffsetSeconds() {
        return this.timeZoneOffsetSeconds;
    }

    @NotNull
    public final Time copy(String raw, String localized, String localizedShortDate, String localizedMediumDate, String localizedFullDate, String localizedLongDate, Long epochSeconds, Integer timeZoneOffsetSeconds) {
        return new Time(raw, localized, localizedShortDate, localizedMediumDate, localizedFullDate, localizedLongDate, epochSeconds, timeZoneOffsetSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Time)) {
            return false;
        }
        Time time = (Time) other;
        return Intrinsics.m123810e(this.raw, time.raw) && Intrinsics.m123810e(this.localized, time.localized) && Intrinsics.m123810e(this.localizedShortDate, time.localizedShortDate) && Intrinsics.m123810e(this.localizedMediumDate, time.localizedMediumDate) && Intrinsics.m123810e(this.localizedFullDate, time.localizedFullDate) && Intrinsics.m123810e(this.localizedLongDate, time.localizedLongDate) && Intrinsics.m123810e(this.epochSeconds, time.epochSeconds) && Intrinsics.m123810e(this.timeZoneOffsetSeconds, time.timeZoneOffsetSeconds);
    }

    public final Long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final String getLocalized() {
        return this.localized;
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

    public final String getRaw() {
        return this.raw;
    }

    public final Integer getTimeZoneOffsetSeconds() {
        return this.timeZoneOffsetSeconds;
    }

    public int hashCode() {
        String str = this.raw;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.localized;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.localizedShortDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.localizedMediumDate;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.localizedFullDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.localizedLongDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l14 = this.epochSeconds;
        int iHashCode7 = (iHashCode6 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Integer num = this.timeZoneOffsetSeconds;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Time(raw=" + this.raw + ", localized=" + this.localized + ", localizedShortDate=" + this.localizedShortDate + ", localizedMediumDate=" + this.localizedMediumDate + ", localizedFullDate=" + this.localizedFullDate + ", localizedLongDate=" + this.localizedLongDate + ", epochSeconds=" + this.epochSeconds + ", timeZoneOffsetSeconds=" + this.timeZoneOffsetSeconds + ")";
    }
}
