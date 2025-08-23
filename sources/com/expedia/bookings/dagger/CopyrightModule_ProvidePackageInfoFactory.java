package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.pm.PackageInfo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CopyrightModule_ProvidePackageInfoFactory implements InterfaceC86007c<PackageInfo> {
    private final InterfaceC83974a<Context> contextProvider;
    private final CopyrightModule module;

    public CopyrightModule_ProvidePackageInfoFactory(CopyrightModule copyrightModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = copyrightModule;
        this.contextProvider = interfaceC83974a;
    }

    public static CopyrightModule_ProvidePackageInfoFactory create(CopyrightModule copyrightModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new CopyrightModule_ProvidePackageInfoFactory(copyrightModule, interfaceC83974a);
    }

    public static PackageInfo providePackageInfo(CopyrightModule copyrightModule, Context context) {
        return (PackageInfo) C86010f.m270122e(copyrightModule.providePackageInfo(context));
    }

    @Override // xt3.InterfaceC83974a
    public PackageInfo get() {
        return providePackageInfo(this.module, this.contextProvider.get());
    }
}
