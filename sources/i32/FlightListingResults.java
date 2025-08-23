package i32;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.b31;
import org.jetbrains.annotations.NotNull;
import tr.LoadedListingResultFragment;

/* compiled from: FlightListingResults.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001a¨\u0006("}, m122960d2 = {"Li32/b;", "", "", "Li32/a;", "listingData", "", "", "Lmd0/b31;", "detailsAndFares", "Ltr/d$b;", "listingAnalytics", "accessibilityMessage", "toasts", "<init>", "(Ljava/util/List;Ljava/util/Map;Ltr/d$b;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/util/Map;", "getDetailsAndFares", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltr/d$b;", "getListingAnalytics", "()Ltr/d$b;", "d", "Ljava/lang/String;", "getAccessibilityMessage", "e", "getToasts", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i32.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingResults {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC33568a> listingData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, b31> detailsAndFares;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final LoadedListingResultFragment.FlightsListingsAnalytics listingAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> toasts;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightListingResults(@NotNull List<? extends AbstractC33568a> listingData, @NotNull Map<String, b31> detailsAndFares, LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(listingData, "listingData");
        Intrinsics.checkNotNullParameter(detailsAndFares, "detailsAndFares");
        this.listingData = listingData;
        this.detailsAndFares = detailsAndFares;
        this.listingAnalytics = flightsListingsAnalytics;
        this.accessibilityMessage = str;
        this.toasts = list;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC33568a> m99693a() {
        return this.listingData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingResults)) {
            return false;
        }
        FlightListingResults flightListingResults = (FlightListingResults) other;
        return Intrinsics.m123810e(this.listingData, flightListingResults.listingData) && Intrinsics.m123810e(this.detailsAndFares, flightListingResults.detailsAndFares) && Intrinsics.m123810e(this.listingAnalytics, flightListingResults.listingAnalytics) && Intrinsics.m123810e(this.accessibilityMessage, flightListingResults.accessibilityMessage) && Intrinsics.m123810e(this.toasts, flightListingResults.toasts);
    }

    public int hashCode() {
        int iHashCode = ((this.listingData.hashCode() * 31) + this.detailsAndFares.hashCode()) * 31;
        LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics = this.listingAnalytics;
        int iHashCode2 = (iHashCode + (flightsListingsAnalytics == null ? 0 : flightsListingsAnalytics.hashCode())) * 31;
        String str = this.accessibilityMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.toasts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightListingResults(listingData=" + this.listingData + ", detailsAndFares=" + this.detailsAndFares + ", listingAnalytics=" + this.listingAnalytics + ", accessibilityMessage=" + this.accessibilityMessage + ", toasts=" + this.toasts + ")";
    }
}
