package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.flights.rateDetails.performance.FlightRateDetailsKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideFlightsRateDetailsKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11033x22b6b6eb implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<FlightRateDetailsKeyComponents> flightsRateDetailsKeyComponentsProvider;

    public C11033x22b6b6eb(InterfaceC83974a<FlightRateDetailsKeyComponents> interfaceC83974a) {
        this.flightsRateDetailsKeyComponentsProvider = interfaceC83974a;
    }

    public static C11033x22b6b6eb create(InterfaceC83974a<FlightRateDetailsKeyComponents> interfaceC83974a) {
        return new C11033x22b6b6eb(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideFlightsRateDetailsKeyComponents(FlightRateDetailsKeyComponents flightRateDetailsKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideFlightsRateDetailsKeyComponents(flightRateDetailsKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideFlightsRateDetailsKeyComponents(this.flightsRateDetailsKeyComponentsProvider.get());
    }
}
