package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarOpenCloseHours;", "", "raw", "", "localizedShortDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "getLocalizedShortDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarOpenCloseHours {
    private final String localizedShortDate;
    private final String raw;

    public CarOpenCloseHours(String str, String str2) {
        this.raw = str;
        this.localizedShortDate = str2;
    }

    public static /* synthetic */ CarOpenCloseHours copy$default(CarOpenCloseHours carOpenCloseHours, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carOpenCloseHours.raw;
        }
        if ((i14 & 2) != 0) {
            str2 = carOpenCloseHours.localizedShortDate;
        }
        return carOpenCloseHours.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLocalizedShortDate() {
        return this.localizedShortDate;
    }

    @NotNull
    public final CarOpenCloseHours copy(String raw, String localizedShortDate) {
        return new CarOpenCloseHours(raw, localizedShortDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarOpenCloseHours)) {
            return false;
        }
        CarOpenCloseHours carOpenCloseHours = (CarOpenCloseHours) other;
        return Intrinsics.m123810e(this.raw, carOpenCloseHours.raw) && Intrinsics.m123810e(this.localizedShortDate, carOpenCloseHours.localizedShortDate);
    }

    public final String getLocalizedShortDate() {
        return this.localizedShortDate;
    }

    public final String getRaw() {
        return this.raw;
    }

    public int hashCode() {
        String str = this.raw;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.localizedShortDate;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarOpenCloseHours(raw=" + this.raw + ", localizedShortDate=" + this.localizedShortDate + ")";
    }
}
