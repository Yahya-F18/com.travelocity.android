package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechActionFragment.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b7\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b2\u0010@\u001a\u0004\b*\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b)\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b0\u0010GR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b'\u0010JR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b,\u0010M¨\u0006N"}, m122960d2 = {"Lku/p;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lku/nb;", "insurtechUpdateProductSelectionAction", "Lku/cc;", "upfunnelInsurtechSetResidencyAction", "Lku/e7;", "insurtechResourceLinkActionFragment", "Lku/kb;", "insurtechUpdateOfferAction", "Lku/f8;", "insurtechSetResidencyAction", "Lku/a1;", "insurtechCheckboxAction", "Lku/o2;", "insurtechGenericAction", "Lku/c1;", "insurtechCompletePurchaseAction", "Lku/t5;", "insurtechProductSelectAction", "Lku/k2;", "insurtechExperinceDialogTriggerAction", "Lku/b4;", "insurtechNavigateNextViewAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lku/nb;Lku/cc;Lku/e7;Lku/kb;Lku/f8;Lku/a1;Lku/o2;Lku/c1;Lku/t5;Lku/k2;Lku/b4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "m", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lku/nb;", "k", "()Lku/nb;", "g", "Lku/cc;", "l", "()Lku/cc;", "h", "Lku/e7;", "()Lku/e7;", "i", "Lku/kb;", "j", "()Lku/kb;", "Lku/f8;", "()Lku/f8;", "Lku/a1;", "b", "()Lku/a1;", "Lku/o2;", "()Lku/o2;", "Lku/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/c1;", "n", "Lku/t5;", "()Lku/t5;", "o", "Lku/k2;", "()Lku/k2;", "p", "Lku/b4;", "()Lku/b4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.p, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InsurtechResourceLinkActionFragment insurtechResourceLinkActionFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final InsurtechUpdateOfferAction insurtechUpdateOfferAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final InsurtechSetResidencyAction insurtechSetResidencyAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final InsurtechCheckboxAction insurtechCheckboxAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final InsurtechGenericAction insurtechGenericAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final InsurtechCompletePurchaseAction insurtechCompletePurchaseAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final InsurtechProductSelectAction insurtechProductSelectAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final InsurtechExperinceDialogTriggerAction insurtechExperinceDialogTriggerAction;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final InsurtechNavigateNextViewAction insurtechNavigateNextViewAction;

    public InsurtechActionFragment(@NotNull String __typename, String str, InsurtechUpdateProductSelectionAction c42017nb, UpfunnelInsurtechSetResidencyAction c41867cc, InsurtechResourceLinkActionFragment c41890e7, InsurtechUpdateOfferAction c41978kb, InsurtechSetResidencyAction c41905f8, InsurtechCheckboxAction insurtechCheckboxAction, InsurtechGenericAction c42021o2, InsurtechCompletePurchaseAction c41856c1, InsurtechProductSelectAction c42089t5, InsurtechExperinceDialogTriggerAction c41969k2, InsurtechNavigateNextViewAction c41845b4) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.accessibility = str;
        this.insurtechUpdateProductSelectionAction = c42017nb;
        this.upfunnelInsurtechSetResidencyAction = c41867cc;
        this.insurtechResourceLinkActionFragment = c41890e7;
        this.insurtechUpdateOfferAction = c41978kb;
        this.insurtechSetResidencyAction = c41905f8;
        this.insurtechCheckboxAction = insurtechCheckboxAction;
        this.insurtechGenericAction = c42021o2;
        this.insurtechCompletePurchaseAction = c41856c1;
        this.insurtechProductSelectAction = c42089t5;
        this.insurtechExperinceDialogTriggerAction = c41969k2;
        this.insurtechNavigateNextViewAction = c41845b4;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final InsurtechCheckboxAction getInsurtechCheckboxAction() {
        return this.insurtechCheckboxAction;
    }

    /* renamed from: c, reason: from getter */
    public final InsurtechCompletePurchaseAction getInsurtechCompletePurchaseAction() {
        return this.insurtechCompletePurchaseAction;
    }

    /* renamed from: d, reason: from getter */
    public final InsurtechExperinceDialogTriggerAction getInsurtechExperinceDialogTriggerAction() {
        return this.insurtechExperinceDialogTriggerAction;
    }

    /* renamed from: e, reason: from getter */
    public final InsurtechGenericAction getInsurtechGenericAction() {
        return this.insurtechGenericAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechActionFragment)) {
            return false;
        }
        InsurtechActionFragment insurtechActionFragment = (InsurtechActionFragment) other;
        return Intrinsics.m123810e(this.__typename, insurtechActionFragment.__typename) && Intrinsics.m123810e(this.accessibility, insurtechActionFragment.accessibility) && Intrinsics.m123810e(this.insurtechUpdateProductSelectionAction, insurtechActionFragment.insurtechUpdateProductSelectionAction) && Intrinsics.m123810e(this.upfunnelInsurtechSetResidencyAction, insurtechActionFragment.upfunnelInsurtechSetResidencyAction) && Intrinsics.m123810e(this.insurtechResourceLinkActionFragment, insurtechActionFragment.insurtechResourceLinkActionFragment) && Intrinsics.m123810e(this.insurtechUpdateOfferAction, insurtechActionFragment.insurtechUpdateOfferAction) && Intrinsics.m123810e(this.insurtechSetResidencyAction, insurtechActionFragment.insurtechSetResidencyAction) && Intrinsics.m123810e(this.insurtechCheckboxAction, insurtechActionFragment.insurtechCheckboxAction) && Intrinsics.m123810e(this.insurtechGenericAction, insurtechActionFragment.insurtechGenericAction) && Intrinsics.m123810e(this.insurtechCompletePurchaseAction, insurtechActionFragment.insurtechCompletePurchaseAction) && Intrinsics.m123810e(this.insurtechProductSelectAction, insurtechActionFragment.insurtechProductSelectAction) && Intrinsics.m123810e(this.insurtechExperinceDialogTriggerAction, insurtechActionFragment.insurtechExperinceDialogTriggerAction) && Intrinsics.m123810e(this.insurtechNavigateNextViewAction, insurtechActionFragment.insurtechNavigateNextViewAction);
    }

    /* renamed from: f, reason: from getter */
    public final InsurtechNavigateNextViewAction getInsurtechNavigateNextViewAction() {
        return this.insurtechNavigateNextViewAction;
    }

    /* renamed from: g, reason: from getter */
    public final InsurtechProductSelectAction getInsurtechProductSelectAction() {
        return this.insurtechProductSelectAction;
    }

    /* renamed from: h, reason: from getter */
    public final InsurtechResourceLinkActionFragment getInsurtechResourceLinkActionFragment() {
        return this.insurtechResourceLinkActionFragment;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        InsurtechUpdateProductSelectionAction c42017nb = this.insurtechUpdateProductSelectionAction;
        int iHashCode3 = (iHashCode2 + (c42017nb == null ? 0 : c42017nb.hashCode())) * 31;
        UpfunnelInsurtechSetResidencyAction c41867cc = this.upfunnelInsurtechSetResidencyAction;
        int iHashCode4 = (iHashCode3 + (c41867cc == null ? 0 : c41867cc.hashCode())) * 31;
        InsurtechResourceLinkActionFragment c41890e7 = this.insurtechResourceLinkActionFragment;
        int iHashCode5 = (iHashCode4 + (c41890e7 == null ? 0 : c41890e7.hashCode())) * 31;
        InsurtechUpdateOfferAction c41978kb = this.insurtechUpdateOfferAction;
        int iHashCode6 = (iHashCode5 + (c41978kb == null ? 0 : c41978kb.hashCode())) * 31;
        InsurtechSetResidencyAction c41905f8 = this.insurtechSetResidencyAction;
        int iHashCode7 = (iHashCode6 + (c41905f8 == null ? 0 : c41905f8.hashCode())) * 31;
        InsurtechCheckboxAction insurtechCheckboxAction = this.insurtechCheckboxAction;
        int iHashCode8 = (iHashCode7 + (insurtechCheckboxAction == null ? 0 : insurtechCheckboxAction.hashCode())) * 31;
        InsurtechGenericAction c42021o2 = this.insurtechGenericAction;
        int iHashCode9 = (iHashCode8 + (c42021o2 == null ? 0 : c42021o2.hashCode())) * 31;
        InsurtechCompletePurchaseAction c41856c1 = this.insurtechCompletePurchaseAction;
        int iHashCode10 = (iHashCode9 + (c41856c1 == null ? 0 : c41856c1.hashCode())) * 31;
        InsurtechProductSelectAction c42089t5 = this.insurtechProductSelectAction;
        int iHashCode11 = (iHashCode10 + (c42089t5 == null ? 0 : c42089t5.hashCode())) * 31;
        InsurtechExperinceDialogTriggerAction c41969k2 = this.insurtechExperinceDialogTriggerAction;
        int iHashCode12 = (iHashCode11 + (c41969k2 == null ? 0 : c41969k2.hashCode())) * 31;
        InsurtechNavigateNextViewAction c41845b4 = this.insurtechNavigateNextViewAction;
        return iHashCode12 + (c41845b4 != null ? c41845b4.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final InsurtechSetResidencyAction getInsurtechSetResidencyAction() {
        return this.insurtechSetResidencyAction;
    }

    /* renamed from: j, reason: from getter */
    public final InsurtechUpdateOfferAction getInsurtechUpdateOfferAction() {
        return this.insurtechUpdateOfferAction;
    }

    /* renamed from: k, reason: from getter */
    public final InsurtechUpdateProductSelectionAction getInsurtechUpdateProductSelectionAction() {
        return this.insurtechUpdateProductSelectionAction;
    }

    /* renamed from: l, reason: from getter */
    public final UpfunnelInsurtechSetResidencyAction getUpfunnelInsurtechSetResidencyAction() {
        return this.upfunnelInsurtechSetResidencyAction;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "InsurtechActionFragment(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", insurtechUpdateProductSelectionAction=" + this.insurtechUpdateProductSelectionAction + ", upfunnelInsurtechSetResidencyAction=" + this.upfunnelInsurtechSetResidencyAction + ", insurtechResourceLinkActionFragment=" + this.insurtechResourceLinkActionFragment + ", insurtechUpdateOfferAction=" + this.insurtechUpdateOfferAction + ", insurtechSetResidencyAction=" + this.insurtechSetResidencyAction + ", insurtechCheckboxAction=" + this.insurtechCheckboxAction + ", insurtechGenericAction=" + this.insurtechGenericAction + ", insurtechCompletePurchaseAction=" + this.insurtechCompletePurchaseAction + ", insurtechProductSelectAction=" + this.insurtechProductSelectAction + ", insurtechExperinceDialogTriggerAction=" + this.insurtechExperinceDialogTriggerAction + ", insurtechNavigateNextViewAction=" + this.insurtechNavigateNextViewAction + ")";
    }
}
