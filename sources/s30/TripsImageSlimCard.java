package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.kt3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsImageSlimCard.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001:\n:73*/+6(J-B\u009b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001fR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010,\u0012\u0004\b4\u00105\u001a\u0004\b3\u0010.R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u00108\u001a\u0004\b6\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b/\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b+\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b:\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b1\u0010C\u001a\u0004\b(\u0010DR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b@\u0010GR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b=\u0010N¨\u0006O"}, m122960d2 = {"Ls30/pc;", "Lma/m0;", "", "primary", "", "secondaries", "Ls30/pc$j;", "thumbnail", "Ls30/pc$a;", "badges", "Ls30/pc$b;", "badgeList", "Ls30/pc$g;", "primaryAction", "Ls30/pc$f;", "priceAlertToggle", "Ls30/pc$e;", "itemPricePrimer", "Ls30/pc$h;", "secondaryAction", "Ls30/pc$d;", "impressionTracking", "Lmd0/kt3;", "state", "Ls30/pc$c;", "cardIcon", "Ls30/pc$i;", "signal", "<init>", "(Ljava/lang/String;Ljava/util/List;Ls30/pc$j;Ljava/util/List;Ljava/util/List;Ls30/pc$g;Ls30/pc$f;Ls30/pc$e;Ls30/pc$h;Ls30/pc$d;Lmd0/kt3;Ls30/pc$c;Ls30/pc$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ljava/util/List;", "i", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ls30/pc$j;", "m", "()Ls30/pc$j;", "b", "getBadges$annotations", "()V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/pc$g;", "()Ls30/pc$g;", "j", "Ls30/pc$f;", "()Ls30/pc$f;", "k", "Ls30/pc$e;", "()Ls30/pc$e;", "l", "Ls30/pc$h;", "()Ls30/pc$h;", "Ls30/pc$d;", "()Ls30/pc$d;", "n", "Lmd0/kt3;", "()Lmd0/kt3;", "o", "Ls30/pc$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/pc$c;", "p", "Ls30/pc$i;", "()Ls30/pc$i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.pc, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsImageSlimCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Thumbnail thumbnail;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Badge> badges;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<BadgeList> badgeList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final PrimaryAction primaryAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final PriceAlertToggle priceAlertToggle;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ItemPricePrimer itemPricePrimer;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final SecondaryAction secondaryAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ImpressionTracking impressionTracking;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final kt3 state;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final CardIcon cardIcon;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Signal signal;

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$a;", "", "", "__typename", "Ls30/a3;", "tripsBadge", "<init>", "(Ljava/lang/String;Ls30/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/a3;", "()Ls30/a3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsBadge tripsBadge;

        public Badge(@NotNull String __typename, @NotNull TripsBadge tripsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsBadge, "tripsBadge");
            this.__typename = __typename;
            this.tripsBadge = tripsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsBadge getTripsBadge() {
            return this.tripsBadge;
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
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.tripsBadge, badge.tripsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", tripsBadge=" + this.tripsBadge + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$b;", "", "", "__typename", "Ls30/d9;", "tripsEgdsBadge", "<init>", "(Ljava/lang/String;Ls30/d9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/d9;", "()Ls30/d9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$b, reason: from toString */
    public static final /* data */ class BadgeList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsEgdsBadge tripsEgdsBadge;

        public BadgeList(@NotNull String __typename, @NotNull TripsEgdsBadge tripsEgdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsEgdsBadge, "tripsEgdsBadge");
            this.__typename = __typename;
            this.tripsEgdsBadge = tripsEgdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsEgdsBadge getTripsEgdsBadge() {
            return this.tripsEgdsBadge;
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
            if (!(other instanceof BadgeList)) {
                return false;
            }
            BadgeList badgeList = (BadgeList) other;
            return Intrinsics.m123810e(this.__typename, badgeList.__typename) && Intrinsics.m123810e(this.tripsEgdsBadge, badgeList.tripsEgdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsEgdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "BadgeList(__typename=" + this.__typename + ", tripsEgdsBadge=" + this.tripsEgdsBadge + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$c;", "", "", "__typename", "Ls30/a4;", "tripsCardIcon", "<init>", "(Ljava/lang/String;Ls30/a4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/a4;", "()Ls30/a4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$c, reason: from toString */
    public static final /* data */ class CardIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCardIcon tripsCardIcon;

        public CardIcon(@NotNull String __typename, @NotNull TripsCardIcon tripsCardIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsCardIcon, "tripsCardIcon");
            this.__typename = __typename;
            this.tripsCardIcon = tripsCardIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCardIcon getTripsCardIcon() {
            return this.tripsCardIcon;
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
            if (!(other instanceof CardIcon)) {
                return false;
            }
            CardIcon cardIcon = (CardIcon) other;
            return Intrinsics.m123810e(this.__typename, cardIcon.__typename) && Intrinsics.m123810e(this.tripsCardIcon, cardIcon.tripsCardIcon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsCardIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardIcon(__typename=" + this.__typename + ", tripsCardIcon=" + this.tripsCardIcon + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$d;", "", "", "__typename", "Ls30/h;", "clientSideImpressionAnalytics", "<init>", "(Ljava/lang/String;Ls30/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/h;", "()Ls30/h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$d, reason: from toString */
    public static final /* data */ class ImpressionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionAnalytics clientSideImpressionAnalytics;

        public ImpressionTracking(@NotNull String __typename, @NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "clientSideImpressionAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionAnalytics = clientSideImpressionAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionAnalytics getClientSideImpressionAnalytics() {
            return this.clientSideImpressionAnalytics;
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
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.__typename, impressionTracking.__typename) && Intrinsics.m123810e(this.clientSideImpressionAnalytics, impressionTracking.clientSideImpressionAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(__typename=" + this.__typename + ", clientSideImpressionAnalytics=" + this.clientSideImpressionAnalytics + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$e;", "", "", "__typename", "Ls30/rl;", "tripsSavedItemPricePrimer", "<init>", "(Ljava/lang/String;Ls30/rl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/rl;", "()Ls30/rl;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$e, reason: from toString */
    public static final /* data */ class ItemPricePrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsSavedItemPricePrimer tripsSavedItemPricePrimer;

        public ItemPricePrimer(@NotNull String __typename, TripsSavedItemPricePrimer tripsSavedItemPricePrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsSavedItemPricePrimer = tripsSavedItemPricePrimer;
        }

        /* renamed from: a, reason: from getter */
        public final TripsSavedItemPricePrimer getTripsSavedItemPricePrimer() {
            return this.tripsSavedItemPricePrimer;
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
            if (!(other instanceof ItemPricePrimer)) {
                return false;
            }
            ItemPricePrimer itemPricePrimer = (ItemPricePrimer) other;
            return Intrinsics.m123810e(this.__typename, itemPricePrimer.__typename) && Intrinsics.m123810e(this.tripsSavedItemPricePrimer, itemPricePrimer.tripsSavedItemPricePrimer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsSavedItemPricePrimer tripsSavedItemPricePrimer = this.tripsSavedItemPricePrimer;
            return iHashCode + (tripsSavedItemPricePrimer == null ? 0 : tripsSavedItemPricePrimer.hashCode());
        }

        @NotNull
        public String toString() {
            return "ItemPricePrimer(__typename=" + this.__typename + ", tripsSavedItemPricePrimer=" + this.tripsSavedItemPricePrimer + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$f;", "", "", "__typename", "Ls30/bc;", "tripsIconToggle", "<init>", "(Ljava/lang/String;Ls30/bc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/bc;", "()Ls30/bc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$f, reason: from toString */
    public static final /* data */ class PriceAlertToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsIconToggle tripsIconToggle;

        public PriceAlertToggle(@NotNull String __typename, @NotNull TripsIconToggle tripsIconToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsIconToggle, "tripsIconToggle");
            this.__typename = __typename;
            this.tripsIconToggle = tripsIconToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsIconToggle getTripsIconToggle() {
            return this.tripsIconToggle;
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
            if (!(other instanceof PriceAlertToggle)) {
                return false;
            }
            PriceAlertToggle priceAlertToggle = (PriceAlertToggle) other;
            return Intrinsics.m123810e(this.__typename, priceAlertToggle.__typename) && Intrinsics.m123810e(this.tripsIconToggle, priceAlertToggle.tripsIconToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsIconToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceAlertToggle(__typename=" + this.__typename + ", tripsIconToggle=" + this.tripsIconToggle + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$g;", "", "", "__typename", "Ls30/k2;", "tripsActionOrActionContainerAction", "<init>", "(Ljava/lang/String;Ls30/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/k2;", "()Ls30/k2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$g, reason: from toString */
    public static final /* data */ class PrimaryAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsActionOrActionContainerAction tripsActionOrActionContainerAction;

        public PrimaryAction(@NotNull String __typename, @NotNull TripsActionOrActionContainerAction tripsActionOrActionContainerAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsActionOrActionContainerAction, "tripsActionOrActionContainerAction");
            this.__typename = __typename;
            this.tripsActionOrActionContainerAction = tripsActionOrActionContainerAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsActionOrActionContainerAction getTripsActionOrActionContainerAction() {
            return this.tripsActionOrActionContainerAction;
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
            if (!(other instanceof PrimaryAction)) {
                return false;
            }
            PrimaryAction primaryAction = (PrimaryAction) other;
            return Intrinsics.m123810e(this.__typename, primaryAction.__typename) && Intrinsics.m123810e(this.tripsActionOrActionContainerAction, primaryAction.tripsActionOrActionContainerAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsActionOrActionContainerAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryAction(__typename=" + this.__typename + ", tripsActionOrActionContainerAction=" + this.tripsActionOrActionContainerAction + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$h;", "", "", "__typename", "Ls30/k2;", "tripsActionOrActionContainerAction", "<init>", "(Ljava/lang/String;Ls30/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/k2;", "()Ls30/k2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$h, reason: from toString */
    public static final /* data */ class SecondaryAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsActionOrActionContainerAction tripsActionOrActionContainerAction;

        public SecondaryAction(@NotNull String __typename, @NotNull TripsActionOrActionContainerAction tripsActionOrActionContainerAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsActionOrActionContainerAction, "tripsActionOrActionContainerAction");
            this.__typename = __typename;
            this.tripsActionOrActionContainerAction = tripsActionOrActionContainerAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsActionOrActionContainerAction getTripsActionOrActionContainerAction() {
            return this.tripsActionOrActionContainerAction;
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
            if (!(other instanceof SecondaryAction)) {
                return false;
            }
            SecondaryAction secondaryAction = (SecondaryAction) other;
            return Intrinsics.m123810e(this.__typename, secondaryAction.__typename) && Intrinsics.m123810e(this.tripsActionOrActionContainerAction, secondaryAction.tripsActionOrActionContainerAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsActionOrActionContainerAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryAction(__typename=" + this.__typename + ", tripsActionOrActionContainerAction=" + this.tripsActionOrActionContainerAction + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$i;", "", "", "__typename", "Ls30/fm;", "tripsSignal", "<init>", "(Ljava/lang/String;Ls30/fm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/fm;", "()Ls30/fm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$i, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSignal tripsSignal;

        public Signal(@NotNull String __typename, @NotNull TripsSignal tripsSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSignal, "tripsSignal");
            this.__typename = __typename;
            this.tripsSignal = tripsSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSignal getTripsSignal() {
            return this.tripsSignal;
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
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.tripsSignal, signal.tripsSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", tripsSignal=" + this.tripsSignal + ")";
        }
    }

    /* compiled from: TripsImageSlimCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/pc$j;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.pc$j, reason: from toString */
    public static final /* data */ class Thumbnail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public Thumbnail(@NotNull String __typename, @NotNull Image image) {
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
            if (!(other instanceof Thumbnail)) {
                return false;
            }
            Thumbnail thumbnail = (Thumbnail) other;
            return Intrinsics.m123810e(this.__typename, thumbnail.__typename) && Intrinsics.m123810e(this.image, thumbnail.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Thumbnail(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    public TripsImageSlimCard(String str, List<String> list, Thumbnail thumbnail, List<Badge> list2, List<BadgeList> list3, PrimaryAction primaryAction, PriceAlertToggle priceAlertToggle, ItemPricePrimer itemPricePrimer, SecondaryAction secondaryAction, ImpressionTracking impressionTracking, kt3 kt3Var, CardIcon cardIcon, Signal signal) {
        this.primary = str;
        this.secondaries = list;
        this.thumbnail = thumbnail;
        this.badges = list2;
        this.badgeList = list3;
        this.primaryAction = primaryAction;
        this.priceAlertToggle = priceAlertToggle;
        this.itemPricePrimer = itemPricePrimer;
        this.secondaryAction = secondaryAction;
        this.impressionTracking = impressionTracking;
        this.state = kt3Var;
        this.cardIcon = cardIcon;
        this.signal = signal;
    }

    /* renamed from: a */
    public final List<BadgeList> m212044a() {
        return this.badgeList;
    }

    /* renamed from: b */
    public final List<Badge> m212045b() {
        return this.badges;
    }

    /* renamed from: c, reason: from getter */
    public final CardIcon getCardIcon() {
        return this.cardIcon;
    }

    /* renamed from: d, reason: from getter */
    public final ImpressionTracking getImpressionTracking() {
        return this.impressionTracking;
    }

    /* renamed from: e, reason: from getter */
    public final ItemPricePrimer getItemPricePrimer() {
        return this.itemPricePrimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsImageSlimCard)) {
            return false;
        }
        TripsImageSlimCard tripsImageSlimCard = (TripsImageSlimCard) other;
        return Intrinsics.m123810e(this.primary, tripsImageSlimCard.primary) && Intrinsics.m123810e(this.secondaries, tripsImageSlimCard.secondaries) && Intrinsics.m123810e(this.thumbnail, tripsImageSlimCard.thumbnail) && Intrinsics.m123810e(this.badges, tripsImageSlimCard.badges) && Intrinsics.m123810e(this.badgeList, tripsImageSlimCard.badgeList) && Intrinsics.m123810e(this.primaryAction, tripsImageSlimCard.primaryAction) && Intrinsics.m123810e(this.priceAlertToggle, tripsImageSlimCard.priceAlertToggle) && Intrinsics.m123810e(this.itemPricePrimer, tripsImageSlimCard.itemPricePrimer) && Intrinsics.m123810e(this.secondaryAction, tripsImageSlimCard.secondaryAction) && Intrinsics.m123810e(this.impressionTracking, tripsImageSlimCard.impressionTracking) && this.state == tripsImageSlimCard.state && Intrinsics.m123810e(this.cardIcon, tripsImageSlimCard.cardIcon) && Intrinsics.m123810e(this.signal, tripsImageSlimCard.signal);
    }

    /* renamed from: f, reason: from getter */
    public final PriceAlertToggle getPriceAlertToggle() {
        return this.priceAlertToggle;
    }

    /* renamed from: g, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: h, reason: from getter */
    public final PrimaryAction getPrimaryAction() {
        return this.primaryAction;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode3 = (iHashCode2 + (thumbnail == null ? 0 : thumbnail.hashCode())) * 31;
        List<Badge> list2 = this.badges;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<BadgeList> list3 = this.badgeList;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        PrimaryAction primaryAction = this.primaryAction;
        int iHashCode6 = (iHashCode5 + (primaryAction == null ? 0 : primaryAction.hashCode())) * 31;
        PriceAlertToggle priceAlertToggle = this.priceAlertToggle;
        int iHashCode7 = (iHashCode6 + (priceAlertToggle == null ? 0 : priceAlertToggle.hashCode())) * 31;
        ItemPricePrimer itemPricePrimer = this.itemPricePrimer;
        int iHashCode8 = (iHashCode7 + (itemPricePrimer == null ? 0 : itemPricePrimer.hashCode())) * 31;
        SecondaryAction secondaryAction = this.secondaryAction;
        int iHashCode9 = (iHashCode8 + (secondaryAction == null ? 0 : secondaryAction.hashCode())) * 31;
        ImpressionTracking impressionTracking = this.impressionTracking;
        int iHashCode10 = (iHashCode9 + (impressionTracking == null ? 0 : impressionTracking.hashCode())) * 31;
        kt3 kt3Var = this.state;
        int iHashCode11 = (iHashCode10 + (kt3Var == null ? 0 : kt3Var.hashCode())) * 31;
        CardIcon cardIcon = this.cardIcon;
        int iHashCode12 = (iHashCode11 + (cardIcon == null ? 0 : cardIcon.hashCode())) * 31;
        Signal signal = this.signal;
        return iHashCode12 + (signal != null ? signal.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<String> m212052i() {
        return this.secondaries;
    }

    /* renamed from: j, reason: from getter */
    public final SecondaryAction getSecondaryAction() {
        return this.secondaryAction;
    }

    /* renamed from: k, reason: from getter */
    public final Signal getSignal() {
        return this.signal;
    }

    /* renamed from: l, reason: from getter */
    public final kt3 getState() {
        return this.state;
    }

    /* renamed from: m, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    @NotNull
    public String toString() {
        return "TripsImageSlimCard(primary=" + this.primary + ", secondaries=" + this.secondaries + ", thumbnail=" + this.thumbnail + ", badges=" + this.badges + ", badgeList=" + this.badgeList + ", primaryAction=" + this.primaryAction + ", priceAlertToggle=" + this.priceAlertToggle + ", itemPricePrimer=" + this.itemPricePrimer + ", secondaryAction=" + this.secondaryAction + ", impressionTracking=" + this.impressionTracking + ", state=" + this.state + ", cardIcon=" + this.cardIcon + ", signal=" + this.signal + ")";
    }
}
