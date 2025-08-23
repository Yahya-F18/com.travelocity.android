package com.expedia.cars.dropoff;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelectionViewState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffMapState;", "", "vendorLocationId", "", "show", "", "<init>", "(Ljava/lang/String;Z)V", "getVendorLocationId", "()Ljava/lang/String;", "getShow", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DropOffMapState {
    public static final int $stable = 0;
    private final boolean show;
    private final String vendorLocationId;

    public DropOffMapState(String str, boolean z14) {
        this.vendorLocationId = str;
        this.show = z14;
    }

    public static /* synthetic */ DropOffMapState copy$default(DropOffMapState dropOffMapState, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = dropOffMapState.vendorLocationId;
        }
        if ((i14 & 2) != 0) {
            z14 = dropOffMapState.show;
        }
        return dropOffMapState.copy(str, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVendorLocationId() {
        return this.vendorLocationId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    @NotNull
    public final DropOffMapState copy(String vendorLocationId, boolean show) {
        return new DropOffMapState(vendorLocationId, show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropOffMapState)) {
            return false;
        }
        DropOffMapState dropOffMapState = (DropOffMapState) other;
        return Intrinsics.m123810e(this.vendorLocationId, dropOffMapState.vendorLocationId) && this.show == dropOffMapState.show;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getVendorLocationId() {
        return this.vendorLocationId;
    }

    public int hashCode() {
        String str = this.vendorLocationId;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.show);
    }

    @NotNull
    public String toString() {
        return "DropOffMapState(vendorLocationId=" + this.vendorLocationId + ", show=" + this.show + ")";
    }

    public /* synthetic */ DropOffMapState(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14);
    }
}
