package com.expedia.analytics.dagger;

import com.appsflyer.AppsFlyerLib;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerModule_ProvidesAppsFlyerLibFactory implements InterfaceC86007c<AppsFlyerLib> {

    public static final class InstanceHolder {
        private static final AppsFlyerModule_ProvidesAppsFlyerLibFactory INSTANCE = new AppsFlyerModule_ProvidesAppsFlyerLibFactory();

        private InstanceHolder() {
        }
    }

    public static AppsFlyerModule_ProvidesAppsFlyerLibFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppsFlyerLib providesAppsFlyerLib() {
        return (AppsFlyerLib) C86010f.m270122e(AppsFlyerModule.INSTANCE.providesAppsFlyerLib());
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerLib get() {
        return providesAppsFlyerLib();
    }
}
