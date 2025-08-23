package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceScheme.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceScheme;", "", "priceType", "Lcom/expedia/bookings/data/hotels/PriceType;", "taxIncluded", "", "feeIncluded", "<init>", "(Lcom/expedia/bookings/data/hotels/PriceType;ZZ)V", "getPriceType", "()Lcom/expedia/bookings/data/hotels/PriceType;", "getTaxIncluded", "()Z", "getFeeIncluded", "convertToUserPriceType", "Lcom/expedia/bookings/data/hotels/HotelRate$UserPriceType;", "convertToUserPriceTypeString", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceScheme {
    private final boolean feeIncluded;

    @NotNull
    private final PriceType priceType;
    private final boolean taxIncluded;

    /* compiled from: PriceScheme.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PriceType.values().length];
            try {
                iArr[PriceType.TOTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PriceType.PER_NIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PriceScheme(@NotNull PriceType priceType, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(priceType, "priceType");
        this.priceType = priceType;
        this.taxIncluded = z14;
        this.feeIncluded = z15;
    }

    public static /* synthetic */ PriceScheme copy$default(PriceScheme priceScheme, PriceType priceType, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            priceType = priceScheme.priceType;
        }
        if ((i14 & 2) != 0) {
            z14 = priceScheme.taxIncluded;
        }
        if ((i14 & 4) != 0) {
            z15 = priceScheme.feeIncluded;
        }
        return priceScheme.copy(priceType, z14, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PriceType getPriceType() {
        return this.priceType;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getFeeIncluded() {
        return this.feeIncluded;
    }

    @NotNull
    public final HotelRate.UserPriceType convertToUserPriceType() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.priceType.ordinal()];
        if (i14 == 1) {
            return HotelRate.UserPriceType.RATE_FOR_WHOLE_STAY_WITH_TAXES;
        }
        if (i14 == 2) {
            return HotelRate.UserPriceType.PER_NIGHT_RATE_NO_TAXES;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String convertToUserPriceTypeString() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.priceType.ordinal()];
        if (i14 == 1) {
            return Constants.HOTEL_RATE_FOR_WHOLE_STAY_WITH_TAXES;
        }
        if (i14 == 2) {
            return Constants.HOTEL_PER_NIGHT_RATE_NO_TAXES;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final PriceScheme copy(@NotNull PriceType priceType, boolean taxIncluded, boolean feeIncluded) {
        Intrinsics.checkNotNullParameter(priceType, "priceType");
        return new PriceScheme(priceType, taxIncluded, feeIncluded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceScheme)) {
            return false;
        }
        PriceScheme priceScheme = (PriceScheme) other;
        return this.priceType == priceScheme.priceType && this.taxIncluded == priceScheme.taxIncluded && this.feeIncluded == priceScheme.feeIncluded;
    }

    public final boolean getFeeIncluded() {
        return this.feeIncluded;
    }

    @NotNull
    public final PriceType getPriceType() {
        return this.priceType;
    }

    public final boolean getTaxIncluded() {
        return this.taxIncluded;
    }

    public int hashCode() {
        return (((this.priceType.hashCode() * 31) + Boolean.hashCode(this.taxIncluded)) * 31) + Boolean.hashCode(this.feeIncluded);
    }

    @NotNull
    public String toString() {
        return "PriceScheme(priceType=" + this.priceType + ", taxIncluded=" + this.taxIncluded + ", feeIncluded=" + this.feeIncluded + ")";
    }
}
