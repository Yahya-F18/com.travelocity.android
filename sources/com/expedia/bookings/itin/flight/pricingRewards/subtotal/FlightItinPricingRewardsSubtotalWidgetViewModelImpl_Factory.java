package com.expedia.bookings.itin.flight.pricingRewards.subtotal;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.tripstore.data.Itin;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsSubtotalWidgetViewModelImpl_Factory implements InterfaceC86007c<FlightItinPricingRewardsSubtotalWidgetViewModelImpl> {
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<TaxesLabelProvider> taxesLabelProvider;

    public FlightItinPricingRewardsSubtotalWidgetViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a3) {
        this.itinSubjectProvider = interfaceC83974a;
        this.stringProvider = interfaceC83974a2;
        this.taxesLabelProvider = interfaceC83974a3;
    }

    public static FlightItinPricingRewardsSubtotalWidgetViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a3) {
        return new FlightItinPricingRewardsSubtotalWidgetViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightItinPricingRewardsSubtotalWidgetViewModelImpl newInstance(C78331a<Itin> c78331a, StringSource stringSource, TaxesLabelProvider taxesLabelProvider) {
        return new FlightItinPricingRewardsSubtotalWidgetViewModelImpl(c78331a, stringSource, taxesLabelProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsSubtotalWidgetViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.stringProvider.get(), this.taxesLabelProvider.get());
    }
}
