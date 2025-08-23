package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/SplitTicket;", "", "fareTotal", "Lcom/expedia/bookings/itin/tripstore/data/FareTotal;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/FareTotal;)V", "getFareTotal", "()Lcom/expedia/bookings/itin/tripstore/data/FareTotal;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SplitTicket {
    private final FareTotal fareTotal;

    public SplitTicket(FareTotal fareTotal) {
        this.fareTotal = fareTotal;
    }

    public static /* synthetic */ SplitTicket copy$default(SplitTicket splitTicket, FareTotal fareTotal, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            fareTotal = splitTicket.fareTotal;
        }
        return splitTicket.copy(fareTotal);
    }

    /* renamed from: component1, reason: from getter */
    public final FareTotal getFareTotal() {
        return this.fareTotal;
    }

    @NotNull
    public final SplitTicket copy(FareTotal fareTotal) {
        return new SplitTicket(fareTotal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SplitTicket) && Intrinsics.m123810e(this.fareTotal, ((SplitTicket) other).fareTotal);
    }

    public final FareTotal getFareTotal() {
        return this.fareTotal;
    }

    public int hashCode() {
        FareTotal fareTotal = this.fareTotal;
        if (fareTotal == null) {
            return 0;
        }
        return fareTotal.hashCode();
    }

    @NotNull
    public String toString() {
        return "SplitTicket(fareTotal=" + this.fareTotal + ")";
    }
}
