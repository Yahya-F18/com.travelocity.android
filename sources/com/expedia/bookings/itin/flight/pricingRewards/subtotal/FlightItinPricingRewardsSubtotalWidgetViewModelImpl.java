package com.expedia.bookings.itin.flight.pricingRewards.subtotal;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import com.expedia.bookings.itin.tripstore.data.PaymentDetails;
import com.expedia.bookings.itin.tripstore.data.PaymentSummary;
import com.expedia.bookings.itin.tripstore.data.Points;
import com.expedia.bookings.itin.tripstore.data.Price;
import com.expedia.bookings.itin.tripstore.data.PriceByFormOfPayment;
import com.expedia.bookings.itin.tripstore.data.VirtualPriceInfo;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinPricingRewardsSubtotalWidgetViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019R \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u0019R \u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/FlightItinPricingRewardsSubtotalWidgetViewModelImpl;", "Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "taxesLabelProvider", "<init>", "(Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "", "subTotal", "totalPointsUsedPrice", "rewardsProgramName", "totalPointsUsed", "", "showPointsBreakdownIfApplicable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "Lvt3/b;", "taxesAndFeesPriceTextSubject", "Lvt3/b;", "getTaxesAndFeesPriceTextSubject", "()Lvt3/b;", "", "taxesAndFeesLabelVisibilitySubject", "getTaxesAndFeesLabelVisibilitySubject", "widgetVisibilitySubject", "getWidgetVisibilitySubject", "subtotalPriceTextSubject", "getSubtotalPriceTextSubject", "pointsUsedTextSubject", "getPointsUsedTextSubject", "taxesAndFeesLabelTextSubject", "getTaxesAndFeesLabelTextSubject", "subtotalDeductionTextSubject", "getSubtotalDeductionTextSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsSubtotalWidgetViewModelImpl implements ItinPricingRewardsSubtotalWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> pointsUsedTextSubject;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final C78332b<String> subtotalDeductionTextSubject;

    @NotNull
    private final C78332b<String> subtotalPriceTextSubject;

    @NotNull
    private final C78332b<String> taxesAndFeesLabelTextSubject;

    @NotNull
    private final C78332b<Boolean> taxesAndFeesLabelVisibilitySubject;

    @NotNull
    private final C78332b<String> taxesAndFeesPriceTextSubject;

    @NotNull
    private final TaxesLabelProvider taxesLabelProvider;

    @NotNull
    private final C78332b<Boolean> widgetVisibilitySubject;

    public FlightItinPricingRewardsSubtotalWidgetViewModelImpl(@NotNull C78331a<Itin> itinSubject, @NotNull StringSource stringProvider, @NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "taxesLabelProvider");
        this.stringProvider = stringProvider;
        this.taxesLabelProvider = taxesLabelProvider;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.taxesAndFeesPriceTextSubject = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.taxesAndFeesLabelVisibilitySubject = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.widgetVisibilitySubject = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.subtotalPriceTextSubject = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.pointsUsedTextSubject = c78332bM246056c5;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.taxesAndFeesLabelTextSubject = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.subtotalDeductionTextSubject = c78332bM246056c7;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.subtotal.FlightItinPricingRewardsSubtotalWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                Points points;
                ItinPackage itinPackage;
                Price price;
                String subTotalFormatted;
                Intrinsics.m123812g(itin);
                if (TripExtensionsKt.isPackage(itin)) {
                    List<ItinPackage> packages = itin.getPackages();
                    if (packages != null && (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) != null && (price = itinPackage.getPrice()) != null && (subTotalFormatted = price.getSubTotalFormatted()) != null) {
                        FlightItinPricingRewardsSubtotalWidgetViewModelImpl flightItinPricingRewardsSubtotalWidgetViewModelImpl = FlightItinPricingRewardsSubtotalWidgetViewModelImpl.this;
                        flightItinPricingRewardsSubtotalWidgetViewModelImpl.getWidgetVisibilitySubject().onNext(Boolean.TRUE);
                        flightItinPricingRewardsSubtotalWidgetViewModelImpl.getSubtotalPriceTextSubject().onNext(subTotalFormatted);
                    }
                } else if (TripExtensionsKt.isMultiItemCheckout(itin)) {
                    PaymentSummary paymentSummary = itin.getPaymentSummary();
                    if (paymentSummary != null) {
                        FlightItinPricingRewardsSubtotalWidgetViewModelImpl flightItinPricingRewardsSubtotalWidgetViewModelImpl2 = FlightItinPricingRewardsSubtotalWidgetViewModelImpl.this;
                        String subTotalPaidLocalizedPrice = paymentSummary.getSubTotalPaidLocalizedPrice();
                        if (subTotalPaidLocalizedPrice != null) {
                            flightItinPricingRewardsSubtotalWidgetViewModelImpl2.getWidgetVisibilitySubject().onNext(Boolean.TRUE);
                            flightItinPricingRewardsSubtotalWidgetViewModelImpl2.getSubtotalPriceTextSubject().onNext(subTotalPaidLocalizedPrice);
                        }
                        String totalPaidTaxAndFeesLocalizedPrice = paymentSummary.getTotalPaidTaxAndFeesLocalizedPrice();
                        if (totalPaidTaxAndFeesLocalizedPrice != null) {
                            flightItinPricingRewardsSubtotalWidgetViewModelImpl2.getTaxesAndFeesLabelVisibilitySubject().onNext(Boolean.TRUE);
                            flightItinPricingRewardsSubtotalWidgetViewModelImpl2.getTaxesAndFeesPriceTextSubject().onNext(totalPaidTaxAndFeesLocalizedPrice);
                        }
                    }
                } else {
                    PaymentDetails paymentDetails = itin.getPaymentDetails();
                    if (paymentDetails != null) {
                        FlightItinPricingRewardsSubtotalWidgetViewModelImpl flightItinPricingRewardsSubtotalWidgetViewModelImpl3 = FlightItinPricingRewardsSubtotalWidgetViewModelImpl.this;
                        PriceByFormOfPayment priceByFormOfPayment = paymentDetails.getPriceByFormOfPayment();
                        if (priceByFormOfPayment != null && (points = priceByFormOfPayment.getPoints()) != null) {
                            String localisedTotalPriceForThisBooking = paymentDetails.getLocalisedTotalPriceForThisBooking();
                            String localizedPaidPrice = points.getLocalizedPaidPrice();
                            VirtualPriceInfo virtualPricePaidUsingThisPaymentType = points.getVirtualPricePaidUsingThisPaymentType();
                            String virtualCurrencyRewardsProgramName = virtualPricePaidUsingThisPaymentType != null ? virtualPricePaidUsingThisPaymentType.getVirtualCurrencyRewardsProgramName() : null;
                            VirtualPriceInfo virtualPricePaidUsingThisPaymentType2 = points.getVirtualPricePaidUsingThisPaymentType();
                            flightItinPricingRewardsSubtotalWidgetViewModelImpl3.showPointsBreakdownIfApplicable(localisedTotalPriceForThisBooking, localizedPaidPrice, virtualCurrencyRewardsProgramName, virtualPricePaidUsingThisPaymentType2 != null ? virtualPricePaidUsingThisPaymentType2.getVirtualCurrencyAmountLocalized() : null);
                        }
                    }
                }
                List<ItinFlight> allFlights = itin.getAllFlights();
                boolean z14 = true;
                if (!(allFlights instanceof Collection) || !allFlights.isEmpty()) {
                    Iterator<T> it = allFlights.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Boolean boolIsSwissDomestic = TripExtensionsKt.isSwissDomestic((ItinFlight) it.next());
                        if (!(boolIsSwissDomestic != null ? boolIsSwissDomestic.booleanValue() : false)) {
                            z14 = false;
                            break;
                        }
                    }
                }
                FlightItinPricingRewardsSubtotalWidgetViewModelImpl.this.getTaxesAndFeesLabelTextSubject().onNext(TaxesLabelProvider.DefaultImpls.getTaxesLabel$default(FlightItinPricingRewardsSubtotalWidgetViewModelImpl.this.taxesLabelProvider, null, Boolean.valueOf(z14), null, 5, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPointsBreakdownIfApplicable(String subTotal, String totalPointsUsedPrice, String rewardsProgramName, String totalPointsUsed) {
        if (subTotal == null || totalPointsUsedPrice == null || rewardsProgramName == null || totalPointsUsed == null) {
            return;
        }
        getWidgetVisibilitySubject().onNext(Boolean.TRUE);
        getSubtotalPriceTextSubject().onNext(subTotal);
        String strFetchWithPhrase = this.stringProvider.fetchWithPhrase(C9867R.string.itin_price_summary_reward_points_used_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("points", totalPointsUsed), TuplesKt.m122991a("program", rewardsProgramName)));
        String strFetchWithPhrase2 = this.stringProvider.fetchWithPhrase(C10001R.string.discount_minus_amount_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("amount", totalPointsUsedPrice)));
        getPointsUsedTextSubject().onNext(strFetchWithPhrase);
        getSubtotalDeductionTextSubject().onNext(strFetchWithPhrase2);
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<String> getPointsUsedTextSubject() {
        return this.pointsUsedTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<String> getSubtotalDeductionTextSubject() {
        return this.subtotalDeductionTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<String> getSubtotalPriceTextSubject() {
        return this.subtotalPriceTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<String> getTaxesAndFeesLabelTextSubject() {
        return this.taxesAndFeesLabelTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<Boolean> getTaxesAndFeesLabelVisibilitySubject() {
        return this.taxesAndFeesLabelVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<String> getTaxesAndFeesPriceTextSubject() {
        return this.taxesAndFeesPriceTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidgetViewModel
    @NotNull
    public C78332b<Boolean> getWidgetVisibilitySubject() {
        return this.widgetVisibilitySubject;
    }
}
