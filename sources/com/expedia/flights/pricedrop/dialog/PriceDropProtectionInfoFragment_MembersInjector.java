package com.expedia.flights.pricedrop.dialog;

import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class PriceDropProtectionInfoFragment_MembersInjector implements InterfaceC53110b<PriceDropProtectionInfoFragment> {
    private final InterfaceC83974a<FlightsStringStyleSource> flightsStringStyleSourceProvider;

    public PriceDropProtectionInfoFragment_MembersInjector(InterfaceC83974a<FlightsStringStyleSource> interfaceC83974a) {
        this.flightsStringStyleSourceProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<PriceDropProtectionInfoFragment> create(InterfaceC83974a<FlightsStringStyleSource> interfaceC83974a) {
        return new PriceDropProtectionInfoFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectFlightsStringStyleSource(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment, FlightsStringStyleSource flightsStringStyleSource) {
        priceDropProtectionInfoFragment.flightsStringStyleSource = flightsStringStyleSource;
    }

    public void injectMembers(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment) {
        injectFlightsStringStyleSource(priceDropProtectionInfoFragment, this.flightsStringStyleSourceProvider.get());
    }
}
