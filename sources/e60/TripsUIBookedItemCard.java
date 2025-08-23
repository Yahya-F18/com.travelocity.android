package e60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ge.EgdsStandardBadge;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ec4;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIEnrichedSecondary;
import t50.TripsUIItemCardContextualContentPrimer;
import y40.TripsBookedItemCardAction;

/* compiled from: TripsUIBookedItemCard.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u0001:\u000b+-.U:=@B713B£\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u00106\u001a\u0004\b3\u00104R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b1\u00109R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b+\u0010<R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010A\u0012\u0004\bD\u00106\u001a\u0004\bB\u0010CR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bB\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bF\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bI\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bL\u0010N\u001a\u0004\b:\u0010OR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bP\u0010>\u001a\u0004\b7\u0010?R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010,\u001a\u0004\bP\u0010\"R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010,\u001a\u0004\b@\u0010\"R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V¨\u0006W"}, m122960d2 = {"Le60/e0;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Le60/e0$d;", "bookedCardAction", "Le60/e0$a;", "analytics", "Le60/e0$e;", "clickstreamAnalytics", "Le60/e0$c;", "badge", "", "Le60/e0$h;", "enrichedSecondaries", "Le60/e0$i;", "logo", "Le60/e0$j;", "media", "Lmd0/ec4;", "mediaPosition", "Le60/e0$k;", "menu", "Le60/e0$g;", "contextualCardPrimer", "Le60/e0$f;", "commentsAndVotes", "primary", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Le60/e0$b;", "asset", "<init>", "(Ljava/lang/String;Le60/e0$d;Le60/e0$a;Le60/e0$e;Le60/e0$c;Ljava/util/List;Le60/e0$i;Le60/e0$j;Lmd0/ec4;Le60/e0$k;Le60/e0$g;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Le60/e0$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Le60/e0$d;", "()Le60/e0$d;", PhoneLaunchActivity.TAG, "Le60/e0$a;", "b", "()Le60/e0$a;", "getAnalytics$annotations", "()V", "g", "Le60/e0$e;", "()Le60/e0$e;", "h", "Le60/e0$c;", "()Le60/e0$c;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Le60/e0$i;", "k", "()Le60/e0$i;", "getLogo$annotations", "Le60/e0$j;", "l", "()Le60/e0$j;", "Lmd0/ec4;", "m", "()Lmd0/ec4;", "Le60/e0$k;", "n", "()Le60/e0$k;", "Le60/e0$g;", "()Le60/e0$g;", "o", "p", "q", "r", "Le60/e0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Le60/e0$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.e0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIBookedItemCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BookedCardAction bookedCardAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<EnrichedSecondary> enrichedSecondaries;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Logo logo;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Media media;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final ec4 mediaPosition;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Menu menu;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final ContextualCardPrimer contextualCardPrimer;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<CommentsAndVote> commentsAndVotes;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final Asset asset;

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$a;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, analytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$b;", "", "", "__typename", "Le60/x;", "tripsUIAsset", "<init>", "(Ljava/lang/String;Le60/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/x;", "()Le60/x;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$b, reason: from toString */
    public static final /* data */ class Asset {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIAsset tripsUIAsset;

        public Asset(@NotNull String __typename, @NotNull TripsUIAsset tripsUIAsset) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIAsset, "tripsUIAsset");
            this.__typename = __typename;
            this.tripsUIAsset = tripsUIAsset;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIAsset getTripsUIAsset() {
            return this.tripsUIAsset;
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
            if (!(other instanceof Asset)) {
                return false;
            }
            Asset asset = (Asset) other;
            return Intrinsics.m123810e(this.__typename, asset.__typename) && Intrinsics.m123810e(this.tripsUIAsset, asset.tripsUIAsset);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "Asset(__typename=" + this.__typename + ", tripsUIAsset=" + this.tripsUIAsset + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$c;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$c, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$d;", "", "", "__typename", "Ly40/g;", "tripsBookedItemCardAction", "<init>", "(Ljava/lang/String;Ly40/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/g;", "()Ly40/g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$d, reason: from toString */
    public static final /* data */ class BookedCardAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsBookedItemCardAction tripsBookedItemCardAction;

        public BookedCardAction(@NotNull String __typename, @NotNull TripsBookedItemCardAction tripsBookedItemCardAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsBookedItemCardAction, "tripsBookedItemCardAction");
            this.__typename = __typename;
            this.tripsBookedItemCardAction = tripsBookedItemCardAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsBookedItemCardAction getTripsBookedItemCardAction() {
            return this.tripsBookedItemCardAction;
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
            if (!(other instanceof BookedCardAction)) {
                return false;
            }
            BookedCardAction bookedCardAction = (BookedCardAction) other;
            return Intrinsics.m123810e(this.__typename, bookedCardAction.__typename) && Intrinsics.m123810e(this.tripsBookedItemCardAction, bookedCardAction.tripsBookedItemCardAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsBookedItemCardAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookedCardAction(__typename=" + this.__typename + ", tripsBookedItemCardAction=" + this.tripsBookedItemCardAction + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$e;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$e, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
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
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, clickstreamAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$f;", "", "", "__typename", "Le60/v1;", "tripsUIItemCardCommentActionCount", "<init>", "(Ljava/lang/String;Le60/v1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/v1;", "()Le60/v1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$f, reason: from toString */
    public static final /* data */ class CommentsAndVote {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIItemCardCommentActionCount tripsUIItemCardCommentActionCount;

        public CommentsAndVote(@NotNull String __typename, TripsUIItemCardCommentActionCount tripsUIItemCardCommentActionCount) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIItemCardCommentActionCount = tripsUIItemCardCommentActionCount;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIItemCardCommentActionCount getTripsUIItemCardCommentActionCount() {
            return this.tripsUIItemCardCommentActionCount;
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
            if (!(other instanceof CommentsAndVote)) {
                return false;
            }
            CommentsAndVote commentsAndVote = (CommentsAndVote) other;
            return Intrinsics.m123810e(this.__typename, commentsAndVote.__typename) && Intrinsics.m123810e(this.tripsUIItemCardCommentActionCount, commentsAndVote.tripsUIItemCardCommentActionCount);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIItemCardCommentActionCount tripsUIItemCardCommentActionCount = this.tripsUIItemCardCommentActionCount;
            return iHashCode + (tripsUIItemCardCommentActionCount == null ? 0 : tripsUIItemCardCommentActionCount.hashCode());
        }

        @NotNull
        public String toString() {
            return "CommentsAndVote(__typename=" + this.__typename + ", tripsUIItemCardCommentActionCount=" + this.tripsUIItemCardCommentActionCount + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$g;", "", "", "__typename", "Lt50/x2;", "tripsUIItemCardContextualContentPrimer", "<init>", "(Ljava/lang/String;Lt50/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/x2;", "()Lt50/x2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$g, reason: from toString */
    public static final /* data */ class ContextualCardPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItemCardContextualContentPrimer tripsUIItemCardContextualContentPrimer;

        public ContextualCardPrimer(@NotNull String __typename, @NotNull TripsUIItemCardContextualContentPrimer tripsUIItemCardContextualContentPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItemCardContextualContentPrimer, "tripsUIItemCardContextualContentPrimer");
            this.__typename = __typename;
            this.tripsUIItemCardContextualContentPrimer = tripsUIItemCardContextualContentPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItemCardContextualContentPrimer getTripsUIItemCardContextualContentPrimer() {
            return this.tripsUIItemCardContextualContentPrimer;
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
            if (!(other instanceof ContextualCardPrimer)) {
                return false;
            }
            ContextualCardPrimer contextualCardPrimer = (ContextualCardPrimer) other;
            return Intrinsics.m123810e(this.__typename, contextualCardPrimer.__typename) && Intrinsics.m123810e(this.tripsUIItemCardContextualContentPrimer, contextualCardPrimer.tripsUIItemCardContextualContentPrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItemCardContextualContentPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContextualCardPrimer(__typename=" + this.__typename + ", tripsUIItemCardContextualContentPrimer=" + this.tripsUIItemCardContextualContentPrimer + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$h;", "", "", "__typename", "Lt50/r2;", "tripsUIEnrichedSecondary", "<init>", "(Ljava/lang/String;Lt50/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r2;", "()Lt50/r2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$h, reason: from toString */
    public static final /* data */ class EnrichedSecondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIEnrichedSecondary tripsUIEnrichedSecondary;

        public EnrichedSecondary(@NotNull String __typename, @NotNull TripsUIEnrichedSecondary tripsUIEnrichedSecondary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIEnrichedSecondary, "tripsUIEnrichedSecondary");
            this.__typename = __typename;
            this.tripsUIEnrichedSecondary = tripsUIEnrichedSecondary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIEnrichedSecondary getTripsUIEnrichedSecondary() {
            return this.tripsUIEnrichedSecondary;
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
            if (!(other instanceof EnrichedSecondary)) {
                return false;
            }
            EnrichedSecondary enrichedSecondary = (EnrichedSecondary) other;
            return Intrinsics.m123810e(this.__typename, enrichedSecondary.__typename) && Intrinsics.m123810e(this.tripsUIEnrichedSecondary, enrichedSecondary.tripsUIEnrichedSecondary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIEnrichedSecondary.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnrichedSecondary(__typename=" + this.__typename + ", tripsUIEnrichedSecondary=" + this.tripsUIEnrichedSecondary + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$i;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$i, reason: from toString */
    public static final /* data */ class Logo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public Logo(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.m123810e(this.__typename, logo.__typename) && Intrinsics.m123810e(this.image, logo.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Logo(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$j;", "", "", "__typename", "Le60/c;", "tripsItemCardMedia", "<init>", "(Ljava/lang/String;Le60/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/c;", "()Le60/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$j, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsItemCardMedia tripsItemCardMedia;

        public Media(@NotNull String __typename, @NotNull TripsItemCardMedia tripsItemCardMedia) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsItemCardMedia, "tripsItemCardMedia");
            this.__typename = __typename;
            this.tripsItemCardMedia = tripsItemCardMedia;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsItemCardMedia getTripsItemCardMedia() {
            return this.tripsItemCardMedia;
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
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.tripsItemCardMedia, media.tripsItemCardMedia);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsItemCardMedia.hashCode();
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", tripsItemCardMedia=" + this.tripsItemCardMedia + ")";
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/e0$k;", "", "", "__typename", "Le60/o2;", "tripsUIItemCardMenu", "<init>", "(Ljava/lang/String;Le60/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/o2;", "()Le60/o2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.e0$k, reason: from toString */
    public static final /* data */ class Menu {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItemCardMenu tripsUIItemCardMenu;

        public Menu(@NotNull String __typename, @NotNull TripsUIItemCardMenu tripsUIItemCardMenu) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItemCardMenu, "tripsUIItemCardMenu");
            this.__typename = __typename;
            this.tripsUIItemCardMenu = tripsUIItemCardMenu;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItemCardMenu getTripsUIItemCardMenu() {
            return this.tripsUIItemCardMenu;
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
            if (!(other instanceof Menu)) {
                return false;
            }
            Menu menu = (Menu) other;
            return Intrinsics.m123810e(this.__typename, menu.__typename) && Intrinsics.m123810e(this.tripsUIItemCardMenu, menu.tripsUIItemCardMenu);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItemCardMenu.hashCode();
        }

        @NotNull
        public String toString() {
            return "Menu(__typename=" + this.__typename + ", tripsUIItemCardMenu=" + this.tripsUIItemCardMenu + ")";
        }
    }

    public TripsUIBookedItemCard(String str, BookedCardAction bookedCardAction, Analytics analytics, ClickstreamAnalytics clickstreamAnalytics, Badge badge, List<EnrichedSecondary> list, Logo logo, Media media, @NotNull ec4 mediaPosition, Menu menu, ContextualCardPrimer contextualCardPrimer, List<CommentsAndVote> list2, @NotNull String primary, @NotNull String identifier, Asset asset) {
        Intrinsics.checkNotNullParameter(mediaPosition, "mediaPosition");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.accessibility = str;
        this.bookedCardAction = bookedCardAction;
        this.analytics = analytics;
        this.clickstreamAnalytics = clickstreamAnalytics;
        this.badge = badge;
        this.enrichedSecondaries = list;
        this.logo = logo;
        this.media = media;
        this.mediaPosition = mediaPosition;
        this.menu = menu;
        this.contextualCardPrimer = contextualCardPrimer;
        this.commentsAndVotes = list2;
        this.primary = primary;
        this.identifier = identifier;
        this.asset = asset;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final Asset getAsset() {
        return this.asset;
    }

    /* renamed from: d, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: e, reason: from getter */
    public final BookedCardAction getBookedCardAction() {
        return this.bookedCardAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIBookedItemCard)) {
            return false;
        }
        TripsUIBookedItemCard tripsUIBookedItemCard = (TripsUIBookedItemCard) other;
        return Intrinsics.m123810e(this.accessibility, tripsUIBookedItemCard.accessibility) && Intrinsics.m123810e(this.bookedCardAction, tripsUIBookedItemCard.bookedCardAction) && Intrinsics.m123810e(this.analytics, tripsUIBookedItemCard.analytics) && Intrinsics.m123810e(this.clickstreamAnalytics, tripsUIBookedItemCard.clickstreamAnalytics) && Intrinsics.m123810e(this.badge, tripsUIBookedItemCard.badge) && Intrinsics.m123810e(this.enrichedSecondaries, tripsUIBookedItemCard.enrichedSecondaries) && Intrinsics.m123810e(this.logo, tripsUIBookedItemCard.logo) && Intrinsics.m123810e(this.media, tripsUIBookedItemCard.media) && this.mediaPosition == tripsUIBookedItemCard.mediaPosition && Intrinsics.m123810e(this.menu, tripsUIBookedItemCard.menu) && Intrinsics.m123810e(this.contextualCardPrimer, tripsUIBookedItemCard.contextualCardPrimer) && Intrinsics.m123810e(this.commentsAndVotes, tripsUIBookedItemCard.commentsAndVotes) && Intrinsics.m123810e(this.primary, tripsUIBookedItemCard.primary) && Intrinsics.m123810e(this.identifier, tripsUIBookedItemCard.identifier) && Intrinsics.m123810e(this.asset, tripsUIBookedItemCard.asset);
    }

    /* renamed from: f, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: g */
    public final List<CommentsAndVote> m71147g() {
        return this.commentsAndVotes;
    }

    /* renamed from: h, reason: from getter */
    public final ContextualCardPrimer getContextualCardPrimer() {
        return this.contextualCardPrimer;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        BookedCardAction bookedCardAction = this.bookedCardAction;
        int iHashCode2 = (iHashCode + (bookedCardAction == null ? 0 : bookedCardAction.hashCode())) * 31;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        int iHashCode4 = (iHashCode3 + (clickstreamAnalytics == null ? 0 : clickstreamAnalytics.hashCode())) * 31;
        Badge badge = this.badge;
        int iHashCode5 = (iHashCode4 + (badge == null ? 0 : badge.hashCode())) * 31;
        List<EnrichedSecondary> list = this.enrichedSecondaries;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Logo logo = this.logo;
        int iHashCode7 = (iHashCode6 + (logo == null ? 0 : logo.hashCode())) * 31;
        Media media = this.media;
        int iHashCode8 = (((iHashCode7 + (media == null ? 0 : media.hashCode())) * 31) + this.mediaPosition.hashCode()) * 31;
        Menu menu = this.menu;
        int iHashCode9 = (iHashCode8 + (menu == null ? 0 : menu.hashCode())) * 31;
        ContextualCardPrimer contextualCardPrimer = this.contextualCardPrimer;
        int iHashCode10 = (iHashCode9 + (contextualCardPrimer == null ? 0 : contextualCardPrimer.hashCode())) * 31;
        List<CommentsAndVote> list2 = this.commentsAndVotes;
        int iHashCode11 = (((((iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.primary.hashCode()) * 31) + this.identifier.hashCode()) * 31;
        Asset asset = this.asset;
        return iHashCode11 + (asset != null ? asset.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<EnrichedSecondary> m71149i() {
        return this.enrichedSecondaries;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: k, reason: from getter */
    public final Logo getLogo() {
        return this.logo;
    }

    /* renamed from: l, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final ec4 getMediaPosition() {
        return this.mediaPosition;
    }

    /* renamed from: n, reason: from getter */
    public final Menu getMenu() {
        return this.menu;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public String toString() {
        return "TripsUIBookedItemCard(accessibility=" + this.accessibility + ", bookedCardAction=" + this.bookedCardAction + ", analytics=" + this.analytics + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ", badge=" + this.badge + ", enrichedSecondaries=" + this.enrichedSecondaries + ", logo=" + this.logo + ", media=" + this.media + ", mediaPosition=" + this.mediaPosition + ", menu=" + this.menu + ", contextualCardPrimer=" + this.contextualCardPrimer + ", commentsAndVotes=" + this.commentsAndVotes + ", primary=" + this.primary + ", identifier=" + this.identifier + ", asset=" + this.asset + ")";
    }
}
