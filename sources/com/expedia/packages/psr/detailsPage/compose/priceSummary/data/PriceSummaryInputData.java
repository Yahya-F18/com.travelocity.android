package com.expedia.packages.psr.detailsPage.compose.priceSummary.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PriceDetailsOptionsInput;
import md0.ShoppedProductInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceSummaryInputData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012¨\u0006$"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/compose/priceSummary/data/PriceSummaryInputData;", "", "", "Lmd0/ba3;", "shoppedProductInputs", "", "multiItemPriceToken", "multiItemSessionId", "Lmd0/ns2;", "priceDetailsOptionsInput", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/ns2;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lmd0/ns2;", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/ns2;)Lcom/expedia/packages/psr/detailsPage/compose/priceSummary/data/PriceSummaryInputData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getShoppedProductInputs", "Ljava/lang/String;", "getMultiItemPriceToken", "getMultiItemSessionId", "Lmd0/ns2;", "getPriceDetailsOptionsInput", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PriceSummaryInputData {
    public static final int $stable = 8;

    @NotNull
    private final String multiItemPriceToken;

    @NotNull
    private final String multiItemSessionId;
    private final PriceDetailsOptionsInput priceDetailsOptionsInput;

    @NotNull
    private final List<ShoppedProductInput> shoppedProductInputs;

    public PriceSummaryInputData(@NotNull List<ShoppedProductInput> shoppedProductInputs, @NotNull String multiItemPriceToken, @NotNull String multiItemSessionId, PriceDetailsOptionsInput priceDetailsOptionsInput) {
        Intrinsics.checkNotNullParameter(shoppedProductInputs, "shoppedProductInputs");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        this.shoppedProductInputs = shoppedProductInputs;
        this.multiItemPriceToken = multiItemPriceToken;
        this.multiItemSessionId = multiItemSessionId;
        this.priceDetailsOptionsInput = priceDetailsOptionsInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceSummaryInputData copy$default(PriceSummaryInputData priceSummaryInputData, List list, String str, String str2, PriceDetailsOptionsInput priceDetailsOptionsInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = priceSummaryInputData.shoppedProductInputs;
        }
        if ((i14 & 2) != 0) {
            str = priceSummaryInputData.multiItemPriceToken;
        }
        if ((i14 & 4) != 0) {
            str2 = priceSummaryInputData.multiItemSessionId;
        }
        if ((i14 & 8) != 0) {
            priceDetailsOptionsInput = priceSummaryInputData.priceDetailsOptionsInput;
        }
        return priceSummaryInputData.copy(list, str, str2, priceDetailsOptionsInput);
    }

    @NotNull
    public final List<ShoppedProductInput> component1() {
        return this.shoppedProductInputs;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMultiItemSessionId() {
        return this.multiItemSessionId;
    }

    /* renamed from: component4, reason: from getter */
    public final PriceDetailsOptionsInput getPriceDetailsOptionsInput() {
        return this.priceDetailsOptionsInput;
    }

    @NotNull
    public final PriceSummaryInputData copy(@NotNull List<ShoppedProductInput> shoppedProductInputs, @NotNull String multiItemPriceToken, @NotNull String multiItemSessionId, PriceDetailsOptionsInput priceDetailsOptionsInput) {
        Intrinsics.checkNotNullParameter(shoppedProductInputs, "shoppedProductInputs");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        return new PriceSummaryInputData(shoppedProductInputs, multiItemPriceToken, multiItemSessionId, priceDetailsOptionsInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryInputData)) {
            return false;
        }
        PriceSummaryInputData priceSummaryInputData = (PriceSummaryInputData) other;
        return Intrinsics.m123810e(this.shoppedProductInputs, priceSummaryInputData.shoppedProductInputs) && Intrinsics.m123810e(this.multiItemPriceToken, priceSummaryInputData.multiItemPriceToken) && Intrinsics.m123810e(this.multiItemSessionId, priceSummaryInputData.multiItemSessionId) && Intrinsics.m123810e(this.priceDetailsOptionsInput, priceSummaryInputData.priceDetailsOptionsInput);
    }

    @NotNull
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    public final String getMultiItemSessionId() {
        return this.multiItemSessionId;
    }

    public final PriceDetailsOptionsInput getPriceDetailsOptionsInput() {
        return this.priceDetailsOptionsInput;
    }

    @NotNull
    public final List<ShoppedProductInput> getShoppedProductInputs() {
        return this.shoppedProductInputs;
    }

    public int hashCode() {
        int iHashCode = ((((this.shoppedProductInputs.hashCode() * 31) + this.multiItemPriceToken.hashCode()) * 31) + this.multiItemSessionId.hashCode()) * 31;
        PriceDetailsOptionsInput priceDetailsOptionsInput = this.priceDetailsOptionsInput;
        return iHashCode + (priceDetailsOptionsInput == null ? 0 : priceDetailsOptionsInput.hashCode());
    }

    @NotNull
    public String toString() {
        return "PriceSummaryInputData(shoppedProductInputs=" + this.shoppedProductInputs + ", multiItemPriceToken=" + this.multiItemPriceToken + ", multiItemSessionId=" + this.multiItemSessionId + ", priceDetailsOptionsInput=" + this.priceDetailsOptionsInput + ")";
    }

    public /* synthetic */ PriceSummaryInputData(List list, String str, String str2, PriceDetailsOptionsInput priceDetailsOptionsInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, (i14 & 8) != 0 ? null : priceDetailsOptionsInput);
    }
}
