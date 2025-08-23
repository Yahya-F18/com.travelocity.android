package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinActivityLauncherImpl;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinActivityLauncher$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10932xf14648c2 implements InterfaceC86007c<ItinActivityLauncher> {
    private final InterfaceC83974a<ItinActivityLauncherImpl> impProvider;
    private final ItinScreenModule module;

    public C10932xf14648c2(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinActivityLauncherImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.impProvider = interfaceC83974a;
    }

    public static C10932xf14648c2 create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinActivityLauncherImpl> interfaceC83974a) {
        return new C10932xf14648c2(itinScreenModule, interfaceC83974a);
    }

    public static ItinActivityLauncher provideItinActivityLauncher$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinActivityLauncherImpl itinActivityLauncherImpl) {
        return (ItinActivityLauncher) C86010f.m270122e(itinScreenModule.provideItinActivityLauncher$project_travelocityRelease(itinActivityLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinActivityLauncher get() {
        return provideItinActivityLauncher$project_travelocityRelease(this.module, this.impProvider.get());
    }
}
