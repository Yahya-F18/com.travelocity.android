package kw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersRecommendationCarousel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001c $\u001a\u001eB=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001a\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+¨\u0006,"}, m122960d2 = {"Lkw/h0;", "Lma/m0;", "", "Lkw/h0$a;", "cards", "Lkw/h0$b;", "container", "Lkw/h0$c;", "heading", "Lkw/h0$d;", "impression", "Lkw/h0$e;", "moreOffers", "<init>", "(Ljava/util/List;Lkw/h0$b;Lkw/h0$c;Lkw/h0$d;Lkw/h0$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lkw/h0$b;", "b", "()Lkw/h0$b;", PhoneLaunchActivity.TAG, "Lkw/h0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkw/h0$c;", "g", "Lkw/h0$d;", "()Lkw/h0$d;", "h", "Lkw/h0$e;", "()Lkw/h0$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw.h0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class OffersRecommendationCarousel implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Card> cards;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Container container;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Impression impression;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MoreOffers moreOffers;

    /* compiled from: OffersRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/h0$a;", "", "", "__typename", "Lkw/a;", "offerRecommendationCards", "<init>", "(Ljava/lang/String;Lkw/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/a;", "()Lkw/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.h0$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OfferRecommendationCards offerRecommendationCards;

        public Card(@NotNull String __typename, @NotNull OfferRecommendationCards offerRecommendationCards) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerRecommendationCards, "offerRecommendationCards");
            this.__typename = __typename;
            this.offerRecommendationCards = offerRecommendationCards;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferRecommendationCards getOfferRecommendationCards() {
            return this.offerRecommendationCards;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.offerRecommendationCards, card.offerRecommendationCards);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerRecommendationCards.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", offerRecommendationCards=" + this.offerRecommendationCards + ")";
        }
    }

    /* compiled from: OffersRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/h0$b;", "", "", "__typename", "Lkw/r0;", "offersRecommendationContainer", "<init>", "(Ljava/lang/String;Lkw/r0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/r0;", "()Lkw/r0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.h0$b, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationContainer offersRecommendationContainer;

        public Container(@NotNull String __typename, @NotNull OffersRecommendationContainer offersRecommendationContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationContainer, "offersRecommendationContainer");
            this.__typename = __typename;
            this.offersRecommendationContainer = offersRecommendationContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationContainer getOffersRecommendationContainer() {
            return this.offersRecommendationContainer;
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
            if (!(other instanceof Container)) {
                return false;
            }
            Container container = (Container) other;
            return Intrinsics.m123810e(this.__typename, container.__typename) && Intrinsics.m123810e(this.offersRecommendationContainer, container.offersRecommendationContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Container(__typename=" + this.__typename + ", offersRecommendationContainer=" + this.offersRecommendationContainer + ")";
        }
    }

    /* compiled from: OffersRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/h0$c;", "", "", "__typename", "Lkw/w0;", "offersRecommendationHeading", "<init>", "(Ljava/lang/String;Lkw/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/w0;", "()Lkw/w0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.h0$c, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationHeading offersRecommendationHeading;

        public Heading(@NotNull String __typename, @NotNull OffersRecommendationHeading offersRecommendationHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationHeading, "offersRecommendationHeading");
            this.__typename = __typename;
            this.offersRecommendationHeading = offersRecommendationHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationHeading getOffersRecommendationHeading() {
            return this.offersRecommendationHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.offersRecommendationHeading, heading.offersRecommendationHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", offersRecommendationHeading=" + this.offersRecommendationHeading + ")";
        }
    }

    /* compiled from: OffersRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/h0$d;", "", "", "__typename", "Lkw/o0;", "offersRecommendationClientSideAnalytics", "<init>", "(Ljava/lang/String;Lkw/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/o0;", "()Lkw/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.h0$d, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics;

        public Impression(@NotNull String __typename, @NotNull OffersRecommendationClientSideAnalytics offersRecommendationClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationClientSideAnalytics, "offersRecommendationClientSideAnalytics");
            this.__typename = __typename;
            this.offersRecommendationClientSideAnalytics = offersRecommendationClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getOffersRecommendationClientSideAnalytics() {
            return this.offersRecommendationClientSideAnalytics;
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
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.offersRecommendationClientSideAnalytics, impression.offersRecommendationClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", offersRecommendationClientSideAnalytics=" + this.offersRecommendationClientSideAnalytics + ")";
        }
    }

    /* compiled from: OffersRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkw/h0$e;", "", "", "__typename", "Lkw/b1;", "offersRecommendationStandardLink", "<init>", "(Ljava/lang/String;Lkw/b1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkw/b1;", "()Lkw/b1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw.h0$e, reason: from toString */
    public static final /* data */ class MoreOffers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OffersRecommendationStandardLink offersRecommendationStandardLink;

        public MoreOffers(@NotNull String __typename, @NotNull OffersRecommendationStandardLink offersRecommendationStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersRecommendationStandardLink, "offersRecommendationStandardLink");
            this.__typename = __typename;
            this.offersRecommendationStandardLink = offersRecommendationStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationStandardLink getOffersRecommendationStandardLink() {
            return this.offersRecommendationStandardLink;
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
            if (!(other instanceof MoreOffers)) {
                return false;
            }
            MoreOffers moreOffers = (MoreOffers) other;
            return Intrinsics.m123810e(this.__typename, moreOffers.__typename) && Intrinsics.m123810e(this.offersRecommendationStandardLink, moreOffers.offersRecommendationStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersRecommendationStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreOffers(__typename=" + this.__typename + ", offersRecommendationStandardLink=" + this.offersRecommendationStandardLink + ")";
        }
    }

    public OffersRecommendationCarousel(@NotNull List<Card> cards, Container container, Heading heading, Impression impression, MoreOffers moreOffers) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.cards = cards;
        this.container = container;
        this.heading = heading;
        this.impression = impression;
        this.moreOffers = moreOffers;
    }

    @NotNull
    /* renamed from: a */
    public final List<Card> m133102a() {
        return this.cards;
    }

    /* renamed from: b, reason: from getter */
    public final Container getContainer() {
        return this.container;
    }

    /* renamed from: c, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final Impression getImpression() {
        return this.impression;
    }

    /* renamed from: e, reason: from getter */
    public final MoreOffers getMoreOffers() {
        return this.moreOffers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersRecommendationCarousel)) {
            return false;
        }
        OffersRecommendationCarousel offersRecommendationCarousel = (OffersRecommendationCarousel) other;
        return Intrinsics.m123810e(this.cards, offersRecommendationCarousel.cards) && Intrinsics.m123810e(this.container, offersRecommendationCarousel.container) && Intrinsics.m123810e(this.heading, offersRecommendationCarousel.heading) && Intrinsics.m123810e(this.impression, offersRecommendationCarousel.impression) && Intrinsics.m123810e(this.moreOffers, offersRecommendationCarousel.moreOffers);
    }

    public int hashCode() {
        int iHashCode = this.cards.hashCode() * 31;
        Container container = this.container;
        int iHashCode2 = (iHashCode + (container == null ? 0 : container.hashCode())) * 31;
        Heading heading = this.heading;
        int iHashCode3 = (iHashCode2 + (heading == null ? 0 : heading.hashCode())) * 31;
        Impression impression = this.impression;
        int iHashCode4 = (iHashCode3 + (impression == null ? 0 : impression.hashCode())) * 31;
        MoreOffers moreOffers = this.moreOffers;
        return iHashCode4 + (moreOffers != null ? moreOffers.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OffersRecommendationCarousel(cards=" + this.cards + ", container=" + this.container + ", heading=" + this.heading + ", impression=" + this.impression + ", moreOffers=" + this.moreOffers + ")";
    }
}
