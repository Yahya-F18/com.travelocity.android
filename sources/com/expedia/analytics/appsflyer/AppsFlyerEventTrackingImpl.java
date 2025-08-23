package com.expedia.analytics.appsflyer;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerEventTrackingImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\u00020\t2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eH\u0016J,\u0010\u000f\u001a\u00020\t2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/analytics/appsflyer/AppsFlyerEventTrackingImpl;", "Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;", "appsFlyerLib", "Lcom/appsflyer/AppsFlyerLib;", "context", "Landroid/content/Context;", "<init>", "(Lcom/appsflyer/AppsFlyerLib;Landroid/content/Context;)V", "trackSuccessfulPurchaseEvent", "", "eventValues", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "trackHotelInfositeEntryEvent", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppsFlyerEventTrackingImpl implements AppsFlyerEventTracking {

    @NotNull
    private final AppsFlyerLib appsFlyerLib;

    @NotNull
    private final Context context;

    public AppsFlyerEventTrackingImpl(@NotNull AppsFlyerLib appsFlyerLib, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(appsFlyerLib, "appsFlyerLib");
        Intrinsics.checkNotNullParameter(context, "context");
        this.appsFlyerLib = appsFlyerLib;
        this.context = context;
    }

    @Override // com.expedia.analytics.appsflyer.AppsFlyerEventTracking
    public void trackHotelInfositeEntryEvent(@NotNull HashMap<String, Object> eventValues) {
        Intrinsics.checkNotNullParameter(eventValues, "eventValues");
        if (eventValues.isEmpty()) {
            return;
        }
        this.appsFlyerLib.logEvent(this.context, AppsFlyerConstants.HOTEL_INFO_SITE, eventValues);
    }

    @Override // com.expedia.analytics.appsflyer.AppsFlyerEventTracking
    public void trackSuccessfulPurchaseEvent(@NotNull HashMap<String, Object> eventValues) {
        Intrinsics.checkNotNullParameter(eventValues, "eventValues");
        if (eventValues.isEmpty()) {
            return;
        }
        this.appsFlyerLib.logEvent(this.context, AppsFlyerConstants.PURCHASE_SUCCESSFUL, eventValues);
    }
}
