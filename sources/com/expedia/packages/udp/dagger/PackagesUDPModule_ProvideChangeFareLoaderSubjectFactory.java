package com.expedia.packages.udp.dagger;

import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideChangeFareLoaderSubjectFactory implements InterfaceC86007c<C78332b<Boolean>> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideChangeFareLoaderSubjectFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideChangeFareLoaderSubjectFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideChangeFareLoaderSubjectFactory(packagesUDPModule);
    }

    public static C78332b<Boolean> provideChangeFareLoaderSubject(PackagesUDPModule packagesUDPModule) {
        return (C78332b) C86010f.m270122e(packagesUDPModule.provideChangeFareLoaderSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Boolean> get() {
        return provideChangeFareLoaderSubject(this.module);
    }
}
