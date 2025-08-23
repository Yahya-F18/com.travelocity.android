package rm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import de.CouponRedemptionView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponSheetContentState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lrm1/a;", "", "", "couponInputFieldErrorMessageState", "couponErrorBannerMessageState", "Lde/n$e;", "selectedCoupon", "couponCodeInputValue", "", "showCouponEntryErrorBannerState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lde/n$e;Ljava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lde/n$e;Ljava/lang/String;Z)Lrm1/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lde/n$e;", PhoneLaunchActivity.TAG, "()Lde/n$e;", "Z", "g", "()Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CouponSheetContentState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String couponInputFieldErrorMessageState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String couponErrorBannerMessageState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CouponRedemptionView.Coupon selectedCoupon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String couponCodeInputValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showCouponEntryErrorBannerState;

    public CouponSheetContentState() {
        this(null, null, null, null, false, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ CouponSheetContentState m206008b(CouponSheetContentState couponSheetContentState, String str, String str2, CouponRedemptionView.Coupon coupon, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = couponSheetContentState.couponInputFieldErrorMessageState;
        }
        if ((i14 & 2) != 0) {
            str2 = couponSheetContentState.couponErrorBannerMessageState;
        }
        if ((i14 & 4) != 0) {
            coupon = couponSheetContentState.selectedCoupon;
        }
        if ((i14 & 8) != 0) {
            str3 = couponSheetContentState.couponCodeInputValue;
        }
        if ((i14 & 16) != 0) {
            z14 = couponSheetContentState.showCouponEntryErrorBannerState;
        }
        boolean z15 = z14;
        CouponRedemptionView.Coupon coupon2 = coupon;
        return couponSheetContentState.m206009a(str, str2, coupon2, str3, z15);
    }

    @NotNull
    /* renamed from: a */
    public final CouponSheetContentState m206009a(String couponInputFieldErrorMessageState, String couponErrorBannerMessageState, CouponRedemptionView.Coupon selectedCoupon, String couponCodeInputValue, boolean showCouponEntryErrorBannerState) {
        return new CouponSheetContentState(couponInputFieldErrorMessageState, couponErrorBannerMessageState, selectedCoupon, couponCodeInputValue, showCouponEntryErrorBannerState);
    }

    /* renamed from: c, reason: from getter */
    public final String getCouponCodeInputValue() {
        return this.couponCodeInputValue;
    }

    /* renamed from: d, reason: from getter */
    public final String getCouponErrorBannerMessageState() {
        return this.couponErrorBannerMessageState;
    }

    /* renamed from: e, reason: from getter */
    public final String getCouponInputFieldErrorMessageState() {
        return this.couponInputFieldErrorMessageState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponSheetContentState)) {
            return false;
        }
        CouponSheetContentState couponSheetContentState = (CouponSheetContentState) other;
        return Intrinsics.m123810e(this.couponInputFieldErrorMessageState, couponSheetContentState.couponInputFieldErrorMessageState) && Intrinsics.m123810e(this.couponErrorBannerMessageState, couponSheetContentState.couponErrorBannerMessageState) && Intrinsics.m123810e(this.selectedCoupon, couponSheetContentState.selectedCoupon) && Intrinsics.m123810e(this.couponCodeInputValue, couponSheetContentState.couponCodeInputValue) && this.showCouponEntryErrorBannerState == couponSheetContentState.showCouponEntryErrorBannerState;
    }

    /* renamed from: f, reason: from getter */
    public final CouponRedemptionView.Coupon getSelectedCoupon() {
        return this.selectedCoupon;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getShowCouponEntryErrorBannerState() {
        return this.showCouponEntryErrorBannerState;
    }

    public int hashCode() {
        String str = this.couponInputFieldErrorMessageState;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.couponErrorBannerMessageState;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CouponRedemptionView.Coupon coupon = this.selectedCoupon;
        int iHashCode3 = (iHashCode2 + (coupon == null ? 0 : coupon.hashCode())) * 31;
        String str3 = this.couponCodeInputValue;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.showCouponEntryErrorBannerState);
    }

    @NotNull
    public String toString() {
        return "CouponSheetContentState(couponInputFieldErrorMessageState=" + this.couponInputFieldErrorMessageState + ", couponErrorBannerMessageState=" + this.couponErrorBannerMessageState + ", selectedCoupon=" + this.selectedCoupon + ", couponCodeInputValue=" + this.couponCodeInputValue + ", showCouponEntryErrorBannerState=" + this.showCouponEntryErrorBannerState + ")";
    }

    public CouponSheetContentState(String str, String str2, CouponRedemptionView.Coupon coupon, String str3, boolean z14) {
        this.couponInputFieldErrorMessageState = str;
        this.couponErrorBannerMessageState = str2;
        this.selectedCoupon = coupon;
        this.couponCodeInputValue = str3;
        this.showCouponEntryErrorBannerState = z14;
    }

    public /* synthetic */ CouponSheetContentState(String str, String str2, CouponRedemptionView.Coupon coupon, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : coupon, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? false : z14);
    }
}
