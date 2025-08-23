package com.expedia.cars.data.details;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/data/details/PriceSubInfo;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", AppsFlyerConstants.PRICE, "Lcom/expedia/cars/data/details/Price;", "qualifier", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/Price;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getPrice", "()Lcom/expedia/cars/data/details/Price;", "getQualifier", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceSubInfo {
    public static final int $stable = 0;
    private final String accessibility;

    @NotNull
    private final Price price;

    @NotNull
    private final String qualifier;

    public PriceSubInfo(String str, @NotNull Price price, @NotNull String qualifier) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.accessibility = str;
        this.price = price;
        this.qualifier = qualifier;
    }

    public static /* synthetic */ PriceSubInfo copy$default(PriceSubInfo priceSubInfo, String str, Price price, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceSubInfo.accessibility;
        }
        if ((i14 & 2) != 0) {
            price = priceSubInfo.price;
        }
        if ((i14 & 4) != 0) {
            str2 = priceSubInfo.qualifier;
        }
        return priceSubInfo.copy(str, price, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getQualifier() {
        return this.qualifier;
    }

    @NotNull
    public final PriceSubInfo copy(String accessibility, @NotNull Price price, @NotNull String qualifier) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new PriceSubInfo(accessibility, price, qualifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSubInfo)) {
            return false;
        }
        PriceSubInfo priceSubInfo = (PriceSubInfo) other;
        return Intrinsics.m123810e(this.accessibility, priceSubInfo.accessibility) && Intrinsics.m123810e(this.price, priceSubInfo.price) && Intrinsics.m123810e(this.qualifier, priceSubInfo.qualifier);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    public final String getQualifier() {
        return this.qualifier;
    }

    public int hashCode() {
        String str = this.accessibility;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.price.hashCode()) * 31) + this.qualifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceSubInfo(accessibility=" + this.accessibility + ", price=" + this.price + ", qualifier=" + this.qualifier + ")";
    }
}
