package com.expedia.packages.udp.dagger;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.data.PrepareCheckoutData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideCommunicateCheckoutStateSubjectFactory implements InterfaceC86007c<C78332b<EGResult<PrepareCheckoutData>>> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideCommunicateCheckoutStateSubjectFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideCommunicateCheckoutStateSubjectFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideCommunicateCheckoutStateSubjectFactory(packagesUDPModule);
    }

    public static C78332b<EGResult<PrepareCheckoutData>> provideCommunicateCheckoutStateSubject(PackagesUDPModule packagesUDPModule) {
        return (C78332b) C86010f.m270122e(packagesUDPModule.provideCommunicateCheckoutStateSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<EGResult<PrepareCheckoutData>> get() {
        return provideCommunicateCheckoutStateSubject(this.module);
    }
}
