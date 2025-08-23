package rm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import de.AppliedCouponCard;
import de.CouponRedemptionView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponViewState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJF\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u0006#"}, m122960d2 = {"Lrm1/b;", "", "Lde/a;", "appliedCouponCardState", "Lde/n;", "couponSheetDataState", "", "isApplyCouponLoadingState", "couponFullSheetVisibilityState", "isSignInLoadingState", "<init>", "(Lde/a;Lde/n;ZZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lde/a;Lde/n;ZZZ)Lrm1/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lde/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lde/a;", "b", "Lde/n;", "e", "()Lde/n;", "Z", PhoneLaunchActivity.TAG, "()Z", "d", "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CouponViewState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AppliedCouponCard appliedCouponCardState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CouponRedemptionView couponSheetDataState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isApplyCouponLoadingState;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean couponFullSheetVisibilityState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isSignInLoadingState;

    public CouponViewState() {
        this(null, null, false, false, false, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ CouponViewState m206015b(CouponViewState couponViewState, AppliedCouponCard appliedCouponCard, CouponRedemptionView couponRedemptionView, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            appliedCouponCard = couponViewState.appliedCouponCardState;
        }
        if ((i14 & 2) != 0) {
            couponRedemptionView = couponViewState.couponSheetDataState;
        }
        if ((i14 & 4) != 0) {
            z14 = couponViewState.isApplyCouponLoadingState;
        }
        if ((i14 & 8) != 0) {
            z15 = couponViewState.couponFullSheetVisibilityState;
        }
        if ((i14 & 16) != 0) {
            z16 = couponViewState.isSignInLoadingState;
        }
        boolean z17 = z16;
        boolean z18 = z14;
        return couponViewState.m206016a(appliedCouponCard, couponRedemptionView, z18, z15, z17);
    }

    @NotNull
    /* renamed from: a */
    public final CouponViewState m206016a(AppliedCouponCard appliedCouponCardState, CouponRedemptionView couponSheetDataState, boolean isApplyCouponLoadingState, boolean couponFullSheetVisibilityState, boolean isSignInLoadingState) {
        return new CouponViewState(appliedCouponCardState, couponSheetDataState, isApplyCouponLoadingState, couponFullSheetVisibilityState, isSignInLoadingState);
    }

    /* renamed from: c, reason: from getter */
    public final AppliedCouponCard getAppliedCouponCardState() {
        return this.appliedCouponCardState;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getCouponFullSheetVisibilityState() {
        return this.couponFullSheetVisibilityState;
    }

    /* renamed from: e, reason: from getter */
    public final CouponRedemptionView getCouponSheetDataState() {
        return this.couponSheetDataState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponViewState)) {
            return false;
        }
        CouponViewState couponViewState = (CouponViewState) other;
        return Intrinsics.m123810e(this.appliedCouponCardState, couponViewState.appliedCouponCardState) && Intrinsics.m123810e(this.couponSheetDataState, couponViewState.couponSheetDataState) && this.isApplyCouponLoadingState == couponViewState.isApplyCouponLoadingState && this.couponFullSheetVisibilityState == couponViewState.couponFullSheetVisibilityState && this.isSignInLoadingState == couponViewState.isSignInLoadingState;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsApplyCouponLoadingState() {
        return this.isApplyCouponLoadingState;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsSignInLoadingState() {
        return this.isSignInLoadingState;
    }

    public int hashCode() {
        AppliedCouponCard appliedCouponCard = this.appliedCouponCardState;
        int iHashCode = (appliedCouponCard == null ? 0 : appliedCouponCard.hashCode()) * 31;
        CouponRedemptionView couponRedemptionView = this.couponSheetDataState;
        return ((((((iHashCode + (couponRedemptionView != null ? couponRedemptionView.hashCode() : 0)) * 31) + Boolean.hashCode(this.isApplyCouponLoadingState)) * 31) + Boolean.hashCode(this.couponFullSheetVisibilityState)) * 31) + Boolean.hashCode(this.isSignInLoadingState);
    }

    @NotNull
    public String toString() {
        return "CouponViewState(appliedCouponCardState=" + this.appliedCouponCardState + ", couponSheetDataState=" + this.couponSheetDataState + ", isApplyCouponLoadingState=" + this.isApplyCouponLoadingState + ", couponFullSheetVisibilityState=" + this.couponFullSheetVisibilityState + ", isSignInLoadingState=" + this.isSignInLoadingState + ")";
    }

    public CouponViewState(AppliedCouponCard appliedCouponCard, CouponRedemptionView couponRedemptionView, boolean z14, boolean z15, boolean z16) {
        this.appliedCouponCardState = appliedCouponCard;
        this.couponSheetDataState = couponRedemptionView;
        this.isApplyCouponLoadingState = z14;
        this.couponFullSheetVisibilityState = z15;
        this.isSignInLoadingState = z16;
    }

    public /* synthetic */ CouponViewState(AppliedCouponCard appliedCouponCard, CouponRedemptionView couponRedemptionView, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : appliedCouponCard, (i14 & 2) != 0 ? null : couponRedemptionView, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? false : z16);
    }
}
