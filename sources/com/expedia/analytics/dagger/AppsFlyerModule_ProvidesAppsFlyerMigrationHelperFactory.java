package com.expedia.analytics.dagger;

import com.appsflyer.migration.AppsFlyerMigrationHelper;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerModule_ProvidesAppsFlyerMigrationHelperFactory implements InterfaceC86007c<AppsFlyerMigrationHelper> {

    public static final class InstanceHolder {
        private static final AppsFlyerModule_ProvidesAppsFlyerMigrationHelperFactory INSTANCE = new AppsFlyerModule_ProvidesAppsFlyerMigrationHelperFactory();

        private InstanceHolder() {
        }
    }

    public static AppsFlyerModule_ProvidesAppsFlyerMigrationHelperFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppsFlyerMigrationHelper providesAppsFlyerMigrationHelper() {
        return (AppsFlyerMigrationHelper) C86010f.m270122e(AppsFlyerModule.INSTANCE.providesAppsFlyerMigrationHelper());
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerMigrationHelper get() {
        return providesAppsFlyerMigrationHelper();
    }
}
