package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.packages.udp.performance.PackagesUDPKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvidePackagesUDKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<PackagesUDPKeyComponents> packagesUDPKeyComponentsProvider;

    public ScreenKeyComponentsModule_ProvidePackagesUDKeyComponentsFactory(InterfaceC83974a<PackagesUDPKeyComponents> interfaceC83974a) {
        this.packagesUDPKeyComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvidePackagesUDKeyComponentsFactory create(InterfaceC83974a<PackagesUDPKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvidePackagesUDKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> providePackagesUDKeyComponents(PackagesUDPKeyComponents packagesUDPKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.providePackagesUDKeyComponents(packagesUDPKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return providePackagesUDKeyComponents(this.packagesUDPKeyComponentsProvider.get());
    }
}
