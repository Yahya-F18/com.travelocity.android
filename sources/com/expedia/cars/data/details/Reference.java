package com.expedia.cars.data.details;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/data/details/Reference;", "", "additionalInfo", "", AppsFlyerConstants.PRICE, "Lcom/expedia/cars/data/details/Price;", "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/Price;)V", "getAdditionalInfo", "()Ljava/lang/String;", "getPrice", "()Lcom/expedia/cars/data/details/Price;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Reference {
    public static final int $stable = 0;
    private final String additionalInfo;

    @NotNull
    private final Price price;

    public Reference(String str, @NotNull Price price) {
        Intrinsics.checkNotNullParameter(price, "price");
        this.additionalInfo = str;
        this.price = price;
    }

    public static /* synthetic */ Reference copy$default(Reference reference, String str, Price price, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = reference.additionalInfo;
        }
        if ((i14 & 2) != 0) {
            price = reference.price;
        }
        return reference.copy(str, price);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    public final Reference copy(String additionalInfo, @NotNull Price price) {
        Intrinsics.checkNotNullParameter(price, "price");
        return new Reference(additionalInfo, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reference)) {
            return false;
        }
        Reference reference = (Reference) other;
        return Intrinsics.m123810e(this.additionalInfo, reference.additionalInfo) && Intrinsics.m123810e(this.price, reference.price);
    }

    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    public final Price getPrice() {
        return this.price;
    }

    public int hashCode() {
        String str = this.additionalInfo;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.price.hashCode();
    }

    @NotNull
    public String toString() {
        return "Reference(additionalInfo=" + this.additionalInfo + ", price=" + this.price + ")";
    }
}
