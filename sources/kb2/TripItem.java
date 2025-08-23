package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItem.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lkb2/h0;", "", "", "filter", "tripItemId", "tripViewId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.h0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String filter;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripItemId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripViewId;

    public TripItem(String str, @NotNull String tripItemId, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.filter = str;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
    }

    /* renamed from: a, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItem)) {
            return false;
        }
        TripItem tripItem = (TripItem) other;
        return Intrinsics.m123810e(this.filter, tripItem.filter) && Intrinsics.m123810e(this.tripItemId, tripItem.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItem.tripViewId);
    }

    public int hashCode() {
        String str = this.filter;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripItem(filter=" + this.filter + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }
}
