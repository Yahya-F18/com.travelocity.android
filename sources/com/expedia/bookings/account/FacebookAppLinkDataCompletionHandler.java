package com.expedia.bookings.account;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import li3.C44051a;
import org.jetbrains.annotations.NotNull;

/* compiled from: FacebookAppLinkDataCompletionHandler.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/account/FacebookAppLinkDataCompletionHandler;", "Lli3/a$b;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "intentFactory", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "platformEntryDataCollector", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;)V", "Lli3/a;", "appLinkData", "", "onDeferredAppLinkDataFetched", "(Lli3/a;)V", "Landroid/content/Context;", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FacebookAppLinkDataCompletionHandler implements C44051a.b {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    public FacebookAppLinkDataCompletionHandler(@NotNull Context context, @NotNull EGIntentFactory intentFactory, @NotNull PlatformEntryDataCollector platformEntryDataCollector) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        this.context = context;
        this.intentFactory = intentFactory;
        this.platformEntryDataCollector = platformEntryDataCollector;
    }

    @Override // li3.C44051a.b
    public void onDeferredAppLinkDataFetched(C44051a appLinkData) {
        Uri uriM138475g;
        if (appLinkData == null || (uriM138475g = appLinkData.m138475g()) == null) {
            return;
        }
        PlatformEntryDataCollector platformEntryDataCollector = this.platformEntryDataCollector;
        String string = uriM138475g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        platformEntryDataCollector.updateTargetUrl(string);
        this.platformEntryDataCollector.updateFacebook();
        Intent intentCreate = this.intentFactory.create(this.context, DeepLinkRouterActivity.class);
        intentCreate.setData(uriM138475g);
        intentCreate.addFlags(268435456);
        intentCreate.addFlags(67108864);
        this.context.startActivity(intentCreate);
    }
}
