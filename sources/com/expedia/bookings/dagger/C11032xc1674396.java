package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSiteKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideFlightsInfoSiteKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11032xc1674396 implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<FlightsInfoSiteKeyComponents> flightsInfoSiteKeyComponentsProvider;

    public C11032xc1674396(InterfaceC83974a<FlightsInfoSiteKeyComponents> interfaceC83974a) {
        this.flightsInfoSiteKeyComponentsProvider = interfaceC83974a;
    }

    public static C11032xc1674396 create(InterfaceC83974a<FlightsInfoSiteKeyComponents> interfaceC83974a) {
        return new C11032xc1674396(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideFlightsInfoSiteKeyComponents(FlightsInfoSiteKeyComponents flightsInfoSiteKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideFlightsInfoSiteKeyComponents(flightsInfoSiteKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideFlightsInfoSiteKeyComponents(this.flightsInfoSiteKeyComponentsProvider.get());
    }
}
