package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.r04;
import org.jetbrains.annotations.NotNull;
import s30.TripsSaveItem;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "", "Ls30/zj;", "saveTripItem", "Lmd0/r04;", "variant", "<init>", "(Ls30/zj;Lmd0/r04;)V", "component1", "()Ls30/zj;", "component2", "()Lmd0/r04;", "copy", "(Ls30/zj;Lmd0/r04;)Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ls30/zj;", "getSaveTripItem", "Lmd0/r04;", "getVariant", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripsSaveItemWrapper {
    public static final int $stable = 8;
    private final TripsSaveItem saveTripItem;
    private final r04 variant;

    public TripsSaveItemWrapper(TripsSaveItem tripsSaveItem, r04 r04Var) {
        this.saveTripItem = tripsSaveItem;
        this.variant = r04Var;
    }

    public static /* synthetic */ TripsSaveItemWrapper copy$default(TripsSaveItemWrapper tripsSaveItemWrapper, TripsSaveItem tripsSaveItem, r04 r04Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsSaveItem = tripsSaveItemWrapper.saveTripItem;
        }
        if ((i14 & 2) != 0) {
            r04Var = tripsSaveItemWrapper.variant;
        }
        return tripsSaveItemWrapper.copy(tripsSaveItem, r04Var);
    }

    /* renamed from: component1, reason: from getter */
    public final TripsSaveItem getSaveTripItem() {
        return this.saveTripItem;
    }

    /* renamed from: component2, reason: from getter */
    public final r04 getVariant() {
        return this.variant;
    }

    @NotNull
    public final TripsSaveItemWrapper copy(TripsSaveItem saveTripItem, r04 variant) {
        return new TripsSaveItemWrapper(saveTripItem, variant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveItemWrapper)) {
            return false;
        }
        TripsSaveItemWrapper tripsSaveItemWrapper = (TripsSaveItemWrapper) other;
        return Intrinsics.m123810e(this.saveTripItem, tripsSaveItemWrapper.saveTripItem) && this.variant == tripsSaveItemWrapper.variant;
    }

    public final TripsSaveItem getSaveTripItem() {
        return this.saveTripItem;
    }

    public final r04 getVariant() {
        return this.variant;
    }

    public int hashCode() {
        TripsSaveItem tripsSaveItem = this.saveTripItem;
        int iHashCode = (tripsSaveItem == null ? 0 : tripsSaveItem.hashCode()) * 31;
        r04 r04Var = this.variant;
        return iHashCode + (r04Var != null ? r04Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsSaveItemWrapper(saveTripItem=" + this.saveTripItem + ", variant=" + this.variant + ")";
    }
}
