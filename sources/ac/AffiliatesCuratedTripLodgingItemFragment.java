package ac;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ke.Image;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesExpandoTextFragment;
import p237fc.AffiliatesInwardLinkAction;
import p237fc.AffiliatesTravelerCollectionItemProductInfoFragment;
import p237fc.AffiliatesTripsSaveItemFragment;
import p378kc.AffiliatesOutwardLinkAction;

/* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\t\u001d\u001f\" (,$&*BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001f\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b$\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b(\u00104¨\u00065"}, m122960d2 = {"Lac/v1;", "Lma/m0;", "", "itemId", "name", "Lac/v1$d;", "ctaButton", "Lac/v1$e;", "descriptionContent", "Lac/v1$b;", "avatar", "Lac/v1$f;", "media", "Lac/v1$h;", "productInfo", "Lac/v1$i;", "tripsSaveItem", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lac/v1$d;Lac/v1$e;Lac/v1$b;Lac/v1$f;Lac/v1$h;Lac/v1$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "Lac/v1$d;", "b", "()Lac/v1$d;", "g", "Lac/v1$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lac/v1$e;", "h", "Lac/v1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lac/v1$b;", "i", "Lac/v1$f;", "()Lac/v1$f;", "j", "Lac/v1$h;", "()Lac/v1$h;", "k", "Lac/v1$i;", "()Lac/v1$i;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.v1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesCuratedTripLodgingItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CtaButton ctaButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DescriptionContent descriptionContent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Avatar avatar;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Media media;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ProductInfo productInfo;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsSaveItem tripsSaveItem;

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lac/v1$a;", "", "", "__typename", "Lkc/lk;", "affiliatesOutwardLinkAction", "Lfc/d1;", "affiliatesInwardLinkAction", "<init>", "(Ljava/lang/String;Lkc/lk;Lfc/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/lk;", "()Lkc/lk;", "Lfc/d1;", "()Lfc/d1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesInwardLinkAction affiliatesInwardLinkAction;

        public Action(@NotNull String __typename, AffiliatesOutwardLinkAction affiliatesOutwardLinkAction, AffiliatesInwardLinkAction affiliatesInwardLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesOutwardLinkAction = affiliatesOutwardLinkAction;
            this.affiliatesInwardLinkAction = affiliatesInwardLinkAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesInwardLinkAction getAffiliatesInwardLinkAction() {
            return this.affiliatesInwardLinkAction;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesOutwardLinkAction getAffiliatesOutwardLinkAction() {
            return this.affiliatesOutwardLinkAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.affiliatesOutwardLinkAction, action.affiliatesOutwardLinkAction) && Intrinsics.m123810e(this.affiliatesInwardLinkAction, action.affiliatesInwardLinkAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = this.affiliatesOutwardLinkAction;
            int iHashCode2 = (iHashCode + (affiliatesOutwardLinkAction == null ? 0 : affiliatesOutwardLinkAction.hashCode())) * 31;
            AffiliatesInwardLinkAction affiliatesInwardLinkAction = this.affiliatesInwardLinkAction;
            return iHashCode2 + (affiliatesInwardLinkAction != null ? affiliatesInwardLinkAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", affiliatesOutwardLinkAction=" + this.affiliatesOutwardLinkAction + ", affiliatesInwardLinkAction=" + this.affiliatesInwardLinkAction + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$b;", "", "", "__typename", "Lac/o;", "affiliatesAvatar", "<init>", "(Ljava/lang/String;Lac/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/o;", "()Lac/o;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$b, reason: from toString */
    public static final /* data */ class Avatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAvatar affiliatesAvatar;

        public Avatar(@NotNull String __typename, @NotNull AffiliatesAvatar affiliatesAvatar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAvatar, "affiliatesAvatar");
            this.__typename = __typename;
            this.affiliatesAvatar = affiliatesAvatar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAvatar getAffiliatesAvatar() {
            return this.affiliatesAvatar;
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
            if (!(other instanceof Avatar)) {
                return false;
            }
            Avatar avatar = (Avatar) other;
            return Intrinsics.m123810e(this.__typename, avatar.__typename) && Intrinsics.m123810e(this.affiliatesAvatar, avatar.affiliatesAvatar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAvatar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Avatar(__typename=" + this.__typename + ", affiliatesAvatar=" + this.affiliatesAvatar + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$c;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$c, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        public Button(@NotNull String __typename, UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, button.uiPrimaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            return iHashCode + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$d;", "", "", "__typename", "Lac/v1$g;", "onAffiliatesButton", "<init>", "(Ljava/lang/String;Lac/v1$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lac/v1$g;", "()Lac/v1$g;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$d, reason: from toString */
    public static final /* data */ class CtaButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAffiliatesButton onAffiliatesButton;

        public CtaButton(@NotNull String __typename, @NotNull OnAffiliatesButton onAffiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAffiliatesButton, "onAffiliatesButton");
            this.__typename = __typename;
            this.onAffiliatesButton = onAffiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAffiliatesButton getOnAffiliatesButton() {
            return this.onAffiliatesButton;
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
            return Intrinsics.m123810e(this.__typename, ctaButton.__typename) && Intrinsics.m123810e(this.onAffiliatesButton, ctaButton.onAffiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAffiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CtaButton(__typename=" + this.__typename + ", onAffiliatesButton=" + this.onAffiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$e;", "", "", "__typename", "Lfc/g0;", "affiliatesExpandoTextFragment", "<init>", "(Ljava/lang/String;Lfc/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/g0;", "()Lfc/g0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$e, reason: from toString */
    public static final /* data */ class DescriptionContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesExpandoTextFragment affiliatesExpandoTextFragment;

        public DescriptionContent(@NotNull String __typename, @NotNull AffiliatesExpandoTextFragment affiliatesExpandoTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesExpandoTextFragment, "affiliatesExpandoTextFragment");
            this.__typename = __typename;
            this.affiliatesExpandoTextFragment = affiliatesExpandoTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesExpandoTextFragment getAffiliatesExpandoTextFragment() {
            return this.affiliatesExpandoTextFragment;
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
            if (!(other instanceof DescriptionContent)) {
                return false;
            }
            DescriptionContent descriptionContent = (DescriptionContent) other;
            return Intrinsics.m123810e(this.__typename, descriptionContent.__typename) && Intrinsics.m123810e(this.affiliatesExpandoTextFragment, descriptionContent.affiliatesExpandoTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesExpandoTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionContent(__typename=" + this.__typename + ", affiliatesExpandoTextFragment=" + this.affiliatesExpandoTextFragment + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$f;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$f, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Image image;

        public Media(@NotNull String __typename, Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.image = image;
        }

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
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.image, media.image);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Image image = this.image;
            return iHashCode + (image == null ? 0 : image.hashCode());
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lac/v1$g;", "", "Lac/v1$c;", "button", "", "showActionProgress", "Lac/v1$a;", "action", "<init>", "(Lac/v1$c;Ljava/lang/Boolean;Lac/v1$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lac/v1$c;", "b", "()Lac/v1$c;", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "Lac/v1$a;", "()Lac/v1$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$g, reason: from toString */
    public static final /* data */ class OnAffiliatesButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean showActionProgress;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public OnAffiliatesButton(@NotNull Button button, Boolean bool, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.showActionProgress = bool;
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

        /* renamed from: c, reason: from getter */
        public final Boolean getShowActionProgress() {
            return this.showActionProgress;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesButton)) {
                return false;
            }
            OnAffiliatesButton onAffiliatesButton = (OnAffiliatesButton) other;
            return Intrinsics.m123810e(this.button, onAffiliatesButton.button) && Intrinsics.m123810e(this.showActionProgress, onAffiliatesButton.showActionProgress) && Intrinsics.m123810e(this.action, onAffiliatesButton.action);
        }

        public int hashCode() {
            int iHashCode = this.button.hashCode() * 31;
            Boolean bool = this.showActionProgress;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesButton(button=" + this.button + ", showActionProgress=" + this.showActionProgress + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$h;", "", "", "__typename", "Lfc/q3;", "affiliatesTravelerCollectionItemProductInfoFragment", "<init>", "(Ljava/lang/String;Lfc/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/q3;", "()Lfc/q3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$h, reason: from toString */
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

    /* compiled from: AffiliatesCuratedTripLodgingItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lac/v1$i;", "", "", "__typename", "Lfc/a4;", "affiliatesTripsSaveItemFragment", "<init>", "(Ljava/lang/String;Lfc/a4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/a4;", "()Lfc/a4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ac.v1$i, reason: from toString */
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

    public AffiliatesCuratedTripLodgingItemFragment(@NotNull String itemId, @NotNull String name, @NotNull CtaButton ctaButton, DescriptionContent descriptionContent, Avatar avatar, Media media, ProductInfo productInfo, TripsSaveItem tripsSaveItem) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        this.itemId = itemId;
        this.name = name;
        this.ctaButton = ctaButton;
        this.descriptionContent = descriptionContent;
        this.avatar = avatar;
        this.media = media;
        this.productInfo = productInfo;
        this.tripsSaveItem = tripsSaveItem;
    }

    /* renamed from: a, reason: from getter */
    public final Avatar getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CtaButton getCtaButton() {
        return this.ctaButton;
    }

    /* renamed from: c, reason: from getter */
    public final DescriptionContent getDescriptionContent() {
        return this.descriptionContent;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: e, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCuratedTripLodgingItemFragment)) {
            return false;
        }
        AffiliatesCuratedTripLodgingItemFragment affiliatesCuratedTripLodgingItemFragment = (AffiliatesCuratedTripLodgingItemFragment) other;
        return Intrinsics.m123810e(this.itemId, affiliatesCuratedTripLodgingItemFragment.itemId) && Intrinsics.m123810e(this.name, affiliatesCuratedTripLodgingItemFragment.name) && Intrinsics.m123810e(this.ctaButton, affiliatesCuratedTripLodgingItemFragment.ctaButton) && Intrinsics.m123810e(this.descriptionContent, affiliatesCuratedTripLodgingItemFragment.descriptionContent) && Intrinsics.m123810e(this.avatar, affiliatesCuratedTripLodgingItemFragment.avatar) && Intrinsics.m123810e(this.media, affiliatesCuratedTripLodgingItemFragment.media) && Intrinsics.m123810e(this.productInfo, affiliatesCuratedTripLodgingItemFragment.productInfo) && Intrinsics.m123810e(this.tripsSaveItem, affiliatesCuratedTripLodgingItemFragment.tripsSaveItem);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: g, reason: from getter */
    public final ProductInfo getProductInfo() {
        return this.productInfo;
    }

    /* renamed from: h, reason: from getter */
    public final TripsSaveItem getTripsSaveItem() {
        return this.tripsSaveItem;
    }

    public int hashCode() {
        int iHashCode = ((((this.itemId.hashCode() * 31) + this.name.hashCode()) * 31) + this.ctaButton.hashCode()) * 31;
        DescriptionContent descriptionContent = this.descriptionContent;
        int iHashCode2 = (iHashCode + (descriptionContent == null ? 0 : descriptionContent.hashCode())) * 31;
        Avatar avatar = this.avatar;
        int iHashCode3 = (iHashCode2 + (avatar == null ? 0 : avatar.hashCode())) * 31;
        Media media = this.media;
        int iHashCode4 = (iHashCode3 + (media == null ? 0 : media.hashCode())) * 31;
        ProductInfo productInfo = this.productInfo;
        int iHashCode5 = (iHashCode4 + (productInfo == null ? 0 : productInfo.hashCode())) * 31;
        TripsSaveItem tripsSaveItem = this.tripsSaveItem;
        return iHashCode5 + (tripsSaveItem != null ? tripsSaveItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliatesCuratedTripLodgingItemFragment(itemId=" + this.itemId + ", name=" + this.name + ", ctaButton=" + this.ctaButton + ", descriptionContent=" + this.descriptionContent + ", avatar=" + this.avatar + ", media=" + this.media + ", productInfo=" + this.productInfo + ", tripsSaveItem=" + this.tripsSaveItem + ")";
    }
}
