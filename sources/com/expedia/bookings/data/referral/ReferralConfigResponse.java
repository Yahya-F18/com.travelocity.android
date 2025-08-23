package com.expedia.bookings.data.referral;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferralConfigResponse.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "", "termsAndConditionsUrl", "", "couponDiscount", "", "discountPlaceholderString", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTermsAndConditionsUrl", "()Ljava/lang/String;", "setTermsAndConditionsUrl", "(Ljava/lang/String;)V", "getCouponDiscount", "()I", "setCouponDiscount", "(I)V", "getDiscountPlaceholderString", "setDiscountPlaceholderString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReferralConfigResponse {
    private int couponDiscount;
    private String discountPlaceholderString;

    @NotNull
    private String termsAndConditionsUrl;

    public ReferralConfigResponse(@NotNull String termsAndConditionsUrl, int i14, String str) {
        Intrinsics.checkNotNullParameter(termsAndConditionsUrl, "termsAndConditionsUrl");
        this.termsAndConditionsUrl = termsAndConditionsUrl;
        this.couponDiscount = i14;
        this.discountPlaceholderString = str;
    }

    public static /* synthetic */ ReferralConfigResponse copy$default(ReferralConfigResponse referralConfigResponse, String str, int i14, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = referralConfigResponse.termsAndConditionsUrl;
        }
        if ((i15 & 2) != 0) {
            i14 = referralConfigResponse.couponDiscount;
        }
        if ((i15 & 4) != 0) {
            str2 = referralConfigResponse.discountPlaceholderString;
        }
        return referralConfigResponse.copy(str, i14, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTermsAndConditionsUrl() {
        return this.termsAndConditionsUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCouponDiscount() {
        return this.couponDiscount;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDiscountPlaceholderString() {
        return this.discountPlaceholderString;
    }

    @NotNull
    public final ReferralConfigResponse copy(@NotNull String termsAndConditionsUrl, int couponDiscount, String discountPlaceholderString) {
        Intrinsics.checkNotNullParameter(termsAndConditionsUrl, "termsAndConditionsUrl");
        return new ReferralConfigResponse(termsAndConditionsUrl, couponDiscount, discountPlaceholderString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralConfigResponse)) {
            return false;
        }
        ReferralConfigResponse referralConfigResponse = (ReferralConfigResponse) other;
        return Intrinsics.m123810e(this.termsAndConditionsUrl, referralConfigResponse.termsAndConditionsUrl) && this.couponDiscount == referralConfigResponse.couponDiscount && Intrinsics.m123810e(this.discountPlaceholderString, referralConfigResponse.discountPlaceholderString);
    }

    public final int getCouponDiscount() {
        return this.couponDiscount;
    }

    public final String getDiscountPlaceholderString() {
        return this.discountPlaceholderString;
    }

    @NotNull
    public final String getTermsAndConditionsUrl() {
        return this.termsAndConditionsUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.termsAndConditionsUrl.hashCode() * 31) + Integer.hashCode(this.couponDiscount)) * 31;
        String str = this.discountPlaceholderString;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setCouponDiscount(int i14) {
        this.couponDiscount = i14;
    }

    public final void setDiscountPlaceholderString(String str) {
        this.discountPlaceholderString = str;
    }

    public final void setTermsAndConditionsUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsAndConditionsUrl = str;
    }

    @NotNull
    public String toString() {
        return "ReferralConfigResponse(termsAndConditionsUrl=" + this.termsAndConditionsUrl + ", couponDiscount=" + this.couponDiscount + ", discountPlaceholderString=" + this.discountPlaceholderString + ")";
    }

    public /* synthetic */ ReferralConfigResponse(String str, int i14, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 4) != 0 ? null : str2);
    }
}
