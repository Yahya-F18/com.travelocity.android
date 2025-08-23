package com.expedia.hotels.infosite.etp.p118vm;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.PriceSummary;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.extensions.PriceDataModelsToSharedUIConvertExtensionsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: ETPPriceOptionViewModel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\rJ\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR%\u0010!\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00060\u00060\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010%\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00190\u00190\u001f8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R%\u0010'\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000e0\u000e0\u001f8\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b\u0017\u0010$R%\u0010(\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000b0\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b(\u0010$R%\u0010)\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000b0\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010$R%\u0010*\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000e0\u000e0\u001f8\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$R1\u0010-\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020,  *\n\u0012\u0004\u0012\u00020,\u0018\u00010\u00120\u00120\u001f8\u0006¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$R1\u0010/\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0013  *\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u00120\u001f8\u0006¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b\u0014\u0010$R%\u00100\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000e0\u000e0\u001f8\u0006¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b\u0011\u0010$R%\u00101\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000e0\u000e0\u001f8\u0006¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010$R%\u00103\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\b0\b0\u001f8\u0006¢\u0006\f\n\u0004\b3\u0010\"\u001a\u0004\b4\u0010$R%\u00105\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u000b0\u000b0\u001f8\u0006¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010$R%\u00107\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00060\u00060\u001f8\u0006¢\u0006\f\n\u0004\b7\u0010\"\u001a\u0004\b8\u0010$R%\u0010:\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u000109090\u001f8\u0006¢\u0006\f\n\u0004\b:\u0010\"\u001a\u0004\b;\u0010$R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010?R\u0014\u0010@\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Lcom/expedia/hotels/infosite/etp/vm/ETPPriceOptionViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", PlaceTypes.ROOM, "", "getPriceTextColor", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)I", "", "isTotalPrice", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)Z", "", "createPriceString", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)Ljava/lang/String;", "getPaymentTypeTitle", "", "Lcom/expedia/hotels/infosite/etp/vm/PolicyText;", "getPolicies", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)Ljava/util/List;", "roomResponse", "getButtonTitle", "showPriceMessages", "", "dispose", "()V", "shouldShowPriceSummary", "()Z", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "roomOfferSubject", "Lvt3/b;", "getRoomOfferSubject", "()Lvt3/b;", "ctaClickListener", "getCtaClickListener", "buttonTitle", "isPrimaryButtonVisible", "isSecondaryButtonVisible", "totalPriceMessage", "getTotalPriceMessage", "Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "priceMessages", "getPriceMessages", "policies", "paymentTypeTitle", AppsFlyerConstants.PRICE, "getPrice", "priceColorText", "getPriceColorText", "perNightPerRoomVisibility", "getPerNightPerRoomVisibility", "roomPriceOptionSelection", "getRoomPriceOptionSelection", "Lcom/eg/shareduicomponents/pricesummary/c;", "priceSummary", "getPriceSummary", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "payAtHotelStringResource", "I", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ETPPriceOptionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> buttonTitle;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Unit> ctaClickListener;

    @NotNull
    private final C78332b<Boolean> isPrimaryButtonVisible;

    @NotNull
    private final C78332b<Boolean> isSecondaryButtonVisible;
    private final int payAtHotelStringResource;

    @NotNull
    private final C78332b<String> paymentTypeTitle;

    @NotNull
    private final C78332b<Boolean> perNightPerRoomVisibility;

    @NotNull
    private final C78332b<List<PolicyText>> policies;

    @NotNull
    private final C78332b<String> price;

    @NotNull
    private final C78332b<Integer> priceColorText;

    @NotNull
    private final C78332b<List<HotelRate.LodgingMessage>> priceMessages;

    @NotNull
    private final C78332b<PriceSummaryData> priceSummary;

    @NotNull
    private final C78332b<HotelOffersResponse.HotelRoomResponse> roomOfferSubject;

    @NotNull
    private final C78332b<HotelOffersResponse.HotelRoomResponse> roomPriceOptionSelection;
    private HotelOffersResponse.HotelRoomResponse roomResponse;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<String> totalPriceMessage;

    public ETPPriceOptionViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78332b<HotelOffersResponse.HotelRoomResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.roomOfferSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.ctaClickListener = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.buttonTitle = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.isPrimaryButtonVisible = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.isSecondaryButtonVisible = c78332bM246056c5;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.totalPriceMessage = c78332bM246056c6;
        C78332b<List<HotelRate.LodgingMessage>> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.priceMessages = c78332bM246056c7;
        C78332b<List<PolicyText>> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.policies = c78332bM246056c8;
        C78332b<String> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.paymentTypeTitle = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.price = c78332bM246056c10;
        C78332b<Integer> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.priceColorText = c78332bM246056c11;
        C78332b<Boolean> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.perNightPerRoomVisibility = c78332bM246056c12;
        C78332b<HotelOffersResponse.HotelRoomResponse> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.roomPriceOptionSelection = c78332bM246056c13;
        C78332b<PriceSummaryData> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.priceSummary = c78332bM246056c14;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.payAtHotelStringResource = C15181R.string.pay_at_property_button_label;
        c83961b.mo25118a(c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.etp.vm.ETPPriceOptionViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse.HotelRoomResponse hotelRoomResponse) {
                ETPPriceOptionViewModel.this.roomResponse = hotelRoomResponse;
                C78332b<String> buttonTitle = ETPPriceOptionViewModel.this.getButtonTitle();
                ETPPriceOptionViewModel eTPPriceOptionViewModel = ETPPriceOptionViewModel.this;
                Intrinsics.m123812g(hotelRoomResponse);
                buttonTitle.onNext(eTPPriceOptionViewModel.getButtonTitle(hotelRoomResponse));
                ETPPriceOptionViewModel.this.isPrimaryButtonVisible().onNext(Boolean.valueOf(!hotelRoomResponse.isPayLater));
                ETPPriceOptionViewModel.this.isSecondaryButtonVisible().onNext(Boolean.valueOf(hotelRoomResponse.isPayLater));
                ETPPriceOptionViewModel.this.getPolicies().onNext(ETPPriceOptionViewModel.this.getPolicies(hotelRoomResponse));
                if (ETPPriceOptionViewModel.this.showPriceMessages(hotelRoomResponse)) {
                    ETPPriceOptionViewModel.this.getPriceMessages().onNext(hotelRoomResponse.rateInfo.chargeableRateInfo.priceMessages);
                    ETPPriceOptionViewModel.this.getTotalPriceMessage().onNext("");
                    ETPPriceOptionViewModel.this.getPerNightPerRoomVisibility().onNext(Boolean.FALSE);
                } else {
                    C78332b<String> totalPriceMessage = ETPPriceOptionViewModel.this.getTotalPriceMessage();
                    String str = hotelRoomResponse.rateInfo.chargeableRateInfo.totalPriceMessage;
                    totalPriceMessage.onNext(str != null ? str : "");
                    ETPPriceOptionViewModel.this.getPerNightPerRoomVisibility().onNext(Boolean.valueOf(!ETPPriceOptionViewModel.this.isTotalPrice(hotelRoomResponse)));
                    ETPPriceOptionViewModel.this.getPriceMessages().onNext(C41063f.m123527n());
                }
                ETPPriceOptionViewModel.this.getPaymentTypeTitle().onNext(ETPPriceOptionViewModel.this.getPaymentTypeTitle(hotelRoomResponse));
                ETPPriceOptionViewModel.this.getPrice().onNext(ETPPriceOptionViewModel.this.createPriceString(hotelRoomResponse));
                ETPPriceOptionViewModel.this.getPriceColorText().onNext(Integer.valueOf(ETPPriceOptionViewModel.this.getPriceTextColor(hotelRoomResponse)));
                if (ETPPriceOptionViewModel.this.shouldShowPriceSummary()) {
                    C78332b<PriceSummaryData> priceSummary = ETPPriceOptionViewModel.this.getPriceSummary();
                    PriceSummary priceSummary2 = hotelRoomResponse.priceSummary;
                    Intrinsics.checkNotNullExpressionValue(priceSummary2, "priceSummary");
                    priceSummary.onNext(PriceDataModelsToSharedUIConvertExtensionsKt.toPriceSummaryData(priceSummary2));
                }
            }
        }));
        c83961b.mo25118a(c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.etp.vm.ETPPriceOptionViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelOffersResponse.HotelRoomResponse hotelRoomResponse = ETPPriceOptionViewModel.this.roomResponse;
                if (hotelRoomResponse != null) {
                    ETPPriceOptionViewModel.this.getRoomPriceOptionSelection().onNext(hotelRoomResponse);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String createPriceString(HotelOffersResponse.HotelRoomResponse room) {
        String formattedMoneyUsingCurrencySymbol = room.rateInfo.chargeableRateInfo.getDisplayMoney(false, true).getFormattedMoneyUsingCurrencySymbol(false);
        Intrinsics.checkNotNullExpressionValue(formattedMoneyUsingCurrencySymbol, "getFormattedMoneyUsingCurrencySymbol(...)");
        return formattedMoneyUsingCurrencySymbol;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPriceTextColor(HotelOffersResponse.HotelRoomResponse room) {
        return room.rateInfo.chargeableRateInfo.isPointsApplied ? C18515R.color.text__positive__text_color : C18515R.color.text__primary__text_color;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTotalPrice(HotelOffersResponse.HotelRoomResponse room) {
        return room.rateInfo.chargeableRateInfo.getUserPriceType() == HotelRate.UserPriceType.RATE_FOR_WHOLE_STAY_WITH_TAXES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean showPriceMessages(HotelOffersResponse.HotelRoomResponse room) {
        List<HotelRate.LodgingMessage> list = room.rateInfo.chargeableRateInfo.priceMessages;
        return !(list == null || list.isEmpty());
    }

    public final void dispose() {
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final C78332b<String> getButtonTitle() {
        return this.buttonTitle;
    }

    @NotNull
    public final C78332b<Unit> getCtaClickListener() {
        return this.ctaClickListener;
    }

    @NotNull
    public final C78332b<String> getPaymentTypeTitle() {
        return this.paymentTypeTitle;
    }

    @NotNull
    public final C78332b<Boolean> getPerNightPerRoomVisibility() {
        return this.perNightPerRoomVisibility;
    }

    @NotNull
    public final C78332b<List<PolicyText>> getPolicies() {
        return this.policies;
    }

    @NotNull
    public final C78332b<String> getPrice() {
        return this.price;
    }

    @NotNull
    public final C78332b<Integer> getPriceColorText() {
        return this.priceColorText;
    }

    @NotNull
    public final C78332b<List<HotelRate.LodgingMessage>> getPriceMessages() {
        return this.priceMessages;
    }

    @NotNull
    public final C78332b<PriceSummaryData> getPriceSummary() {
        return this.priceSummary;
    }

    @NotNull
    public final C78332b<HotelOffersResponse.HotelRoomResponse> getRoomOfferSubject() {
        return this.roomOfferSubject;
    }

    @NotNull
    public final C78332b<HotelOffersResponse.HotelRoomResponse> getRoomPriceOptionSelection() {
        return this.roomPriceOptionSelection;
    }

    @NotNull
    public final C78332b<String> getTotalPriceMessage() {
        return this.totalPriceMessage;
    }

    @NotNull
    public final C78332b<Boolean> isPrimaryButtonVisible() {
        return this.isPrimaryButtonVisible;
    }

    @NotNull
    public final C78332b<Boolean> isSecondaryButtonVisible() {
        return this.isSecondaryButtonVisible;
    }

    public final boolean shouldShowPriceSummary() {
        PriceSummary priceSummary;
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = this.roomResponse;
        if (hotelRoomResponse == null || (priceSummary = hotelRoomResponse.priceSummary) == null) {
            return false;
        }
        return priceSummary.isPriceAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getButtonTitle(HotelOffersResponse.HotelRoomResponse roomResponse) {
        int i14;
        StringSource stringSource = this.stringSource;
        if (roomResponse.isNoCreditCardBooking) {
            i14 = this.payAtHotelStringResource;
        } else {
            boolean z14 = roomResponse.isPayLater;
            i14 = (z14 && roomResponse.depositRequired) ? C15181R.string.pay_deposit_button_label : z14 ? this.payAtHotelStringResource : C15181R.string.pay_now_button_label;
        }
        return stringSource.fetch(i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPaymentTypeTitle(HotelOffersResponse.HotelRoomResponse room) {
        HotelOffersResponse.PaymentPolicyInfo paymentPolicyInfo = room.paymentPolicy;
        String str = paymentPolicyInfo != null ? paymentPolicyInfo.heading : null;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PolicyText> getPolicies(HotelOffersResponse.HotelRoomResponse room) {
        List<HotelOffersResponse.HotelInfoContentContainer> list;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> list2 = room.etpModalPolicies;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new PolicyText((String) it.next(), 0, null, null, 0, 30, null));
        }
        arrayList.addAll(CollectionsKt.m123358t1(arrayList3));
        HotelOffersResponse.PaymentPolicyInfo paymentPolicyInfo = room.paymentPolicy;
        if (paymentPolicyInfo != null && (list = paymentPolicyInfo.description) != null) {
            for (HotelOffersResponse.HotelInfoContentContainer hotelInfoContentContainer : list) {
                String str3 = hotelInfoContentContainer.content.heading;
                if (str3 != null && str3.length() > 0) {
                    HotelOffersResponse.HotelInfoContent hotelInfoContent = hotelInfoContentContainer.content;
                    String str4 = hotelInfoContent.token;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = hotelInfoContent.markDescription;
                    arrayList.add(new PolicyText(str3, 0, str4, str5 == null ? "" : str5, C10001R.style.Core_Text_300_Bold, 2, null));
                }
                List<HotelOffersResponse.HotelInfoItem> items = hotelInfoContentContainer.content.items;
                Intrinsics.checkNotNullExpressionValue(items, "items");
                List<HotelOffersResponse.HotelInfoItem> list3 = items;
                ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list3, 10));
                for (HotelOffersResponse.HotelInfoItem hotelInfoItem : list3) {
                    String text = hotelInfoItem.text;
                    Intrinsics.checkNotNullExpressionValue(text, "text");
                    HotelOffersResponse.Icon icon = hotelInfoItem.icon;
                    arrayList4.add(new PolicyText(text, 0, (icon == null || (str2 = icon.token) == null) ? "" : str2, (icon == null || (str = icon.description) == null) ? "" : str, 0, 18, null));
                }
                arrayList.addAll(arrayList4);
            }
        }
        String str6 = room.earnMessage;
        if (str6 != null) {
            arrayList.add(new PolicyText(str6, C18515R.color.text__loyalty__text_color, null, null, 0, 28, null));
        }
        return arrayList;
    }
}
