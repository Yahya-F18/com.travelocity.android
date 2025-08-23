package com.expedia.legacy.rateDetails.upsell.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/ListUpSellCarouselFragmentData;", "Landroid/os/Parcelable;", "upsellData", "", "Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCarouselFragmentData;", "offerPricing", "Lcom/expedia/legacy/rateDetails/upsell/data/OfferPricing;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getUpsellData", "()Ljava/util/List;", "getOfferPricing", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ListUpSellCarouselFragmentData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<ListUpSellCarouselFragmentData> CREATOR = new Creator();

    @NotNull
    private final List<OfferPricing> offerPricing;

    @NotNull
    private final List<UpSellCarouselFragmentData> upsellData;

    /* compiled from: UpSellCardData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<ListUpSellCarouselFragmentData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListUpSellCarouselFragmentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(UpSellCarouselFragmentData.CREATOR.createFromParcel(parcel));
            }
            int i16 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList2.add(OfferPricing.CREATOR.createFromParcel(parcel));
            }
            return new ListUpSellCarouselFragmentData(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListUpSellCarouselFragmentData[] newArray(int i14) {
            return new ListUpSellCarouselFragmentData[i14];
        }
    }

    public ListUpSellCarouselFragmentData(@NotNull List<UpSellCarouselFragmentData> upsellData, @NotNull List<OfferPricing> offerPricing) {
        Intrinsics.checkNotNullParameter(upsellData, "upsellData");
        Intrinsics.checkNotNullParameter(offerPricing, "offerPricing");
        this.upsellData = upsellData;
        this.offerPricing = offerPricing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListUpSellCarouselFragmentData copy$default(ListUpSellCarouselFragmentData listUpSellCarouselFragmentData, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = listUpSellCarouselFragmentData.upsellData;
        }
        if ((i14 & 2) != 0) {
            list2 = listUpSellCarouselFragmentData.offerPricing;
        }
        return listUpSellCarouselFragmentData.copy(list, list2);
    }

    @NotNull
    public final List<UpSellCarouselFragmentData> component1() {
        return this.upsellData;
    }

    @NotNull
    public final List<OfferPricing> component2() {
        return this.offerPricing;
    }

    @NotNull
    public final ListUpSellCarouselFragmentData copy(@NotNull List<UpSellCarouselFragmentData> upsellData, @NotNull List<OfferPricing> offerPricing) {
        Intrinsics.checkNotNullParameter(upsellData, "upsellData");
        Intrinsics.checkNotNullParameter(offerPricing, "offerPricing");
        return new ListUpSellCarouselFragmentData(upsellData, offerPricing);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListUpSellCarouselFragmentData)) {
            return false;
        }
        ListUpSellCarouselFragmentData listUpSellCarouselFragmentData = (ListUpSellCarouselFragmentData) other;
        return Intrinsics.m123810e(this.upsellData, listUpSellCarouselFragmentData.upsellData) && Intrinsics.m123810e(this.offerPricing, listUpSellCarouselFragmentData.offerPricing);
    }

    @NotNull
    public final List<OfferPricing> getOfferPricing() {
        return this.offerPricing;
    }

    @NotNull
    public final List<UpSellCarouselFragmentData> getUpsellData() {
        return this.upsellData;
    }

    public int hashCode() {
        return (this.upsellData.hashCode() * 31) + this.offerPricing.hashCode();
    }

    @NotNull
    public String toString() {
        return "ListUpSellCarouselFragmentData(upsellData=" + this.upsellData + ", offerPricing=" + this.offerPricing + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<UpSellCarouselFragmentData> list = this.upsellData;
        dest.writeInt(list.size());
        Iterator<UpSellCarouselFragmentData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<OfferPricing> list2 = this.offerPricing;
        dest.writeInt(list2.size());
        Iterator<OfferPricing> it4 = list2.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, flags);
        }
    }
}
