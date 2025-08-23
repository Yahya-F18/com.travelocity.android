package a62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tr.LoadedListingResultFragment;

/* compiled from: FlightListingsDomainModels.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"La62/b;", "", "", "Ltr/d$c;", "listings", "Ltr/d$b;", "analytics", "<init>", "(Ljava/util/List;Ltr/d$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ltr/d$b;", "()Ltr/d$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingLoadedListingResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LoadedListingResultFragment.Listing> listings;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LoadedListingResultFragment.FlightsListingsAnalytics analytics;

    public FlightListingLoadedListingResult(@NotNull List<LoadedListingResultFragment.Listing> listings, LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics) {
        Intrinsics.checkNotNullParameter(listings, "listings");
        this.listings = listings;
        this.analytics = flightsListingsAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final LoadedListingResultFragment.FlightsListingsAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<LoadedListingResultFragment.Listing> m853b() {
        return this.listings;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingLoadedListingResult)) {
            return false;
        }
        FlightListingLoadedListingResult flightListingLoadedListingResult = (FlightListingLoadedListingResult) other;
        return Intrinsics.m123810e(this.listings, flightListingLoadedListingResult.listings) && Intrinsics.m123810e(this.analytics, flightListingLoadedListingResult.analytics);
    }

    public int hashCode() {
        int iHashCode = this.listings.hashCode() * 31;
        LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics = this.analytics;
        return iHashCode + (flightsListingsAnalytics == null ? 0 : flightsListingsAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightListingLoadedListingResult(listings=" + this.listings + ", analytics=" + this.analytics + ")";
    }
}
