package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p189du.IncentivesActionLinkFragment;
import p295ho.CollectionClickstreamAnalytics;

/* compiled from: CollectionTabbedCarouselTileFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001e!$\u001c+/BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Ljo/i;", "Lma/m0;", "Ljo/i$e;", "presentedAnalytics", "Ljo/i$f;", "selectedAnalytics", "Ljo/i$a;", "content", "", "Ljo/i$d;", "offers", "Ljo/i$b;", "ctaButton", "Ljo/i$c;", "listPresentedAnalytics", "<init>", "(Ljo/i$e;Ljo/i$f;Ljo/i$a;Ljava/util/List;Ljo/i$b;Ljo/i$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljo/i$e;", "e", "()Ljo/i$e;", "Ljo/i$f;", PhoneLaunchActivity.TAG, "()Ljo/i$f;", "Ljo/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/i$a;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Ljo/i$b;", "b", "()Ljo/i$b;", "i", "Ljo/i$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljo/i$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.i, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CollectionTabbedCarouselTileFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PresentedAnalytics presentedAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SelectedAnalytics selectedAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Offer> offers;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CtaButton ctaButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ListPresentedAnalytics listPresentedAnalytics;

    /* compiled from: CollectionTabbedCarouselTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/i$a;", "", "", "__typename", "Ljo/v5;", "discoveryIncentivesTileContentFragment", "<init>", "(Ljava/lang/String;Ljo/v5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/v5;", "()Ljo/v5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.i$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryIncentivesTileContentFragment discoveryIncentivesTileContentFragment;

        public Content(@NotNull String __typename, @NotNull DiscoveryIncentivesTileContentFragment discoveryIncentivesTileContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryIncentivesTileContentFragment, "discoveryIncentivesTileContentFragment");
            this.__typename = __typename;
            this.discoveryIncentivesTileContentFragment = discoveryIncentivesTileContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryIncentivesTileContentFragment getDiscoveryIncentivesTileContentFragment() {
            return this.discoveryIncentivesTileContentFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.discoveryIncentivesTileContentFragment, content.discoveryIncentivesTileContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryIncentivesTileContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", discoveryIncentivesTileContentFragment=" + this.discoveryIncentivesTileContentFragment + ")";
        }
    }

    /* compiled from: CollectionTabbedCarouselTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/i$b;", "", "", "__typename", "Ldu/z0;", "incentivesActionLinkFragment", "<init>", "(Ljava/lang/String;Ldu/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldu/z0;", "()Ldu/z0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.i$b, reason: from toString */
    public static final /* data */ class CtaButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IncentivesActionLinkFragment incentivesActionLinkFragment;

        public CtaButton(@NotNull String __typename, @NotNull IncentivesActionLinkFragment incentivesActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(incentivesActionLinkFragment, "incentivesActionLinkFragment");
            this.__typename = __typename;
            this.incentivesActionLinkFragment = incentivesActionLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IncentivesActionLinkFragment getIncentivesActionLinkFragment() {
            return this.incentivesActionLinkFragment;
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
            if (!(other instanceof CtaButton)) {
                return false;
            }
            CtaButton ctaButton = (CtaButton) other;
            return Intrinsics.m123810e(this.__typename, ctaButton.__typename) && Intrinsics.m123810e(this.incentivesActionLinkFragment, ctaButton.incentivesActionLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.incentivesActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CtaButton(__typename=" + this.__typename + ", incentivesActionLinkFragment=" + this.incentivesActionLinkFragment + ")";
        }
    }

    /* compiled from: CollectionTabbedCarouselTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/i$c;", "", "", "__typename", "Lho/a;", "collectionClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lho/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lho/a;", "()Lho/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.i$c, reason: from toString */
    public static final /* data */ class ListPresentedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionClickstreamAnalytics collectionClickstreamAnalytics;

        public ListPresentedAnalytics(@NotNull String __typename, @NotNull CollectionClickstreamAnalytics collectionClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(collectionClickstreamAnalytics, "collectionClickstreamAnalytics");
            this.__typename = __typename;
            this.collectionClickstreamAnalytics = collectionClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionClickstreamAnalytics getCollectionClickstreamAnalytics() {
            return this.collectionClickstreamAnalytics;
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
            if (!(other instanceof ListPresentedAnalytics)) {
                return false;
            }
            ListPresentedAnalytics listPresentedAnalytics = (ListPresentedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, listPresentedAnalytics.__typename) && Intrinsics.m123810e(this.collectionClickstreamAnalytics, listPresentedAnalytics.collectionClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.collectionClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListPresentedAnalytics(__typename=" + this.__typename + ", collectionClickstreamAnalytics=" + this.collectionClickstreamAnalytics + ")";
        }
    }

    /* compiled from: CollectionTabbedCarouselTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/i$d;", "", "", "__typename", "Ljo/l5;", "discoveryIncentivesMediaTileFragment", "<init>", "(Ljava/lang/String;Ljo/l5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/l5;", "()Ljo/l5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.i$d, reason: from toString */
    public static final /* data */ class Offer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment;

        public Offer(@NotNull String __typename, @NotNull DiscoveryIncentivesMediaTileFragment discoveryIncentivesMediaTileFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryIncentivesMediaTileFragment, "discoveryIncentivesMediaTileFragment");
            this.__typename = __typename;
            this.discoveryIncentivesMediaTileFragment = discoveryIncentivesMediaTileFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryIncentivesMediaTileFragment getDiscoveryIncentivesMediaTileFragment() {
            return this.discoveryIncentivesMediaTileFragment;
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
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return Intrinsics.m123810e(this.__typename, offer.__typename) && Intrinsics.m123810e(this.discoveryIncentivesMediaTileFragment, offer.discoveryIncentivesMediaTileFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryIncentivesMediaTileFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Offer(__typename=" + this.__typename + ", discoveryIncentivesMediaTileFragment=" + this.discoveryIncentivesMediaTileFragment + ")";
        }
    }

    /* compiled from: CollectionTabbedCarouselTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/i$e;", "", "", "__typename", "Lho/a;", "collectionClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lho/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lho/a;", "()Lho/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.i$e, reason: from toString */
    public static final /* data */ class PresentedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionClickstreamAnalytics collectionClickstreamAnalytics;

        public PresentedAnalytics(@NotNull String __typename, @NotNull CollectionClickstreamAnalytics collectionClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(collectionClickstreamAnalytics, "collectionClickstreamAnalytics");
            this.__typename = __typename;
            this.collectionClickstreamAnalytics = collectionClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionClickstreamAnalytics getCollectionClickstreamAnalytics() {
            return this.collectionClickstreamAnalytics;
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
            if (!(other instanceof PresentedAnalytics)) {
                return false;
            }
            PresentedAnalytics presentedAnalytics = (PresentedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, presentedAnalytics.__typename) && Intrinsics.m123810e(this.collectionClickstreamAnalytics, presentedAnalytics.collectionClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.collectionClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "PresentedAnalytics(__typename=" + this.__typename + ", collectionClickstreamAnalytics=" + this.collectionClickstreamAnalytics + ")";
        }
    }

    /* compiled from: CollectionTabbedCarouselTileFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/i$f;", "", "", "__typename", "Lho/a;", "collectionClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lho/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lho/a;", "()Lho/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.i$f, reason: from toString */
    public static final /* data */ class SelectedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionClickstreamAnalytics collectionClickstreamAnalytics;

        public SelectedAnalytics(@NotNull String __typename, @NotNull CollectionClickstreamAnalytics collectionClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(collectionClickstreamAnalytics, "collectionClickstreamAnalytics");
            this.__typename = __typename;
            this.collectionClickstreamAnalytics = collectionClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionClickstreamAnalytics getCollectionClickstreamAnalytics() {
            return this.collectionClickstreamAnalytics;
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
            if (!(other instanceof SelectedAnalytics)) {
                return false;
            }
            SelectedAnalytics selectedAnalytics = (SelectedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectedAnalytics.__typename) && Intrinsics.m123810e(this.collectionClickstreamAnalytics, selectedAnalytics.collectionClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.collectionClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedAnalytics(__typename=" + this.__typename + ", collectionClickstreamAnalytics=" + this.collectionClickstreamAnalytics + ")";
        }
    }

    public CollectionTabbedCarouselTileFragment(PresentedAnalytics presentedAnalytics, SelectedAnalytics selectedAnalytics, @NotNull Content content, @NotNull List<Offer> offers, CtaButton ctaButton, ListPresentedAnalytics listPresentedAnalytics) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(offers, "offers");
        this.presentedAnalytics = presentedAnalytics;
        this.selectedAnalytics = selectedAnalytics;
        this.content = content;
        this.offers = offers;
        this.ctaButton = ctaButton;
        this.listPresentedAnalytics = listPresentedAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final CtaButton getCtaButton() {
        return this.ctaButton;
    }

    /* renamed from: c, reason: from getter */
    public final ListPresentedAnalytics getListPresentedAnalytics() {
        return this.listPresentedAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final List<Offer> m111966d() {
        return this.offers;
    }

    /* renamed from: e, reason: from getter */
    public final PresentedAnalytics getPresentedAnalytics() {
        return this.presentedAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionTabbedCarouselTileFragment)) {
            return false;
        }
        CollectionTabbedCarouselTileFragment collectionTabbedCarouselTileFragment = (CollectionTabbedCarouselTileFragment) other;
        return Intrinsics.m123810e(this.presentedAnalytics, collectionTabbedCarouselTileFragment.presentedAnalytics) && Intrinsics.m123810e(this.selectedAnalytics, collectionTabbedCarouselTileFragment.selectedAnalytics) && Intrinsics.m123810e(this.content, collectionTabbedCarouselTileFragment.content) && Intrinsics.m123810e(this.offers, collectionTabbedCarouselTileFragment.offers) && Intrinsics.m123810e(this.ctaButton, collectionTabbedCarouselTileFragment.ctaButton) && Intrinsics.m123810e(this.listPresentedAnalytics, collectionTabbedCarouselTileFragment.listPresentedAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final SelectedAnalytics getSelectedAnalytics() {
        return this.selectedAnalytics;
    }

    public int hashCode() {
        PresentedAnalytics presentedAnalytics = this.presentedAnalytics;
        int iHashCode = (presentedAnalytics == null ? 0 : presentedAnalytics.hashCode()) * 31;
        SelectedAnalytics selectedAnalytics = this.selectedAnalytics;
        int iHashCode2 = (((((iHashCode + (selectedAnalytics == null ? 0 : selectedAnalytics.hashCode())) * 31) + this.content.hashCode()) * 31) + this.offers.hashCode()) * 31;
        CtaButton ctaButton = this.ctaButton;
        int iHashCode3 = (iHashCode2 + (ctaButton == null ? 0 : ctaButton.hashCode())) * 31;
        ListPresentedAnalytics listPresentedAnalytics = this.listPresentedAnalytics;
        return iHashCode3 + (listPresentedAnalytics != null ? listPresentedAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CollectionTabbedCarouselTileFragment(presentedAnalytics=" + this.presentedAnalytics + ", selectedAnalytics=" + this.selectedAnalytics + ", content=" + this.content + ", offers=" + this.offers + ", ctaButton=" + this.ctaButton + ", listPresentedAnalytics=" + this.listPresentedAnalytics + ")";
    }
}
