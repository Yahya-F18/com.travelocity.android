package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationRules;", "", "isFreeCancellable", "", "freeCancellationUntilTime", "Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationUntilTime;", "freeCancellationText", "", "<init>", "(Ljava/lang/Boolean;Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationUntilTime;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFreeCancellationUntilTime", "()Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationUntilTime;", "getFreeCancellationText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationUntilTime;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationRules;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FreeCancellationRules {
    private final String freeCancellationText;
    private final FreeCancellationUntilTime freeCancellationUntilTime;
    private final Boolean isFreeCancellable;

    public FreeCancellationRules(Boolean bool, FreeCancellationUntilTime freeCancellationUntilTime, String str) {
        this.isFreeCancellable = bool;
        this.freeCancellationUntilTime = freeCancellationUntilTime;
        this.freeCancellationText = str;
    }

    public static /* synthetic */ FreeCancellationRules copy$default(FreeCancellationRules freeCancellationRules, Boolean bool, FreeCancellationUntilTime freeCancellationUntilTime, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = freeCancellationRules.isFreeCancellable;
        }
        if ((i14 & 2) != 0) {
            freeCancellationUntilTime = freeCancellationRules.freeCancellationUntilTime;
        }
        if ((i14 & 4) != 0) {
            str = freeCancellationRules.freeCancellationText;
        }
        return freeCancellationRules.copy(bool, freeCancellationUntilTime, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsFreeCancellable() {
        return this.isFreeCancellable;
    }

    /* renamed from: component2, reason: from getter */
    public final FreeCancellationUntilTime getFreeCancellationUntilTime() {
        return this.freeCancellationUntilTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFreeCancellationText() {
        return this.freeCancellationText;
    }

    @NotNull
    public final FreeCancellationRules copy(Boolean isFreeCancellable, FreeCancellationUntilTime freeCancellationUntilTime, String freeCancellationText) {
        return new FreeCancellationRules(isFreeCancellable, freeCancellationUntilTime, freeCancellationText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeCancellationRules)) {
            return false;
        }
        FreeCancellationRules freeCancellationRules = (FreeCancellationRules) other;
        return Intrinsics.m123810e(this.isFreeCancellable, freeCancellationRules.isFreeCancellable) && Intrinsics.m123810e(this.freeCancellationUntilTime, freeCancellationRules.freeCancellationUntilTime) && Intrinsics.m123810e(this.freeCancellationText, freeCancellationRules.freeCancellationText);
    }

    public final String getFreeCancellationText() {
        return this.freeCancellationText;
    }

    public final FreeCancellationUntilTime getFreeCancellationUntilTime() {
        return this.freeCancellationUntilTime;
    }

    public int hashCode() {
        Boolean bool = this.isFreeCancellable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        FreeCancellationUntilTime freeCancellationUntilTime = this.freeCancellationUntilTime;
        int iHashCode2 = (iHashCode + (freeCancellationUntilTime == null ? 0 : freeCancellationUntilTime.hashCode())) * 31;
        String str = this.freeCancellationText;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isFreeCancellable() {
        return this.isFreeCancellable;
    }

    @NotNull
    public String toString() {
        return "FreeCancellationRules(isFreeCancellable=" + this.isFreeCancellable + ", freeCancellationUntilTime=" + this.freeCancellationUntilTime + ", freeCancellationText=" + this.freeCancellationText + ")";
    }
}
