package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsButton;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesOutwardLinkAction;

/* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001:\u0012@HD-*NBKQ6/1<,8:GPB«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b-\u00105R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R \u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010?\u001a\u0004\b<\u0010=R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010+\u001a\u0004\b6\u0010!R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b*\u0010FR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010+\u001a\u0004\b:\u0010!R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b@\u0010JR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bD\u0010MR\"\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010+\u0012\u0004\bO\u0010?\u001a\u0004\bN\u0010!R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bP\u0010+\u001a\u0004\bP\u0010!R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010+\u001a\u0004\bG\u0010!R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bR\u0010+\u001a\u0004\bH\u0010!R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bS\u0010+\u001a\u0004\bK\u0010!¨\u0006T"}, m122960d2 = {"Lfc/r2;", "Lma/m0;", "", "itemId", "", "Lfc/r2$j;", "collectionItemBadges", "Lfc/r2$n;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lfc/r2$l;", "dismissButton", "Lfc/r2$e;", "bookNowButtonV2", "Lfc/r2$d;", "bookNowButton", "Lfc/r2$p;", "shareButton", "name", "Lfc/r2$k;", "descriptionContent", "positionLabel", "Lfc/r2$o;", "productInfo", "Lfc/r2$r;", "tripsSaveItem", "visuallyHiddenSummaryHeadingAccessibilityLabel", "visuallyHiddenSummaryHeadingAccessibilityLabelV2", "visuallyHiddenCollectionControlHeadingAccessibilityLabel", "visuallyHiddenPropertyControlsHeadingAccessibilityLabel", "visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/util/List;Lfc/r2$n;Lfc/r2$l;Lfc/r2$e;Lfc/r2$d;Lfc/r2$p;Ljava/lang/String;Lfc/r2$k;Ljava/lang/String;Lfc/r2$o;Lfc/r2$r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lfc/r2$n;", "()Lfc/r2$n;", "Lfc/r2$l;", "()Lfc/r2$l;", "h", "Lfc/r2$e;", "b", "()Lfc/r2$e;", "i", "Lfc/r2$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/r2$d;", "getBookNowButton$annotations", "()V", "j", "Lfc/r2$p;", "k", "()Lfc/r2$p;", "l", "Lfc/r2$k;", "()Lfc/r2$k;", "m", "n", "Lfc/r2$o;", "()Lfc/r2$o;", "o", "Lfc/r2$r;", "()Lfc/r2$r;", "p", "getVisuallyHiddenSummaryHeadingAccessibilityLabel$annotations", "q", "r", "s", "t", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.r2, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTravelerCollectionItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<CollectionItemBadge> collectionItemBadges;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DismissButton dismissButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookNowButtonV2 bookNowButtonV2;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookNowButton bookNowButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareButton shareButton;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final DescriptionContent descriptionContent;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String positionLabel;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final ProductInfo productInfo;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TripsSaveItem tripsSaveItem;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenSummaryHeadingAccessibilityLabel;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenSummaryHeadingAccessibilityLabelV2;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenCollectionControlHeadingAccessibilityLabel;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenPropertyControlsHeadingAccessibilityLabel;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel;

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$a;", "", "", "__typename", "Lkc/lk;", "affiliatesOutwardLinkAction", "<init>", "(Ljava/lang/String;Lkc/lk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/lk;", "()Lkc/lk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;

        public Action1(@NotNull String __typename, AffiliatesOutwardLinkAction affiliatesOutwardLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesOutwardLinkAction = affiliatesOutwardLinkAction;
        }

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
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = this.affiliatesOutwardLinkAction;
            return iHashCode + (affiliatesOutwardLinkAction == null ? 0 : affiliatesOutwardLinkAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", affiliatesOutwardLinkAction=" + this.affiliatesOutwardLinkAction + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$b;", "", "", "__typename", "Lkc/lk;", "affiliatesOutwardLinkAction", "<init>", "(Ljava/lang/String;Lkc/lk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/lk;", "()Lkc/lk;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$b, reason: from toString */
    public static final /* data */ class Action2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;

        public Action2(@NotNull String __typename, AffiliatesOutwardLinkAction affiliatesOutwardLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesOutwardLinkAction = affiliatesOutwardLinkAction;
        }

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
            if (!(other instanceof Action2)) {
                return false;
            }
            Action2 action2 = (Action2) other;
            return Intrinsics.m123810e(this.__typename, action2.__typename) && Intrinsics.m123810e(this.affiliatesOutwardLinkAction, action2.affiliatesOutwardLinkAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = this.affiliatesOutwardLinkAction;
            return iHashCode + (affiliatesOutwardLinkAction == null ? 0 : affiliatesOutwardLinkAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action2(__typename=" + this.__typename + ", affiliatesOutwardLinkAction=" + this.affiliatesOutwardLinkAction + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$c;", "", "", "__typename", "Lkc/c4;", "affiliatesCloseAction", "<init>", "(Ljava/lang/String;Lkc/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c4;", "()Lkc/c4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$c, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesCloseAction affiliatesCloseAction;

        public Action(@NotNull String __typename, AffiliatesCloseAction affiliatesCloseAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesCloseAction = affiliatesCloseAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesCloseAction getAffiliatesCloseAction() {
            return this.affiliatesCloseAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.affiliatesCloseAction, action.affiliatesCloseAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesCloseAction affiliatesCloseAction = this.affiliatesCloseAction;
            return iHashCode + (affiliatesCloseAction == null ? 0 : affiliatesCloseAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", affiliatesCloseAction=" + this.affiliatesCloseAction + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfc/r2$d;", "", "Lfc/r2$g;", "button", "Lfc/r2$b;", "action", "<init>", "(Lfc/r2$g;Lfc/r2$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/r2$g;", "b", "()Lfc/r2$g;", "Lfc/r2$b;", "()Lfc/r2$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$d, reason: from toString */
    public static final /* data */ class BookNowButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button2 button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action2 action;

        public BookNowButton(@NotNull Button2 button, @NotNull Action2 action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action2 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button2 getButton() {
            return this.button;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookNowButton)) {
                return false;
            }
            BookNowButton bookNowButton = (BookNowButton) other;
            return Intrinsics.m123810e(this.button, bookNowButton.button) && Intrinsics.m123810e(this.action, bookNowButton.action);
        }

        public int hashCode() {
            return (this.button.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookNowButton(button=" + this.button + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfc/r2$e;", "", "Lfc/r2$f;", "button", "Lfc/r2$a;", "action", "<init>", "(Lfc/r2$f;Lfc/r2$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/r2$f;", "b", "()Lfc/r2$f;", "Lfc/r2$a;", "()Lfc/r2$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$e, reason: from toString */
    public static final /* data */ class BookNowButtonV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button1 button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        public BookNowButtonV2(@NotNull Button1 button, @NotNull Action1 action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button1 getButton() {
            return this.button;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookNowButtonV2)) {
                return false;
            }
            BookNowButtonV2 bookNowButtonV2 = (BookNowButtonV2) other;
            return Intrinsics.m123810e(this.button, bookNowButtonV2.button) && Intrinsics.m123810e(this.action, bookNowButtonV2.action);
        }

        public int hashCode() {
            return (this.button.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookNowButtonV2(button=" + this.button + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$f;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$f, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public Button1(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.__typename, button1.__typename) && Intrinsics.m123810e(this.egdsButton, button1.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button1(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$g;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$g, reason: from toString */
    public static final /* data */ class Button2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public Button2(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof Button2)) {
                return false;
            }
            Button2 button2 = (Button2) other;
            return Intrinsics.m123810e(this.__typename, button2.__typename) && Intrinsics.m123810e(this.egdsButton, button2.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button2(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$h;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$h, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public Button(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.egdsButton, button.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$i;", "", "", "__typename", "Lfc/d0;", "affiliatesExpandoTextActionFragment", "<init>", "(Ljava/lang/String;Lfc/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/d0;", "()Lfc/d0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$i, reason: from toString */
    public static final /* data */ class CollapseAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment;

        public CollapseAction(@NotNull String __typename, AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesExpandoTextActionFragment = affiliatesExpandoTextActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesExpandoTextActionFragment getAffiliatesExpandoTextActionFragment() {
            return this.affiliatesExpandoTextActionFragment;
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
            if (!(other instanceof CollapseAction)) {
                return false;
            }
            CollapseAction collapseAction = (CollapseAction) other;
            return Intrinsics.m123810e(this.__typename, collapseAction.__typename) && Intrinsics.m123810e(this.affiliatesExpandoTextActionFragment, collapseAction.affiliatesExpandoTextActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = this.affiliatesExpandoTextActionFragment;
            return iHashCode + (affiliatesExpandoTextActionFragment == null ? 0 : affiliatesExpandoTextActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "CollapseAction(__typename=" + this.__typename + ", affiliatesExpandoTextActionFragment=" + this.affiliatesExpandoTextActionFragment + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$j;", "", "", "__typename", "Lfc/h;", "affiliatesBadgeFragment", "<init>", "(Ljava/lang/String;Lfc/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/h;", "()Lfc/h;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$j, reason: from toString */
    public static final /* data */ class CollectionItemBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesBadgeFragment affiliatesBadgeFragment;

        public CollectionItemBadge(@NotNull String __typename, @NotNull AffiliatesBadgeFragment affiliatesBadgeFragment) {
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
            if (!(other instanceof CollectionItemBadge)) {
                return false;
            }
            CollectionItemBadge collectionItemBadge = (CollectionItemBadge) other;
            return Intrinsics.m123810e(this.__typename, collectionItemBadge.__typename) && Intrinsics.m123810e(this.affiliatesBadgeFragment, collectionItemBadge.affiliatesBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionItemBadge(__typename=" + this.__typename + ", affiliatesBadgeFragment=" + this.affiliatesBadgeFragment + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lfc/r2$k;", "", "Lfc/r2$i;", "collapseAction", "Lfc/r2$m;", "expandAction", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lfc/r2$q;", "textControl", "<init>", "(Lfc/r2$i;Lfc/r2$m;Ljava/lang/String;Lfc/r2$q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/r2$i;", "()Lfc/r2$i;", "b", "Lfc/r2$m;", "()Lfc/r2$m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lfc/r2$q;", "()Lfc/r2$q;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$k, reason: from toString */
    public static final /* data */ class DescriptionContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollapseAction collapseAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExpandAction expandAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextControl textControl;

        public DescriptionContent(@NotNull CollapseAction collapseAction, @NotNull ExpandAction expandAction, @NotNull String text, @NotNull TextControl textControl) {
            Intrinsics.checkNotNullParameter(collapseAction, "collapseAction");
            Intrinsics.checkNotNullParameter(expandAction, "expandAction");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(textControl, "textControl");
            this.collapseAction = collapseAction;
            this.expandAction = expandAction;
            this.text = text;
            this.textControl = textControl;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollapseAction getCollapseAction() {
            return this.collapseAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ExpandAction getExpandAction() {
            return this.expandAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TextControl getTextControl() {
            return this.textControl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionContent)) {
                return false;
            }
            DescriptionContent descriptionContent = (DescriptionContent) other;
            return Intrinsics.m123810e(this.collapseAction, descriptionContent.collapseAction) && Intrinsics.m123810e(this.expandAction, descriptionContent.expandAction) && Intrinsics.m123810e(this.text, descriptionContent.text) && Intrinsics.m123810e(this.textControl, descriptionContent.textControl);
        }

        public int hashCode() {
            return (((((this.collapseAction.hashCode() * 31) + this.expandAction.hashCode()) * 31) + this.text.hashCode()) * 31) + this.textControl.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionContent(collapseAction=" + this.collapseAction + ", expandAction=" + this.expandAction + ", text=" + this.text + ", textControl=" + this.textControl + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfc/r2$l;", "", "Lfc/r2$h;", "button", "Lfc/r2$c;", "action", "<init>", "(Lfc/r2$h;Lfc/r2$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfc/r2$h;", "b", "()Lfc/r2$h;", "Lfc/r2$c;", "()Lfc/r2$c;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$l, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public DismissButton(@NotNull Button button, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.button, dismissButton.button) && Intrinsics.m123810e(this.action, dismissButton.action);
        }

        public int hashCode() {
            return (this.button.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(button=" + this.button + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$m;", "", "", "__typename", "Lfc/d0;", "affiliatesExpandoTextActionFragment", "<init>", "(Ljava/lang/String;Lfc/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/d0;", "()Lfc/d0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$m, reason: from toString */
    public static final /* data */ class ExpandAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment;

        public ExpandAction(@NotNull String __typename, AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesExpandoTextActionFragment = affiliatesExpandoTextActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesExpandoTextActionFragment getAffiliatesExpandoTextActionFragment() {
            return this.affiliatesExpandoTextActionFragment;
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
            if (!(other instanceof ExpandAction)) {
                return false;
            }
            ExpandAction expandAction = (ExpandAction) other;
            return Intrinsics.m123810e(this.__typename, expandAction.__typename) && Intrinsics.m123810e(this.affiliatesExpandoTextActionFragment, expandAction.affiliatesExpandoTextActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = this.affiliatesExpandoTextActionFragment;
            return iHashCode + (affiliatesExpandoTextActionFragment == null ? 0 : affiliatesExpandoTextActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "ExpandAction(__typename=" + this.__typename + ", affiliatesExpandoTextActionFragment=" + this.affiliatesExpandoTextActionFragment + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$n;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$n, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$o;", "", "", "__typename", "Lfc/q3;", "affiliatesTravelerCollectionItemProductInfoFragment", "<init>", "(Ljava/lang/String;Lfc/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/q3;", "()Lfc/q3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$o, reason: from toString */
    public static final /* data */ class ProductInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTravelerCollectionItemProductInfoFragment affiliatesTravelerCollectionItemProductInfoFragment;

        public ProductInfo(@NotNull String __typename, @NotNull AffiliatesTravelerCollectionItemProductInfoFragment affiliatesTravelerCollectionItemProductInfoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTravelerCollectionItemProductInfoFragment, "affiliatesTravelerCollectionItemProductInfoFragment");
            this.__typename = __typename;
            this.affiliatesTravelerCollectionItemProductInfoFragment = affiliatesTravelerCollectionItemProductInfoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTravelerCollectionItemProductInfoFragment getAffiliatesTravelerCollectionItemProductInfoFragment() {
            return this.affiliatesTravelerCollectionItemProductInfoFragment;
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
            if (!(other instanceof ProductInfo)) {
                return false;
            }
            ProductInfo productInfo = (ProductInfo) other;
            return Intrinsics.m123810e(this.__typename, productInfo.__typename) && Intrinsics.m123810e(this.affiliatesTravelerCollectionItemProductInfoFragment, productInfo.affiliatesTravelerCollectionItemProductInfoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTravelerCollectionItemProductInfoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductInfo(__typename=" + this.__typename + ", affiliatesTravelerCollectionItemProductInfoFragment=" + this.affiliatesTravelerCollectionItemProductInfoFragment + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$p;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$p, reason: from toString */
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

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$q;", "", "", "__typename", "Lge/m3;", "egdsExpandoPeekFragment", "<init>", "(Ljava/lang/String;Lge/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m3;", "()Lge/m3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$q, reason: from toString */
    public static final /* data */ class TextControl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpandoPeekFragment egdsExpandoPeekFragment;

        public TextControl(@NotNull String __typename, @NotNull EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpandoPeekFragment, "egdsExpandoPeekFragment");
            this.__typename = __typename;
            this.egdsExpandoPeekFragment = egdsExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpandoPeekFragment getEgdsExpandoPeekFragment() {
            return this.egdsExpandoPeekFragment;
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
            if (!(other instanceof TextControl)) {
                return false;
            }
            TextControl textControl = (TextControl) other;
            return Intrinsics.m123810e(this.__typename, textControl.__typename) && Intrinsics.m123810e(this.egdsExpandoPeekFragment, textControl.egdsExpandoPeekFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpandoPeekFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextControl(__typename=" + this.__typename + ", egdsExpandoPeekFragment=" + this.egdsExpandoPeekFragment + ")";
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/r2$r;", "", "", "__typename", "Lfc/a4;", "affiliatesTripsSaveItemFragment", "<init>", "(Ljava/lang/String;Lfc/a4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/a4;", "()Lfc/a4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.r2$r, reason: from toString */
    public static final /* data */ class TripsSaveItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment;

        public TripsSaveItem(@NotNull String __typename, @NotNull AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTripsSaveItemFragment, "affiliatesTripsSaveItemFragment");
            this.__typename = __typename;
            this.affiliatesTripsSaveItemFragment = affiliatesTripsSaveItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTripsSaveItemFragment getAffiliatesTripsSaveItemFragment() {
            return this.affiliatesTripsSaveItemFragment;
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
            if (!(other instanceof TripsSaveItem)) {
                return false;
            }
            TripsSaveItem tripsSaveItem = (TripsSaveItem) other;
            return Intrinsics.m123810e(this.__typename, tripsSaveItem.__typename) && Intrinsics.m123810e(this.affiliatesTripsSaveItemFragment, tripsSaveItem.affiliatesTripsSaveItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTripsSaveItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsSaveItem(__typename=" + this.__typename + ", affiliatesTripsSaveItemFragment=" + this.affiliatesTripsSaveItemFragment + ")";
        }
    }

    public AffiliatesTravelerCollectionItemFragment(@NotNull String itemId, List<CollectionItemBadge> list, Image image, @NotNull DismissButton dismissButton, @NotNull BookNowButtonV2 bookNowButtonV2, @NotNull BookNowButton bookNowButton, @NotNull ShareButton shareButton, @NotNull String name, DescriptionContent descriptionContent, String str, ProductInfo productInfo, TripsSaveItem tripsSaveItem, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(dismissButton, "dismissButton");
        Intrinsics.checkNotNullParameter(bookNowButtonV2, "bookNowButtonV2");
        Intrinsics.checkNotNullParameter(bookNowButton, "bookNowButton");
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        Intrinsics.checkNotNullParameter(name, "name");
        this.itemId = itemId;
        this.collectionItemBadges = list;
        this.image = image;
        this.dismissButton = dismissButton;
        this.bookNowButtonV2 = bookNowButtonV2;
        this.bookNowButton = bookNowButton;
        this.shareButton = shareButton;
        this.name = name;
        this.descriptionContent = descriptionContent;
        this.positionLabel = str;
        this.productInfo = productInfo;
        this.tripsSaveItem = tripsSaveItem;
        this.visuallyHiddenSummaryHeadingAccessibilityLabel = str2;
        this.visuallyHiddenSummaryHeadingAccessibilityLabelV2 = str3;
        this.visuallyHiddenCollectionControlHeadingAccessibilityLabel = str4;
        this.visuallyHiddenPropertyControlsHeadingAccessibilityLabel = str5;
        this.visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel = str6;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BookNowButton getBookNowButton() {
        return this.bookNowButton;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BookNowButtonV2 getBookNowButtonV2() {
        return this.bookNowButtonV2;
    }

    /* renamed from: c */
    public final List<CollectionItemBadge> m79817c() {
        return this.collectionItemBadges;
    }

    /* renamed from: d, reason: from getter */
    public final DescriptionContent getDescriptionContent() {
        return this.descriptionContent;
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
        if (!(other instanceof AffiliatesTravelerCollectionItemFragment)) {
            return false;
        }
        AffiliatesTravelerCollectionItemFragment affiliatesTravelerCollectionItemFragment = (AffiliatesTravelerCollectionItemFragment) other;
        return Intrinsics.m123810e(this.itemId, affiliatesTravelerCollectionItemFragment.itemId) && Intrinsics.m123810e(this.collectionItemBadges, affiliatesTravelerCollectionItemFragment.collectionItemBadges) && Intrinsics.m123810e(this.image, affiliatesTravelerCollectionItemFragment.image) && Intrinsics.m123810e(this.dismissButton, affiliatesTravelerCollectionItemFragment.dismissButton) && Intrinsics.m123810e(this.bookNowButtonV2, affiliatesTravelerCollectionItemFragment.bookNowButtonV2) && Intrinsics.m123810e(this.bookNowButton, affiliatesTravelerCollectionItemFragment.bookNowButton) && Intrinsics.m123810e(this.shareButton, affiliatesTravelerCollectionItemFragment.shareButton) && Intrinsics.m123810e(this.name, affiliatesTravelerCollectionItemFragment.name) && Intrinsics.m123810e(this.descriptionContent, affiliatesTravelerCollectionItemFragment.descriptionContent) && Intrinsics.m123810e(this.positionLabel, affiliatesTravelerCollectionItemFragment.positionLabel) && Intrinsics.m123810e(this.productInfo, affiliatesTravelerCollectionItemFragment.productInfo) && Intrinsics.m123810e(this.tripsSaveItem, affiliatesTravelerCollectionItemFragment.tripsSaveItem) && Intrinsics.m123810e(this.visuallyHiddenSummaryHeadingAccessibilityLabel, affiliatesTravelerCollectionItemFragment.visuallyHiddenSummaryHeadingAccessibilityLabel) && Intrinsics.m123810e(this.visuallyHiddenSummaryHeadingAccessibilityLabelV2, affiliatesTravelerCollectionItemFragment.visuallyHiddenSummaryHeadingAccessibilityLabelV2) && Intrinsics.m123810e(this.visuallyHiddenCollectionControlHeadingAccessibilityLabel, affiliatesTravelerCollectionItemFragment.visuallyHiddenCollectionControlHeadingAccessibilityLabel) && Intrinsics.m123810e(this.visuallyHiddenPropertyControlsHeadingAccessibilityLabel, affiliatesTravelerCollectionItemFragment.visuallyHiddenPropertyControlsHeadingAccessibilityLabel) && Intrinsics.m123810e(this.visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel, affiliatesTravelerCollectionItemFragment.visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel);
    }

    /* renamed from: f, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.itemId.hashCode() * 31;
        List<CollectionItemBadge> list = this.collectionItemBadges;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Image image = this.image;
        int iHashCode3 = (((((((((((iHashCode2 + (image == null ? 0 : image.hashCode())) * 31) + this.dismissButton.hashCode()) * 31) + this.bookNowButtonV2.hashCode()) * 31) + this.bookNowButton.hashCode()) * 31) + this.shareButton.hashCode()) * 31) + this.name.hashCode()) * 31;
        DescriptionContent descriptionContent = this.descriptionContent;
        int iHashCode4 = (iHashCode3 + (descriptionContent == null ? 0 : descriptionContent.hashCode())) * 31;
        String str = this.positionLabel;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        ProductInfo productInfo = this.productInfo;
        int iHashCode6 = (iHashCode5 + (productInfo == null ? 0 : productInfo.hashCode())) * 31;
        TripsSaveItem tripsSaveItem = this.tripsSaveItem;
        int iHashCode7 = (iHashCode6 + (tripsSaveItem == null ? 0 : tripsSaveItem.hashCode())) * 31;
        String str2 = this.visuallyHiddenSummaryHeadingAccessibilityLabel;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.visuallyHiddenSummaryHeadingAccessibilityLabelV2;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.visuallyHiddenCollectionControlHeadingAccessibilityLabel;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.visuallyHiddenPropertyControlsHeadingAccessibilityLabel;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel;
        return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getPositionLabel() {
        return this.positionLabel;
    }

    /* renamed from: j, reason: from getter */
    public final ProductInfo getProductInfo() {
        return this.productInfo;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final ShareButton getShareButton() {
        return this.shareButton;
    }

    /* renamed from: l, reason: from getter */
    public final TripsSaveItem getTripsSaveItem() {
        return this.tripsSaveItem;
    }

    /* renamed from: m, reason: from getter */
    public final String getVisuallyHiddenCollectionControlHeadingAccessibilityLabel() {
        return this.visuallyHiddenCollectionControlHeadingAccessibilityLabel;
    }

    /* renamed from: n, reason: from getter */
    public final String getVisuallyHiddenPropertyControlsHeadingAccessibilityLabel() {
        return this.visuallyHiddenPropertyControlsHeadingAccessibilityLabel;
    }

    /* renamed from: o, reason: from getter */
    public final String getVisuallyHiddenPropertyDescriptionHeadingAccessibilityLabel() {
        return this.visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel;
    }

    /* renamed from: p, reason: from getter */
    public final String getVisuallyHiddenSummaryHeadingAccessibilityLabel() {
        return this.visuallyHiddenSummaryHeadingAccessibilityLabel;
    }

    /* renamed from: q, reason: from getter */
    public final String getVisuallyHiddenSummaryHeadingAccessibilityLabelV2() {
        return this.visuallyHiddenSummaryHeadingAccessibilityLabelV2;
    }

    @NotNull
    public String toString() {
        return "AffiliatesTravelerCollectionItemFragment(itemId=" + this.itemId + ", collectionItemBadges=" + this.collectionItemBadges + ", image=" + this.image + ", dismissButton=" + this.dismissButton + ", bookNowButtonV2=" + this.bookNowButtonV2 + ", bookNowButton=" + this.bookNowButton + ", shareButton=" + this.shareButton + ", name=" + this.name + ", descriptionContent=" + this.descriptionContent + ", positionLabel=" + this.positionLabel + ", productInfo=" + this.productInfo + ", tripsSaveItem=" + this.tripsSaveItem + ", visuallyHiddenSummaryHeadingAccessibilityLabel=" + this.visuallyHiddenSummaryHeadingAccessibilityLabel + ", visuallyHiddenSummaryHeadingAccessibilityLabelV2=" + this.visuallyHiddenSummaryHeadingAccessibilityLabelV2 + ", visuallyHiddenCollectionControlHeadingAccessibilityLabel=" + this.visuallyHiddenCollectionControlHeadingAccessibilityLabel + ", visuallyHiddenPropertyControlsHeadingAccessibilityLabel=" + this.visuallyHiddenPropertyControlsHeadingAccessibilityLabel + ", visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel=" + this.visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel + ")";
    }
}
