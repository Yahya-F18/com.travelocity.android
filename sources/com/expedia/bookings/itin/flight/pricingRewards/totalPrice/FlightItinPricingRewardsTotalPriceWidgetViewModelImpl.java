package com.expedia.bookings.itin.flight.pricingRewards.totalPrice;

import com.expedia.bookings.itin.tripstore.data.FlightOrLegRules;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.PaymentDetails;
import com.expedia.bookings.itin.tripstore.data.PaymentSummary;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinPricingRewardsTotalPriceWidgetViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModelImpl;", "Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lvt3/a;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)V", "itin", "", "setTotalPriceForPackage", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "setTotalPriceForMICKO", "setTotalPriceForFlight", "setCurrencyDisclaimerText", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lvt3/b;", "", "totalPriceTextSubject", "Lvt3/b;", "getTotalPriceTextSubject", "()Lvt3/b;", "currencyDisclaimerTextSubject", "getCurrencyDisclaimerTextSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsTotalPriceWidgetViewModelImpl implements FlightItinPricingRewardsTotalPriceWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> currencyDisclaimerTextSubject;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final C78332b<String> totalPriceTextSubject;

    public FlightItinPricingRewardsTotalPriceWidgetViewModelImpl(@NotNull C78331a<Itin> itinSubject, @NotNull ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.totalPriceTextSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.currencyDisclaimerTextSubject = c78332bM246056c2;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                Intrinsics.m123812g(itin);
                if (TripExtensionsKt.isPackage(itin)) {
                    FlightItinPricingRewardsTotalPriceWidgetViewModelImpl.this.setTotalPriceForPackage(itin);
                } else if (TripExtensionsKt.isMultiItemCheckout(itin)) {
                    FlightItinPricingRewardsTotalPriceWidgetViewModelImpl.this.setTotalPriceForMICKO(itin);
                } else {
                    FlightItinPricingRewardsTotalPriceWidgetViewModelImpl.this.setTotalPriceForFlight(itin);
                }
                FlightItinPricingRewardsTotalPriceWidgetViewModelImpl.this.setCurrencyDisclaimerText(itin);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrencyDisclaimerText(Itin itin) {
        FlightOrLegRules rules;
        String currencyDisclaimer;
        ItinFlight flightMatchingUniqueIdOrFirstFlightIfPresent = TripExtensionsKt.getFlightMatchingUniqueIdOrFirstFlightIfPresent(itin, this.identifier.getUniqueId());
        if (flightMatchingUniqueIdOrFirstFlightIfPresent == null || (rules = flightMatchingUniqueIdOrFirstFlightIfPresent.getRules()) == null || (currencyDisclaimer = rules.getCurrencyDisclaimer()) == null) {
            return;
        }
        getCurrencyDisclaimerTextSubject().onNext(currencyDisclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotalPriceForFlight(Itin itin) {
        PaymentDetails paymentDetails = itin.getPaymentDetails();
        String localizedNetPricePaidForThisBooking = paymentDetails != null ? paymentDetails.getLocalizedNetPricePaidForThisBooking() : null;
        TotalTripPrice totalTripPrice = itin.getTotalTripPrice();
        String totalFormatted = totalTripPrice != null ? totalTripPrice.getTotalFormatted() : null;
        if (localizedNetPricePaidForThisBooking != null) {
            getTotalPriceTextSubject().onNext(localizedNetPricePaidForThisBooking);
        } else if (totalFormatted != null) {
            getTotalPriceTextSubject().onNext(totalFormatted);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotalPriceForMICKO(Itin itin) {
        String totalPaidLocalizedPrice;
        PaymentSummary paymentSummary = itin.getPaymentSummary();
        if (paymentSummary == null || (totalPaidLocalizedPrice = paymentSummary.getTotalPaidLocalizedPrice()) == null) {
            return;
        }
        getTotalPriceTextSubject().onNext(totalPaidLocalizedPrice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotalPriceForPackage(Itin itin) {
        String strPackagePrice = TripExtensionsKt.packagePrice(itin);
        if (strPackagePrice != null) {
            getTotalPriceTextSubject().onNext(strPackagePrice);
        }
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModel
    @NotNull
    public C78332b<String> getCurrencyDisclaimerTextSubject() {
        return this.currencyDisclaimerTextSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidgetViewModel
    @NotNull
    public C78332b<String> getTotalPriceTextSubject() {
        return this.totalPriceTextSubject;
    }
}
