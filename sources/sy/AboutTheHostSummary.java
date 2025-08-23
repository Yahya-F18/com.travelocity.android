package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsStandardMessagingCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.el0;
import org.jetbrains.annotations.NotNull;
import p714wr.ShoppingLinkFragment;

/* compiled from: AboutTheHostSummary.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\b+$')359(B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\t\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b$\u0010.R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010/\u001a\u0004\b'\u00100R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b)\u00100R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00100R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b&\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b1\u00100R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b2\u0010>¨\u0006?"}, m122960d2 = {"Lsy/g0;", "Lma/m0;", "", "__typename", "hostName", "Lsy/g0$g;", "hostGraphic", "Lsy/g0$d;", "header", "", "Lsy/g0$e;", "highlightScoreCard", "Lsy/g0$f;", "hostFeaturedInfo", "Lsy/g0$b;", "badges", "Lsy/g0$a;", "action", "Lsy/g0$c;", "fraudMessage", "Lsy/g0$h;", "primaryHostFeaturedInfo", "Lmd0/el0;", "scoreCardTheme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lsy/g0$g;Lsy/g0$d;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lsy/g0$a;Lsy/g0$c;Ljava/util/List;Lmd0/el0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "k", "e", "h", PhoneLaunchActivity.TAG, "Lsy/g0$g;", "g", "()Lsy/g0$g;", "Lsy/g0$d;", "()Lsy/g0$d;", "Ljava/util/List;", "()Ljava/util/List;", "i", "j", "b", "Lsy/g0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/g0$a;", "l", "Lsy/g0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/g0$c;", "m", "n", "Lmd0/el0;", "()Lmd0/el0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.g0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AboutTheHostSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String hostName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final HostGraphic hostGraphic;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Header header;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<HighlightScoreCard> highlightScoreCard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<HostFeaturedInfo> hostFeaturedInfo;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Badge> badges;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final FraudMessage fraudMessage;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final List<PrimaryHostFeaturedInfo> primaryHostFeaturedInfo;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final el0 scoreCardTheme;

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$a;", "", "", "__typename", "Lwr/qj;", "shoppingLinkFragment", "<init>", "(Ljava/lang/String;Lwr/qj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/qj;", "()Lwr/qj;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingLinkFragment shoppingLinkFragment;

        public Action(@NotNull String __typename, @NotNull ShoppingLinkFragment shoppingLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingLinkFragment, "shoppingLinkFragment");
            this.__typename = __typename;
            this.shoppingLinkFragment = shoppingLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingLinkFragment getShoppingLinkFragment() {
            return this.shoppingLinkFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.shoppingLinkFragment, action.shoppingLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", shoppingLinkFragment=" + this.shoppingLinkFragment + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$b;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsBadge, badge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$c;", "", "", "__typename", "Lge/b8;", "egdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lge/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b8;", "()Lge/b8;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$c, reason: from toString */
    public static final /* data */ class FraudMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardMessagingCard egdsStandardMessagingCard;

        public FraudMessage(@NotNull String __typename, @NotNull EgdsStandardMessagingCard egdsStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardMessagingCard, "egdsStandardMessagingCard");
            this.__typename = __typename;
            this.egdsStandardMessagingCard = egdsStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardMessagingCard getEgdsStandardMessagingCard() {
            return this.egdsStandardMessagingCard;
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
            if (!(other instanceof FraudMessage)) {
                return false;
            }
            FraudMessage fraudMessage = (FraudMessage) other;
            return Intrinsics.m123810e(this.__typename, fraudMessage.__typename) && Intrinsics.m123810e(this.egdsStandardMessagingCard, fraudMessage.egdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "FraudMessage(__typename=" + this.__typename + ", egdsStandardMessagingCard=" + this.egdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$d;", "", "", "__typename", "Lsy/v;", "aboutTheHostShoppingProductHeader", "<init>", "(Ljava/lang/String;Lsy/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/v;", "()Lsy/v;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$d, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AboutTheHostShoppingProductHeader aboutTheHostShoppingProductHeader;

        public Header(@NotNull String __typename, @NotNull AboutTheHostShoppingProductHeader aboutTheHostShoppingProductHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aboutTheHostShoppingProductHeader, "aboutTheHostShoppingProductHeader");
            this.__typename = __typename;
            this.aboutTheHostShoppingProductHeader = aboutTheHostShoppingProductHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AboutTheHostShoppingProductHeader getAboutTheHostShoppingProductHeader() {
            return this.aboutTheHostShoppingProductHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.aboutTheHostShoppingProductHeader, header.aboutTheHostShoppingProductHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aboutTheHostShoppingProductHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", aboutTheHostShoppingProductHeader=" + this.aboutTheHostShoppingProductHeader + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$e;", "", "", "__typename", "Lsy/q;", "aboutTheHostShoppingProductContentStylizedTexts", "<init>", "(Ljava/lang/String;Lsy/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/q;", "()Lsy/q;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$e, reason: from toString */
    public static final /* data */ class HighlightScoreCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts;

        public HighlightScoreCard(@NotNull String __typename, @NotNull AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aboutTheHostShoppingProductContentStylizedTexts, "aboutTheHostShoppingProductContentStylizedTexts");
            this.__typename = __typename;
            this.aboutTheHostShoppingProductContentStylizedTexts = aboutTheHostShoppingProductContentStylizedTexts;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AboutTheHostShoppingProductContentStylizedTexts getAboutTheHostShoppingProductContentStylizedTexts() {
            return this.aboutTheHostShoppingProductContentStylizedTexts;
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
            if (!(other instanceof HighlightScoreCard)) {
                return false;
            }
            HighlightScoreCard highlightScoreCard = (HighlightScoreCard) other;
            return Intrinsics.m123810e(this.__typename, highlightScoreCard.__typename) && Intrinsics.m123810e(this.aboutTheHostShoppingProductContentStylizedTexts, highlightScoreCard.aboutTheHostShoppingProductContentStylizedTexts);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aboutTheHostShoppingProductContentStylizedTexts.hashCode();
        }

        @NotNull
        public String toString() {
            return "HighlightScoreCard(__typename=" + this.__typename + ", aboutTheHostShoppingProductContentStylizedTexts=" + this.aboutTheHostShoppingProductContentStylizedTexts + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$f;", "", "", "__typename", "Lsy/q;", "aboutTheHostShoppingProductContentStylizedTexts", "<init>", "(Ljava/lang/String;Lsy/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/q;", "()Lsy/q;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$f, reason: from toString */
    public static final /* data */ class HostFeaturedInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts;

        public HostFeaturedInfo(@NotNull String __typename, @NotNull AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aboutTheHostShoppingProductContentStylizedTexts, "aboutTheHostShoppingProductContentStylizedTexts");
            this.__typename = __typename;
            this.aboutTheHostShoppingProductContentStylizedTexts = aboutTheHostShoppingProductContentStylizedTexts;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AboutTheHostShoppingProductContentStylizedTexts getAboutTheHostShoppingProductContentStylizedTexts() {
            return this.aboutTheHostShoppingProductContentStylizedTexts;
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
            if (!(other instanceof HostFeaturedInfo)) {
                return false;
            }
            HostFeaturedInfo hostFeaturedInfo = (HostFeaturedInfo) other;
            return Intrinsics.m123810e(this.__typename, hostFeaturedInfo.__typename) && Intrinsics.m123810e(this.aboutTheHostShoppingProductContentStylizedTexts, hostFeaturedInfo.aboutTheHostShoppingProductContentStylizedTexts);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aboutTheHostShoppingProductContentStylizedTexts.hashCode();
        }

        @NotNull
        public String toString() {
            return "HostFeaturedInfo(__typename=" + this.__typename + ", aboutTheHostShoppingProductContentStylizedTexts=" + this.aboutTheHostShoppingProductContentStylizedTexts + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$g;", "", "", "__typename", "Lsy/m;", "aboutTheHostGraphic", "<init>", "(Ljava/lang/String;Lsy/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/m;", "()Lsy/m;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$g, reason: from toString */
    public static final /* data */ class HostGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AboutTheHostGraphic aboutTheHostGraphic;

        public HostGraphic(@NotNull String __typename, @NotNull AboutTheHostGraphic aboutTheHostGraphic) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aboutTheHostGraphic, "aboutTheHostGraphic");
            this.__typename = __typename;
            this.aboutTheHostGraphic = aboutTheHostGraphic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AboutTheHostGraphic getAboutTheHostGraphic() {
            return this.aboutTheHostGraphic;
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
            if (!(other instanceof HostGraphic)) {
                return false;
            }
            HostGraphic hostGraphic = (HostGraphic) other;
            return Intrinsics.m123810e(this.__typename, hostGraphic.__typename) && Intrinsics.m123810e(this.aboutTheHostGraphic, hostGraphic.aboutTheHostGraphic);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aboutTheHostGraphic.hashCode();
        }

        @NotNull
        public String toString() {
            return "HostGraphic(__typename=" + this.__typename + ", aboutTheHostGraphic=" + this.aboutTheHostGraphic + ")";
        }
    }

    /* compiled from: AboutTheHostSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/g0$h;", "", "", "__typename", "Lsy/q;", "aboutTheHostShoppingProductContentStylizedTexts", "<init>", "(Ljava/lang/String;Lsy/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/q;", "()Lsy/q;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.g0$h, reason: from toString */
    public static final /* data */ class PrimaryHostFeaturedInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts;

        public PrimaryHostFeaturedInfo(@NotNull String __typename, @NotNull AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aboutTheHostShoppingProductContentStylizedTexts, "aboutTheHostShoppingProductContentStylizedTexts");
            this.__typename = __typename;
            this.aboutTheHostShoppingProductContentStylizedTexts = aboutTheHostShoppingProductContentStylizedTexts;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AboutTheHostShoppingProductContentStylizedTexts getAboutTheHostShoppingProductContentStylizedTexts() {
            return this.aboutTheHostShoppingProductContentStylizedTexts;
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
            if (!(other instanceof PrimaryHostFeaturedInfo)) {
                return false;
            }
            PrimaryHostFeaturedInfo primaryHostFeaturedInfo = (PrimaryHostFeaturedInfo) other;
            return Intrinsics.m123810e(this.__typename, primaryHostFeaturedInfo.__typename) && Intrinsics.m123810e(this.aboutTheHostShoppingProductContentStylizedTexts, primaryHostFeaturedInfo.aboutTheHostShoppingProductContentStylizedTexts);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aboutTheHostShoppingProductContentStylizedTexts.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryHostFeaturedInfo(__typename=" + this.__typename + ", aboutTheHostShoppingProductContentStylizedTexts=" + this.aboutTheHostShoppingProductContentStylizedTexts + ")";
        }
    }

    public AboutTheHostSummary(@NotNull String __typename, @NotNull String hostName, @NotNull HostGraphic hostGraphic, @NotNull Header header, List<HighlightScoreCard> list, List<HostFeaturedInfo> list2, List<Badge> list3, Action action, FraudMessage fraudMessage, List<PrimaryHostFeaturedInfo> list4, @NotNull el0 scoreCardTheme) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(hostGraphic, "hostGraphic");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(scoreCardTheme, "scoreCardTheme");
        this.__typename = __typename;
        this.hostName = hostName;
        this.hostGraphic = hostGraphic;
        this.header = header;
        this.highlightScoreCard = list;
        this.hostFeaturedInfo = list2;
        this.badges = list3;
        this.action = action;
        this.fraudMessage = fraudMessage;
        this.primaryHostFeaturedInfo = list4;
        this.scoreCardTheme = scoreCardTheme;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b */
    public final List<Badge> m219894b() {
        return this.badges;
    }

    /* renamed from: c, reason: from getter */
    public final FraudMessage getFraudMessage() {
        return this.fraudMessage;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* renamed from: e */
    public final List<HighlightScoreCard> m219897e() {
        return this.highlightScoreCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AboutTheHostSummary)) {
            return false;
        }
        AboutTheHostSummary aboutTheHostSummary = (AboutTheHostSummary) other;
        return Intrinsics.m123810e(this.__typename, aboutTheHostSummary.__typename) && Intrinsics.m123810e(this.hostName, aboutTheHostSummary.hostName) && Intrinsics.m123810e(this.hostGraphic, aboutTheHostSummary.hostGraphic) && Intrinsics.m123810e(this.header, aboutTheHostSummary.header) && Intrinsics.m123810e(this.highlightScoreCard, aboutTheHostSummary.highlightScoreCard) && Intrinsics.m123810e(this.hostFeaturedInfo, aboutTheHostSummary.hostFeaturedInfo) && Intrinsics.m123810e(this.badges, aboutTheHostSummary.badges) && Intrinsics.m123810e(this.action, aboutTheHostSummary.action) && Intrinsics.m123810e(this.fraudMessage, aboutTheHostSummary.fraudMessage) && Intrinsics.m123810e(this.primaryHostFeaturedInfo, aboutTheHostSummary.primaryHostFeaturedInfo) && this.scoreCardTheme == aboutTheHostSummary.scoreCardTheme;
    }

    /* renamed from: f */
    public final List<HostFeaturedInfo> m219898f() {
        return this.hostFeaturedInfo;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final HostGraphic getHostGraphic() {
        return this.hostGraphic;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getHostName() {
        return this.hostName;
    }

    public int hashCode() {
        int iHashCode = ((((((this.__typename.hashCode() * 31) + this.hostName.hashCode()) * 31) + this.hostGraphic.hashCode()) * 31) + this.header.hashCode()) * 31;
        List<HighlightScoreCard> list = this.highlightScoreCard;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<HostFeaturedInfo> list2 = this.hostFeaturedInfo;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Badge> list3 = this.badges;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Action action = this.action;
        int iHashCode5 = (iHashCode4 + (action == null ? 0 : action.hashCode())) * 31;
        FraudMessage fraudMessage = this.fraudMessage;
        int iHashCode6 = (iHashCode5 + (fraudMessage == null ? 0 : fraudMessage.hashCode())) * 31;
        List<PrimaryHostFeaturedInfo> list4 = this.primaryHostFeaturedInfo;
        return ((iHashCode6 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.scoreCardTheme.hashCode();
    }

    /* renamed from: i */
    public final List<PrimaryHostFeaturedInfo> m219901i() {
        return this.primaryHostFeaturedInfo;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final el0 getScoreCardTheme() {
        return this.scoreCardTheme;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "AboutTheHostSummary(__typename=" + this.__typename + ", hostName=" + this.hostName + ", hostGraphic=" + this.hostGraphic + ", header=" + this.header + ", highlightScoreCard=" + this.highlightScoreCard + ", hostFeaturedInfo=" + this.hostFeaturedInfo + ", badges=" + this.badges + ", action=" + this.action + ", fraudMessage=" + this.fraudMessage + ", primaryHostFeaturedInfo=" + this.primaryHostFeaturedInfo + ", scoreCardTheme=" + this.scoreCardTheme + ")";
    }
}
