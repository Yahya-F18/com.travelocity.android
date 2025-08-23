package com.expedia.packages.udp.dagger;

import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideChangeHotelSubjectFactory implements InterfaceC86007c<C78332b<MultiItemSessionInfo>> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideChangeHotelSubjectFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideChangeHotelSubjectFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideChangeHotelSubjectFactory(packagesUDPModule);
    }

    public static C78332b<MultiItemSessionInfo> provideChangeHotelSubject(PackagesUDPModule packagesUDPModule) {
        return (C78332b) C86010f.m270122e(packagesUDPModule.provideChangeHotelSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<MultiItemSessionInfo> get() {
        return provideChangeHotelSubject(this.module);
    }
}
