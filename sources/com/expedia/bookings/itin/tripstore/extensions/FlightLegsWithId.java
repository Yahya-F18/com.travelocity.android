package com.expedia.bookings.itin.tripstore.extensions;

import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightExtensions.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/extensions/FlightLegsWithId;", "", "id", "", "legs", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLegs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightLegsWithId {
    public static final int $stable = 8;
    private final String id;

    @NotNull
    private final List<ItinLeg> legs;

    public FlightLegsWithId(String str, @NotNull List<ItinLeg> legs) {
        Intrinsics.checkNotNullParameter(legs, "legs");
        this.id = str;
        this.legs = legs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightLegsWithId copy$default(FlightLegsWithId flightLegsWithId, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightLegsWithId.id;
        }
        if ((i14 & 2) != 0) {
            list = flightLegsWithId.legs;
        }
        return flightLegsWithId.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ItinLeg> component2() {
        return this.legs;
    }

    @NotNull
    public final FlightLegsWithId copy(String id4, @NotNull List<ItinLeg> legs) {
        Intrinsics.checkNotNullParameter(legs, "legs");
        return new FlightLegsWithId(id4, legs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightLegsWithId)) {
            return false;
        }
        FlightLegsWithId flightLegsWithId = (FlightLegsWithId) other;
        return Intrinsics.m123810e(this.id, flightLegsWithId.id) && Intrinsics.m123810e(this.legs, flightLegsWithId.legs);
    }

    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ItinLeg> getLegs() {
        return this.legs;
    }

    public int hashCode() {
        String str = this.id;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.legs.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightLegsWithId(id=" + this.id + ", legs=" + this.legs + ")";
    }
}
