package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jb\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "", "epochSeconds", "", "timeZoneOffsetSeconds", "", "localizedFullDate", "", "localizedShortTime", "localizedMediumDate", "raw", "localizedShortDate", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEpochSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimeZoneOffsetSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLocalizedFullDate", "()Ljava/lang/String;", "getLocalizedShortTime", "getLocalizedMediumDate", "getRaw", "getLocalizedShortDate", "getDateTime", "Lorg/joda/time/DateTime;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinTime {
    private final Long epochSeconds;
    private final String localizedFullDate;
    private final String localizedMediumDate;
    private final String localizedShortDate;
    private final String localizedShortTime;
    private final String raw;
    private final Integer timeZoneOffsetSeconds;

    public ItinTime(Long l14, Integer num, String str, String str2, String str3, String str4, String str5) {
        this.epochSeconds = l14;
        this.timeZoneOffsetSeconds = num;
        this.localizedFullDate = str;
        this.localizedShortTime = str2;
        this.localizedMediumDate = str3;
        this.raw = str4;
        this.localizedShortDate = str5;
    }

    public static /* synthetic */ ItinTime copy$default(ItinTime itinTime, Long l14, Integer num, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            l14 = itinTime.epochSeconds;
        }
        if ((i14 & 2) != 0) {
            num = itinTime.timeZoneOffsetSeconds;
        }
        if ((i14 & 4) != 0) {
            str = itinTime.localizedFullDate;
        }
        if ((i14 & 8) != 0) {
            str2 = itinTime.localizedShortTime;
        }
        if ((i14 & 16) != 0) {
            str3 = itinTime.localizedMediumDate;
        }
        if ((i14 & 32) != 0) {
            str4 = itinTime.raw;
        }
        if ((i14 & 64) != 0) {
            str5 = itinTime.localizedShortDate;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str;
        return itinTime.copy(l14, num, str9, str2, str8, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getEpochSeconds() {
        return this.epochSeconds;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getTimeZoneOffsetSeconds() {
        return this.timeZoneOffsetSeconds;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLocalizedFullDate() {
        return this.localizedFullDate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLocalizedShortTime() {
        return this.localizedShortTime;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLocalizedMediumDate() {
        return this.localizedMediumDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLocalizedShortDate() {
        return this.localizedShortDate;
    }

    @NotNull
    public final ItinTime copy(Long epochSeconds, Integer timeZoneOffsetSeconds, String localizedFullDate, String localizedShortTime, String localizedMediumDate, String raw, String localizedShortDate) {
        return new ItinTime(epochSeconds, timeZoneOffsetSeconds, localizedFullDate, localizedShortTime, localizedMediumDate, raw, localizedShortDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinTime)) {
            return false;
        }
        ItinTime itinTime = (ItinTime) other;
        return Intrinsics.m123810e(this.epochSeconds, itinTime.epochSeconds) && Intrinsics.m123810e(this.timeZoneOffsetSeconds, itinTime.timeZoneOffsetSeconds) && Intrinsics.m123810e(this.localizedFullDate, itinTime.localizedFullDate) && Intrinsics.m123810e(this.localizedShortTime, itinTime.localizedShortTime) && Intrinsics.m123810e(this.localizedMediumDate, itinTime.localizedMediumDate) && Intrinsics.m123810e(this.raw, itinTime.raw) && Intrinsics.m123810e(this.localizedShortDate, itinTime.localizedShortDate);
    }

    public final DateTime getDateTime() {
        String str = this.raw;
        if (str != null) {
            return DateTime.parse(str);
        }
        return null;
    }

    public final Long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final String getLocalizedFullDate() {
        return this.localizedFullDate;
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

    public final Integer getTimeZoneOffsetSeconds() {
        return this.timeZoneOffsetSeconds;
    }

    public int hashCode() {
        Long l14 = this.epochSeconds;
        int iHashCode = (l14 == null ? 0 : l14.hashCode()) * 31;
        Integer num = this.timeZoneOffsetSeconds;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.localizedFullDate;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.localizedShortTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.localizedMediumDate;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.raw;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.localizedShortDate;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinTime(epochSeconds=" + this.epochSeconds + ", timeZoneOffsetSeconds=" + this.timeZoneOffsetSeconds + ", localizedFullDate=" + this.localizedFullDate + ", localizedShortTime=" + this.localizedShortTime + ", localizedMediumDate=" + this.localizedMediumDate + ", raw=" + this.raw + ", localizedShortDate=" + this.localizedShortDate + ")";
    }
}
