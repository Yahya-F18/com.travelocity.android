package com.expedia.bookings.itin.tripstore.data.extensions;

import cu3.C20691b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripExtensions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/extensions/ItinLobStartAndEndTimeFromNow;", "", "timeTripStartsFromNow", "", "timeTripEndsFromNow", "<init>", "(II)V", "getTimeTripStartsFromNow", "()I", "getTimeTripEndsFromNow", "compareTo", "other", "component1", "component2", "copy", "equals", "", "", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final /* data */ class ItinLobStartAndEndTimeFromNow implements Comparable<ItinLobStartAndEndTimeFromNow> {
    private final int timeTripEndsFromNow;
    private final int timeTripStartsFromNow;

    public ItinLobStartAndEndTimeFromNow(int i14, int i15) {
        this.timeTripStartsFromNow = i14;
        this.timeTripEndsFromNow = i15;
    }

    public static /* synthetic */ ItinLobStartAndEndTimeFromNow copy$default(ItinLobStartAndEndTimeFromNow itinLobStartAndEndTimeFromNow, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = itinLobStartAndEndTimeFromNow.timeTripStartsFromNow;
        }
        if ((i16 & 2) != 0) {
            i15 = itinLobStartAndEndTimeFromNow.timeTripEndsFromNow;
        }
        return itinLobStartAndEndTimeFromNow.copy(i14, i15);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTimeTripStartsFromNow() {
        return this.timeTripStartsFromNow;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTimeTripEndsFromNow() {
        return this.timeTripEndsFromNow;
    }

    @NotNull
    public final ItinLobStartAndEndTimeFromNow copy(int timeTripStartsFromNow, int timeTripEndsFromNow) {
        return new ItinLobStartAndEndTimeFromNow(timeTripStartsFromNow, timeTripEndsFromNow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinLobStartAndEndTimeFromNow)) {
            return false;
        }
        ItinLobStartAndEndTimeFromNow itinLobStartAndEndTimeFromNow = (ItinLobStartAndEndTimeFromNow) other;
        return this.timeTripStartsFromNow == itinLobStartAndEndTimeFromNow.timeTripStartsFromNow && this.timeTripEndsFromNow == itinLobStartAndEndTimeFromNow.timeTripEndsFromNow;
    }

    public final int getTimeTripEndsFromNow() {
        return this.timeTripEndsFromNow;
    }

    public final int getTimeTripStartsFromNow() {
        return this.timeTripStartsFromNow;
    }

    public int hashCode() {
        return (Integer.hashCode(this.timeTripStartsFromNow) * 31) + Integer.hashCode(this.timeTripEndsFromNow);
    }

    @NotNull
    public String toString() {
        return "ItinLobStartAndEndTimeFromNow(timeTripStartsFromNow=" + this.timeTripStartsFromNow + ", timeTripEndsFromNow=" + this.timeTripEndsFromNow + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull ItinLobStartAndEndTimeFromNow other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return C20691b.m60631d(Integer.valueOf(this.timeTripStartsFromNow), Integer.valueOf(other.timeTripStartsFromNow));
    }
}
