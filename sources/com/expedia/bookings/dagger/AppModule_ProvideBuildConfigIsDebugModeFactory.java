package com.expedia.bookings.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBuildConfigIsDebugModeFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideBuildConfigIsDebugModeFactory INSTANCE = new AppModule_ProvideBuildConfigIsDebugModeFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideBuildConfigIsDebugModeFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provideBuildConfigIsDebugMode() {
        return AppModule.INSTANCE.provideBuildConfigIsDebugMode();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provideBuildConfigIsDebugMode());
    }
}
