package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;", "", "total", "", "totalFormatted", "", "currency", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getTotal", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTotalFormatted", "()Ljava/lang/String;", "getCurrency", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TotalTripPrice {
    private final String currency;
    private final Double total;
    private final String totalFormatted;

    public TotalTripPrice(Double d14, String str, String str2) {
        this.total = d14;
        this.totalFormatted = str;
        this.currency = str2;
    }

    public static /* synthetic */ TotalTripPrice copy$default(TotalTripPrice totalTripPrice, Double d14, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = totalTripPrice.total;
        }
        if ((i14 & 2) != 0) {
            str = totalTripPrice.totalFormatted;
        }
        if ((i14 & 4) != 0) {
            str2 = totalTripPrice.currency;
        }
        return totalTripPrice.copy(d14, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Double getTotal() {
        return this.total;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final TotalTripPrice copy(Double total, String totalFormatted, String currency) {
        return new TotalTripPrice(total, totalFormatted, currency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalTripPrice)) {
            return false;
        }
        TotalTripPrice totalTripPrice = (TotalTripPrice) other;
        return Intrinsics.m123810e(this.total, totalTripPrice.total) && Intrinsics.m123810e(this.totalFormatted, totalTripPrice.totalFormatted) && Intrinsics.m123810e(this.currency, totalTripPrice.currency);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Double getTotal() {
        return this.total;
    }

    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    public int hashCode() {
        Double d14 = this.total;
        int iHashCode = (d14 == null ? 0 : d14.hashCode()) * 31;
        String str = this.totalFormatted;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currency;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TotalTripPrice(total=" + this.total + ", totalFormatted=" + this.totalFormatted + ", currency=" + this.currency + ")";
    }
}
