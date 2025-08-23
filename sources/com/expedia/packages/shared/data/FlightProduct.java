package com.expedia.packages.shared.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/packages/shared/data/FlightProduct;", "", "productTokens", "", "", "offerToken", "travelers", "Lcom/expedia/packages/shared/data/TravelerDetail;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getProductTokens", "()Ljava/util/List;", "getOfferToken", "()Ljava/lang/String;", "getTravelers", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class FlightProduct {
    public static final int $stable = 8;

    @NotNull
    private final String offerToken;

    @NotNull
    private final List<String> productTokens;

    @NotNull
    private final List<TravelerDetail> travelers;

    public FlightProduct(@NotNull List<String> productTokens, @NotNull String offerToken, @NotNull List<TravelerDetail> travelers) {
        Intrinsics.checkNotNullParameter(productTokens, "productTokens");
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        this.productTokens = productTokens;
        this.offerToken = offerToken;
        this.travelers = travelers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightProduct copy$default(FlightProduct flightProduct, List list, String str, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = flightProduct.productTokens;
        }
        if ((i14 & 2) != 0) {
            str = flightProduct.offerToken;
        }
        if ((i14 & 4) != 0) {
            list2 = flightProduct.travelers;
        }
        return flightProduct.copy(list, str, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.productTokens;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOfferToken() {
        return this.offerToken;
    }

    @NotNull
    public final List<TravelerDetail> component3() {
        return this.travelers;
    }

    @NotNull
    public final FlightProduct copy(@NotNull List<String> productTokens, @NotNull String offerToken, @NotNull List<TravelerDetail> travelers) {
        Intrinsics.checkNotNullParameter(productTokens, "productTokens");
        Intrinsics.checkNotNullParameter(offerToken, "offerToken");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        return new FlightProduct(productTokens, offerToken, travelers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightProduct)) {
            return false;
        }
        FlightProduct flightProduct = (FlightProduct) other;
        return Intrinsics.m123810e(this.productTokens, flightProduct.productTokens) && Intrinsics.m123810e(this.offerToken, flightProduct.offerToken) && Intrinsics.m123810e(this.travelers, flightProduct.travelers);
    }

    @NotNull
    public final String getOfferToken() {
        return this.offerToken;
    }

    @NotNull
    public final List<String> getProductTokens() {
        return this.productTokens;
    }

    @NotNull
    public final List<TravelerDetail> getTravelers() {
        return this.travelers;
    }

    public int hashCode() {
        return (((this.productTokens.hashCode() * 31) + this.offerToken.hashCode()) * 31) + this.travelers.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightProduct(productTokens=" + this.productTokens + ", offerToken=" + this.offerToken + ", travelers=" + this.travelers + ")";
    }
}
