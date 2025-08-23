package com.expedia.bookings.data.referral;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferralCodeResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "", "referralCode", "", "referralURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReferralCode", "()Ljava/lang/String;", "setReferralCode", "(Ljava/lang/String;)V", "getReferralURL", "setReferralURL", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReferralCodeResponse {

    @NotNull
    private String referralCode;

    @NotNull
    private String referralURL;

    public ReferralCodeResponse(@NotNull String referralCode, @NotNull String referralURL) {
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        Intrinsics.checkNotNullParameter(referralURL, "referralURL");
        this.referralCode = referralCode;
        this.referralURL = referralURL;
    }

    public static /* synthetic */ ReferralCodeResponse copy$default(ReferralCodeResponse referralCodeResponse, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = referralCodeResponse.referralCode;
        }
        if ((i14 & 2) != 0) {
            str2 = referralCodeResponse.referralURL;
        }
        return referralCodeResponse.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getReferralCode() {
        return this.referralCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReferralURL() {
        return this.referralURL;
    }

    @NotNull
    public final ReferralCodeResponse copy(@NotNull String referralCode, @NotNull String referralURL) {
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        Intrinsics.checkNotNullParameter(referralURL, "referralURL");
        return new ReferralCodeResponse(referralCode, referralURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralCodeResponse)) {
            return false;
        }
        ReferralCodeResponse referralCodeResponse = (ReferralCodeResponse) other;
        return Intrinsics.m123810e(this.referralCode, referralCodeResponse.referralCode) && Intrinsics.m123810e(this.referralURL, referralCodeResponse.referralURL);
    }

    @NotNull
    public final String getReferralCode() {
        return this.referralCode;
    }

    @NotNull
    public final String getReferralURL() {
        return this.referralURL;
    }

    public int hashCode() {
        return (this.referralCode.hashCode() * 31) + this.referralURL.hashCode();
    }

    public final void setReferralCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.referralCode = str;
    }

    public final void setReferralURL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.referralURL = str;
    }

    @NotNull
    public String toString() {
        return "ReferralCodeResponse(referralCode=" + this.referralCode + ", referralURL=" + this.referralURL + ")";
    }
}
