package com.expedia.hotels.utils;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.hotels.C15181R;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelResortFeeFormatter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelResortFeeFormatter;", "", "currencyCodeProvider", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "<init>", "(Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;)V", "getResortFee", "", "info", "Lcom/expedia/hotels/utils/HotelResortFeeFormatter$ResortFeeInfo;", "getResortFeeInclusionText", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "roomResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "getTotalMandatoryFees", "rate", "Lcom/expedia/bookings/data/hotels/HotelRate;", "getResortFeeStrResId", "", "shouldShowPerNight", "", "ResortFeeInfo", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelResortFeeFormatter {
    public static final int $stable = CurrencyCodeProvider.$stable;

    @NotNull
    private final CurrencyCodeProvider currencyCodeProvider;

    /* compiled from: HotelResortFeeFormatter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006#"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelResortFeeFormatter$ResortFeeInfo;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "roomResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "isPackage", "", "hotelCountry", "", "shouldShowPerNight", "showResortFeesInHotelLocalCurrency", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;ZLjava/lang/String;ZZ)V", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getRoomResponse", "()Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "()Z", "getHotelCountry", "()Ljava/lang/String;", "getShouldShowPerNight", "getShowResortFeesInHotelLocalCurrency", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ResortFeeInfo {
        public static final int $stable = 8;

        @NotNull
        private final String hotelCountry;
        private final boolean isPackage;
        private final HotelOffersResponse.HotelRoomResponse roomResponse;
        private final boolean shouldShowPerNight;
        private final boolean showResortFeesInHotelLocalCurrency;

        @NotNull
        private final StringSource stringSource;

        public ResortFeeInfo(@NotNull StringSource stringSource, HotelOffersResponse.HotelRoomResponse hotelRoomResponse, boolean z14, @NotNull String hotelCountry, boolean z15, boolean z16) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(hotelCountry, "hotelCountry");
            this.stringSource = stringSource;
            this.roomResponse = hotelRoomResponse;
            this.isPackage = z14;
            this.hotelCountry = hotelCountry;
            this.shouldShowPerNight = z15;
            this.showResortFeesInHotelLocalCurrency = z16;
        }

        public static /* synthetic */ ResortFeeInfo copy$default(ResortFeeInfo resortFeeInfo, StringSource stringSource, HotelOffersResponse.HotelRoomResponse hotelRoomResponse, boolean z14, String str, boolean z15, boolean z16, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                stringSource = resortFeeInfo.stringSource;
            }
            if ((i14 & 2) != 0) {
                hotelRoomResponse = resortFeeInfo.roomResponse;
            }
            if ((i14 & 4) != 0) {
                z14 = resortFeeInfo.isPackage;
            }
            if ((i14 & 8) != 0) {
                str = resortFeeInfo.hotelCountry;
            }
            if ((i14 & 16) != 0) {
                z15 = resortFeeInfo.shouldShowPerNight;
            }
            if ((i14 & 32) != 0) {
                z16 = resortFeeInfo.showResortFeesInHotelLocalCurrency;
            }
            boolean z17 = z15;
            boolean z18 = z16;
            return resortFeeInfo.copy(stringSource, hotelRoomResponse, z14, str, z17, z18);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final StringSource getStringSource() {
            return this.stringSource;
        }

        /* renamed from: component2, reason: from getter */
        public final HotelOffersResponse.HotelRoomResponse getRoomResponse() {
            return this.roomResponse;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsPackage() {
            return this.isPackage;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getHotelCountry() {
            return this.hotelCountry;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getShouldShowPerNight() {
            return this.shouldShowPerNight;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getShowResortFeesInHotelLocalCurrency() {
            return this.showResortFeesInHotelLocalCurrency;
        }

        @NotNull
        public final ResortFeeInfo copy(@NotNull StringSource stringSource, HotelOffersResponse.HotelRoomResponse roomResponse, boolean isPackage, @NotNull String hotelCountry, boolean shouldShowPerNight, boolean showResortFeesInHotelLocalCurrency) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(hotelCountry, "hotelCountry");
            return new ResortFeeInfo(stringSource, roomResponse, isPackage, hotelCountry, shouldShowPerNight, showResortFeesInHotelLocalCurrency);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResortFeeInfo)) {
                return false;
            }
            ResortFeeInfo resortFeeInfo = (ResortFeeInfo) other;
            return Intrinsics.m123810e(this.stringSource, resortFeeInfo.stringSource) && Intrinsics.m123810e(this.roomResponse, resortFeeInfo.roomResponse) && this.isPackage == resortFeeInfo.isPackage && Intrinsics.m123810e(this.hotelCountry, resortFeeInfo.hotelCountry) && this.shouldShowPerNight == resortFeeInfo.shouldShowPerNight && this.showResortFeesInHotelLocalCurrency == resortFeeInfo.showResortFeesInHotelLocalCurrency;
        }

        @NotNull
        public final String getHotelCountry() {
            return this.hotelCountry;
        }

        public final HotelOffersResponse.HotelRoomResponse getRoomResponse() {
            return this.roomResponse;
        }

        public final boolean getShouldShowPerNight() {
            return this.shouldShowPerNight;
        }

        public final boolean getShowResortFeesInHotelLocalCurrency() {
            return this.showResortFeesInHotelLocalCurrency;
        }

        @NotNull
        public final StringSource getStringSource() {
            return this.stringSource;
        }

        public int hashCode() {
            int iHashCode = this.stringSource.hashCode() * 31;
            HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.roomResponse;
            return ((((((((iHashCode + (hotelRoomResponse == null ? 0 : hotelRoomResponse.hashCode())) * 31) + Boolean.hashCode(this.isPackage)) * 31) + this.hotelCountry.hashCode()) * 31) + Boolean.hashCode(this.shouldShowPerNight)) * 31) + Boolean.hashCode(this.showResortFeesInHotelLocalCurrency);
        }

        public final boolean isPackage() {
            return this.isPackage;
        }

        @NotNull
        public String toString() {
            return "ResortFeeInfo(stringSource=" + this.stringSource + ", roomResponse=" + this.roomResponse + ", isPackage=" + this.isPackage + ", hotelCountry=" + this.hotelCountry + ", shouldShowPerNight=" + this.shouldShowPerNight + ", showResortFeesInHotelLocalCurrency=" + this.showResortFeesInHotelLocalCurrency + ")";
        }
    }

    public HotelResortFeeFormatter(@NotNull CurrencyCodeProvider currencyCodeProvider) {
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        this.currencyCodeProvider = currencyCodeProvider;
    }

    private final int getResortFeeStrResId(boolean shouldShowPerNight) {
        return shouldShowPerNight ? C15181R.string.resort_fee_per_night_format_TEMPLATE : C15181R.string.resort_fee_total_nights_format_TEMPLATE;
    }

    private final String getTotalMandatoryFees(HotelRate rate) {
        float f14 = rate.getUserPriceType() == HotelRate.UserPriceType.RATE_FOR_WHOLE_STAY_WITH_TAXES ? rate.totalMandatoryFees : rate.dailyMandatoryFee;
        String str = rate.currencyCodePOSu;
        if (str == null || str.length() == 0) {
            String formattedMoneyUsingCurrencySymbol = new Money(f14, rate.currencyCode, rate.feeCurrencySymbol).getFormattedMoneyUsingCurrencySymbol(false);
            Intrinsics.m123812g(formattedMoneyUsingCurrencySymbol);
            return formattedMoneyUsingCurrencySymbol;
        }
        String formattedMoneyUsingCurrencySymbol2 = new Money(f14, rate.currencyCodePOSu, rate.feeCurrencySymbol).getFormattedMoneyUsingCurrencySymbol(false);
        Intrinsics.m123812g(formattedMoneyUsingCurrencySymbol2);
        return formattedMoneyUsingCurrencySymbol2;
    }

    @NotNull
    public final String getResortFee(@NotNull ResortFeeInfo info) {
        HotelOffersResponse.RateInfo rateInfo;
        HotelRate hotelRate;
        Intrinsics.checkNotNullParameter(info, "info");
        HotelOffersResponse.HotelRoomResponse roomResponse = info.getRoomResponse();
        String totalMandatoryFees = "";
        if (roomResponse != null && (rateInfo = roomResponse.rateInfo) != null && (hotelRate = rateInfo.chargeableRateInfo) != null && hotelRate.showResortFeeMessage) {
            HotelRate hotelRate2 = info.getRoomResponse().rateInfo.chargeableRateInfo;
            if (info.isPackage() && info.getShowResortFeesInHotelLocalCurrency()) {
                DecimalFormat decimalFormat = new DecimalFormat("#.00");
                Money money = new Money(new BigDecimal(hotelRate2.totalMandatoryFees), this.currencyCodeProvider.currencyForLocale(info.getHotelCountry()));
                return info.getStringSource().fetchWithPhrase(C15181R.string.non_us_resort_fee_total_nights_format_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("amount", decimalFormat.format(money.amount)), TuplesKt.m122991a("currency", money.currencyCode)));
            }
            if (hotelRate2.totalMandatoryFees > 0.0f) {
                Intrinsics.m123812g(hotelRate2);
                totalMandatoryFees = getTotalMandatoryFees(hotelRate2);
            }
            if (info.isPackage()) {
                return info.getStringSource().fetchWithPhrase(getResortFeeStrResId(info.getShouldShowPerNight()), C41076s.m123584f(TuplesKt.m122991a(AppsFlyerConstants.PRICE, totalMandatoryFees)));
            }
        }
        return totalMandatoryFees;
    }

    @NotNull
    public final String getResortFeeInclusionText(@NotNull StringSource stringSource, HotelOffersResponse.HotelRoomResponse roomResponse) {
        HotelOffersResponse.RateInfo rateInfo;
        HotelRate hotelRate;
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return (roomResponse == null || (rateInfo = roomResponse.rateInfo) == null || (hotelRate = rateInfo.chargeableRateInfo) == null || !hotelRate.showResortFeeMessage) ? "" : hotelRate.resortFeeInclusion ? stringSource.fetch(C15181R.string.included_in_the_price) : stringSource.fetch(C15181R.string.not_included_in_the_price);
    }
}
