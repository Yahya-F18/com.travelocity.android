package com.expedia.packages.udp.dagger;

import android.content.Context;
import com.expedia.bookings.factory.UDSTypographyFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideUdsTypographyFactoryFactory implements InterfaceC86007c<UDSTypographyFactory> {
    private final InterfaceC83974a<Context> contextProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideUdsTypographyFactoryFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.contextProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideUdsTypographyFactoryFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new PackagesUDPModule_ProvideUdsTypographyFactoryFactory(packagesUDPModule, interfaceC83974a);
    }

    public static UDSTypographyFactory provideUdsTypographyFactory(PackagesUDPModule packagesUDPModule, Context context) {
        return (UDSTypographyFactory) C86010f.m270122e(packagesUDPModule.provideUdsTypographyFactory(context));
    }

    @Override // xt3.InterfaceC83974a
    public UDSTypographyFactory get() {
        return provideUdsTypographyFactory(this.module, this.contextProvider.get());
    }
}
