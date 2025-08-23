package com.expedia.packages.shared.dagger;

import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideFloatingLoaderSubjectFactory implements InterfaceC86007c<C78332b<Boolean>> {
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvideFloatingLoaderSubjectFactory(PackagesSharedLibModule packagesSharedLibModule) {
        this.module = packagesSharedLibModule;
    }

    public static PackagesSharedLibModule_ProvideFloatingLoaderSubjectFactory create(PackagesSharedLibModule packagesSharedLibModule) {
        return new PackagesSharedLibModule_ProvideFloatingLoaderSubjectFactory(packagesSharedLibModule);
    }

    public static C78332b<Boolean> provideFloatingLoaderSubject(PackagesSharedLibModule packagesSharedLibModule) {
        return (C78332b) C86010f.m270122e(packagesSharedLibModule.provideFloatingLoaderSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Boolean> get() {
        return provideFloatingLoaderSubject(this.module);
    }
}
