package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.navigation.PackageNavUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavModule_ProvidesPackageNavUtilsFactory implements InterfaceC86007c<PackageNavUtils> {
    private final NavModule module;

    public NavModule_ProvidesPackageNavUtilsFactory(NavModule navModule) {
        this.module = navModule;
    }

    public static NavModule_ProvidesPackageNavUtilsFactory create(NavModule navModule) {
        return new NavModule_ProvidesPackageNavUtilsFactory(navModule);
    }

    public static PackageNavUtils providesPackageNavUtils(NavModule navModule) {
        return (PackageNavUtils) C86010f.m270122e(navModule.providesPackageNavUtils());
    }

    @Override // xt3.InterfaceC83974a
    public PackageNavUtils get() {
        return providesPackageNavUtils(this.module);
    }
}
