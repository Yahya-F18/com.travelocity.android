package com.expedia.bookings.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/TravelerState;", "", "totalTravelerLimitExceeded", "", "tooManyInLap", "tooManyInSeat", "tooManyUnder18travelers", "childAgeInValid", "<init>", "(ZZZZZ)V", "getTotalTravelerLimitExceeded", "()Z", "getTooManyInLap", "getTooManyInSeat", "getTooManyUnder18travelers", "getChildAgeInValid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TravelerState {
    private final boolean childAgeInValid;
    private final boolean tooManyInLap;
    private final boolean tooManyInSeat;
    private final boolean tooManyUnder18travelers;
    private final boolean totalTravelerLimitExceeded;

    public TravelerState(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.totalTravelerLimitExceeded = z14;
        this.tooManyInLap = z15;
        this.tooManyInSeat = z16;
        this.tooManyUnder18travelers = z17;
        this.childAgeInValid = z18;
    }

    public static /* synthetic */ TravelerState copy$default(TravelerState travelerState, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = travelerState.totalTravelerLimitExceeded;
        }
        if ((i14 & 2) != 0) {
            z15 = travelerState.tooManyInLap;
        }
        if ((i14 & 4) != 0) {
            z16 = travelerState.tooManyInSeat;
        }
        if ((i14 & 8) != 0) {
            z17 = travelerState.tooManyUnder18travelers;
        }
        if ((i14 & 16) != 0) {
            z18 = travelerState.childAgeInValid;
        }
        boolean z19 = z18;
        boolean z24 = z16;
        return travelerState.copy(z14, z15, z24, z17, z19);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getTotalTravelerLimitExceeded() {
        return this.totalTravelerLimitExceeded;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getTooManyInLap() {
        return this.tooManyInLap;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getTooManyInSeat() {
        return this.tooManyInSeat;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getTooManyUnder18travelers() {
        return this.tooManyUnder18travelers;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getChildAgeInValid() {
        return this.childAgeInValid;
    }

    @NotNull
    public final TravelerState copy(boolean totalTravelerLimitExceeded, boolean tooManyInLap, boolean tooManyInSeat, boolean tooManyUnder18travelers, boolean childAgeInValid) {
        return new TravelerState(totalTravelerLimitExceeded, tooManyInLap, tooManyInSeat, tooManyUnder18travelers, childAgeInValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerState)) {
            return false;
        }
        TravelerState travelerState = (TravelerState) other;
        return this.totalTravelerLimitExceeded == travelerState.totalTravelerLimitExceeded && this.tooManyInLap == travelerState.tooManyInLap && this.tooManyInSeat == travelerState.tooManyInSeat && this.tooManyUnder18travelers == travelerState.tooManyUnder18travelers && this.childAgeInValid == travelerState.childAgeInValid;
    }

    public final boolean getChildAgeInValid() {
        return this.childAgeInValid;
    }

    public final boolean getTooManyInLap() {
        return this.tooManyInLap;
    }

    public final boolean getTooManyInSeat() {
        return this.tooManyInSeat;
    }

    public final boolean getTooManyUnder18travelers() {
        return this.tooManyUnder18travelers;
    }

    public final boolean getTotalTravelerLimitExceeded() {
        return this.totalTravelerLimitExceeded;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.totalTravelerLimitExceeded) * 31) + Boolean.hashCode(this.tooManyInLap)) * 31) + Boolean.hashCode(this.tooManyInSeat)) * 31) + Boolean.hashCode(this.tooManyUnder18travelers)) * 31) + Boolean.hashCode(this.childAgeInValid);
    }

    @NotNull
    public String toString() {
        return "TravelerState(totalTravelerLimitExceeded=" + this.totalTravelerLimitExceeded + ", tooManyInLap=" + this.tooManyInLap + ", tooManyInSeat=" + this.tooManyInSeat + ", tooManyUnder18travelers=" + this.tooManyUnder18travelers + ", childAgeInValid=" + this.childAgeInValid + ")";
    }
}
