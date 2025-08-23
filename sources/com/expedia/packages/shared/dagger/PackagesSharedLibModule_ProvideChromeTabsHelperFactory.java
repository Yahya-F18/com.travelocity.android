package com.expedia.packages.shared.dagger;

import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import kotlin.jvm.functions.Function1;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideChromeTabsHelperFactory implements InterfaceC86007c<Function1<String, ChromeTabsHelper>> {
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvideChromeTabsHelperFactory(PackagesSharedLibModule packagesSharedLibModule) {
        this.module = packagesSharedLibModule;
    }

    public static PackagesSharedLibModule_ProvideChromeTabsHelperFactory create(PackagesSharedLibModule packagesSharedLibModule) {
        return new PackagesSharedLibModule_ProvideChromeTabsHelperFactory(packagesSharedLibModule);
    }

    public static Function1<String, ChromeTabsHelper> provideChromeTabsHelper(PackagesSharedLibModule packagesSharedLibModule) {
        return (Function1) C86010f.m270122e(packagesSharedLibModule.provideChromeTabsHelper());
    }

    @Override // xt3.InterfaceC83974a
    public Function1<String, ChromeTabsHelper> get() {
        return provideChromeTabsHelper(this.module);
    }
}
