package p756xx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p587rx.APIClientAccessibility;
import p825zx.ShoppingProductJoinListContainer;

/* compiled from: APIDealsTrackingCard.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\n\"&+. 8$(14B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b \u00100R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b1\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b$\u0010<¨\u0006="}, m122960d2 = {"Lxx/a;", "Lma/m0;", "Lxx/a$c;", "dealsTrackingCardAction", "Lxx/a$a;", "dealsBadge", "Lxx/a$g;", "notificationBadge", "Lxx/a$h;", "priceSection", "Lxx/a$d;", "dealsTrackingCardPrimary", "", "", "secondaries", "subscriptionId", "Lxx/a$b;", "dealsTrackingAccessibility", "Lxx/a$e;", "displayAnalytics", "<init>", "(Lxx/a$c;Lxx/a$a;Lxx/a$g;Lxx/a$h;Lxx/a$d;Ljava/util/List;Ljava/lang/String;Lxx/a$b;Lxx/a$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lxx/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxx/a$c;", "e", "Lxx/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxx/a$a;", PhoneLaunchActivity.TAG, "Lxx/a$g;", "()Lxx/a$g;", "g", "Lxx/a$h;", "()Lxx/a$h;", "h", "Lxx/a$d;", "()Lxx/a$d;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Ljava/lang/String;", "k", "Lxx/a$b;", "b", "()Lxx/a$b;", "l", "Lxx/a$e;", "()Lxx/a$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xx.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIDealsTrackingCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsTrackingCardAction dealsTrackingCardAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DealsBadge dealsBadge;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final NotificationBadge notificationBadge;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PriceSection priceSection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsTrackingCardPrimary dealsTrackingCardPrimary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final DealsTrackingAccessibility dealsTrackingAccessibility;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final DisplayAnalytics displayAnalytics;

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$a;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$a, reason: from toString */
    public static final /* data */ class DealsBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public DealsBadge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBadge, "egdsBadge");
            this.__typename = __typename;
            this.egdsBadge = egdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBadge getEgdsBadge() {
            return this.egdsBadge;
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
            if (!(other instanceof DealsBadge)) {
                return false;
            }
            DealsBadge dealsBadge = (DealsBadge) other;
            return Intrinsics.m123810e(this.__typename, dealsBadge.__typename) && Intrinsics.m123810e(this.egdsBadge, dealsBadge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsBadge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$b;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$b, reason: from toString */
    public static final /* data */ class DealsTrackingAccessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public DealsTrackingAccessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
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
            if (!(other instanceof DealsTrackingAccessibility)) {
                return false;
            }
            DealsTrackingAccessibility dealsTrackingAccessibility = (DealsTrackingAccessibility) other;
            return Intrinsics.m123810e(this.__typename, dealsTrackingAccessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, dealsTrackingAccessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsTrackingAccessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$c;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$c, reason: from toString */
    public static final /* data */ class DealsTrackingCardAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductJoinListContainer shoppingProductJoinListContainer;

        public DealsTrackingCardAction(@NotNull String __typename, @NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "shoppingProductJoinListContainer");
            this.__typename = __typename;
            this.shoppingProductJoinListContainer = shoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductJoinListContainer getShoppingProductJoinListContainer() {
            return this.shoppingProductJoinListContainer;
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
            if (!(other instanceof DealsTrackingCardAction)) {
                return false;
            }
            DealsTrackingCardAction dealsTrackingCardAction = (DealsTrackingCardAction) other;
            return Intrinsics.m123810e(this.__typename, dealsTrackingCardAction.__typename) && Intrinsics.m123810e(this.shoppingProductJoinListContainer, dealsTrackingCardAction.shoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsTrackingCardAction(__typename=" + this.__typename + ", shoppingProductJoinListContainer=" + this.shoppingProductJoinListContainer + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$d;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$d, reason: from toString */
    public static final /* data */ class DealsTrackingCardPrimary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public DealsTrackingCardPrimary(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof DealsTrackingCardPrimary)) {
                return false;
            }
            DealsTrackingCardPrimary dealsTrackingCardPrimary = (DealsTrackingCardPrimary) other;
            return Intrinsics.m123810e(this.__typename, dealsTrackingCardPrimary.__typename) && Intrinsics.m123810e(this.egdsHeading, dealsTrackingCardPrimary.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealsTrackingCardPrimary(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$e;", "", "", "__typename", "Lxx/m;", "egcsClickStreamEvent", "<init>", "(Ljava/lang/String;Lxx/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxx/m;", "()Lxx/m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$e, reason: from toString */
    public static final /* data */ class DisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgcsClickStreamEvent egcsClickStreamEvent;

        public DisplayAnalytics(@NotNull String __typename, @NotNull EgcsClickStreamEvent egcsClickStreamEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egcsClickStreamEvent, "egcsClickStreamEvent");
            this.__typename = __typename;
            this.egcsClickStreamEvent = egcsClickStreamEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgcsClickStreamEvent getEgcsClickStreamEvent() {
            return this.egcsClickStreamEvent;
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
            if (!(other instanceof DisplayAnalytics)) {
                return false;
            }
            DisplayAnalytics displayAnalytics = (DisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytics.__typename) && Intrinsics.m123810e(this.egcsClickStreamEvent, displayAnalytics.egcsClickStreamEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egcsClickStreamEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics(__typename=" + this.__typename + ", egcsClickStreamEvent=" + this.egcsClickStreamEvent + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$f;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$f, reason: from toString */
    public static final /* data */ class MainPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public MainPrice(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof MainPrice)) {
                return false;
            }
            MainPrice mainPrice = (MainPrice) other;
            return Intrinsics.m123810e(this.__typename, mainPrice.__typename) && Intrinsics.m123810e(this.egdsStylizedText, mainPrice.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "MainPrice(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lxx/a$g;", "", "", "visible", "<init>", "(Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$g, reason: from toString */
    public static final /* data */ class NotificationBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean visible;

        public NotificationBadge(Boolean bool) {
            this.visible = bool;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getVisible() {
            return this.visible;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotificationBadge) && Intrinsics.m123810e(this.visible, ((NotificationBadge) other).visible);
        }

        public int hashCode() {
            Boolean bool = this.visible;
            if (bool == null) {
                return 0;
            }
            return bool.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotificationBadge(visible=" + this.visible + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lxx/a$h;", "", "Lxx/a$f;", "mainPrice", "Lxx/a$i;", "primaryText", "Lxx/a$j;", "secondaryText", "<init>", "(Lxx/a$f;Lxx/a$i;Lxx/a$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxx/a$f;", "()Lxx/a$f;", "b", "Lxx/a$i;", "()Lxx/a$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxx/a$j;", "()Lxx/a$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$h, reason: from toString */
    public static final /* data */ class PriceSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final MainPrice mainPrice;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PrimaryText primaryText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SecondaryText secondaryText;

        public PriceSection(@NotNull MainPrice mainPrice, PrimaryText primaryText, SecondaryText secondaryText) {
            Intrinsics.checkNotNullParameter(mainPrice, "mainPrice");
            this.mainPrice = mainPrice;
            this.primaryText = primaryText;
            this.secondaryText = secondaryText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MainPrice getMainPrice() {
            return this.mainPrice;
        }

        /* renamed from: b, reason: from getter */
        public final PrimaryText getPrimaryText() {
            return this.primaryText;
        }

        /* renamed from: c, reason: from getter */
        public final SecondaryText getSecondaryText() {
            return this.secondaryText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceSection)) {
                return false;
            }
            PriceSection priceSection = (PriceSection) other;
            return Intrinsics.m123810e(this.mainPrice, priceSection.mainPrice) && Intrinsics.m123810e(this.primaryText, priceSection.primaryText) && Intrinsics.m123810e(this.secondaryText, priceSection.secondaryText);
        }

        public int hashCode() {
            int iHashCode = this.mainPrice.hashCode() * 31;
            PrimaryText primaryText = this.primaryText;
            int iHashCode2 = (iHashCode + (primaryText == null ? 0 : primaryText.hashCode())) * 31;
            SecondaryText secondaryText = this.secondaryText;
            return iHashCode2 + (secondaryText != null ? secondaryText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceSection(mainPrice=" + this.mainPrice + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$i;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$i, reason: from toString */
    public static final /* data */ class PrimaryText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public PrimaryText(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof PrimaryText)) {
                return false;
            }
            PrimaryText primaryText = (PrimaryText) other;
            return Intrinsics.m123810e(this.__typename, primaryText.__typename) && Intrinsics.m123810e(this.egdsStylizedText, primaryText.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryText(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: APIDealsTrackingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxx/a$j;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx.a$j, reason: from toString */
    public static final /* data */ class SecondaryText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public SecondaryText(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof SecondaryText)) {
                return false;
            }
            SecondaryText secondaryText = (SecondaryText) other;
            return Intrinsics.m123810e(this.__typename, secondaryText.__typename) && Intrinsics.m123810e(this.egdsStylizedText, secondaryText.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryText(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    public APIDealsTrackingCard(@NotNull DealsTrackingCardAction dealsTrackingCardAction, DealsBadge dealsBadge, NotificationBadge notificationBadge, PriceSection priceSection, @NotNull DealsTrackingCardPrimary dealsTrackingCardPrimary, @NotNull List<String> secondaries, @NotNull String subscriptionId, @NotNull DealsTrackingAccessibility dealsTrackingAccessibility, @NotNull DisplayAnalytics displayAnalytics) {
        Intrinsics.checkNotNullParameter(dealsTrackingCardAction, "dealsTrackingCardAction");
        Intrinsics.checkNotNullParameter(dealsTrackingCardPrimary, "dealsTrackingCardPrimary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(dealsTrackingAccessibility, "dealsTrackingAccessibility");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        this.dealsTrackingCardAction = dealsTrackingCardAction;
        this.dealsBadge = dealsBadge;
        this.notificationBadge = notificationBadge;
        this.priceSection = priceSection;
        this.dealsTrackingCardPrimary = dealsTrackingCardPrimary;
        this.secondaries = secondaries;
        this.subscriptionId = subscriptionId;
        this.dealsTrackingAccessibility = dealsTrackingAccessibility;
        this.displayAnalytics = displayAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final DealsBadge getDealsBadge() {
        return this.dealsBadge;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealsTrackingAccessibility getDealsTrackingAccessibility() {
        return this.dealsTrackingAccessibility;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DealsTrackingCardAction getDealsTrackingCardAction() {
        return this.dealsTrackingCardAction;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DealsTrackingCardPrimary getDealsTrackingCardPrimary() {
        return this.dealsTrackingCardPrimary;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DisplayAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIDealsTrackingCard)) {
            return false;
        }
        APIDealsTrackingCard aPIDealsTrackingCard = (APIDealsTrackingCard) other;
        return Intrinsics.m123810e(this.dealsTrackingCardAction, aPIDealsTrackingCard.dealsTrackingCardAction) && Intrinsics.m123810e(this.dealsBadge, aPIDealsTrackingCard.dealsBadge) && Intrinsics.m123810e(this.notificationBadge, aPIDealsTrackingCard.notificationBadge) && Intrinsics.m123810e(this.priceSection, aPIDealsTrackingCard.priceSection) && Intrinsics.m123810e(this.dealsTrackingCardPrimary, aPIDealsTrackingCard.dealsTrackingCardPrimary) && Intrinsics.m123810e(this.secondaries, aPIDealsTrackingCard.secondaries) && Intrinsics.m123810e(this.subscriptionId, aPIDealsTrackingCard.subscriptionId) && Intrinsics.m123810e(this.dealsTrackingAccessibility, aPIDealsTrackingCard.dealsTrackingAccessibility) && Intrinsics.m123810e(this.displayAnalytics, aPIDealsTrackingCard.displayAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final NotificationBadge getNotificationBadge() {
        return this.notificationBadge;
    }

    /* renamed from: g, reason: from getter */
    public final PriceSection getPriceSection() {
        return this.priceSection;
    }

    @NotNull
    /* renamed from: h */
    public final List<String> m265309h() {
        return this.secondaries;
    }

    public int hashCode() {
        int iHashCode = this.dealsTrackingCardAction.hashCode() * 31;
        DealsBadge dealsBadge = this.dealsBadge;
        int iHashCode2 = (iHashCode + (dealsBadge == null ? 0 : dealsBadge.hashCode())) * 31;
        NotificationBadge notificationBadge = this.notificationBadge;
        int iHashCode3 = (iHashCode2 + (notificationBadge == null ? 0 : notificationBadge.hashCode())) * 31;
        PriceSection priceSection = this.priceSection;
        return ((((((((((iHashCode3 + (priceSection != null ? priceSection.hashCode() : 0)) * 31) + this.dealsTrackingCardPrimary.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.dealsTrackingAccessibility.hashCode()) * 31) + this.displayAnalytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    public String toString() {
        return "APIDealsTrackingCard(dealsTrackingCardAction=" + this.dealsTrackingCardAction + ", dealsBadge=" + this.dealsBadge + ", notificationBadge=" + this.notificationBadge + ", priceSection=" + this.priceSection + ", dealsTrackingCardPrimary=" + this.dealsTrackingCardPrimary + ", secondaries=" + this.secondaries + ", subscriptionId=" + this.subscriptionId + ", dealsTrackingAccessibility=" + this.dealsTrackingAccessibility + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
