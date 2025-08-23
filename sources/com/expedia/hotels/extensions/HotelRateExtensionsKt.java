package com.expedia.hotels.extensions;

import com.expedia.bookings.data.hotels.HotelRate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelRateExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0001\u001a\f\u0010\u0006\u001a\u00020\u0004*\u0004\u0018\u00010\u0002¨\u0006\u0007"}, m122960d2 = {"isShowAirAttached", "", "Lcom/expedia/bookings/data/hotels/HotelRate;", "formattedPrice", "", "shouldFallbackToZeroIfNegative", "formattedStrikethroughPrice", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelRateExtensionsKt {
    @NotNull
    public static final String formattedPrice(HotelRate hotelRate, boolean z14) {
        if (hotelRate == null) {
            return "";
        }
        String formattedMoneyUsingCurrencySymbol = hotelRate.getDisplayMoney(false, z14).getFormattedMoneyUsingCurrencySymbol(false);
        Intrinsics.m123812g(formattedMoneyUsingCurrencySymbol);
        return formattedMoneyUsingCurrencySymbol;
    }

    @NotNull
    public static final String formattedStrikethroughPrice(HotelRate hotelRate) {
        if (hotelRate == null || !hotelRate.isStrikethroughPriceValid()) {
            return "";
        }
        String formattedMoneyUsingCurrencySymbol = hotelRate.getDisplayMoney(true, true).getFormattedMoneyUsingCurrencySymbol(false);
        Intrinsics.m123812g(formattedMoneyUsingCurrencySymbol);
        return formattedMoneyUsingCurrencySymbol;
    }

    public static final boolean isShowAirAttached(@NotNull HotelRate hotelRate) {
        Intrinsics.checkNotNullParameter(hotelRate, "<this>");
        return hotelRate.airAttached && hotelRate.isDiscountPercentNotZero();
    }
}
