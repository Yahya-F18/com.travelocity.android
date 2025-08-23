package c21;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Trip.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0006¨\u0006\u0017"}, m122960d2 = {"Lc21/d;", "", "", "Lc21/e;", "tripDetailList", "<init>", "([Lc21/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lc21/e;", "getTripDetailList", "()[Lc21/e;", "setTripDetailList", "b", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c21.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Trip {

    /* renamed from: c */
    public static final int f38402c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("trip_detail_list")
    public TripDetailListItem[] tripDetailList;

    /* JADX WARN: Multi-variable type inference failed */
    public Trip() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Trip) && Intrinsics.m123810e(this.tripDetailList, ((Trip) other).tripDetailList);
    }

    public int hashCode() {
        TripDetailListItem[] tripDetailListItemArr = this.tripDetailList;
        if (tripDetailListItemArr == null) {
            return 0;
        }
        return Arrays.hashCode(tripDetailListItemArr);
    }

    @NotNull
    public String toString() {
        return "Trip(tripDetailList=" + Arrays.toString(this.tripDetailList) + ")";
    }

    public Trip(TripDetailListItem[] tripDetailListItemArr) {
        this.tripDetailList = tripDetailListItemArr;
    }

    public /* synthetic */ Trip(TripDetailListItem[] tripDetailListItemArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : tripDetailListItemArr);
    }
}
