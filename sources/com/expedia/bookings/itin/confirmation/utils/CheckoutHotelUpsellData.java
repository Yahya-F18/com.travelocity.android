package com.expedia.bookings.itin.confirmation.utils;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCheckoutUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001)BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u001aHÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "Landroid/os/Parcelable;", "roomUpsell", "", "rateUpsellAmount", "", "roomUpgradeEligible", "roomUpsellAmount", "rateUpsell", "rateUpgradeEligible", "<init>", "(ZJZJZZ)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getRoomUpsell", "()Z", "getRateUpsellAmount", "()J", "getRoomUpgradeEligible", "getRoomUpsellAmount", "getRateUpsell", "getRateUpgradeEligible", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "", "CREATOR", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutHotelUpsellData implements Parcelable {
    public static final int $stable = 0;

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean rateUpgradeEligible;
    private final boolean rateUpsell;
    private final long rateUpsellAmount;
    private final boolean roomUpgradeEligible;
    private final boolean roomUpsell;
    private final long roomUpsellAmount;

    /* compiled from: ItinCheckoutUtilImpl.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<CheckoutHotelUpsellData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CheckoutHotelUpsellData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CheckoutHotelUpsellData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public CheckoutHotelUpsellData[] newArray(int size) {
            return new CheckoutHotelUpsellData[size];
        }
    }

    public CheckoutHotelUpsellData() {
        this(false, 0L, false, 0L, false, false, 63, null);
    }

    public static /* synthetic */ CheckoutHotelUpsellData copy$default(CheckoutHotelUpsellData checkoutHotelUpsellData, boolean z14, long j14, boolean z15, long j15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = checkoutHotelUpsellData.roomUpsell;
        }
        if ((i14 & 2) != 0) {
            j14 = checkoutHotelUpsellData.rateUpsellAmount;
        }
        if ((i14 & 4) != 0) {
            z15 = checkoutHotelUpsellData.roomUpgradeEligible;
        }
        if ((i14 & 8) != 0) {
            j15 = checkoutHotelUpsellData.roomUpsellAmount;
        }
        if ((i14 & 16) != 0) {
            z16 = checkoutHotelUpsellData.rateUpsell;
        }
        if ((i14 & 32) != 0) {
            z17 = checkoutHotelUpsellData.rateUpgradeEligible;
        }
        boolean z18 = z15;
        return checkoutHotelUpsellData.copy(z14, j14, z18, j15, z16, z17);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getRoomUpsell() {
        return this.roomUpsell;
    }

    /* renamed from: component2, reason: from getter */
    public final long getRateUpsellAmount() {
        return this.rateUpsellAmount;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getRoomUpgradeEligible() {
        return this.roomUpgradeEligible;
    }

    /* renamed from: component4, reason: from getter */
    public final long getRoomUpsellAmount() {
        return this.roomUpsellAmount;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getRateUpsell() {
        return this.rateUpsell;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getRateUpgradeEligible() {
        return this.rateUpgradeEligible;
    }

    @NotNull
    public final CheckoutHotelUpsellData copy(boolean roomUpsell, long rateUpsellAmount, boolean roomUpgradeEligible, long roomUpsellAmount, boolean rateUpsell, boolean rateUpgradeEligible) {
        return new CheckoutHotelUpsellData(roomUpsell, rateUpsellAmount, roomUpgradeEligible, roomUpsellAmount, rateUpsell, rateUpgradeEligible);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutHotelUpsellData)) {
            return false;
        }
        CheckoutHotelUpsellData checkoutHotelUpsellData = (CheckoutHotelUpsellData) other;
        return this.roomUpsell == checkoutHotelUpsellData.roomUpsell && this.rateUpsellAmount == checkoutHotelUpsellData.rateUpsellAmount && this.roomUpgradeEligible == checkoutHotelUpsellData.roomUpgradeEligible && this.roomUpsellAmount == checkoutHotelUpsellData.roomUpsellAmount && this.rateUpsell == checkoutHotelUpsellData.rateUpsell && this.rateUpgradeEligible == checkoutHotelUpsellData.rateUpgradeEligible;
    }

    public final boolean getRateUpgradeEligible() {
        return this.rateUpgradeEligible;
    }

    public final boolean getRateUpsell() {
        return this.rateUpsell;
    }

    public final long getRateUpsellAmount() {
        return this.rateUpsellAmount;
    }

    public final boolean getRoomUpgradeEligible() {
        return this.roomUpgradeEligible;
    }

    public final boolean getRoomUpsell() {
        return this.roomUpsell;
    }

    public final long getRoomUpsellAmount() {
        return this.roomUpsellAmount;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.roomUpsell) * 31) + Long.hashCode(this.rateUpsellAmount)) * 31) + Boolean.hashCode(this.roomUpgradeEligible)) * 31) + Long.hashCode(this.roomUpsellAmount)) * 31) + Boolean.hashCode(this.rateUpsell)) * 31) + Boolean.hashCode(this.rateUpgradeEligible);
    }

    @NotNull
    public String toString() {
        return "CheckoutHotelUpsellData(roomUpsell=" + this.roomUpsell + ", rateUpsellAmount=" + this.rateUpsellAmount + ", roomUpgradeEligible=" + this.roomUpgradeEligible + ", roomUpsellAmount=" + this.roomUpsellAmount + ", rateUpsell=" + this.rateUpsell + ", rateUpgradeEligible=" + this.rateUpgradeEligible + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.roomUpsell ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.rateUpsellAmount);
        parcel.writeByte(this.roomUpgradeEligible ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.roomUpsellAmount);
        parcel.writeByte(this.rateUpsell ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.rateUpgradeEligible ? (byte) 1 : (byte) 0);
    }

    public CheckoutHotelUpsellData(boolean z14, long j14, boolean z15, long j15, boolean z16, boolean z17) {
        this.roomUpsell = z14;
        this.rateUpsellAmount = j14;
        this.roomUpgradeEligible = z15;
        this.roomUpsellAmount = j15;
        this.rateUpsell = z16;
        this.rateUpgradeEligible = z17;
    }

    public /* synthetic */ CheckoutHotelUpsellData(boolean z14, long j14, boolean z15, long j15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? 0L : j14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? 0L : j15, (i14 & 16) != 0 ? false : z16, (i14 & 32) != 0 ? false : z17);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckoutHotelUpsellData(@NotNull Parcel parcel) {
        this(parcel.readByte() != 0, parcel.readLong(), parcel.readByte() != 0, parcel.readLong(), parcel.readByte() != 0, parcel.readByte() != 0);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
