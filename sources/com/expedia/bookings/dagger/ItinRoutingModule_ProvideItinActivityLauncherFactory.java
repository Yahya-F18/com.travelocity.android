package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinActivityLauncherImpl;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinRoutingModule_ProvideItinActivityLauncherFactory implements InterfaceC86007c<ItinActivityLauncher> {
    private final InterfaceC83974a<ItinActivityLauncherImpl> implProvider;
    private final ItinRoutingModule module;

    public ItinRoutingModule_ProvideItinActivityLauncherFactory(ItinRoutingModule itinRoutingModule, InterfaceC83974a<ItinActivityLauncherImpl> interfaceC83974a) {
        this.module = itinRoutingModule;
        this.implProvider = interfaceC83974a;
    }

    public static ItinRoutingModule_ProvideItinActivityLauncherFactory create(ItinRoutingModule itinRoutingModule, InterfaceC83974a<ItinActivityLauncherImpl> interfaceC83974a) {
        return new ItinRoutingModule_ProvideItinActivityLauncherFactory(itinRoutingModule, interfaceC83974a);
    }

    public static ItinActivityLauncher provideItinActivityLauncher(ItinRoutingModule itinRoutingModule, ItinActivityLauncherImpl itinActivityLauncherImpl) {
        return (ItinActivityLauncher) C86010f.m270122e(itinRoutingModule.provideItinActivityLauncher(itinActivityLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinActivityLauncher get() {
        return provideItinActivityLauncher(this.module, this.implProvider.get());
    }
}
