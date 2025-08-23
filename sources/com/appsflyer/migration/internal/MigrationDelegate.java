package com.appsflyer.migration.internal;

import com.appsflyer.AFLogger;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: MigrationDelegate.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\bJ\u0017\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/appsflyer/migration/internal/MigrationDelegate;", "", "<init>", "()V", "setAttributionData", "", "attributionData", "Lorg/json/JSONObject;", "setAttributionData$migration_helper_release", "setDeepLinkingData", "deepLinkingData", "setDeepLinkingData$migration_helper_release", "migration_helper_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class MigrationDelegate {
    public final void setAttributionData$migration_helper_release(JSONObject attributionData) {
        MigrationDataProvider.INSTANCE.setAttributionData$migration_helper_release(attributionData);
        AFLogger.afInfoLog("Received attribution data " + attributionData);
    }

    public final void setDeepLinkingData$migration_helper_release(JSONObject deepLinkingData) {
        MigrationDataProvider.INSTANCE.setDeepLinkingData$migration_helper_release(deepLinkingData);
        AFLogger.afInfoLog("Received deeplinking data " + deepLinkingData);
    }
}
