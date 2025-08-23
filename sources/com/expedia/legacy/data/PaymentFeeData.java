package com.expedia.legacy.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TermsAndConditionsSearchData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/legacy/data/PaymentFeeData;", "", "showAirlineFeeWarning", "", "obFeeDetailsUrl", "", "<init>", "(ZLjava/lang/String;)V", "getShowAirlineFeeWarning", "()Z", "getObFeeDetailsUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PaymentFeeData {
    public static final int $stable = 0;

    @NotNull
    private final String obFeeDetailsUrl;
    private final boolean showAirlineFeeWarning;

    public PaymentFeeData(boolean z14, @NotNull String obFeeDetailsUrl) {
        Intrinsics.checkNotNullParameter(obFeeDetailsUrl, "obFeeDetailsUrl");
        this.showAirlineFeeWarning = z14;
        this.obFeeDetailsUrl = obFeeDetailsUrl;
    }

    public static /* synthetic */ PaymentFeeData copy$default(PaymentFeeData paymentFeeData, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = paymentFeeData.showAirlineFeeWarning;
        }
        if ((i14 & 2) != 0) {
            str = paymentFeeData.obFeeDetailsUrl;
        }
        return paymentFeeData.copy(z14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShowAirlineFeeWarning() {
        return this.showAirlineFeeWarning;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getObFeeDetailsUrl() {
        return this.obFeeDetailsUrl;
    }

    @NotNull
    public final PaymentFeeData copy(boolean showAirlineFeeWarning, @NotNull String obFeeDetailsUrl) {
        Intrinsics.checkNotNullParameter(obFeeDetailsUrl, "obFeeDetailsUrl");
        return new PaymentFeeData(showAirlineFeeWarning, obFeeDetailsUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentFeeData)) {
            return false;
        }
        PaymentFeeData paymentFeeData = (PaymentFeeData) other;
        return this.showAirlineFeeWarning == paymentFeeData.showAirlineFeeWarning && Intrinsics.m123810e(this.obFeeDetailsUrl, paymentFeeData.obFeeDetailsUrl);
    }

    @NotNull
    public final String getObFeeDetailsUrl() {
        return this.obFeeDetailsUrl;
    }

    public final boolean getShowAirlineFeeWarning() {
        return this.showAirlineFeeWarning;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.showAirlineFeeWarning) * 31) + this.obFeeDetailsUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentFeeData(showAirlineFeeWarning=" + this.showAirlineFeeWarning + ", obFeeDetailsUrl=" + this.obFeeDetailsUrl + ")";
    }

    public /* synthetic */ PaymentFeeData(boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, str);
    }
}
