package a62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadedQuery;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: FlightListingsDomainModels.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001a\u0010\u0012R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010+¨\u0006,"}, m122960d2 = {"La62/a;", "", "Lrr/a$h;", "noListingMessaging", "La62/b;", "listingResult", "", "", "Lwr/k6;", "detailsAndFares", "Lrr/a$i;", "pageTitle", "accessibilityMessage", "", "toasts", "<init>", "(Lrr/a$h;La62/b;Ljava/util/Map;Lrr/a$i;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrr/a$h;", "d", "()Lrr/a$h;", "b", "La62/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()La62/b;", "Ljava/util/Map;", "()Ljava/util/Map;", "Lrr/a$i;", "getPageTitle", "()Lrr/a$i;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingLoadedFlightSearch {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightListingsLoadedQuery.NoListingMessaging noListingMessaging;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightListingLoadedListingResult listingResult;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, FlightsDetailsAndFaresPresentation> detailsAndFares;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightListingsLoadedQuery.PageTitle pageTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> toasts;

    public FlightListingLoadedFlightSearch(FlightListingsLoadedQuery.NoListingMessaging noListingMessaging, @NotNull FlightListingLoadedListingResult listingResult, @NotNull Map<String, FlightsDetailsAndFaresPresentation> detailsAndFares, FlightListingsLoadedQuery.PageTitle pageTitle, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(listingResult, "listingResult");
        Intrinsics.checkNotNullParameter(detailsAndFares, "detailsAndFares");
        this.noListingMessaging = noListingMessaging;
        this.listingResult = listingResult;
        this.detailsAndFares = detailsAndFares;
        this.pageTitle = pageTitle;
        this.accessibilityMessage = str;
        this.toasts = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b */
    public final Map<String, FlightsDetailsAndFaresPresentation> m848b() {
        return this.detailsAndFares;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightListingLoadedListingResult getListingResult() {
        return this.listingResult;
    }

    /* renamed from: d, reason: from getter */
    public final FlightListingsLoadedQuery.NoListingMessaging getNoListingMessaging() {
        return this.noListingMessaging;
    }

    /* renamed from: e */
    public final List<String> m851e() {
        return this.toasts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingLoadedFlightSearch)) {
            return false;
        }
        FlightListingLoadedFlightSearch flightListingLoadedFlightSearch = (FlightListingLoadedFlightSearch) other;
        return Intrinsics.m123810e(this.noListingMessaging, flightListingLoadedFlightSearch.noListingMessaging) && Intrinsics.m123810e(this.listingResult, flightListingLoadedFlightSearch.listingResult) && Intrinsics.m123810e(this.detailsAndFares, flightListingLoadedFlightSearch.detailsAndFares) && Intrinsics.m123810e(this.pageTitle, flightListingLoadedFlightSearch.pageTitle) && Intrinsics.m123810e(this.accessibilityMessage, flightListingLoadedFlightSearch.accessibilityMessage) && Intrinsics.m123810e(this.toasts, flightListingLoadedFlightSearch.toasts);
    }

    public int hashCode() {
        FlightListingsLoadedQuery.NoListingMessaging noListingMessaging = this.noListingMessaging;
        int iHashCode = (((((noListingMessaging == null ? 0 : noListingMessaging.hashCode()) * 31) + this.listingResult.hashCode()) * 31) + this.detailsAndFares.hashCode()) * 31;
        FlightListingsLoadedQuery.PageTitle pageTitle = this.pageTitle;
        int iHashCode2 = (iHashCode + (pageTitle == null ? 0 : pageTitle.hashCode())) * 31;
        String str = this.accessibilityMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.toasts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightListingLoadedFlightSearch(noListingMessaging=" + this.noListingMessaging + ", listingResult=" + this.listingResult + ", detailsAndFares=" + this.detailsAndFares + ", pageTitle=" + this.pageTitle + ", accessibilityMessage=" + this.accessibilityMessage + ", toasts=" + this.toasts + ")";
    }
}
