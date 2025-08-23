package p60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIRestaurantRecommendationsPrimer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, m122960d2 = {"Lp60/y2;", "Lma/m0;", "", "", "filters", "tripId", "externalType", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.y2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIRestaurantRecommendationsPrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> filters;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String externalType;

    public TripsUIRestaurantRecommendationsPrimer(List<String> list, @NotNull String tripId, @NotNull String externalType) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(externalType, "externalType");
        this.filters = list;
        this.tripId = tripId;
        this.externalType = externalType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getExternalType() {
        return this.externalType;
    }

    /* renamed from: b */
    public final List<String> m186515b() {
        return this.filters;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIRestaurantRecommendationsPrimer)) {
            return false;
        }
        TripsUIRestaurantRecommendationsPrimer tripsUIRestaurantRecommendationsPrimer = (TripsUIRestaurantRecommendationsPrimer) other;
        return Intrinsics.m123810e(this.filters, tripsUIRestaurantRecommendationsPrimer.filters) && Intrinsics.m123810e(this.tripId, tripsUIRestaurantRecommendationsPrimer.tripId) && Intrinsics.m123810e(this.externalType, tripsUIRestaurantRecommendationsPrimer.externalType);
    }

    public int hashCode() {
        List<String> list = this.filters;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.externalType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIRestaurantRecommendationsPrimer(filters=" + this.filters + ", tripId=" + this.tripId + ", externalType=" + this.externalType + ")";
    }
}
