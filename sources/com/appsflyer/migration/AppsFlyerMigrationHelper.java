package com.appsflyer.migration;

import com.appsflyer.migration.internal.MigrationDelegate;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: AppsFlyerMigrationHelper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007R$\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, m122960d2 = {"Lcom/appsflyer/migration/AppsFlyerMigrationHelper;", "", "<init>", "()V", "delegate", "Lcom/appsflyer/migration/internal/MigrationDelegate;", "getDelegate$migration_helper_release$annotations", "getDelegate$migration_helper_release", "()Lcom/appsflyer/migration/internal/MigrationDelegate;", "setDelegate$migration_helper_release", "(Lcom/appsflyer/migration/internal/MigrationDelegate;)V", "setAttributionData", "", "attributionData", "Lorg/json/JSONObject;", "setDeepLinkingData", "deepLinkingData", "migration_helper_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AppsFlyerMigrationHelper {

    @NotNull
    public static final AppsFlyerMigrationHelper INSTANCE = new AppsFlyerMigrationHelper();

    @NotNull
    private static MigrationDelegate delegate = new MigrationDelegate();

    private AppsFlyerMigrationHelper() {
    }

    @JvmStatic
    public static final void setAttributionData(JSONObject attributionData) {
        delegate.setAttributionData$migration_helper_release(attributionData);
    }

    @JvmStatic
    public static final void setDeepLinkingData(JSONObject deepLinkingData) {
        delegate.setDeepLinkingData$migration_helper_release(deepLinkingData);
    }

    @NotNull
    public final MigrationDelegate getDelegate$migration_helper_release() {
        return delegate;
    }

    public final void setDelegate$migration_helper_release(@NotNull MigrationDelegate migrationDelegate) {
        Intrinsics.checkNotNullParameter(migrationDelegate, "<set-?>");
        delegate = migrationDelegate;
    }

    public static /* synthetic */ void getDelegate$migration_helper_release$annotations() {
    }
}
