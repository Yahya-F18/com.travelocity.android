package com.expedia.legacy.rateDetails.upsell.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.platformfeatures.Money;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/DeltaPrice;", "Landroid/os/Parcelable;", "actualPrice", "Lcom/expedia/bookings/platformfeatures/Money;", "displayPrice", "<init>", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;)V", "getActualPrice", "()Lcom/expedia/bookings/platformfeatures/Money;", "getDisplayPrice", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DeltaPrice implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<DeltaPrice> CREATOR = new Creator();

    @NotNull
    private final Money actualPrice;

    @NotNull
    private final Money displayPrice;

    /* compiled from: UpSellCardData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<DeltaPrice> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeltaPrice createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DeltaPrice((Money) parcel.readSerializable(), (Money) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeltaPrice[] newArray(int i14) {
            return new DeltaPrice[i14];
        }
    }

    public DeltaPrice(@NotNull Money actualPrice, @NotNull Money displayPrice) {
        Intrinsics.checkNotNullParameter(actualPrice, "actualPrice");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        this.actualPrice = actualPrice;
        this.displayPrice = displayPrice;
        displayPrice.formattedPrice = null;
        displayPrice.formattedWholePrice = null;
    }

    public static /* synthetic */ DeltaPrice copy$default(DeltaPrice deltaPrice, Money money, Money money2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            money = deltaPrice.actualPrice;
        }
        if ((i14 & 2) != 0) {
            money2 = deltaPrice.displayPrice;
        }
        return deltaPrice.copy(money, money2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Money getActualPrice() {
        return this.actualPrice;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Money getDisplayPrice() {
        return this.displayPrice;
    }

    @NotNull
    public final DeltaPrice copy(@NotNull Money actualPrice, @NotNull Money displayPrice) {
        Intrinsics.checkNotNullParameter(actualPrice, "actualPrice");
        Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
        return new DeltaPrice(actualPrice, displayPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeltaPrice)) {
            return false;
        }
        DeltaPrice deltaPrice = (DeltaPrice) other;
        return Intrinsics.m123810e(this.actualPrice, deltaPrice.actualPrice) && Intrinsics.m123810e(this.displayPrice, deltaPrice.displayPrice);
    }

    @NotNull
    public final Money getActualPrice() {
        return this.actualPrice;
    }

    @NotNull
    public final Money getDisplayPrice() {
        return this.displayPrice;
    }

    public int hashCode() {
        return (this.actualPrice.hashCode() * 31) + this.displayPrice.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeltaPrice(actualPrice=" + this.actualPrice + ", displayPrice=" + this.displayPrice + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.actualPrice);
        dest.writeSerializable(this.displayPrice);
    }
}
