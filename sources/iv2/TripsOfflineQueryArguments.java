package iv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsOfflineQueryArguments.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Liv2/e;", "", "Liv2/d;", "queryType", "", "tripViewId", "tripItemId", "<init>", "(Liv2/d;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Liv2/d;", "()Liv2/d;", "b", "Ljava/lang/String;", "getTripViewId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTripItemId", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsOfflineQueryArguments {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC35661d queryType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    public TripsOfflineQueryArguments(@NotNull EnumC35661d queryType, String str, String str2) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        this.queryType = queryType;
        this.tripViewId = str;
        this.tripItemId = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC35661d getQueryType() {
        return this.queryType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsOfflineQueryArguments)) {
            return false;
        }
        TripsOfflineQueryArguments tripsOfflineQueryArguments = (TripsOfflineQueryArguments) other;
        return this.queryType == tripsOfflineQueryArguments.queryType && Intrinsics.m123810e(this.tripViewId, tripsOfflineQueryArguments.tripViewId) && Intrinsics.m123810e(this.tripItemId, tripsOfflineQueryArguments.tripItemId);
    }

    public int hashCode() {
        int iHashCode = this.queryType.hashCode() * 31;
        String str = this.tripViewId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tripItemId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsOfflineQueryArguments(queryType=" + this.queryType + ", tripViewId=" + this.tripViewId + ", tripItemId=" + this.tripItemId + ")";
    }

    public /* synthetic */ TripsOfflineQueryArguments(EnumC35661d enumC35661d, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC35661d, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
    }
}
