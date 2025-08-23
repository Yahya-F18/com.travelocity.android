package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesMenuItemAction.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b)\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b-\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b1\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b7\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b:\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b(\u0010@\u001a\u0004\b4\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b=\u0010HR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b&\u0010K¨\u0006L"}, m122960d2 = {"Lkc/vi;", "Lma/m0;", "", "__typename", "Lkc/el;", "affiliatesPinCollectionItemToTopAction", "Lkc/hl;", "affiliatesPreviewCollectionAction", "Lkc/jm;", "affiliatesSetCollectionVisibilityAction", "Lkc/xm;", "affiliatesShowCollectionFormAction", "Lkc/an;", "affiliatesShowCollectionItemFormAction", "Lkc/hn;", "affiliatesShowCollectionVisibilityInterstitialAction", "Lkc/kn;", "affiliatesShowConfirmationDialogAction", "Lkc/dn;", "affiliatesShowCollectionListForSaveAction", "Lkc/e9;", "affiliatesCreateLinkAction", "Lkc/gx;", "affiliatesViewStatsAction", "Lkc/gm;", "affiliatesSelectVideoAction", "<init>", "(Ljava/lang/String;Lkc/el;Lkc/hl;Lkc/jm;Lkc/xm;Lkc/an;Lkc/hn;Lkc/kn;Lkc/dn;Lkc/e9;Lkc/gx;Lkc/gm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "l", "e", "Lkc/el;", "b", "()Lkc/el;", PhoneLaunchActivity.TAG, "Lkc/hl;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/hl;", "g", "Lkc/jm;", "()Lkc/jm;", "h", "Lkc/xm;", "()Lkc/xm;", "i", "Lkc/an;", "()Lkc/an;", "j", "Lkc/hn;", "()Lkc/hn;", "k", "Lkc/kn;", "()Lkc/kn;", "Lkc/dn;", "()Lkc/dn;", "m", "Lkc/e9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/e9;", "n", "Lkc/gx;", "()Lkc/gx;", "o", "Lkc/gm;", "()Lkc/gm;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.vi, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesMenuItemAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AffiliatesPinCollectionItemToTopAction affiliatesPinCollectionItemToTopAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AffiliatesPreviewCollectionAction affiliatesPreviewCollectionAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final AffiliatesShowCollectionVisibilityInterstitialAction affiliatesShowCollectionVisibilityInterstitialAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final AffiliatesShowConfirmationDialogAction affiliatesShowConfirmationDialogAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final AffiliatesCreateLinkAction affiliatesCreateLinkAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final AffiliatesViewStatsAction affiliatesViewStatsAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final AffiliatesSelectVideoAction affiliatesSelectVideoAction;

    public AffiliatesMenuItemAction(@NotNull String __typename, AffiliatesPinCollectionItemToTopAction affiliatesPinCollectionItemToTopAction, AffiliatesPreviewCollectionAction affiliatesPreviewCollectionAction, AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityAction, AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction, AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction, AffiliatesShowCollectionVisibilityInterstitialAction affiliatesShowCollectionVisibilityInterstitialAction, AffiliatesShowConfirmationDialogAction affiliatesShowConfirmationDialogAction, AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction, AffiliatesCreateLinkAction affiliatesCreateLinkAction, AffiliatesViewStatsAction affiliatesViewStatsAction, AffiliatesSelectVideoAction affiliatesSelectVideoAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.affiliatesPinCollectionItemToTopAction = affiliatesPinCollectionItemToTopAction;
        this.affiliatesPreviewCollectionAction = affiliatesPreviewCollectionAction;
        this.affiliatesSetCollectionVisibilityAction = affiliatesSetCollectionVisibilityAction;
        this.affiliatesShowCollectionFormAction = affiliatesShowCollectionFormAction;
        this.affiliatesShowCollectionItemFormAction = affiliatesShowCollectionItemFormAction;
        this.affiliatesShowCollectionVisibilityInterstitialAction = affiliatesShowCollectionVisibilityInterstitialAction;
        this.affiliatesShowConfirmationDialogAction = affiliatesShowConfirmationDialogAction;
        this.affiliatesShowCollectionListForSaveAction = affiliatesShowCollectionListForSaveAction;
        this.affiliatesCreateLinkAction = affiliatesCreateLinkAction;
        this.affiliatesViewStatsAction = affiliatesViewStatsAction;
        this.affiliatesSelectVideoAction = affiliatesSelectVideoAction;
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesCreateLinkAction getAffiliatesCreateLinkAction() {
        return this.affiliatesCreateLinkAction;
    }

    /* renamed from: b, reason: from getter */
    public final AffiliatesPinCollectionItemToTopAction getAffiliatesPinCollectionItemToTopAction() {
        return this.affiliatesPinCollectionItemToTopAction;
    }

    /* renamed from: c, reason: from getter */
    public final AffiliatesPreviewCollectionAction getAffiliatesPreviewCollectionAction() {
        return this.affiliatesPreviewCollectionAction;
    }

    /* renamed from: d, reason: from getter */
    public final AffiliatesSelectVideoAction getAffiliatesSelectVideoAction() {
        return this.affiliatesSelectVideoAction;
    }

    /* renamed from: e, reason: from getter */
    public final AffiliatesSetCollectionVisibilityAction getAffiliatesSetCollectionVisibilityAction() {
        return this.affiliatesSetCollectionVisibilityAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesMenuItemAction)) {
            return false;
        }
        AffiliatesMenuItemAction affiliatesMenuItemAction = (AffiliatesMenuItemAction) other;
        return Intrinsics.m123810e(this.__typename, affiliatesMenuItemAction.__typename) && Intrinsics.m123810e(this.affiliatesPinCollectionItemToTopAction, affiliatesMenuItemAction.affiliatesPinCollectionItemToTopAction) && Intrinsics.m123810e(this.affiliatesPreviewCollectionAction, affiliatesMenuItemAction.affiliatesPreviewCollectionAction) && Intrinsics.m123810e(this.affiliatesSetCollectionVisibilityAction, affiliatesMenuItemAction.affiliatesSetCollectionVisibilityAction) && Intrinsics.m123810e(this.affiliatesShowCollectionFormAction, affiliatesMenuItemAction.affiliatesShowCollectionFormAction) && Intrinsics.m123810e(this.affiliatesShowCollectionItemFormAction, affiliatesMenuItemAction.affiliatesShowCollectionItemFormAction) && Intrinsics.m123810e(this.affiliatesShowCollectionVisibilityInterstitialAction, affiliatesMenuItemAction.affiliatesShowCollectionVisibilityInterstitialAction) && Intrinsics.m123810e(this.affiliatesShowConfirmationDialogAction, affiliatesMenuItemAction.affiliatesShowConfirmationDialogAction) && Intrinsics.m123810e(this.affiliatesShowCollectionListForSaveAction, affiliatesMenuItemAction.affiliatesShowCollectionListForSaveAction) && Intrinsics.m123810e(this.affiliatesCreateLinkAction, affiliatesMenuItemAction.affiliatesCreateLinkAction) && Intrinsics.m123810e(this.affiliatesViewStatsAction, affiliatesMenuItemAction.affiliatesViewStatsAction) && Intrinsics.m123810e(this.affiliatesSelectVideoAction, affiliatesMenuItemAction.affiliatesSelectVideoAction);
    }

    /* renamed from: f, reason: from getter */
    public final AffiliatesShowCollectionFormAction getAffiliatesShowCollectionFormAction() {
        return this.affiliatesShowCollectionFormAction;
    }

    /* renamed from: g, reason: from getter */
    public final AffiliatesShowCollectionItemFormAction getAffiliatesShowCollectionItemFormAction() {
        return this.affiliatesShowCollectionItemFormAction;
    }

    /* renamed from: h, reason: from getter */
    public final AffiliatesShowCollectionListForSaveAction getAffiliatesShowCollectionListForSaveAction() {
        return this.affiliatesShowCollectionListForSaveAction;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        AffiliatesPinCollectionItemToTopAction affiliatesPinCollectionItemToTopAction = this.affiliatesPinCollectionItemToTopAction;
        int iHashCode2 = (iHashCode + (affiliatesPinCollectionItemToTopAction == null ? 0 : affiliatesPinCollectionItemToTopAction.hashCode())) * 31;
        AffiliatesPreviewCollectionAction affiliatesPreviewCollectionAction = this.affiliatesPreviewCollectionAction;
        int iHashCode3 = (iHashCode2 + (affiliatesPreviewCollectionAction == null ? 0 : affiliatesPreviewCollectionAction.hashCode())) * 31;
        AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityAction = this.affiliatesSetCollectionVisibilityAction;
        int iHashCode4 = (iHashCode3 + (affiliatesSetCollectionVisibilityAction == null ? 0 : affiliatesSetCollectionVisibilityAction.hashCode())) * 31;
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction = this.affiliatesShowCollectionFormAction;
        int iHashCode5 = (iHashCode4 + (affiliatesShowCollectionFormAction == null ? 0 : affiliatesShowCollectionFormAction.hashCode())) * 31;
        AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction = this.affiliatesShowCollectionItemFormAction;
        int iHashCode6 = (iHashCode5 + (affiliatesShowCollectionItemFormAction == null ? 0 : affiliatesShowCollectionItemFormAction.hashCode())) * 31;
        AffiliatesShowCollectionVisibilityInterstitialAction affiliatesShowCollectionVisibilityInterstitialAction = this.affiliatesShowCollectionVisibilityInterstitialAction;
        int iHashCode7 = (iHashCode6 + (affiliatesShowCollectionVisibilityInterstitialAction == null ? 0 : affiliatesShowCollectionVisibilityInterstitialAction.hashCode())) * 31;
        AffiliatesShowConfirmationDialogAction affiliatesShowConfirmationDialogAction = this.affiliatesShowConfirmationDialogAction;
        int iHashCode8 = (iHashCode7 + (affiliatesShowConfirmationDialogAction == null ? 0 : affiliatesShowConfirmationDialogAction.hashCode())) * 31;
        AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction = this.affiliatesShowCollectionListForSaveAction;
        int iHashCode9 = (iHashCode8 + (affiliatesShowCollectionListForSaveAction == null ? 0 : affiliatesShowCollectionListForSaveAction.hashCode())) * 31;
        AffiliatesCreateLinkAction affiliatesCreateLinkAction = this.affiliatesCreateLinkAction;
        int iHashCode10 = (iHashCode9 + (affiliatesCreateLinkAction == null ? 0 : affiliatesCreateLinkAction.hashCode())) * 31;
        AffiliatesViewStatsAction affiliatesViewStatsAction = this.affiliatesViewStatsAction;
        int iHashCode11 = (iHashCode10 + (affiliatesViewStatsAction == null ? 0 : affiliatesViewStatsAction.hashCode())) * 31;
        AffiliatesSelectVideoAction affiliatesSelectVideoAction = this.affiliatesSelectVideoAction;
        return iHashCode11 + (affiliatesSelectVideoAction != null ? affiliatesSelectVideoAction.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final AffiliatesShowCollectionVisibilityInterstitialAction getAffiliatesShowCollectionVisibilityInterstitialAction() {
        return this.affiliatesShowCollectionVisibilityInterstitialAction;
    }

    /* renamed from: j, reason: from getter */
    public final AffiliatesShowConfirmationDialogAction getAffiliatesShowConfirmationDialogAction() {
        return this.affiliatesShowConfirmationDialogAction;
    }

    /* renamed from: k, reason: from getter */
    public final AffiliatesViewStatsAction getAffiliatesViewStatsAction() {
        return this.affiliatesViewStatsAction;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "AffiliatesMenuItemAction(__typename=" + this.__typename + ", affiliatesPinCollectionItemToTopAction=" + this.affiliatesPinCollectionItemToTopAction + ", affiliatesPreviewCollectionAction=" + this.affiliatesPreviewCollectionAction + ", affiliatesSetCollectionVisibilityAction=" + this.affiliatesSetCollectionVisibilityAction + ", affiliatesShowCollectionFormAction=" + this.affiliatesShowCollectionFormAction + ", affiliatesShowCollectionItemFormAction=" + this.affiliatesShowCollectionItemFormAction + ", affiliatesShowCollectionVisibilityInterstitialAction=" + this.affiliatesShowCollectionVisibilityInterstitialAction + ", affiliatesShowConfirmationDialogAction=" + this.affiliatesShowConfirmationDialogAction + ", affiliatesShowCollectionListForSaveAction=" + this.affiliatesShowCollectionListForSaveAction + ", affiliatesCreateLinkAction=" + this.affiliatesCreateLinkAction + ", affiliatesViewStatsAction=" + this.affiliatesViewStatsAction + ", affiliatesSelectVideoAction=" + this.affiliatesSelectVideoAction + ")";
    }
}
