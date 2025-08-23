package com.expedia.legacy.rateDetails.upsell.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/OfferPricing;", "Landroid/os/Parcelable;", "legFareList", "", "", AppsFlyerConstants.PRICE, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getLegFareList", "()Ljava/util/List;", "getPrice", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OfferPricing implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OfferPricing> CREATOR = new Creator();

    @NotNull
    private final List<String> legFareList;

    @NotNull
    private final String price;

    /* compiled from: UpSellCardData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<OfferPricing> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferPricing createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OfferPricing(parcel.createStringArrayList(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfferPricing[] newArray(int i14) {
            return new OfferPricing[i14];
        }
    }

    public OfferPricing(@NotNull List<String> legFareList, @NotNull String price) {
        Intrinsics.checkNotNullParameter(legFareList, "legFareList");
        Intrinsics.checkNotNullParameter(price, "price");
        this.legFareList = legFareList;
        this.price = price;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferPricing copy$default(OfferPricing offerPricing, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = offerPricing.legFareList;
        }
        if ((i14 & 2) != 0) {
            str = offerPricing.price;
        }
        return offerPricing.copy(list, str);
    }

    @NotNull
    public final List<String> component1() {
        return this.legFareList;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final OfferPricing copy(@NotNull List<String> legFareList, @NotNull String price) {
        Intrinsics.checkNotNullParameter(legFareList, "legFareList");
        Intrinsics.checkNotNullParameter(price, "price");
        return new OfferPricing(legFareList, price);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferPricing)) {
            return false;
        }
        OfferPricing offerPricing = (OfferPricing) other;
        return Intrinsics.m123810e(this.legFareList, offerPricing.legFareList) && Intrinsics.m123810e(this.price, offerPricing.price);
    }

    @NotNull
    public final List<String> getLegFareList() {
        return this.legFareList;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    public int hashCode() {
        return (this.legFareList.hashCode() * 31) + this.price.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfferPricing(legFareList=" + this.legFareList + ", price=" + this.price + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.legFareList);
        dest.writeString(this.price);
    }
}
