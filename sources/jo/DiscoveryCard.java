package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconRating;
import ge.EgdsImageLinkCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import s30.TripsSaveItem;
import sy.PropertyPrice;

/* compiled from: DiscoveryCard.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001:\u0010)&*+\u001a\u001c\u000e\", -\u001d./01B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJJ\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b\u001a\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b \u0010(¨\u00062"}, m122960d2 = {"Ljo/b2;", "Lma/m0;", "", "__typename", "Ljo/b2$j;", "onGenericDiscoveryCard", "Ljo/b2$h;", "onDemandSurgeCard", "Ljo/b2$i;", "onEGDSImageLinkCard", "Ljo/b2$k;", "onGenericDismissibleDiscoveryCard", "<init>", "(Ljava/lang/String;Ljo/b2$j;Ljo/b2$h;Ljo/b2$i;Ljo/b2$k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljo/b2$j;Ljo/b2$h;Ljo/b2$i;Ljo/b2$k;)Ljo/b2;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ljo/b2$j;", "()Ljo/b2$j;", PhoneLaunchActivity.TAG, "Ljo/b2$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljo/b2$h;", "Ljo/b2$i;", "()Ljo/b2$i;", "h", "Ljo/b2$k;", "()Ljo/b2$k;", "j", "i", "k", "l", "o", "m", "b", "n", "p", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.b2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnGenericDiscoveryCard onGenericDiscoveryCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnDemandSurgeCard onDemandSurgeCard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnEGDSImageLinkCard onEGDSImageLinkCard;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard;

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$a;", "", "", "__typename", "Ljo/c2;", "discoveryCardBadges", "<init>", "(Ljava/lang/String;Ljo/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/c2;", "()Ljo/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$a, reason: from toString */
    public static final /* data */ class Badges {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryCardBadges discoveryCardBadges;

        public Badges(@NotNull String __typename, @NotNull DiscoveryCardBadges discoveryCardBadges) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryCardBadges, "discoveryCardBadges");
            this.__typename = __typename;
            this.discoveryCardBadges = discoveryCardBadges;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryCardBadges getDiscoveryCardBadges() {
            return this.discoveryCardBadges;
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
            if (!(other instanceof Badges)) {
                return false;
            }
            Badges badges = (Badges) other;
            return Intrinsics.m123810e(this.__typename, badges.__typename) && Intrinsics.m123810e(this.discoveryCardBadges, badges.discoveryCardBadges);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryCardBadges.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badges(__typename=" + this.__typename + ", discoveryCardBadges=" + this.discoveryCardBadges + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$b;", "", "", "__typename", "Ljo/a9;", "discoveryUILinkAction", "<init>", "(Ljava/lang/String;Ljo/a9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/a9;", "()Ljo/a9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$b, reason: from toString */
    public static final /* data */ class CardAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryUILinkAction discoveryUILinkAction;

        public CardAction(@NotNull String __typename, @NotNull DiscoveryUILinkAction discoveryUILinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryUILinkAction, "discoveryUILinkAction");
            this.__typename = __typename;
            this.discoveryUILinkAction = discoveryUILinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryUILinkAction getDiscoveryUILinkAction() {
            return this.discoveryUILinkAction;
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
            if (!(other instanceof CardAction)) {
                return false;
            }
            CardAction cardAction = (CardAction) other;
            return Intrinsics.m123810e(this.__typename, cardAction.__typename) && Intrinsics.m123810e(this.discoveryUILinkAction, cardAction.discoveryUILinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryUILinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardAction(__typename=" + this.__typename + ", discoveryUILinkAction=" + this.discoveryUILinkAction + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$c;", "", "", "__typename", "Ljo/s3;", "discoveryDetailsList", "<init>", "(Ljava/lang/String;Ljo/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/s3;", "()Ljo/s3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$c, reason: from toString */
    public static final /* data */ class DetailsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryDetailsList discoveryDetailsList;

        public DetailsList(@NotNull String __typename, @NotNull DiscoveryDetailsList discoveryDetailsList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryDetailsList, "discoveryDetailsList");
            this.__typename = __typename;
            this.discoveryDetailsList = discoveryDetailsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryDetailsList getDiscoveryDetailsList() {
            return this.discoveryDetailsList;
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
            if (!(other instanceof DetailsList)) {
                return false;
            }
            DetailsList detailsList = (DetailsList) other;
            return Intrinsics.m123810e(this.__typename, detailsList.__typename) && Intrinsics.m123810e(this.discoveryDetailsList, detailsList.discoveryDetailsList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryDetailsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsList(__typename=" + this.__typename + ", discoveryDetailsList=" + this.discoveryDetailsList + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$d;", "", "", "__typename", "Ljo/a5;", "discoveryHeading", "<init>", "(Ljava/lang/String;Ljo/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/a5;", "()Ljo/a5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$d, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryHeading discoveryHeading;

        public Heading(@NotNull String __typename, @NotNull DiscoveryHeading discoveryHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryHeading, "discoveryHeading");
            this.__typename = __typename;
            this.discoveryHeading = discoveryHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryHeading getDiscoveryHeading() {
            return this.discoveryHeading;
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
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.discoveryHeading, heading.discoveryHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", discoveryHeading=" + this.discoveryHeading + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$e;", "", "", "__typename", "Ljo/c3;", "discoveryClientSideAnalytics", "<init>", "(Ljava/lang/String;Ljo/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/c3;", "()Ljo/c3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$e, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryClientSideAnalytics discoveryClientSideAnalytics;

        public Impression(@NotNull String __typename, @NotNull DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryClientSideAnalytics, "discoveryClientSideAnalytics");
            this.__typename = __typename;
            this.discoveryClientSideAnalytics = discoveryClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getDiscoveryClientSideAnalytics() {
            return this.discoveryClientSideAnalytics;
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
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.discoveryClientSideAnalytics, impression.discoveryClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", discoveryClientSideAnalytics=" + this.discoveryClientSideAnalytics + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$f;", "", "", "__typename", "Lsy/nm;", "propertyPrice", "<init>", "(Ljava/lang/String;Lsy/nm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/nm;", "()Lsy/nm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$f, reason: from toString */
    public static final /* data */ class LegacyPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPrice propertyPrice;

        public LegacyPrice(@NotNull String __typename, @NotNull PropertyPrice propertyPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPrice, "propertyPrice");
            this.__typename = __typename;
            this.propertyPrice = propertyPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyPrice getPropertyPrice() {
            return this.propertyPrice;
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
            if (!(other instanceof LegacyPrice)) {
                return false;
            }
            LegacyPrice legacyPrice = (LegacyPrice) other;
            return Intrinsics.m123810e(this.__typename, legacyPrice.__typename) && Intrinsics.m123810e(this.propertyPrice, legacyPrice.propertyPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegacyPrice(__typename=" + this.__typename + ", propertyPrice=" + this.propertyPrice + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$g;", "", "", "__typename", "Ljo/y2;", "discoveryCardMedia", "<init>", "(Ljava/lang/String;Ljo/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/y2;", "()Ljo/y2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$g, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryCardMedia discoveryCardMedia;

        public Media(@NotNull String __typename, @NotNull DiscoveryCardMedia discoveryCardMedia) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryCardMedia, "discoveryCardMedia");
            this.__typename = __typename;
            this.discoveryCardMedia = discoveryCardMedia;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryCardMedia getDiscoveryCardMedia() {
            return this.discoveryCardMedia;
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
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.discoveryCardMedia, media.discoveryCardMedia);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryCardMedia.hashCode();
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", discoveryCardMedia=" + this.discoveryCardMedia + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$h;", "", "", "__typename", "Ljo/x;", "demandSurgeCard", "<init>", "(Ljava/lang/String;Ljo/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/x;", "()Ljo/x;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$h, reason: from toString */
    public static final /* data */ class OnDemandSurgeCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DemandSurgeCard demandSurgeCard;

        public OnDemandSurgeCard(@NotNull String __typename, @NotNull DemandSurgeCard demandSurgeCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(demandSurgeCard, "demandSurgeCard");
            this.__typename = __typename;
            this.demandSurgeCard = demandSurgeCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DemandSurgeCard getDemandSurgeCard() {
            return this.demandSurgeCard;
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
            if (!(other instanceof OnDemandSurgeCard)) {
                return false;
            }
            OnDemandSurgeCard onDemandSurgeCard = (OnDemandSurgeCard) other;
            return Intrinsics.m123810e(this.__typename, onDemandSurgeCard.__typename) && Intrinsics.m123810e(this.demandSurgeCard, onDemandSurgeCard.demandSurgeCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.demandSurgeCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDemandSurgeCard(__typename=" + this.__typename + ", demandSurgeCard=" + this.demandSurgeCard + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$i;", "", "", "__typename", "Lge/s4;", "egdsImageLinkCard", "<init>", "(Ljava/lang/String;Lge/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s4;", "()Lge/s4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$i, reason: from toString */
    public static final /* data */ class OnEGDSImageLinkCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsImageLinkCard egdsImageLinkCard;

        public OnEGDSImageLinkCard(@NotNull String __typename, @NotNull EgdsImageLinkCard egdsImageLinkCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsImageLinkCard, "egdsImageLinkCard");
            this.__typename = __typename;
            this.egdsImageLinkCard = egdsImageLinkCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsImageLinkCard getEgdsImageLinkCard() {
            return this.egdsImageLinkCard;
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
            if (!(other instanceof OnEGDSImageLinkCard)) {
                return false;
            }
            OnEGDSImageLinkCard onEGDSImageLinkCard = (OnEGDSImageLinkCard) other;
            return Intrinsics.m123810e(this.__typename, onEGDSImageLinkCard.__typename) && Intrinsics.m123810e(this.egdsImageLinkCard, onEGDSImageLinkCard.egdsImageLinkCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsImageLinkCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSImageLinkCard(__typename=" + this.__typename + ", egdsImageLinkCard=" + this.egdsImageLinkCard + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ²\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b+\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b.\u00108R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b6\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b4\u0010E\u001a\u0004\b>\u0010FR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b<\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bH\u0010J\u001a\u0004\b2\u0010KR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bL\u0010NR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\bP\u0010Q¨\u0006R"}, m122960d2 = {"Ljo/b2$j;", "", "", "__typename", "id", "Ljo/b2$d;", "heading", "Ljo/b2$g;", "media", "Ljo/b2$a;", "badges", "Ljo/b2$c;", "detailsList", "Ljo/b2$l;", "rating", "Ljo/b2$f;", "legacyPrice", "Ljo/b2$o;", "tripSaveItem", "Ljo/b2$e;", "impression", "Ljo/b2$m;", "render", "Ljo/b2$b;", "cardAction", "Ljo/b2$n;", "starRating", "Ljo/b2$p;", "uniqueness", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljo/b2$d;Ljo/b2$g;Ljo/b2$a;Ljo/b2$c;Ljo/b2$l;Ljo/b2$f;Ljo/b2$o;Ljo/b2$e;Ljo/b2$m;Ljo/b2$b;Ljo/b2$n;Ljo/b2$p;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljo/b2$d;Ljo/b2$g;Ljo/b2$a;Ljo/b2$c;Ljo/b2$l;Ljo/b2$f;Ljo/b2$o;Ljo/b2$e;Ljo/b2$m;Ljo/b2$b;Ljo/b2$n;Ljo/b2$p;)Ljo/b2$j;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "p", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/b2$d;", PhoneLaunchActivity.TAG, "()Ljo/b2$d;", "d", "Ljo/b2$g;", "j", "()Ljo/b2$g;", "e", "Ljo/b2$a;", "()Ljo/b2$a;", "Ljo/b2$c;", "()Ljo/b2$c;", "Ljo/b2$l;", "k", "()Ljo/b2$l;", "h", "Ljo/b2$f;", "i", "()Ljo/b2$f;", "Ljo/b2$o;", "n", "()Ljo/b2$o;", "Ljo/b2$e;", "()Ljo/b2$e;", "Ljo/b2$m;", "l", "()Ljo/b2$m;", "Ljo/b2$b;", "()Ljo/b2$b;", "m", "Ljo/b2$n;", "()Ljo/b2$n;", "Ljo/b2$p;", "o", "()Ljo/b2$p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$j, reason: from toString */
    public static final /* data */ class OnGenericDiscoveryCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Heading heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Media media;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Badges badges;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final DetailsList detailsList;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Rating rating;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final LegacyPrice legacyPrice;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final TripSaveItem tripSaveItem;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final Impression impression;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final Render render;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardAction cardAction;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final StarRating starRating;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final Uniqueness uniqueness;

        public OnGenericDiscoveryCard(@NotNull String __typename, String str, Heading heading, Media media, Badges badges, DetailsList detailsList, Rating rating, LegacyPrice legacyPrice, TripSaveItem tripSaveItem, @NotNull Impression impression, Render render, @NotNull CardAction cardAction, StarRating starRating, Uniqueness uniqueness) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(impression, "impression");
            Intrinsics.checkNotNullParameter(cardAction, "cardAction");
            this.__typename = __typename;
            this.id = str;
            this.heading = heading;
            this.media = media;
            this.badges = badges;
            this.detailsList = detailsList;
            this.rating = rating;
            this.legacyPrice = legacyPrice;
            this.tripSaveItem = tripSaveItem;
            this.impression = impression;
            this.render = render;
            this.cardAction = cardAction;
            this.starRating = starRating;
            this.uniqueness = uniqueness;
        }

        @NotNull
        /* renamed from: a */
        public final OnGenericDiscoveryCard m111674a(@NotNull String __typename, String id4, Heading heading, Media media, Badges badges, DetailsList detailsList, Rating rating, LegacyPrice legacyPrice, TripSaveItem tripSaveItem, @NotNull Impression impression, Render render, @NotNull CardAction cardAction, StarRating starRating, Uniqueness uniqueness) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(impression, "impression");
            Intrinsics.checkNotNullParameter(cardAction, "cardAction");
            return new OnGenericDiscoveryCard(__typename, id4, heading, media, badges, detailsList, rating, legacyPrice, tripSaveItem, impression, render, cardAction, starRating, uniqueness);
        }

        /* renamed from: c, reason: from getter */
        public final Badges getBadges() {
            return this.badges;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CardAction getCardAction() {
            return this.cardAction;
        }

        /* renamed from: e, reason: from getter */
        public final DetailsList getDetailsList() {
            return this.detailsList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnGenericDiscoveryCard)) {
                return false;
            }
            OnGenericDiscoveryCard onGenericDiscoveryCard = (OnGenericDiscoveryCard) other;
            return Intrinsics.m123810e(this.__typename, onGenericDiscoveryCard.__typename) && Intrinsics.m123810e(this.id, onGenericDiscoveryCard.id) && Intrinsics.m123810e(this.heading, onGenericDiscoveryCard.heading) && Intrinsics.m123810e(this.media, onGenericDiscoveryCard.media) && Intrinsics.m123810e(this.badges, onGenericDiscoveryCard.badges) && Intrinsics.m123810e(this.detailsList, onGenericDiscoveryCard.detailsList) && Intrinsics.m123810e(this.rating, onGenericDiscoveryCard.rating) && Intrinsics.m123810e(this.legacyPrice, onGenericDiscoveryCard.legacyPrice) && Intrinsics.m123810e(this.tripSaveItem, onGenericDiscoveryCard.tripSaveItem) && Intrinsics.m123810e(this.impression, onGenericDiscoveryCard.impression) && Intrinsics.m123810e(this.render, onGenericDiscoveryCard.render) && Intrinsics.m123810e(this.cardAction, onGenericDiscoveryCard.cardAction) && Intrinsics.m123810e(this.starRating, onGenericDiscoveryCard.starRating) && Intrinsics.m123810e(this.uniqueness, onGenericDiscoveryCard.uniqueness);
        }

        /* renamed from: f, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        /* renamed from: g, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final Impression getImpression() {
            return this.impression;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.id;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Heading heading = this.heading;
            int iHashCode3 = (iHashCode2 + (heading == null ? 0 : heading.hashCode())) * 31;
            Media media = this.media;
            int iHashCode4 = (iHashCode3 + (media == null ? 0 : media.hashCode())) * 31;
            Badges badges = this.badges;
            int iHashCode5 = (iHashCode4 + (badges == null ? 0 : badges.hashCode())) * 31;
            DetailsList detailsList = this.detailsList;
            int iHashCode6 = (iHashCode5 + (detailsList == null ? 0 : detailsList.hashCode())) * 31;
            Rating rating = this.rating;
            int iHashCode7 = (iHashCode6 + (rating == null ? 0 : rating.hashCode())) * 31;
            LegacyPrice legacyPrice = this.legacyPrice;
            int iHashCode8 = (iHashCode7 + (legacyPrice == null ? 0 : legacyPrice.hashCode())) * 31;
            TripSaveItem tripSaveItem = this.tripSaveItem;
            int iHashCode9 = (((iHashCode8 + (tripSaveItem == null ? 0 : tripSaveItem.hashCode())) * 31) + this.impression.hashCode()) * 31;
            Render render = this.render;
            int iHashCode10 = (((iHashCode9 + (render == null ? 0 : render.hashCode())) * 31) + this.cardAction.hashCode()) * 31;
            StarRating starRating = this.starRating;
            int iHashCode11 = (iHashCode10 + (starRating == null ? 0 : starRating.hashCode())) * 31;
            Uniqueness uniqueness = this.uniqueness;
            return iHashCode11 + (uniqueness != null ? uniqueness.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final LegacyPrice getLegacyPrice() {
            return this.legacyPrice;
        }

        /* renamed from: j, reason: from getter */
        public final Media getMedia() {
            return this.media;
        }

        /* renamed from: k, reason: from getter */
        public final Rating getRating() {
            return this.rating;
        }

        /* renamed from: l, reason: from getter */
        public final Render getRender() {
            return this.render;
        }

        /* renamed from: m, reason: from getter */
        public final StarRating getStarRating() {
            return this.starRating;
        }

        /* renamed from: n, reason: from getter */
        public final TripSaveItem getTripSaveItem() {
            return this.tripSaveItem;
        }

        /* renamed from: o, reason: from getter */
        public final Uniqueness getUniqueness() {
            return this.uniqueness;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "OnGenericDiscoveryCard(__typename=" + this.__typename + ", id=" + this.id + ", heading=" + this.heading + ", media=" + this.media + ", badges=" + this.badges + ", detailsList=" + this.detailsList + ", rating=" + this.rating + ", legacyPrice=" + this.legacyPrice + ", tripSaveItem=" + this.tripSaveItem + ", impression=" + this.impression + ", render=" + this.render + ", cardAction=" + this.cardAction + ", starRating=" + this.starRating + ", uniqueness=" + this.uniqueness + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$k;", "", "", "__typename", "Ljo/q9;", "genericDismissibleDiscoveryCard", "<init>", "(Ljava/lang/String;Ljo/q9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/q9;", "()Ljo/q9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$k, reason: from toString */
    public static final /* data */ class OnGenericDismissibleDiscoveryCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard;

        public OnGenericDismissibleDiscoveryCard(@NotNull String __typename, @NotNull GenericDismissibleDiscoveryCard genericDismissibleDiscoveryCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(genericDismissibleDiscoveryCard, "genericDismissibleDiscoveryCard");
            this.__typename = __typename;
            this.genericDismissibleDiscoveryCard = genericDismissibleDiscoveryCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GenericDismissibleDiscoveryCard getGenericDismissibleDiscoveryCard() {
            return this.genericDismissibleDiscoveryCard;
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
            if (!(other instanceof OnGenericDismissibleDiscoveryCard)) {
                return false;
            }
            OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard = (OnGenericDismissibleDiscoveryCard) other;
            return Intrinsics.m123810e(this.__typename, onGenericDismissibleDiscoveryCard.__typename) && Intrinsics.m123810e(this.genericDismissibleDiscoveryCard, onGenericDismissibleDiscoveryCard.genericDismissibleDiscoveryCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.genericDismissibleDiscoveryCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnGenericDismissibleDiscoveryCard(__typename=" + this.__typename + ", genericDismissibleDiscoveryCard=" + this.genericDismissibleDiscoveryCard + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$l;", "", "", "__typename", "Ljo/r7;", "discoveryRatingSummary", "<init>", "(Ljava/lang/String;Ljo/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/r7;", "()Ljo/r7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$l, reason: from toString */
    public static final /* data */ class Rating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryRatingSummary discoveryRatingSummary;

        public Rating(@NotNull String __typename, @NotNull DiscoveryRatingSummary discoveryRatingSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryRatingSummary, "discoveryRatingSummary");
            this.__typename = __typename;
            this.discoveryRatingSummary = discoveryRatingSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryRatingSummary getDiscoveryRatingSummary() {
            return this.discoveryRatingSummary;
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
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.m123810e(this.__typename, rating.__typename) && Intrinsics.m123810e(this.discoveryRatingSummary, rating.discoveryRatingSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryRatingSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rating(__typename=" + this.__typename + ", discoveryRatingSummary=" + this.discoveryRatingSummary + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$m;", "", "", "__typename", "Ljo/c3;", "discoveryClientSideAnalytics", "<init>", "(Ljava/lang/String;Ljo/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/c3;", "()Ljo/c3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$m, reason: from toString */
    public static final /* data */ class Render {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryClientSideAnalytics discoveryClientSideAnalytics;

        public Render(@NotNull String __typename, @NotNull DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryClientSideAnalytics, "discoveryClientSideAnalytics");
            this.__typename = __typename;
            this.discoveryClientSideAnalytics = discoveryClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getDiscoveryClientSideAnalytics() {
            return this.discoveryClientSideAnalytics;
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
            if (!(other instanceof Render)) {
                return false;
            }
            Render render = (Render) other;
            return Intrinsics.m123810e(this.__typename, render.__typename) && Intrinsics.m123810e(this.discoveryClientSideAnalytics, render.discoveryClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Render(__typename=" + this.__typename + ", discoveryClientSideAnalytics=" + this.discoveryClientSideAnalytics + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$n;", "", "", "__typename", "Lge/i4;", "egdsIconRating", "<init>", "(Ljava/lang/String;Lge/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i4;", "()Lge/i4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$n, reason: from toString */
    public static final /* data */ class StarRating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsIconRating egdsIconRating;

        public StarRating(@NotNull String __typename, EgdsIconRating egdsIconRating) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsIconRating = egdsIconRating;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsIconRating getEgdsIconRating() {
            return this.egdsIconRating;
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
            if (!(other instanceof StarRating)) {
                return false;
            }
            StarRating starRating = (StarRating) other;
            return Intrinsics.m123810e(this.__typename, starRating.__typename) && Intrinsics.m123810e(this.egdsIconRating, starRating.egdsIconRating);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsIconRating egdsIconRating = this.egdsIconRating;
            return iHashCode + (egdsIconRating == null ? 0 : egdsIconRating.hashCode());
        }

        @NotNull
        public String toString() {
            return "StarRating(__typename=" + this.__typename + ", egdsIconRating=" + this.egdsIconRating + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ljo/b2$o;", "", "", "__typename", "Ls30/zj;", "tripsSaveItem", "<init>", "(Ljava/lang/String;Ls30/zj;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ls30/zj;)Ljo/b2$o;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ls30/zj;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/zj;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$o, reason: from toString */
    public static final /* data */ class TripSaveItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSaveItem tripsSaveItem;

        public TripSaveItem(@NotNull String __typename, @NotNull TripsSaveItem tripsSaveItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            this.__typename = __typename;
            this.tripsSaveItem = tripsSaveItem;
        }

        /* renamed from: b */
        public static /* synthetic */ TripSaveItem m111697b(TripSaveItem tripSaveItem, String str, TripsSaveItem tripsSaveItem, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripSaveItem.__typename;
            }
            if ((i14 & 2) != 0) {
                tripsSaveItem = tripSaveItem.tripsSaveItem;
            }
            return tripSaveItem.m111698a(str, tripsSaveItem);
        }

        @NotNull
        /* renamed from: a */
        public final TripSaveItem m111698a(@NotNull String __typename, @NotNull TripsSaveItem tripsSaveItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
            return new TripSaveItem(__typename, tripsSaveItem);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TripsSaveItem getTripsSaveItem() {
            return this.tripsSaveItem;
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
            if (!(other instanceof TripSaveItem)) {
                return false;
            }
            TripSaveItem tripSaveItem = (TripSaveItem) other;
            return Intrinsics.m123810e(this.__typename, tripSaveItem.__typename) && Intrinsics.m123810e(this.tripsSaveItem, tripSaveItem.tripsSaveItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSaveItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripSaveItem(__typename=" + this.__typename + ", tripsSaveItem=" + this.tripsSaveItem + ")";
        }
    }

    /* compiled from: DiscoveryCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/b2$p;", "", "", "__typename", "Ljo/o7;", "discoveryProductUniqueness", "<init>", "(Ljava/lang/String;Ljo/o7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/o7;", "()Ljo/o7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.b2$p, reason: from toString */
    public static final /* data */ class Uniqueness {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryProductUniqueness discoveryProductUniqueness;

        public Uniqueness(@NotNull String __typename, @NotNull DiscoveryProductUniqueness discoveryProductUniqueness) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryProductUniqueness, "discoveryProductUniqueness");
            this.__typename = __typename;
            this.discoveryProductUniqueness = discoveryProductUniqueness;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryProductUniqueness getDiscoveryProductUniqueness() {
            return this.discoveryProductUniqueness;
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
            if (!(other instanceof Uniqueness)) {
                return false;
            }
            Uniqueness uniqueness = (Uniqueness) other;
            return Intrinsics.m123810e(this.__typename, uniqueness.__typename) && Intrinsics.m123810e(this.discoveryProductUniqueness, uniqueness.discoveryProductUniqueness);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryProductUniqueness.hashCode();
        }

        @NotNull
        public String toString() {
            return "Uniqueness(__typename=" + this.__typename + ", discoveryProductUniqueness=" + this.discoveryProductUniqueness + ")";
        }
    }

    public DiscoveryCard(@NotNull String __typename, OnGenericDiscoveryCard onGenericDiscoveryCard, OnDemandSurgeCard onDemandSurgeCard, OnEGDSImageLinkCard onEGDSImageLinkCard, OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onGenericDiscoveryCard = onGenericDiscoveryCard;
        this.onDemandSurgeCard = onDemandSurgeCard;
        this.onEGDSImageLinkCard = onEGDSImageLinkCard;
        this.onGenericDismissibleDiscoveryCard = onGenericDismissibleDiscoveryCard;
    }

    /* renamed from: b */
    public static /* synthetic */ DiscoveryCard m111648b(DiscoveryCard discoveryCard, String str, OnGenericDiscoveryCard onGenericDiscoveryCard, OnDemandSurgeCard onDemandSurgeCard, OnEGDSImageLinkCard onEGDSImageLinkCard, OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = discoveryCard.__typename;
        }
        if ((i14 & 2) != 0) {
            onGenericDiscoveryCard = discoveryCard.onGenericDiscoveryCard;
        }
        if ((i14 & 4) != 0) {
            onDemandSurgeCard = discoveryCard.onDemandSurgeCard;
        }
        if ((i14 & 8) != 0) {
            onEGDSImageLinkCard = discoveryCard.onEGDSImageLinkCard;
        }
        if ((i14 & 16) != 0) {
            onGenericDismissibleDiscoveryCard = discoveryCard.onGenericDismissibleDiscoveryCard;
        }
        OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard2 = onGenericDismissibleDiscoveryCard;
        OnDemandSurgeCard onDemandSurgeCard2 = onDemandSurgeCard;
        return discoveryCard.m111649a(str, onGenericDiscoveryCard, onDemandSurgeCard2, onEGDSImageLinkCard, onGenericDismissibleDiscoveryCard2);
    }

    @NotNull
    /* renamed from: a */
    public final DiscoveryCard m111649a(@NotNull String __typename, OnGenericDiscoveryCard onGenericDiscoveryCard, OnDemandSurgeCard onDemandSurgeCard, OnEGDSImageLinkCard onEGDSImageLinkCard, OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new DiscoveryCard(__typename, onGenericDiscoveryCard, onDemandSurgeCard, onEGDSImageLinkCard, onGenericDismissibleDiscoveryCard);
    }

    /* renamed from: c, reason: from getter */
    public final OnDemandSurgeCard getOnDemandSurgeCard() {
        return this.onDemandSurgeCard;
    }

    /* renamed from: d, reason: from getter */
    public final OnEGDSImageLinkCard getOnEGDSImageLinkCard() {
        return this.onEGDSImageLinkCard;
    }

    /* renamed from: e, reason: from getter */
    public final OnGenericDiscoveryCard getOnGenericDiscoveryCard() {
        return this.onGenericDiscoveryCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryCard)) {
            return false;
        }
        DiscoveryCard discoveryCard = (DiscoveryCard) other;
        return Intrinsics.m123810e(this.__typename, discoveryCard.__typename) && Intrinsics.m123810e(this.onGenericDiscoveryCard, discoveryCard.onGenericDiscoveryCard) && Intrinsics.m123810e(this.onDemandSurgeCard, discoveryCard.onDemandSurgeCard) && Intrinsics.m123810e(this.onEGDSImageLinkCard, discoveryCard.onEGDSImageLinkCard) && Intrinsics.m123810e(this.onGenericDismissibleDiscoveryCard, discoveryCard.onGenericDismissibleDiscoveryCard);
    }

    /* renamed from: f, reason: from getter */
    public final OnGenericDismissibleDiscoveryCard getOnGenericDismissibleDiscoveryCard() {
        return this.onGenericDismissibleDiscoveryCard;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnGenericDiscoveryCard onGenericDiscoveryCard = this.onGenericDiscoveryCard;
        int iHashCode2 = (iHashCode + (onGenericDiscoveryCard == null ? 0 : onGenericDiscoveryCard.hashCode())) * 31;
        OnDemandSurgeCard onDemandSurgeCard = this.onDemandSurgeCard;
        int iHashCode3 = (iHashCode2 + (onDemandSurgeCard == null ? 0 : onDemandSurgeCard.hashCode())) * 31;
        OnEGDSImageLinkCard onEGDSImageLinkCard = this.onEGDSImageLinkCard;
        int iHashCode4 = (iHashCode3 + (onEGDSImageLinkCard == null ? 0 : onEGDSImageLinkCard.hashCode())) * 31;
        OnGenericDismissibleDiscoveryCard onGenericDismissibleDiscoveryCard = this.onGenericDismissibleDiscoveryCard;
        return iHashCode4 + (onGenericDismissibleDiscoveryCard != null ? onGenericDismissibleDiscoveryCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DiscoveryCard(__typename=" + this.__typename + ", onGenericDiscoveryCard=" + this.onGenericDiscoveryCard + ", onDemandSurgeCard=" + this.onDemandSurgeCard + ", onEGDSImageLinkCard=" + this.onEGDSImageLinkCard + ", onGenericDismissibleDiscoveryCard=" + this.onGenericDismissibleDiscoveryCard + ")";
    }
}
