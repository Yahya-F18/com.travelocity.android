package com.expedia.p125lx.infosite.data;

import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityDistanceObjects.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/lx/infosite/data/ActivityDistanceObjects;", "", "redemptionAddresses", "", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "distanceFeature", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "<init>", "(Ljava/util/List;Lcom/expedia/lx/infosite/data/DistanceIconObject;)V", "getRedemptionAddresses", "()Ljava/util/List;", "getDistanceFeature", "()Lcom/expedia/lx/infosite/data/DistanceIconObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ActivityDistanceObjects {
    public static final int $stable = 8;
    private final DistanceIconObject distanceFeature;

    @NotNull
    private final List<LXRedemptionAddress> redemptionAddresses;

    public ActivityDistanceObjects(@NotNull List<LXRedemptionAddress> redemptionAddresses, DistanceIconObject distanceIconObject) {
        Intrinsics.checkNotNullParameter(redemptionAddresses, "redemptionAddresses");
        this.redemptionAddresses = redemptionAddresses;
        this.distanceFeature = distanceIconObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivityDistanceObjects copy$default(ActivityDistanceObjects activityDistanceObjects, List list, DistanceIconObject distanceIconObject, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = activityDistanceObjects.redemptionAddresses;
        }
        if ((i14 & 2) != 0) {
            distanceIconObject = activityDistanceObjects.distanceFeature;
        }
        return activityDistanceObjects.copy(list, distanceIconObject);
    }

    @NotNull
    public final List<LXRedemptionAddress> component1() {
        return this.redemptionAddresses;
    }

    /* renamed from: component2, reason: from getter */
    public final DistanceIconObject getDistanceFeature() {
        return this.distanceFeature;
    }

    @NotNull
    public final ActivityDistanceObjects copy(@NotNull List<LXRedemptionAddress> redemptionAddresses, DistanceIconObject distanceFeature) {
        Intrinsics.checkNotNullParameter(redemptionAddresses, "redemptionAddresses");
        return new ActivityDistanceObjects(redemptionAddresses, distanceFeature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityDistanceObjects)) {
            return false;
        }
        ActivityDistanceObjects activityDistanceObjects = (ActivityDistanceObjects) other;
        return Intrinsics.m123810e(this.redemptionAddresses, activityDistanceObjects.redemptionAddresses) && Intrinsics.m123810e(this.distanceFeature, activityDistanceObjects.distanceFeature);
    }

    public final DistanceIconObject getDistanceFeature() {
        return this.distanceFeature;
    }

    @NotNull
    public final List<LXRedemptionAddress> getRedemptionAddresses() {
        return this.redemptionAddresses;
    }

    public int hashCode() {
        int iHashCode = this.redemptionAddresses.hashCode() * 31;
        DistanceIconObject distanceIconObject = this.distanceFeature;
        return iHashCode + (distanceIconObject == null ? 0 : distanceIconObject.hashCode());
    }

    @NotNull
    public String toString() {
        return "ActivityDistanceObjects(redemptionAddresses=" + this.redemptionAddresses + ", distanceFeature=" + this.distanceFeature + ")";
    }

    public /* synthetic */ ActivityDistanceObjects(List list, DistanceIconObject distanceIconObject, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? null : distanceIconObject);
    }
}
