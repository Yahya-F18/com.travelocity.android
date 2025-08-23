package com.expedia.bookings.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerCounts.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/TravelerCounts;", "", "adults", "", "youths", "infants", "<init>", "(III)V", "getAdults", "()I", "setAdults", "(I)V", "getYouths", "setYouths", "getInfants", "setInfants", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TravelerCounts {
    private int adults;
    private int infants;
    private int youths;

    public TravelerCounts(int i14, int i15, int i16) {
        this.adults = i14;
        this.youths = i15;
        this.infants = i16;
    }

    public static /* synthetic */ TravelerCounts copy$default(TravelerCounts travelerCounts, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i14 = travelerCounts.adults;
        }
        if ((i17 & 2) != 0) {
            i15 = travelerCounts.youths;
        }
        if ((i17 & 4) != 0) {
            i16 = travelerCounts.infants;
        }
        return travelerCounts.copy(i14, i15, i16);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    /* renamed from: component2, reason: from getter */
    public final int getYouths() {
        return this.youths;
    }

    /* renamed from: component3, reason: from getter */
    public final int getInfants() {
        return this.infants;
    }

    @NotNull
    public final TravelerCounts copy(int adults, int youths, int infants) {
        return new TravelerCounts(adults, youths, infants);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerCounts)) {
            return false;
        }
        TravelerCounts travelerCounts = (TravelerCounts) other;
        return this.adults == travelerCounts.adults && this.youths == travelerCounts.youths && this.infants == travelerCounts.infants;
    }

    public final int getAdults() {
        return this.adults;
    }

    public final int getInfants() {
        return this.infants;
    }

    public final int getYouths() {
        return this.youths;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.adults) * 31) + Integer.hashCode(this.youths)) * 31) + Integer.hashCode(this.infants);
    }

    public final void setAdults(int i14) {
        this.adults = i14;
    }

    public final void setInfants(int i14) {
        this.infants = i14;
    }

    public final void setYouths(int i14) {
        this.youths = i14;
    }

    @NotNull
    public String toString() {
        return "TravelerCounts(adults=" + this.adults + ", youths=" + this.youths + ", infants=" + this.infants + ")";
    }
}
