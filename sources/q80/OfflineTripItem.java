package q80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineTripItem.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lq80/d;", "Lma/m0;", "", "tripItemId", "", "refreshIntervalInMinutes", "", "vrEssentialInfoIds", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q80.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class OfflineTripItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripItemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int refreshIntervalInMinutes;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> vrEssentialInfoIds;

    public OfflineTripItem(@NotNull String tripItemId, int i14, List<String> list) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        this.tripItemId = tripItemId;
        this.refreshIntervalInMinutes = i14;
        this.vrEssentialInfoIds = list;
    }

    /* renamed from: a, reason: from getter */
    public final int getRefreshIntervalInMinutes() {
        return this.refreshIntervalInMinutes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: c */
    public final List<String> m193500c() {
        return this.vrEssentialInfoIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineTripItem)) {
            return false;
        }
        OfflineTripItem offlineTripItem = (OfflineTripItem) other;
        return Intrinsics.m123810e(this.tripItemId, offlineTripItem.tripItemId) && this.refreshIntervalInMinutes == offlineTripItem.refreshIntervalInMinutes && Intrinsics.m123810e(this.vrEssentialInfoIds, offlineTripItem.vrEssentialInfoIds);
    }

    public int hashCode() {
        int iHashCode = ((this.tripItemId.hashCode() * 31) + Integer.hashCode(this.refreshIntervalInMinutes)) * 31;
        List<String> list = this.vrEssentialInfoIds;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "OfflineTripItem(tripItemId=" + this.tripItemId + ", refreshIntervalInMinutes=" + this.refreshIntervalInMinutes + ", vrEssentialInfoIds=" + this.vrEssentialInfoIds + ")";
    }
}
