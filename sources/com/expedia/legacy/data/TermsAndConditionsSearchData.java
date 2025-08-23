package com.expedia.legacy.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TermsAndConditionsSearchData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012T\u0010\u0007\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003JW\u0010\u0019\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\bHÆ\u0003J\u007f\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062V\b\u0002\u0010\u0007\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R_\u0010\u0007\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, m122960d2 = {"Lcom/expedia/legacy/data/TermsAndConditionsSearchData;", "", "shouldShowFreeCancellation", "", "isSplitTicket", "paymentFeeData", "Lcom/expedia/legacy/data/PaymentFeeData;", "baggageInfoParams", "", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "<init>", "(ZZLcom/expedia/legacy/data/PaymentFeeData;Ljava/util/List;)V", "getShouldShowFreeCancellation", "()Z", "getPaymentFeeData", "()Lcom/expedia/legacy/data/PaymentFeeData;", "getBaggageInfoParams", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TermsAndConditionsSearchData {
    public static final int $stable = 8;

    @NotNull
    private final List<ArrayList<HashMap<String, String>>> baggageInfoParams;
    private final boolean isSplitTicket;

    @NotNull
    private final PaymentFeeData paymentFeeData;
    private final boolean shouldShowFreeCancellation;

    /* JADX WARN: Multi-variable type inference failed */
    public TermsAndConditionsSearchData(boolean z14, boolean z15, @NotNull PaymentFeeData paymentFeeData, @NotNull List<? extends ArrayList<HashMap<String, String>>> baggageInfoParams) {
        Intrinsics.checkNotNullParameter(paymentFeeData, "paymentFeeData");
        Intrinsics.checkNotNullParameter(baggageInfoParams, "baggageInfoParams");
        this.shouldShowFreeCancellation = z14;
        this.isSplitTicket = z15;
        this.paymentFeeData = paymentFeeData;
        this.baggageInfoParams = baggageInfoParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TermsAndConditionsSearchData copy$default(TermsAndConditionsSearchData termsAndConditionsSearchData, boolean z14, boolean z15, PaymentFeeData paymentFeeData, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = termsAndConditionsSearchData.shouldShowFreeCancellation;
        }
        if ((i14 & 2) != 0) {
            z15 = termsAndConditionsSearchData.isSplitTicket;
        }
        if ((i14 & 4) != 0) {
            paymentFeeData = termsAndConditionsSearchData.paymentFeeData;
        }
        if ((i14 & 8) != 0) {
            list = termsAndConditionsSearchData.baggageInfoParams;
        }
        return termsAndConditionsSearchData.copy(z14, z15, paymentFeeData, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShouldShowFreeCancellation() {
        return this.shouldShowFreeCancellation;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSplitTicket() {
        return this.isSplitTicket;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final PaymentFeeData getPaymentFeeData() {
        return this.paymentFeeData;
    }

    @NotNull
    public final List<ArrayList<HashMap<String, String>>> component4() {
        return this.baggageInfoParams;
    }

    @NotNull
    public final TermsAndConditionsSearchData copy(boolean shouldShowFreeCancellation, boolean isSplitTicket, @NotNull PaymentFeeData paymentFeeData, @NotNull List<? extends ArrayList<HashMap<String, String>>> baggageInfoParams) {
        Intrinsics.checkNotNullParameter(paymentFeeData, "paymentFeeData");
        Intrinsics.checkNotNullParameter(baggageInfoParams, "baggageInfoParams");
        return new TermsAndConditionsSearchData(shouldShowFreeCancellation, isSplitTicket, paymentFeeData, baggageInfoParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionsSearchData)) {
            return false;
        }
        TermsAndConditionsSearchData termsAndConditionsSearchData = (TermsAndConditionsSearchData) other;
        return this.shouldShowFreeCancellation == termsAndConditionsSearchData.shouldShowFreeCancellation && this.isSplitTicket == termsAndConditionsSearchData.isSplitTicket && Intrinsics.m123810e(this.paymentFeeData, termsAndConditionsSearchData.paymentFeeData) && Intrinsics.m123810e(this.baggageInfoParams, termsAndConditionsSearchData.baggageInfoParams);
    }

    @NotNull
    public final List<ArrayList<HashMap<String, String>>> getBaggageInfoParams() {
        return this.baggageInfoParams;
    }

    @NotNull
    public final PaymentFeeData getPaymentFeeData() {
        return this.paymentFeeData;
    }

    public final boolean getShouldShowFreeCancellation() {
        return this.shouldShowFreeCancellation;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.shouldShowFreeCancellation) * 31) + Boolean.hashCode(this.isSplitTicket)) * 31) + this.paymentFeeData.hashCode()) * 31) + this.baggageInfoParams.hashCode();
    }

    public final boolean isSplitTicket() {
        return this.isSplitTicket;
    }

    @NotNull
    public String toString() {
        return "TermsAndConditionsSearchData(shouldShowFreeCancellation=" + this.shouldShowFreeCancellation + ", isSplitTicket=" + this.isSplitTicket + ", paymentFeeData=" + this.paymentFeeData + ", baggageInfoParams=" + this.baggageInfoParams + ")";
    }

    public /* synthetic */ TermsAndConditionsSearchData(boolean z14, boolean z15, PaymentFeeData paymentFeeData, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? false : z15, paymentFeeData, list);
    }
}
