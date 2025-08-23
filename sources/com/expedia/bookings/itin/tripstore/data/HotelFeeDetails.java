package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/HotelFeeDetails;", "", "name", "", "formattedAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getFormattedAmount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelFeeDetails {

    @NotNull
    private final String formattedAmount;

    @NotNull
    private final String name;

    public HotelFeeDetails(@NotNull String name, @NotNull String formattedAmount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(formattedAmount, "formattedAmount");
        this.name = name;
        this.formattedAmount = formattedAmount;
    }

    public static /* synthetic */ HotelFeeDetails copy$default(HotelFeeDetails hotelFeeDetails, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelFeeDetails.name;
        }
        if ((i14 & 2) != 0) {
            str2 = hotelFeeDetails.formattedAmount;
        }
        return hotelFeeDetails.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFormattedAmount() {
        return this.formattedAmount;
    }

    @NotNull
    public final HotelFeeDetails copy(@NotNull String name, @NotNull String formattedAmount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(formattedAmount, "formattedAmount");
        return new HotelFeeDetails(name, formattedAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelFeeDetails)) {
            return false;
        }
        HotelFeeDetails hotelFeeDetails = (HotelFeeDetails) other;
        return Intrinsics.m123810e(this.name, hotelFeeDetails.name) && Intrinsics.m123810e(this.formattedAmount, hotelFeeDetails.formattedAmount);
    }

    @NotNull
    public final String getFormattedAmount() {
        return this.formattedAmount;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.formattedAmount.hashCode();
    }

    @NotNull
    public String toString() {
        return "HotelFeeDetails(name=" + this.name + ", formattedAmount=" + this.formattedAmount + ")";
    }
}
