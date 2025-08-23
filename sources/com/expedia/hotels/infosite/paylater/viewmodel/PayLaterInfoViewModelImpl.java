package com.expedia.hotels.infosite.paylater.viewmodel;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.extensions.HotelNoCreditCardExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayLaterInfoViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0006H\u0002J\b\u0010\"\u001a\u00020\u0006H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, m122960d2 = {"Lcom/expedia/hotels/infosite/paylater/viewmodel/PayLaterInfoViewModelImpl;", "Lcom/expedia/hotels/infosite/paylater/viewmodel/PayLaterInfoViewModel;", "roomResponse", "", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "countryCode", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "currencyCodeSource", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "brandName", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Ljava/lang/String;)V", "offerWithDeposit", "showDepositInfo", "", "showPayLaterInfo", "getDepositTermsFirstText", "getDepositTermsSecondText", "getPayNowRateText", "getPayNowCurrencyText", "getPayLaterCurrencyText", "getPayLaterCancellationText", "getPayNowCancellationText", "getEtpPaymentOptionsTextView", "getNoChargeText", "getTitle", "getPayLaterTitle", "showNoCreditCardRequired", "showETPPreAuthorizationsLegalMessage", "getPosCurrencyCode", "getHotelCurrencyCode", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PayLaterInfoViewModelImpl implements PayLaterInfoViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String brandName;

    @NotNull
    private final String countryCode;

    @NotNull
    private final CurrencyCodeProvider currencyCodeSource;
    private HotelOffersResponse.HotelRoomResponse offerWithDeposit;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final List<HotelOffersResponse.HotelRoomResponse> roomResponse;

    @NotNull
    private final StringSource stringSource;

    /* JADX WARN: Multi-variable type inference failed */
    public PayLaterInfoViewModelImpl(@NotNull List<? extends HotelOffersResponse.HotelRoomResponse> roomResponse, @NotNull String countryCode, @NotNull StringSource stringSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull CurrencyCodeProvider currencyCodeSource, @NotNull String brandName) {
        Object next;
        Intrinsics.checkNotNullParameter(roomResponse, "roomResponse");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(currencyCodeSource, "currencyCodeSource");
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        this.roomResponse = roomResponse;
        this.countryCode = countryCode;
        this.stringSource = stringSource;
        this.pointOfSaleSource = pointOfSaleSource;
        this.currencyCodeSource = currencyCodeSource;
        this.brandName = brandName;
        List<? extends HotelOffersResponse.HotelRoomResponse> list = roomResponse;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((HotelOffersResponse.HotelRoomResponse) it.next()).payLaterOffer);
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            HotelOffersResponse.HotelRoomResponse hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) next;
            if (hotelRoomResponse != null && hotelRoomResponse.depositRequired) {
                break;
            }
        }
        this.offerWithDeposit = (HotelOffersResponse.HotelRoomResponse) next;
    }

    private final String getHotelCurrencyCode() {
        String strCurrencyForLocale = this.currencyCodeSource.currencyForLocale(this.countryCode);
        return strCurrencyForLocale == null ? "" : strCurrencyForLocale;
    }

    private final String getPosCurrencyCode() {
        String strCurrencyForLocale = this.currencyCodeSource.currencyForLocale(this.pointOfSaleSource.getPointOfSale().getThreeLetterCountryCode());
        return strCurrencyForLocale == null ? "" : strCurrencyForLocale;
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getDepositTermsFirstText() {
        String strDepositPolicyAtIndex;
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.offerWithDeposit;
        return (hotelRoomResponse == null || (strDepositPolicyAtIndex = hotelRoomResponse.depositPolicyAtIndex(0)) == null) ? "" : strDepositPolicyAtIndex;
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getDepositTermsSecondText() {
        String strDepositPolicyAtIndex;
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.offerWithDeposit;
        return (hotelRoomResponse == null || (strDepositPolicyAtIndex = hotelRoomResponse.depositPolicyAtIndex(1)) == null) ? "" : strDepositPolicyAtIndex;
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getEtpPaymentOptionsTextView() {
        return this.stringSource.fetch(C15181R.string.etp_payment_options_text_stays);
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getNoChargeText() {
        return this.stringSource.fetchWithPhrase(C15181R.string.no_charge_text_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandName)));
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getPayLaterCancellationText() {
        return this.stringSource.fetch(C15181R.string.etp_cancellation_text_stays);
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getPayLaterCurrencyText() {
        return this.stringSource.fetchWithFormat(C15181R.string.etp_pay_later_currency_text_stays_TEMPLATE, getHotelCurrencyCode());
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getPayLaterTitle() {
        return this.stringSource.fetch(C15181R.string.etp_pay_later_option_text);
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getPayNowCancellationText() {
        return this.stringSource.fetch(C15181R.string.etp_cancellation_text_stays);
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getPayNowCurrencyText() {
        return this.stringSource.fetchWithFormat(C15181R.string.etp_pay_now_currency_text_TEMPLATE, getPosCurrencyCode());
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getPayNowRateText() {
        return this.stringSource.fetchWithPhrase(C15181R.string.etp_pay_now_charges_text_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandName)));
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    @NotNull
    public String getTitle() {
        return this.stringSource.fetch(C15181R.string.hotel_infosite_payment_details_modal_title);
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    public boolean showDepositInfo() {
        return this.offerWithDeposit != null;
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    public boolean showETPPreAuthorizationsLegalMessage() {
        return this.pointOfSaleSource.getPointOfSale().supportsETPPreauthorizationsMessage();
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    public boolean showNoCreditCardRequired() {
        return HotelNoCreditCardExtensionsKt.hasNoCreditCardBooking(this.roomResponse);
    }

    @Override // com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel
    public boolean showPayLaterInfo() {
        return this.offerWithDeposit == null;
    }
}
