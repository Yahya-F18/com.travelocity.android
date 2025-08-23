package com.expedia.bookings.data.multiitem;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellationPolicy.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/CancellationPolicy;", "", "freeCancellationAvailable", "", "freeCancellationDateTimeInfo", "Lcom/expedia/bookings/data/multiitem/Time;", "<init>", "(ZLcom/expedia/bookings/data/multiitem/Time;)V", "getFreeCancellationAvailable", "()Z", "getFreeCancellationDateTimeInfo", "()Lcom/expedia/bookings/data/multiitem/Time;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CancellationPolicy {
    private final boolean freeCancellationAvailable;
    private final Time freeCancellationDateTimeInfo;

    public CancellationPolicy(boolean z14, Time time) {
        this.freeCancellationAvailable = z14;
        this.freeCancellationDateTimeInfo = time;
    }

    public static /* synthetic */ CancellationPolicy copy$default(CancellationPolicy cancellationPolicy, boolean z14, Time time, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = cancellationPolicy.freeCancellationAvailable;
        }
        if ((i14 & 2) != 0) {
            time = cancellationPolicy.freeCancellationDateTimeInfo;
        }
        return cancellationPolicy.copy(z14, time);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getFreeCancellationAvailable() {
        return this.freeCancellationAvailable;
    }

    /* renamed from: component2, reason: from getter */
    public final Time getFreeCancellationDateTimeInfo() {
        return this.freeCancellationDateTimeInfo;
    }

    @NotNull
    public final CancellationPolicy copy(boolean freeCancellationAvailable, Time freeCancellationDateTimeInfo) {
        return new CancellationPolicy(freeCancellationAvailable, freeCancellationDateTimeInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancellationPolicy)) {
            return false;
        }
        CancellationPolicy cancellationPolicy = (CancellationPolicy) other;
        return this.freeCancellationAvailable == cancellationPolicy.freeCancellationAvailable && Intrinsics.m123810e(this.freeCancellationDateTimeInfo, cancellationPolicy.freeCancellationDateTimeInfo);
    }

    public final boolean getFreeCancellationAvailable() {
        return this.freeCancellationAvailable;
    }

    public final Time getFreeCancellationDateTimeInfo() {
        return this.freeCancellationDateTimeInfo;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.freeCancellationAvailable) * 31;
        Time time = this.freeCancellationDateTimeInfo;
        return iHashCode + (time == null ? 0 : time.hashCode());
    }

    @NotNull
    public String toString() {
        return "CancellationPolicy(freeCancellationAvailable=" + this.freeCancellationAvailable + ", freeCancellationDateTimeInfo=" + this.freeCancellationDateTimeInfo + ")";
    }
}
