package tr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p415lq.FlightsHeaderListing;
import p714wr.FlightsListingMessagingCard;
import p714wr.ListingFlightsStandardOffer;

/* compiled from: LoadedListingResultFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c \u001a\u0017\u0019B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u0017\u0010!¨\u0006#"}, m122960d2 = {"Ltr/d;", "Lma/m0;", "", "accessibilityMessage", "Ltr/d$b;", "flightsListingsAnalytics", "", "Ltr/d$c;", "listings", "Ltr/d$e;", "toasts", "<init>", "(Ljava/lang/String;Ltr/d$b;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ltr/d$b;", "b", "()Ltr/d$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tr.d, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class LoadedListingResultFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsListingsAnalytics flightsListingsAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Listing> listings;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Toast> toasts;

    /* compiled from: LoadedListingResultFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltr/d$a;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr.d$a, reason: from toString */
    public static final /* data */ class BestSortDisplayedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public BestSortDisplayedAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BestSortDisplayedAnalytics)) {
                return false;
            }
            BestSortDisplayedAnalytics bestSortDisplayedAnalytics = (BestSortDisplayedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, bestSortDisplayedAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, bestSortDisplayedAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "BestSortDisplayedAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: LoadedListingResultFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltr/d$b;", "", "", "Ltr/d$d;", "onViewedAnalyticsList", "Ltr/d$a;", "bestSortDisplayedAnalytics", "<init>", "(Ljava/util/List;Ltr/d$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ltr/d$a;", "()Ltr/d$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr.d$b, reason: from toString */
    public static final /* data */ class FlightsListingsAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<OnViewedAnalyticsList> onViewedAnalyticsList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BestSortDisplayedAnalytics bestSortDisplayedAnalytics;

        public FlightsListingsAnalytics(@NotNull List<OnViewedAnalyticsList> onViewedAnalyticsList, BestSortDisplayedAnalytics bestSortDisplayedAnalytics) {
            Intrinsics.checkNotNullParameter(onViewedAnalyticsList, "onViewedAnalyticsList");
            this.onViewedAnalyticsList = onViewedAnalyticsList;
            this.bestSortDisplayedAnalytics = bestSortDisplayedAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final BestSortDisplayedAnalytics getBestSortDisplayedAnalytics() {
            return this.bestSortDisplayedAnalytics;
        }

        @NotNull
        /* renamed from: b */
        public final List<OnViewedAnalyticsList> m233408b() {
            return this.onViewedAnalyticsList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsListingsAnalytics)) {
                return false;
            }
            FlightsListingsAnalytics flightsListingsAnalytics = (FlightsListingsAnalytics) other;
            return Intrinsics.m123810e(this.onViewedAnalyticsList, flightsListingsAnalytics.onViewedAnalyticsList) && Intrinsics.m123810e(this.bestSortDisplayedAnalytics, flightsListingsAnalytics.bestSortDisplayedAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.onViewedAnalyticsList.hashCode() * 31;
            BestSortDisplayedAnalytics bestSortDisplayedAnalytics = this.bestSortDisplayedAnalytics;
            return iHashCode + (bestSortDisplayedAnalytics == null ? 0 : bestSortDisplayedAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlightsListingsAnalytics(onViewedAnalyticsList=" + this.onViewedAnalyticsList + ", bestSortDisplayedAnalytics=" + this.bestSortDisplayedAnalytics + ")";
        }
    }

    /* compiled from: LoadedListingResultFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Ltr/d$c;", "", "", "__typename", "Lwr/ai;", "listingFlightsStandardOffer", "Lwr/ka;", "flightsListingMessagingCard", "Llq/k7;", "flightsHeaderListing", "<init>", "(Ljava/lang/String;Lwr/ai;Lwr/ka;Llq/k7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lwr/ai;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/ai;", "Lwr/ka;", "()Lwr/ka;", "Llq/k7;", "()Llq/k7;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr.d$c, reason: from toString */
    public static final /* data */ class Listing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ListingFlightsStandardOffer listingFlightsStandardOffer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsListingMessagingCard flightsListingMessagingCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsHeaderListing flightsHeaderListing;

        public Listing(@NotNull String __typename, ListingFlightsStandardOffer c80275ai, FlightsListingMessagingCard flightsListingMessagingCard, FlightsHeaderListing c44756k7) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.listingFlightsStandardOffer = c80275ai;
            this.flightsListingMessagingCard = flightsListingMessagingCard;
            this.flightsHeaderListing = c44756k7;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsHeaderListing getFlightsHeaderListing() {
            return this.flightsHeaderListing;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsListingMessagingCard getFlightsListingMessagingCard() {
            return this.flightsListingMessagingCard;
        }

        /* renamed from: c, reason: from getter */
        public final ListingFlightsStandardOffer getListingFlightsStandardOffer() {
            return this.listingFlightsStandardOffer;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Listing)) {
                return false;
            }
            Listing listing = (Listing) other;
            return Intrinsics.m123810e(this.__typename, listing.__typename) && Intrinsics.m123810e(this.listingFlightsStandardOffer, listing.listingFlightsStandardOffer) && Intrinsics.m123810e(this.flightsListingMessagingCard, listing.flightsListingMessagingCard) && Intrinsics.m123810e(this.flightsHeaderListing, listing.flightsHeaderListing);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ListingFlightsStandardOffer c80275ai = this.listingFlightsStandardOffer;
            int iHashCode2 = (iHashCode + (c80275ai == null ? 0 : c80275ai.hashCode())) * 31;
            FlightsListingMessagingCard flightsListingMessagingCard = this.flightsListingMessagingCard;
            int iHashCode3 = (iHashCode2 + (flightsListingMessagingCard == null ? 0 : flightsListingMessagingCard.hashCode())) * 31;
            FlightsHeaderListing c44756k7 = this.flightsHeaderListing;
            return iHashCode3 + (c44756k7 != null ? c44756k7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Listing(__typename=" + this.__typename + ", listingFlightsStandardOffer=" + this.listingFlightsStandardOffer + ", flightsListingMessagingCard=" + this.flightsListingMessagingCard + ", flightsHeaderListing=" + this.flightsHeaderListing + ")";
        }
    }

    /* compiled from: LoadedListingResultFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltr/d$d;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr.d$d, reason: from toString */
    public static final /* data */ class OnViewedAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public OnViewedAnalyticsList(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnViewedAnalyticsList)) {
                return false;
            }
            OnViewedAnalyticsList onViewedAnalyticsList = (OnViewedAnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, onViewedAnalyticsList.__typename) && Intrinsics.m123810e(this.flightsAnalytics, onViewedAnalyticsList.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnViewedAnalyticsList(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: LoadedListingResultFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ltr/d$e;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr.d$e, reason: from toString */
    public static final /* data */ class Toast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Toast(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Toast) && Intrinsics.m123810e(this.text, ((Toast) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(text=" + this.text + ")";
        }
    }

    public LoadedListingResultFragment(String str, @NotNull FlightsListingsAnalytics flightsListingsAnalytics, List<Listing> list, List<Toast> list2) {
        Intrinsics.checkNotNullParameter(flightsListingsAnalytics, "flightsListingsAnalytics");
        this.accessibilityMessage = str;
        this.flightsListingsAnalytics = flightsListingsAnalytics;
        this.listings = list;
        this.toasts = list2;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsListingsAnalytics getFlightsListingsAnalytics() {
        return this.flightsListingsAnalytics;
    }

    /* renamed from: c */
    public final List<Listing> m233403c() {
        return this.listings;
    }

    /* renamed from: d */
    public final List<Toast> m233404d() {
        return this.toasts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadedListingResultFragment)) {
            return false;
        }
        LoadedListingResultFragment loadedListingResultFragment = (LoadedListingResultFragment) other;
        return Intrinsics.m123810e(this.accessibilityMessage, loadedListingResultFragment.accessibilityMessage) && Intrinsics.m123810e(this.flightsListingsAnalytics, loadedListingResultFragment.flightsListingsAnalytics) && Intrinsics.m123810e(this.listings, loadedListingResultFragment.listings) && Intrinsics.m123810e(this.toasts, loadedListingResultFragment.toasts);
    }

    public int hashCode() {
        String str = this.accessibilityMessage;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.flightsListingsAnalytics.hashCode()) * 31;
        List<Listing> list = this.listings;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Toast> list2 = this.toasts;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoadedListingResultFragment(accessibilityMessage=" + this.accessibilityMessage + ", flightsListingsAnalytics=" + this.flightsListingsAnalytics + ", listings=" + this.listings + ", toasts=" + this.toasts + ")";
    }
}
