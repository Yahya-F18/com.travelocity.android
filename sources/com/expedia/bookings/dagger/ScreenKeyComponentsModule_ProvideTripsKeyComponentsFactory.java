package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.performance.TripsKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideTripsKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<TripsKeyComponents> tripsComponentsProvider;

    public ScreenKeyComponentsModule_ProvideTripsKeyComponentsFactory(InterfaceC83974a<TripsKeyComponents> interfaceC83974a) {
        this.tripsComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideTripsKeyComponentsFactory create(InterfaceC83974a<TripsKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideTripsKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideTripsKeyComponents(TripsKeyComponents tripsKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideTripsKeyComponents(tripsKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideTripsKeyComponents(this.tripsComponentsProvider.get());
    }
}
