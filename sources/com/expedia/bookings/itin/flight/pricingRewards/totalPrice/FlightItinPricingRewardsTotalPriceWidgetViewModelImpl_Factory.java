package com.expedia.bookings.itin.flight.pricingRewards.totalPrice;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsTotalPriceWidgetViewModelImpl_Factory implements InterfaceC86007c<FlightItinPricingRewardsTotalPriceWidgetViewModelImpl> {
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;

    public FlightItinPricingRewardsTotalPriceWidgetViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2) {
        this.itinSubjectProvider = interfaceC83974a;
        this.identifierProvider = interfaceC83974a2;
    }

    public static FlightItinPricingRewardsTotalPriceWidgetViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2) {
        return new FlightItinPricingRewardsTotalPriceWidgetViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightItinPricingRewardsTotalPriceWidgetViewModelImpl newInstance(C78331a<Itin> c78331a, ItinIdentifier itinIdentifier) {
        return new FlightItinPricingRewardsTotalPriceWidgetViewModelImpl(c78331a, itinIdentifier);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsTotalPriceWidgetViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.identifierProvider.get());
    }
}
