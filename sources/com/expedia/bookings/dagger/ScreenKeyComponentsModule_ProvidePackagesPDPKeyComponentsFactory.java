package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.hotels.infosite.performance.PackagesPDPKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvidePackagesPDPKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<PackagesPDPKeyComponents> packagesPDPKeyComponentsProvider;

    public ScreenKeyComponentsModule_ProvidePackagesPDPKeyComponentsFactory(InterfaceC83974a<PackagesPDPKeyComponents> interfaceC83974a) {
        this.packagesPDPKeyComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvidePackagesPDPKeyComponentsFactory create(InterfaceC83974a<PackagesPDPKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvidePackagesPDPKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> providePackagesPDPKeyComponents(PackagesPDPKeyComponents packagesPDPKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.providePackagesPDPKeyComponents(packagesPDPKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return providePackagesPDPKeyComponents(this.packagesPDPKeyComponentsProvider.get());
    }
}
