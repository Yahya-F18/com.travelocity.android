package com.expedia.analytics.dagger;

import com.appsflyer.AppsFlyerLib;
import com.appsflyer.migration.AppsFlyerMigrationHelper;
import com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSource;
import com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSourceImpl;
import com.expedia.analytics.appsflyer.AppsFlyerEventTracking;
import com.expedia.analytics.appsflyer.AppsFlyerEventTrackingImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/dagger/AppsFlyerModule;", "", "<init>", "()V", "providesAppsFlyerLib", "Lcom/appsflyer/AppsFlyerLib;", "providesAppsFlyerEventTracking", "Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;", "impl", "Lcom/expedia/analytics/appsflyer/AppsFlyerEventTrackingImpl;", "providesAppsFlyerSyncSource", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;", "appsFlyerDeepLinkSourceImpl", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSourceImpl;", "providesAppsFlyerMigrationHelper", "Lcom/appsflyer/migration/AppsFlyerMigrationHelper;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppsFlyerModule {

    @NotNull
    public static final AppsFlyerModule INSTANCE = new AppsFlyerModule();

    private AppsFlyerModule() {
    }

    @NotNull
    public final AppsFlyerEventTracking providesAppsFlyerEventTracking(@NotNull AppsFlyerEventTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AppsFlyerLib providesAppsFlyerLib() {
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        Intrinsics.checkNotNullExpressionValue(appsFlyerLib, "getInstance(...)");
        return appsFlyerLib;
    }

    @NotNull
    public final AppsFlyerMigrationHelper providesAppsFlyerMigrationHelper() {
        return AppsFlyerMigrationHelper.INSTANCE;
    }

    @NotNull
    public final AppsFlyerDeepLinkSource providesAppsFlyerSyncSource(@NotNull AppsFlyerDeepLinkSourceImpl appsFlyerDeepLinkSourceImpl) {
        Intrinsics.checkNotNullParameter(appsFlyerDeepLinkSourceImpl, "appsFlyerDeepLinkSourceImpl");
        return appsFlyerDeepLinkSourceImpl;
    }
}
