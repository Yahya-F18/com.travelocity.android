package p237fc;

import ac.AffiliateCarouselFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardMessagingCard;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.bm0;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesPagingButton;
import p378kc.AffiliatesSpannableExpandoTextFragment;
import p378kc.AffiliatesTravelerCommonHeader;

/* compiled from: SuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b9\b\u0087\b\u0018\u00002\u00020\u0001:!+HADIJKLM?-%)NOP/FQRS36T9<U'VWXYZBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u00101\u001a\u0004\b%\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b)\u00105R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b-\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b3\u0010;R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b6\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b<\u0010\u001cR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b9\u0010CR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006["}, m122960d2 = {"Lfc/b6;", "Lma/m0;", "Lfc/b6$g;", "collectionsSection", "Lfc/b6$a0;", "seeMoreTravelShopsCard", "Lfc/b6$m;", "currentPicks", "Lfc/b6$n;", "destinationFilter", "Lfc/b6$o;", "dismissButton", "", "Lfc/b6$r;", "impressionAnalytics", "Lfc/b6$b0;", "shareButton", "Lfc/b6$c0;", "shopDetails", "", "visuallyHiddenSummaryHeadingAccessibilityLabel", "Lfc/b6$d0;", "shopHeader", "Lfc/b6$l;", "curatedTrips", "<init>", "(Lfc/b6$g;Lfc/b6$a0;Lfc/b6$m;Lfc/b6$n;Lfc/b6$o;Ljava/util/List;Lfc/b6$b0;Lfc/b6$c0;Ljava/lang/String;Lfc/b6$d0;Lfc/b6$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfc/b6$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/b6$g;", "e", "Lfc/b6$a0;", "g", "()Lfc/b6$a0;", PhoneLaunchActivity.TAG, "Lfc/b6$m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfc/b6$m;", "Lfc/b6$n;", "()Lfc/b6$n;", "h", "Lfc/b6$o;", "()Lfc/b6$o;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lfc/b6$b0;", "()Lfc/b6$b0;", "k", "Lfc/b6$c0;", "()Lfc/b6$c0;", "l", "Ljava/lang/String;", "m", "Lfc/b6$d0;", "()Lfc/b6$d0;", "n", "Lfc/b6$l;", "b", "()Lfc/b6$l;", "a0", "o", "r", "b0", "c0", "d0", Defaults.ABLY_VERSION_PARAM, "q", "g0", "u", "x", "z", "t", "f0", "w", "p", "y", "s", "e0", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.b6, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CollectionsSection collectionsSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SeeMoreTravelShopsCard seeMoreTravelShopsCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final CurrentPicks currentPicks;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DestinationFilter destinationFilter;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final DismissButton dismissButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareButton shareButton;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShopDetails shopDetails;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenSummaryHeadingAccessibilityLabel;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShopHeader shopHeader;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final CuratedTrips curatedTrips;

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$a;", "", "", "__typename", "Lkc/lk;", "affiliatesOutwardLinkAction", "<init>", "(Ljava/lang/String;Lkc/lk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/lk;", "()Lkc/lk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;

        public Action1(@NotNull String __typename, @NotNull AffiliatesOutwardLinkAction affiliatesOutwardLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesOutwardLinkAction, "affiliatesOutwardLinkAction");
            this.__typename = __typename;
            this.affiliatesOutwardLinkAction = affiliatesOutwardLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesOutwardLinkAction getAffiliatesOutwardLinkAction() {
            return this.affiliatesOutwardLinkAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.affiliatesOutwardLinkAction, action1.affiliatesOutwardLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesOutwardLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", affiliatesOutwardLinkAction=" + this.affiliatesOutwardLinkAction + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfc/b6$a0;", "", "Lfc/b6$c;", "card", "Lfc/b6$b;", "action", "<init>", "(Lfc/b6$c;Lfc/b6$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/b6$c;", "b", "()Lfc/b6$c;", "Lfc/b6$b;", "()Lfc/b6$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$a0, reason: from toString */
    public static final /* data */ class SeeMoreTravelShopsCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Card1 card;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public SeeMoreTravelShopsCard(@NotNull Card1 card, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(action, "action");
            this.card = card;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Card1 getCard() {
            return this.card;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeeMoreTravelShopsCard)) {
                return false;
            }
            SeeMoreTravelShopsCard seeMoreTravelShopsCard = (SeeMoreTravelShopsCard) other;
            return Intrinsics.m123810e(this.card, seeMoreTravelShopsCard.card) && Intrinsics.m123810e(this.action, seeMoreTravelShopsCard.action);
        }

        public int hashCode() {
            return (this.card.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeeMoreTravelShopsCard(card=" + this.card + ", action=" + this.action + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$b;", "", "", "__typename", "Lkc/fj;", "affiliatesNavigateAction", "<init>", "(Ljava/lang/String;Lkc/fj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/fj;", "()Lkc/fj;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesNavigateAction affiliatesNavigateAction;

        public Action(@NotNull String __typename, AffiliatesNavigateAction affiliatesNavigateAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesNavigateAction = affiliatesNavigateAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesNavigateAction getAffiliatesNavigateAction() {
            return this.affiliatesNavigateAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.affiliatesNavigateAction, action.affiliatesNavigateAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesNavigateAction affiliatesNavigateAction = this.affiliatesNavigateAction;
            return iHashCode + (affiliatesNavigateAction == null ? 0 : affiliatesNavigateAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", affiliatesNavigateAction=" + this.affiliatesNavigateAction + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$b0;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$b0, reason: from toString */
    public static final /* data */ class ShareButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public ShareButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof ShareButton)) {
                return false;
            }
            ShareButton shareButton = (ShareButton) other;
            return Intrinsics.m123810e(this.__typename, shareButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, shareButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$c;", "", "", "__typename", "Lge/b8;", "egdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lge/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b8;", "()Lge/b8;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$c, reason: from toString */
    public static final /* data */ class Card1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardMessagingCard egdsStandardMessagingCard;

        public Card1(@NotNull String __typename, @NotNull EgdsStandardMessagingCard egdsStandardMessagingCard) {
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
            if (!(other instanceof Card1)) {
                return false;
            }
            Card1 card1 = (Card1) other;
            return Intrinsics.m123810e(this.__typename, card1.__typename) && Intrinsics.m123810e(this.egdsStandardMessagingCard, card1.egdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card1(__typename=" + this.__typename + ", egdsStandardMessagingCard=" + this.egdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lfc/b6$c0;", "", "Lfc/b6$h;", "creator", "Lfc/b6$e0;", "shopImage", "", "shopName", "<init>", "(Lfc/b6$h;Lfc/b6$e0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/b6$h;", "()Lfc/b6$h;", "b", "Lfc/b6$e0;", "()Lfc/b6$e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$c0, reason: from toString */
    public static final /* data */ class ShopDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Creator creator;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShopImage shopImage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String shopName;

        public ShopDetails(@NotNull Creator creator, @NotNull ShopImage shopImage, @NotNull String shopName) {
            Intrinsics.checkNotNullParameter(creator, "creator");
            Intrinsics.checkNotNullParameter(shopImage, "shopImage");
            Intrinsics.checkNotNullParameter(shopName, "shopName");
            this.creator = creator;
            this.shopImage = shopImage;
            this.shopName = shopName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Creator getCreator() {
            return this.creator;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ShopImage getShopImage() {
            return this.shopImage;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getShopName() {
            return this.shopName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShopDetails)) {
                return false;
            }
            ShopDetails shopDetails = (ShopDetails) other;
            return Intrinsics.m123810e(this.creator, shopDetails.creator) && Intrinsics.m123810e(this.shopImage, shopDetails.shopImage) && Intrinsics.m123810e(this.shopName, shopDetails.shopName);
        }

        public int hashCode() {
            return (((this.creator.hashCode() * 31) + this.shopImage.hashCode()) * 31) + this.shopName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShopDetails(creator=" + this.creator + ", shopImage=" + this.shopImage + ", shopName=" + this.shopName + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$d;", "", "", "__typename", "Lfc/t5;", "eGDSImageCardFragment", "<init>", "(Ljava/lang/String;Lfc/t5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/t5;", "()Lfc/t5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$d, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSImageCardFragment eGDSImageCardFragment;

        public Card(@NotNull String __typename, @NotNull EGDSImageCardFragment eGDSImageCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSImageCardFragment, "eGDSImageCardFragment");
            this.__typename = __typename;
            this.eGDSImageCardFragment = eGDSImageCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSImageCardFragment getEGDSImageCardFragment() {
            return this.eGDSImageCardFragment;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.eGDSImageCardFragment, card.eGDSImageCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSImageCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", eGDSImageCardFragment=" + this.eGDSImageCardFragment + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$d0;", "", "", "__typename", "Lkc/qt;", "affiliatesTravelerCommonHeader", "<init>", "(Ljava/lang/String;Lkc/qt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/qt;", "()Lkc/qt;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$d0, reason: from toString */
    public static final /* data */ class ShopHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader;

        public ShopHeader(@NotNull String __typename, @NotNull AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTravelerCommonHeader, "affiliatesTravelerCommonHeader");
            this.__typename = __typename;
            this.affiliatesTravelerCommonHeader = affiliatesTravelerCommonHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTravelerCommonHeader getAffiliatesTravelerCommonHeader() {
            return this.affiliatesTravelerCommonHeader;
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
            if (!(other instanceof ShopHeader)) {
                return false;
            }
            ShopHeader shopHeader = (ShopHeader) other;
            return Intrinsics.m123810e(this.__typename, shopHeader.__typename) && Intrinsics.m123810e(this.affiliatesTravelerCommonHeader, shopHeader.affiliatesTravelerCommonHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTravelerCommonHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShopHeader(__typename=" + this.__typename + ", affiliatesTravelerCommonHeader=" + this.affiliatesTravelerCommonHeader + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$e;", "", "", "__typename", "Lfc/p5;", "affiliatesViewTravelerCollectionAction", "<init>", "(Ljava/lang/String;Lfc/p5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/p5;", "()Lfc/p5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$e, reason: from toString */
    public static final /* data */ class CardLinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesViewTravelerCollectionAction affiliatesViewTravelerCollectionAction;

        public CardLinkAction(@NotNull String __typename, AffiliatesViewTravelerCollectionAction affiliatesViewTravelerCollectionAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesViewTravelerCollectionAction = affiliatesViewTravelerCollectionAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesViewTravelerCollectionAction getAffiliatesViewTravelerCollectionAction() {
            return this.affiliatesViewTravelerCollectionAction;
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
            if (!(other instanceof CardLinkAction)) {
                return false;
            }
            CardLinkAction cardLinkAction = (CardLinkAction) other;
            return Intrinsics.m123810e(this.__typename, cardLinkAction.__typename) && Intrinsics.m123810e(this.affiliatesViewTravelerCollectionAction, cardLinkAction.affiliatesViewTravelerCollectionAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesViewTravelerCollectionAction affiliatesViewTravelerCollectionAction = this.affiliatesViewTravelerCollectionAction;
            return iHashCode + (affiliatesViewTravelerCollectionAction == null ? 0 : affiliatesViewTravelerCollectionAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "CardLinkAction(__typename=" + this.__typename + ", affiliatesViewTravelerCollectionAction=" + this.affiliatesViewTravelerCollectionAction + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$e0;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$e0, reason: from toString */
    public static final /* data */ class ShopImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public ShopImage(@NotNull String __typename, @NotNull Image image) {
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
            if (!(other instanceof ShopImage)) {
                return false;
            }
            ShopImage shopImage = (ShopImage) other;
            return Intrinsics.m123810e(this.__typename, shopImage.__typename) && Intrinsics.m123810e(this.image, shopImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShopImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Lfc/b6$f;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lfc/b6$d;", "card", "Lfc/b6$e;", "cardLinkAction", "collectionHandle", "collectionId", "Lfc/b6$v;", "itemCount", "<init>", "(Ljava/lang/String;Lfc/b6$d;Lfc/b6$e;Ljava/lang/String;Ljava/lang/String;Lfc/b6$v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/b6$d;", "()Lfc/b6$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfc/b6$e;", "()Lfc/b6$e;", "d", "e", PhoneLaunchActivity.TAG, "Lfc/b6$v;", "()Lfc/b6$v;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$f, reason: from toString */
    public static final /* data */ class Collection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Card card;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardLinkAction cardLinkAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collectionHandle;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collectionId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final ItemCount itemCount;

        public Collection(String str, @NotNull Card card, @NotNull CardLinkAction cardLinkAction, @NotNull String collectionHandle, @NotNull String collectionId, @NotNull ItemCount itemCount) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(cardLinkAction, "cardLinkAction");
            Intrinsics.checkNotNullParameter(collectionHandle, "collectionHandle");
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(itemCount, "itemCount");
            this.accessibilityLabel = str;
            this.card = card;
            this.cardLinkAction = cardLinkAction;
            this.collectionHandle = collectionHandle;
            this.collectionId = collectionId;
            this.itemCount = itemCount;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Card getCard() {
            return this.card;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final CardLinkAction getCardLinkAction() {
            return this.cardLinkAction;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getCollectionHandle() {
            return this.collectionHandle;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Collection)) {
                return false;
            }
            Collection collection = (Collection) other;
            return Intrinsics.m123810e(this.accessibilityLabel, collection.accessibilityLabel) && Intrinsics.m123810e(this.card, collection.card) && Intrinsics.m123810e(this.cardLinkAction, collection.cardLinkAction) && Intrinsics.m123810e(this.collectionHandle, collection.collectionHandle) && Intrinsics.m123810e(this.collectionId, collection.collectionId) && Intrinsics.m123810e(this.itemCount, collection.itemCount);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final ItemCount getItemCount() {
            return this.itemCount;
        }

        public int hashCode() {
            String str = this.accessibilityLabel;
            return ((((((((((str == null ? 0 : str.hashCode()) * 31) + this.card.hashCode()) * 31) + this.cardLinkAction.hashCode()) * 31) + this.collectionHandle.hashCode()) * 31) + this.collectionId.hashCode()) * 31) + this.itemCount.hashCode();
        }

        @NotNull
        public String toString() {
            return "Collection(accessibilityLabel=" + this.accessibilityLabel + ", card=" + this.card + ", cardLinkAction=" + this.cardLinkAction + ", collectionHandle=" + this.collectionHandle + ", collectionId=" + this.collectionId + ", itemCount=" + this.itemCount + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lfc/b6$f0;", "", "Lfc/b6$a;", "action", "Lfc/b6$w;", "mark", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Lfc/b6$a;Lfc/b6$w;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/b6$a;", "b", "()Lfc/b6$a;", "Lfc/b6$w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfc/b6$w;", "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$f0, reason: from toString */
    public static final /* data */ class SocialPlatformLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Mark mark;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        public SocialPlatformLink(@NotNull Action1 action, @NotNull Mark mark, String str) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.action = action;
            this.mark = mark;
            this.accessibilityLabel = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Mark getMark() {
            return this.mark;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SocialPlatformLink)) {
                return false;
            }
            SocialPlatformLink socialPlatformLink = (SocialPlatformLink) other;
            return Intrinsics.m123810e(this.action, socialPlatformLink.action) && Intrinsics.m123810e(this.mark, socialPlatformLink.mark) && Intrinsics.m123810e(this.accessibilityLabel, socialPlatformLink.accessibilityLabel);
        }

        public int hashCode() {
            int iHashCode = ((this.action.hashCode() * 31) + this.mark.hashCode()) * 31;
            String str = this.accessibilityLabel;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "SocialPlatformLink(action=" + this.action + ", mark=" + this.mark + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lfc/b6$g;", "", "", "titleHeadingAccessibilityLabel", "", "Lfc/b6$f;", UIListItemIds.DEALS_COLLECTION_CAROUSEL, "title", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$g, reason: from toString */
    public static final /* data */ class CollectionsSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String titleHeadingAccessibilityLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Collection> collections;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        public CollectionsSection(String str, @NotNull List<Collection> collections, @NotNull String title) {
            Intrinsics.checkNotNullParameter(collections, "collections");
            Intrinsics.checkNotNullParameter(title, "title");
            this.titleHeadingAccessibilityLabel = str;
            this.collections = collections;
            this.title = title;
        }

        @NotNull
        /* renamed from: a */
        public final List<Collection> m79333a() {
            return this.collections;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: c, reason: from getter */
        public final String getTitleHeadingAccessibilityLabel() {
            return this.titleHeadingAccessibilityLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionsSection)) {
                return false;
            }
            CollectionsSection collectionsSection = (CollectionsSection) other;
            return Intrinsics.m123810e(this.titleHeadingAccessibilityLabel, collectionsSection.titleHeadingAccessibilityLabel) && Intrinsics.m123810e(this.collections, collectionsSection.collections) && Intrinsics.m123810e(this.title, collectionsSection.title);
        }

        public int hashCode() {
            String str = this.titleHeadingAccessibilityLabel;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.collections.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionsSection(titleHeadingAccessibilityLabel=" + this.titleHeadingAccessibilityLabel + ", collections=" + this.collections + ", title=" + this.title + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Lfc/b6$g0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd0/bm0;", "decorative", "size", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Lmd0/bm0;Ljava/lang/String;Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/bm0;", "()Lmd0/bm0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lmd0/sn3;", "()Lmd0/sn3;", PhoneLaunchActivity.TAG, "Lmd0/tn3;", "()Lmd0/tn3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$g0, reason: from toString */
    public static final /* data */ class Text {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final bm0 decorative;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final sn3 theme;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final tn3 weight;

        public Text(String str, bm0 bm0Var, String str2, @NotNull String text, sn3 sn3Var, tn3 tn3Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibility = str;
            this.decorative = bm0Var;
            this.size = str2;
            this.text = text;
            this.theme = sn3Var;
            this.weight = tn3Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final bm0 getDecorative() {
            return this.decorative;
        }

        /* renamed from: c, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: e, reason: from getter */
        public final sn3 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.m123810e(this.accessibility, text.accessibility) && this.decorative == text.decorative && Intrinsics.m123810e(this.size, text.size) && Intrinsics.m123810e(this.text, text.text) && this.theme == text.theme && this.weight == text.weight;
        }

        /* renamed from: f, reason: from getter */
        public final tn3 getWeight() {
            return this.weight;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            bm0 bm0Var = this.decorative;
            int iHashCode2 = (iHashCode + (bm0Var == null ? 0 : bm0Var.hashCode())) * 31;
            String str2 = this.size;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.text.hashCode()) * 31;
            sn3 sn3Var = this.theme;
            int iHashCode4 = (iHashCode3 + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
            tn3 tn3Var = this.weight;
            return iHashCode4 + (tn3Var != null ? tn3Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Text(accessibility=" + this.accessibility + ", decorative=" + this.decorative + ", size=" + this.size + ", text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b \u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010\u0015R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010+R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b)\u0010-¨\u0006."}, m122960d2 = {"Lfc/b6$h;", "", "", "Lfc/b6$i;", "creatorBio", "Lfc/b6$j;", "creatorBioBadges", "", "creatorHandle", "Lfc/b6$k;", "creatorImage", "creatorName", "Lfc/b6$f0;", "socialPlatformLinks", "Lfc/b6$p;", "expandableCreatorBio", "Lfc/b6$y;", "partnerEngagementText", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lfc/b6$k;Ljava/lang/String;Ljava/util/List;Lfc/b6$p;Lfc/b6$y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lfc/b6$k;", "()Lfc/b6$k;", "e", PhoneLaunchActivity.TAG, "h", "g", "Lfc/b6$p;", "()Lfc/b6$p;", "Lfc/b6$y;", "()Lfc/b6$y;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$h, reason: from toString */
    public static final /* data */ class Creator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<CreatorBio> creatorBio;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<CreatorBioBadge> creatorBioBadges;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String creatorHandle;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreatorImage creatorImage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String creatorName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SocialPlatformLink> socialPlatformLinks;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ExpandableCreatorBio expandableCreatorBio;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final PartnerEngagementText partnerEngagementText;

        public Creator(@NotNull List<CreatorBio> creatorBio, List<CreatorBioBadge> list, @NotNull String creatorHandle, @NotNull CreatorImage creatorImage, @NotNull String creatorName, @NotNull List<SocialPlatformLink> socialPlatformLinks, ExpandableCreatorBio expandableCreatorBio, PartnerEngagementText partnerEngagementText) {
            Intrinsics.checkNotNullParameter(creatorBio, "creatorBio");
            Intrinsics.checkNotNullParameter(creatorHandle, "creatorHandle");
            Intrinsics.checkNotNullParameter(creatorImage, "creatorImage");
            Intrinsics.checkNotNullParameter(creatorName, "creatorName");
            Intrinsics.checkNotNullParameter(socialPlatformLinks, "socialPlatformLinks");
            this.creatorBio = creatorBio;
            this.creatorBioBadges = list;
            this.creatorHandle = creatorHandle;
            this.creatorImage = creatorImage;
            this.creatorName = creatorName;
            this.socialPlatformLinks = socialPlatformLinks;
            this.expandableCreatorBio = expandableCreatorBio;
            this.partnerEngagementText = partnerEngagementText;
        }

        @NotNull
        /* renamed from: a */
        public final List<CreatorBio> m79342a() {
            return this.creatorBio;
        }

        /* renamed from: b */
        public final List<CreatorBioBadge> m79343b() {
            return this.creatorBioBadges;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getCreatorHandle() {
            return this.creatorHandle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CreatorImage getCreatorImage() {
            return this.creatorImage;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getCreatorName() {
            return this.creatorName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Creator)) {
                return false;
            }
            Creator creator = (Creator) other;
            return Intrinsics.m123810e(this.creatorBio, creator.creatorBio) && Intrinsics.m123810e(this.creatorBioBadges, creator.creatorBioBadges) && Intrinsics.m123810e(this.creatorHandle, creator.creatorHandle) && Intrinsics.m123810e(this.creatorImage, creator.creatorImage) && Intrinsics.m123810e(this.creatorName, creator.creatorName) && Intrinsics.m123810e(this.socialPlatformLinks, creator.socialPlatformLinks) && Intrinsics.m123810e(this.expandableCreatorBio, creator.expandableCreatorBio) && Intrinsics.m123810e(this.partnerEngagementText, creator.partnerEngagementText);
        }

        /* renamed from: f, reason: from getter */
        public final ExpandableCreatorBio getExpandableCreatorBio() {
            return this.expandableCreatorBio;
        }

        /* renamed from: g, reason: from getter */
        public final PartnerEngagementText getPartnerEngagementText() {
            return this.partnerEngagementText;
        }

        @NotNull
        /* renamed from: h */
        public final List<SocialPlatformLink> m79349h() {
            return this.socialPlatformLinks;
        }

        public int hashCode() {
            int iHashCode = this.creatorBio.hashCode() * 31;
            List<CreatorBioBadge> list = this.creatorBioBadges;
            int iHashCode2 = (((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.creatorHandle.hashCode()) * 31) + this.creatorImage.hashCode()) * 31) + this.creatorName.hashCode()) * 31) + this.socialPlatformLinks.hashCode()) * 31;
            ExpandableCreatorBio expandableCreatorBio = this.expandableCreatorBio;
            int iHashCode3 = (iHashCode2 + (expandableCreatorBio == null ? 0 : expandableCreatorBio.hashCode())) * 31;
            PartnerEngagementText partnerEngagementText = this.partnerEngagementText;
            return iHashCode3 + (partnerEngagementText != null ? partnerEngagementText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Creator(creatorBio=" + this.creatorBio + ", creatorBioBadges=" + this.creatorBioBadges + ", creatorHandle=" + this.creatorHandle + ", creatorImage=" + this.creatorImage + ", creatorName=" + this.creatorName + ", socialPlatformLinks=" + this.socialPlatformLinks + ", expandableCreatorBio=" + this.expandableCreatorBio + ", partnerEngagementText=" + this.partnerEngagementText + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfc/b6$i;", "", "", "Lfc/b6$t;", "inlineContent", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$i, reason: from toString */
    public static final /* data */ class CreatorBio {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InlineContent> inlineContent;

        public CreatorBio(@NotNull List<InlineContent> inlineContent) {
            Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
            this.inlineContent = inlineContent;
        }

        @NotNull
        /* renamed from: a */
        public final List<InlineContent> m79350a() {
            return this.inlineContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreatorBio) && Intrinsics.m123810e(this.inlineContent, ((CreatorBio) other).inlineContent);
        }

        public int hashCode() {
            return this.inlineContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreatorBio(inlineContent=" + this.inlineContent + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$j;", "", "", "__typename", "Lfc/h;", "affiliatesBadgeFragment", "<init>", "(Ljava/lang/String;Lfc/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/h;", "()Lfc/h;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$j, reason: from toString */
    public static final /* data */ class CreatorBioBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesBadgeFragment affiliatesBadgeFragment;

        public CreatorBioBadge(@NotNull String __typename, @NotNull AffiliatesBadgeFragment affiliatesBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesBadgeFragment, "affiliatesBadgeFragment");
            this.__typename = __typename;
            this.affiliatesBadgeFragment = affiliatesBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesBadgeFragment getAffiliatesBadgeFragment() {
            return this.affiliatesBadgeFragment;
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
            if (!(other instanceof CreatorBioBadge)) {
                return false;
            }
            CreatorBioBadge creatorBioBadge = (CreatorBioBadge) other;
            return Intrinsics.m123810e(this.__typename, creatorBioBadge.__typename) && Intrinsics.m123810e(this.affiliatesBadgeFragment, creatorBioBadge.affiliatesBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreatorBioBadge(__typename=" + this.__typename + ", affiliatesBadgeFragment=" + this.affiliatesBadgeFragment + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$k;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$k, reason: from toString */
    public static final /* data */ class CreatorImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public CreatorImage(@NotNull String __typename, @NotNull Image image) {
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
            if (!(other instanceof CreatorImage)) {
                return false;
            }
            CreatorImage creatorImage = (CreatorImage) other;
            return Intrinsics.m123810e(this.__typename, creatorImage.__typename) && Intrinsics.m123810e(this.image, creatorImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreatorImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$l;", "", "", "__typename", "Lac/a;", "affiliateCarouselFragment", "<init>", "(Ljava/lang/String;Lac/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/a;", "()Lac/a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$l, reason: from toString */
    public static final /* data */ class CuratedTrips {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateCarouselFragment affiliateCarouselFragment;

        public CuratedTrips(@NotNull String __typename, @NotNull AffiliateCarouselFragment affiliateCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateCarouselFragment, "affiliateCarouselFragment");
            this.__typename = __typename;
            this.affiliateCarouselFragment = affiliateCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateCarouselFragment getAffiliateCarouselFragment() {
            return this.affiliateCarouselFragment;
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
            if (!(other instanceof CuratedTrips)) {
                return false;
            }
            CuratedTrips curatedTrips = (CuratedTrips) other;
            return Intrinsics.m123810e(this.__typename, curatedTrips.__typename) && Intrinsics.m123810e(this.affiliateCarouselFragment, curatedTrips.affiliateCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CuratedTrips(__typename=" + this.__typename + ", affiliateCarouselFragment=" + this.affiliateCarouselFragment + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Lfc/b6$m;", "", "", "Lfc/b6$u;", "items", "Lfc/b6$x;", "nextButton", "Lfc/b6$z;", "previousButton", "", "title", "titleHeadingAccessibilityLabel", "<init>", "(Ljava/util/List;Lfc/b6$x;Lfc/b6$z;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lfc/b6$x;", "()Lfc/b6$x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfc/b6$z;", "()Lfc/b6$z;", "d", "Ljava/lang/String;", "e", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$m, reason: from toString */
    public static final /* data */ class CurrentPicks {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final NextButton nextButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PreviousButton previousButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String titleHeadingAccessibilityLabel;

        public CurrentPicks(@NotNull List<Item> items, @NotNull NextButton nextButton, @NotNull PreviousButton previousButton, @NotNull String title, String str) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(nextButton, "nextButton");
            Intrinsics.checkNotNullParameter(previousButton, "previousButton");
            Intrinsics.checkNotNullParameter(title, "title");
            this.items = items;
            this.nextButton = nextButton;
            this.previousButton = previousButton;
            this.title = title;
            this.titleHeadingAccessibilityLabel = str;
        }

        @NotNull
        /* renamed from: a */
        public final List<Item> m79357a() {
            return this.items;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final NextButton getNextButton() {
            return this.nextButton;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PreviousButton getPreviousButton() {
            return this.previousButton;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: e, reason: from getter */
        public final String getTitleHeadingAccessibilityLabel() {
            return this.titleHeadingAccessibilityLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentPicks)) {
                return false;
            }
            CurrentPicks currentPicks = (CurrentPicks) other;
            return Intrinsics.m123810e(this.items, currentPicks.items) && Intrinsics.m123810e(this.nextButton, currentPicks.nextButton) && Intrinsics.m123810e(this.previousButton, currentPicks.previousButton) && Intrinsics.m123810e(this.title, currentPicks.title) && Intrinsics.m123810e(this.titleHeadingAccessibilityLabel, currentPicks.titleHeadingAccessibilityLabel);
        }

        public int hashCode() {
            int iHashCode = ((((((this.items.hashCode() * 31) + this.nextButton.hashCode()) * 31) + this.previousButton.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str = this.titleHeadingAccessibilityLabel;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "CurrentPicks(items=" + this.items + ", nextButton=" + this.nextButton + ", previousButton=" + this.previousButton + ", title=" + this.title + ", titleHeadingAccessibilityLabel=" + this.titleHeadingAccessibilityLabel + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$n;", "", "", "__typename", "Lfc/x3;", "affiliatesTravelerShopDestinationFilter", "<init>", "(Ljava/lang/String;Lfc/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/x3;", "()Lfc/x3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$n, reason: from toString */
    public static final /* data */ class DestinationFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTravelerShopDestinationFilter affiliatesTravelerShopDestinationFilter;

        public DestinationFilter(@NotNull String __typename, @NotNull AffiliatesTravelerShopDestinationFilter affiliatesTravelerShopDestinationFilter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTravelerShopDestinationFilter, "affiliatesTravelerShopDestinationFilter");
            this.__typename = __typename;
            this.affiliatesTravelerShopDestinationFilter = affiliatesTravelerShopDestinationFilter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTravelerShopDestinationFilter getAffiliatesTravelerShopDestinationFilter() {
            return this.affiliatesTravelerShopDestinationFilter;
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
            if (!(other instanceof DestinationFilter)) {
                return false;
            }
            DestinationFilter destinationFilter = (DestinationFilter) other;
            return Intrinsics.m123810e(this.__typename, destinationFilter.__typename) && Intrinsics.m123810e(this.affiliatesTravelerShopDestinationFilter, destinationFilter.affiliatesTravelerShopDestinationFilter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTravelerShopDestinationFilter.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationFilter(__typename=" + this.__typename + ", affiliatesTravelerShopDestinationFilter=" + this.affiliatesTravelerShopDestinationFilter + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$o;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$o, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public DismissButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, dismissButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$p;", "", "", "__typename", "Lkc/no;", "affiliatesSpannableExpandoTextFragment", "<init>", "(Ljava/lang/String;Lkc/no;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/no;", "()Lkc/no;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$p, reason: from toString */
    public static final /* data */ class ExpandableCreatorBio {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableExpandoTextFragment affiliatesSpannableExpandoTextFragment;

        public ExpandableCreatorBio(@NotNull String __typename, @NotNull AffiliatesSpannableExpandoTextFragment affiliatesSpannableExpandoTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableExpandoTextFragment, "affiliatesSpannableExpandoTextFragment");
            this.__typename = __typename;
            this.affiliatesSpannableExpandoTextFragment = affiliatesSpannableExpandoTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableExpandoTextFragment getAffiliatesSpannableExpandoTextFragment() {
            return this.affiliatesSpannableExpandoTextFragment;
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
            if (!(other instanceof ExpandableCreatorBio)) {
                return false;
            }
            ExpandableCreatorBio expandableCreatorBio = (ExpandableCreatorBio) other;
            return Intrinsics.m123810e(this.__typename, expandableCreatorBio.__typename) && Intrinsics.m123810e(this.affiliatesSpannableExpandoTextFragment, expandableCreatorBio.affiliatesSpannableExpandoTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableExpandoTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandableCreatorBio(__typename=" + this.__typename + ", affiliatesSpannableExpandoTextFragment=" + this.affiliatesSpannableExpandoTextFragment + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$q;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$q, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public Graphic(@NotNull String __typename, Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Icon icon = this.icon;
            return iHashCode + (icon == null ? 0 : icon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$r;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$r, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = this.affiliatesImpressionAnalyticEvent;
            return iHashCode + (affiliatesImpressionAnalyticEvent == null ? 0 : affiliatesImpressionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lfc/b6$s;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$s, reason: from toString */
    public static final /* data */ class InlineContent1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public InlineContent1(@NotNull String text) {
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
            return (other instanceof InlineContent1) && Intrinsics.m123810e(this.text, ((InlineContent1) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineContent1(text=" + this.text + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lfc/b6$t;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$t, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public InlineContent(@NotNull String text) {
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
            return (other instanceof InlineContent) && Intrinsics.m123810e(this.text, ((InlineContent) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineContent(text=" + this.text + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$u;", "", "", "__typename", "Lfc/z0;", "affiliatesImageCarousalItem", "<init>", "(Ljava/lang/String;Lfc/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/z0;", "()Lfc/z0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$u, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesImageCarousalItem affiliatesImageCarousalItem;

        public Item(@NotNull String __typename, AffiliatesImageCarousalItem affiliatesImageCarousalItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesImageCarousalItem = affiliatesImageCarousalItem;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesImageCarousalItem getAffiliatesImageCarousalItem() {
            return this.affiliatesImageCarousalItem;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.affiliatesImageCarousalItem, item.affiliatesImageCarousalItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesImageCarousalItem affiliatesImageCarousalItem = this.affiliatesImageCarousalItem;
            return iHashCode + (affiliatesImageCarousalItem == null ? 0 : affiliatesImageCarousalItem.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", affiliatesImageCarousalItem=" + this.affiliatesImageCarousalItem + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfc/b6$v;", "", "Lfc/b6$q;", "graphic", "Lfc/b6$g0;", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lfc/b6$q;Lfc/b6$g0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/b6$q;", "()Lfc/b6$q;", "b", "Lfc/b6$g0;", "()Lfc/b6$g0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$v, reason: from toString */
    public static final /* data */ class ItemCount {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Graphic graphic;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Text text;

        public ItemCount(@NotNull Graphic graphic, @NotNull Text text) {
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            Intrinsics.checkNotNullParameter(text, "text");
            this.graphic = graphic;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Text getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemCount)) {
                return false;
            }
            ItemCount itemCount = (ItemCount) other;
            return Intrinsics.m123810e(this.graphic, itemCount.graphic) && Intrinsics.m123810e(this.text, itemCount.text);
        }

        public int hashCode() {
            return (this.graphic.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemCount(graphic=" + this.graphic + ", text=" + this.text + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$w;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$w, reason: from toString */
    public static final /* data */ class Mark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Mark mark;

        public Mark(@NotNull String __typename, @NotNull ke.Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.m123810e(this.__typename, mark.__typename) && Intrinsics.m123810e(this.mark, mark.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$x;", "", "", "__typename", "Lkc/vk;", "affiliatesPagingButton", "<init>", "(Ljava/lang/String;Lkc/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/vk;", "()Lkc/vk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$x, reason: from toString */
    public static final /* data */ class NextButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesPagingButton affiliatesPagingButton;

        public NextButton(@NotNull String __typename, @NotNull AffiliatesPagingButton affiliatesPagingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesPagingButton, "affiliatesPagingButton");
            this.__typename = __typename;
            this.affiliatesPagingButton = affiliatesPagingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesPagingButton getAffiliatesPagingButton() {
            return this.affiliatesPagingButton;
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
            if (!(other instanceof NextButton)) {
                return false;
            }
            NextButton nextButton = (NextButton) other;
            return Intrinsics.m123810e(this.__typename, nextButton.__typename) && Intrinsics.m123810e(this.affiliatesPagingButton, nextButton.affiliatesPagingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesPagingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextButton(__typename=" + this.__typename + ", affiliatesPagingButton=" + this.affiliatesPagingButton + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfc/b6$y;", "", "", "Lfc/b6$s;", "inlineContent", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$y, reason: from toString */
    public static final /* data */ class PartnerEngagementText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InlineContent1> inlineContent;

        public PartnerEngagementText(@NotNull List<InlineContent1> inlineContent) {
            Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
            this.inlineContent = inlineContent;
        }

        @NotNull
        /* renamed from: a */
        public final List<InlineContent1> m79382a() {
            return this.inlineContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartnerEngagementText) && Intrinsics.m123810e(this.inlineContent, ((PartnerEngagementText) other).inlineContent);
        }

        public int hashCode() {
            return this.inlineContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartnerEngagementText(inlineContent=" + this.inlineContent + ")";
        }
    }

    /* compiled from: SuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/b6$z;", "", "", "__typename", "Lkc/vk;", "affiliatesPagingButton", "<init>", "(Ljava/lang/String;Lkc/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/vk;", "()Lkc/vk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.b6$z, reason: from toString */
    public static final /* data */ class PreviousButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesPagingButton affiliatesPagingButton;

        public PreviousButton(@NotNull String __typename, @NotNull AffiliatesPagingButton affiliatesPagingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesPagingButton, "affiliatesPagingButton");
            this.__typename = __typename;
            this.affiliatesPagingButton = affiliatesPagingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesPagingButton getAffiliatesPagingButton() {
            return this.affiliatesPagingButton;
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
            if (!(other instanceof PreviousButton)) {
                return false;
            }
            PreviousButton previousButton = (PreviousButton) other;
            return Intrinsics.m123810e(this.__typename, previousButton.__typename) && Intrinsics.m123810e(this.affiliatesPagingButton, previousButton.affiliatesPagingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesPagingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreviousButton(__typename=" + this.__typename + ", affiliatesPagingButton=" + this.affiliatesPagingButton + ")";
        }
    }

    public SuccessResponse(@NotNull CollectionsSection collectionsSection, SeeMoreTravelShopsCard seeMoreTravelShopsCard, CurrentPicks currentPicks, DestinationFilter destinationFilter, @NotNull DismissButton dismissButton, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull ShareButton shareButton, @NotNull ShopDetails shopDetails, String str, @NotNull ShopHeader shopHeader, CuratedTrips curatedTrips) {
        Intrinsics.checkNotNullParameter(collectionsSection, "collectionsSection");
        Intrinsics.checkNotNullParameter(dismissButton, "dismissButton");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        Intrinsics.checkNotNullParameter(shopDetails, "shopDetails");
        Intrinsics.checkNotNullParameter(shopHeader, "shopHeader");
        this.collectionsSection = collectionsSection;
        this.seeMoreTravelShopsCard = seeMoreTravelShopsCard;
        this.currentPicks = currentPicks;
        this.destinationFilter = destinationFilter;
        this.dismissButton = dismissButton;
        this.impressionAnalytics = impressionAnalytics;
        this.shareButton = shareButton;
        this.shopDetails = shopDetails;
        this.visuallyHiddenSummaryHeadingAccessibilityLabel = str;
        this.shopHeader = shopHeader;
        this.curatedTrips = curatedTrips;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CollectionsSection getCollectionsSection() {
        return this.collectionsSection;
    }

    /* renamed from: b, reason: from getter */
    public final CuratedTrips getCuratedTrips() {
        return this.curatedTrips;
    }

    /* renamed from: c, reason: from getter */
    public final CurrentPicks getCurrentPicks() {
        return this.currentPicks;
    }

    /* renamed from: d, reason: from getter */
    public final DestinationFilter getDestinationFilter() {
        return this.destinationFilter;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DismissButton getDismissButton() {
        return this.dismissButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuccessResponse)) {
            return false;
        }
        SuccessResponse successResponse = (SuccessResponse) other;
        return Intrinsics.m123810e(this.collectionsSection, successResponse.collectionsSection) && Intrinsics.m123810e(this.seeMoreTravelShopsCard, successResponse.seeMoreTravelShopsCard) && Intrinsics.m123810e(this.currentPicks, successResponse.currentPicks) && Intrinsics.m123810e(this.destinationFilter, successResponse.destinationFilter) && Intrinsics.m123810e(this.dismissButton, successResponse.dismissButton) && Intrinsics.m123810e(this.impressionAnalytics, successResponse.impressionAnalytics) && Intrinsics.m123810e(this.shareButton, successResponse.shareButton) && Intrinsics.m123810e(this.shopDetails, successResponse.shopDetails) && Intrinsics.m123810e(this.visuallyHiddenSummaryHeadingAccessibilityLabel, successResponse.visuallyHiddenSummaryHeadingAccessibilityLabel) && Intrinsics.m123810e(this.shopHeader, successResponse.shopHeader) && Intrinsics.m123810e(this.curatedTrips, successResponse.curatedTrips);
    }

    @NotNull
    /* renamed from: f */
    public final List<ImpressionAnalytic> m79297f() {
        return this.impressionAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final SeeMoreTravelShopsCard getSeeMoreTravelShopsCard() {
        return this.seeMoreTravelShopsCard;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ShareButton getShareButton() {
        return this.shareButton;
    }

    public int hashCode() {
        int iHashCode = this.collectionsSection.hashCode() * 31;
        SeeMoreTravelShopsCard seeMoreTravelShopsCard = this.seeMoreTravelShopsCard;
        int iHashCode2 = (iHashCode + (seeMoreTravelShopsCard == null ? 0 : seeMoreTravelShopsCard.hashCode())) * 31;
        CurrentPicks currentPicks = this.currentPicks;
        int iHashCode3 = (iHashCode2 + (currentPicks == null ? 0 : currentPicks.hashCode())) * 31;
        DestinationFilter destinationFilter = this.destinationFilter;
        int iHashCode4 = (((((((((iHashCode3 + (destinationFilter == null ? 0 : destinationFilter.hashCode())) * 31) + this.dismissButton.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.shareButton.hashCode()) * 31) + this.shopDetails.hashCode()) * 31;
        String str = this.visuallyHiddenSummaryHeadingAccessibilityLabel;
        int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.shopHeader.hashCode()) * 31;
        CuratedTrips curatedTrips = this.curatedTrips;
        return iHashCode5 + (curatedTrips != null ? curatedTrips.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final ShopDetails getShopDetails() {
        return this.shopDetails;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final ShopHeader getShopHeader() {
        return this.shopHeader;
    }

    /* renamed from: k, reason: from getter */
    public final String getVisuallyHiddenSummaryHeadingAccessibilityLabel() {
        return this.visuallyHiddenSummaryHeadingAccessibilityLabel;
    }

    @NotNull
    public String toString() {
        return "SuccessResponse(collectionsSection=" + this.collectionsSection + ", seeMoreTravelShopsCard=" + this.seeMoreTravelShopsCard + ", currentPicks=" + this.currentPicks + ", destinationFilter=" + this.destinationFilter + ", dismissButton=" + this.dismissButton + ", impressionAnalytics=" + this.impressionAnalytics + ", shareButton=" + this.shareButton + ", shopDetails=" + this.shopDetails + ", visuallyHiddenSummaryHeadingAccessibilityLabel=" + this.visuallyHiddenSummaryHeadingAccessibilityLabel + ", shopHeader=" + this.shopHeader + ", curatedTrips=" + this.curatedTrips + ")";
    }
}
