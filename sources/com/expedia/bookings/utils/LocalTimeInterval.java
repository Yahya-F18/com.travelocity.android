package com.expedia.bookings.utils;

import com.expedia.bookings.extensions.JodaExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalTime;

/* compiled from: LocalTimeInterval.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/utils/LocalTimeInterval;", "", "startTime", "Lorg/joda/time/LocalTime;", "endTime", "<init>", "(Lorg/joda/time/LocalTime;Lorg/joda/time/LocalTime;)V", "getStartTime", "()Lorg/joda/time/LocalTime;", "getEndTime", "contains", "", "time", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LocalTimeInterval {
    public static final int $stable = 8;

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final LocalTime startTime;

    public LocalTimeInterval(@NotNull LocalTime startTime, @NotNull LocalTime endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public static /* synthetic */ LocalTimeInterval copy$default(LocalTimeInterval localTimeInterval, LocalTime localTime, LocalTime localTime2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localTime = localTimeInterval.startTime;
        }
        if ((i14 & 2) != 0) {
            localTime2 = localTimeInterval.endTime;
        }
        return localTimeInterval.copy(localTime, localTime2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    public final boolean contains(@NotNull LocalTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        return JodaExtensionsKt.isAfterOrEqual(time, this.startTime) && JodaExtensionsKt.isBeforeOrEqual(time, this.endTime);
    }

    @NotNull
    public final LocalTimeInterval copy(@NotNull LocalTime startTime, @NotNull LocalTime endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new LocalTimeInterval(startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalTimeInterval)) {
            return false;
        }
        LocalTimeInterval localTimeInterval = (LocalTimeInterval) other;
        return Intrinsics.m123810e(this.startTime, localTimeInterval.startTime) && Intrinsics.m123810e(this.endTime, localTimeInterval.endTime);
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (this.startTime.hashCode() * 31) + this.endTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocalTimeInterval(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
