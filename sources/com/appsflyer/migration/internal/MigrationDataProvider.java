package com.appsflyer.migration.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: MigrationDataProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\u000bJ\u0017\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0014\u001a\u00020\tH\u0007R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/appsflyer/migration/internal/MigrationDataProvider;", "", "<init>", "()V", "attributionAsyncData", "Lcom/appsflyer/migration/internal/AsyncData;", "Lorg/json/JSONObject;", "deepLinkingAsyncData", "setAttributionData", "", "attributionData", "setAttributionData$migration_helper_release", "setDeepLinkingData", "deepLinkingData", "setDeepLinkingData$migration_helper_release", "waitForAttributionData", "timeoutMillis", "", "getAttributionData", "waitForDeepLinkingData", "clear", "migration_helper_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class MigrationDataProvider {

    @NotNull
    public static final MigrationDataProvider INSTANCE = new MigrationDataProvider();

    @NotNull
    private static AsyncData<JSONObject> attributionAsyncData = new AsyncData<>();

    @NotNull
    private static AsyncData<JSONObject> deepLinkingAsyncData = new AsyncData<>();

    private MigrationDataProvider() {
    }

    @JvmStatic
    public static final void clear() {
        attributionAsyncData.clear$migration_helper_release();
        deepLinkingAsyncData.clear$migration_helper_release();
    }

    @JvmStatic
    public static final JSONObject getAttributionData() {
        return attributionAsyncData.waitForData$migration_helper_release(0L);
    }

    @JvmStatic
    public static final JSONObject waitForAttributionData(long timeoutMillis) {
        return attributionAsyncData.waitForData$migration_helper_release(timeoutMillis);
    }

    @JvmStatic
    public static final JSONObject waitForDeepLinkingData(long timeoutMillis) {
        return deepLinkingAsyncData.waitForData$migration_helper_release(timeoutMillis);
    }

    public final void setAttributionData$migration_helper_release(JSONObject attributionData) {
        attributionAsyncData.setData$migration_helper_release(attributionData);
    }

    public final void setDeepLinkingData$migration_helper_release(JSONObject deepLinkingData) {
        deepLinkingAsyncData.setData$migration_helper_release(deepLinkingData);
    }
}
