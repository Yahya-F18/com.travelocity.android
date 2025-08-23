package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.launch.performacentti.HomeKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideHomeKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<HomeKeyComponents> homeKeyComponentsProvider;

    public ScreenKeyComponentsModule_ProvideHomeKeyComponentsFactory(InterfaceC83974a<HomeKeyComponents> interfaceC83974a) {
        this.homeKeyComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideHomeKeyComponentsFactory create(InterfaceC83974a<HomeKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideHomeKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideHomeKeyComponents(HomeKeyComponents homeKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideHomeKeyComponents(homeKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideHomeKeyComponents(this.homeKeyComponentsProvider.get());
    }
}
