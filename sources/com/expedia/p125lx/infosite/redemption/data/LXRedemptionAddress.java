package com.expedia.p125lx.infosite.redemption.data;

import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXRedemptionAddress.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "", PlaceTypes.ADDRESS, "", "distanceIcon", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/lx/infosite/data/DistanceIconObject;)V", "getAddress", "()Ljava/lang/String;", "getDistanceIcon", "()Lcom/expedia/lx/infosite/data/DistanceIconObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LXRedemptionAddress {
    public static final int $stable = 0;

    @NotNull
    private final String address;
    private final DistanceIconObject distanceIcon;

    public LXRedemptionAddress(@NotNull String address, DistanceIconObject distanceIconObject) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.address = address;
        this.distanceIcon = distanceIconObject;
    }

    public static /* synthetic */ LXRedemptionAddress copy$default(LXRedemptionAddress lXRedemptionAddress, String str, DistanceIconObject distanceIconObject, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXRedemptionAddress.address;
        }
        if ((i14 & 2) != 0) {
            distanceIconObject = lXRedemptionAddress.distanceIcon;
        }
        return lXRedemptionAddress.copy(str, distanceIconObject);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* renamed from: component2, reason: from getter */
    public final DistanceIconObject getDistanceIcon() {
        return this.distanceIcon;
    }

    @NotNull
    public final LXRedemptionAddress copy(@NotNull String address, DistanceIconObject distanceIcon) {
        Intrinsics.checkNotNullParameter(address, "address");
        return new LXRedemptionAddress(address, distanceIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXRedemptionAddress)) {
            return false;
        }
        LXRedemptionAddress lXRedemptionAddress = (LXRedemptionAddress) other;
        return Intrinsics.m123810e(this.address, lXRedemptionAddress.address) && Intrinsics.m123810e(this.distanceIcon, lXRedemptionAddress.distanceIcon);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    public final DistanceIconObject getDistanceIcon() {
        return this.distanceIcon;
    }

    public int hashCode() {
        int iHashCode = this.address.hashCode() * 31;
        DistanceIconObject distanceIconObject = this.distanceIcon;
        return iHashCode + (distanceIconObject == null ? 0 : distanceIconObject.hashCode());
    }

    @NotNull
    public String toString() {
        return "LXRedemptionAddress(address=" + this.address + ", distanceIcon=" + this.distanceIcon + ")";
    }

    public /* synthetic */ LXRedemptionAddress(String str, DistanceIconObject distanceIconObject, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : distanceIconObject);
    }
}
