package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.shopping.flights.search.performance.FlightLaunchKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideFlightLaunchKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11031x23963b2f implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<FlightLaunchKeyComponents> flightLaunchKeyComponentsProvider;

    public C11031x23963b2f(InterfaceC83974a<FlightLaunchKeyComponents> interfaceC83974a) {
        this.flightLaunchKeyComponentsProvider = interfaceC83974a;
    }

    public static C11031x23963b2f create(InterfaceC83974a<FlightLaunchKeyComponents> interfaceC83974a) {
        return new C11031x23963b2f(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideFlightLaunchKeyComponents(FlightLaunchKeyComponents flightLaunchKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideFlightLaunchKeyComponents(flightLaunchKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideFlightLaunchKeyComponents(this.flightLaunchKeyComponentsProvider.get());
    }
}
