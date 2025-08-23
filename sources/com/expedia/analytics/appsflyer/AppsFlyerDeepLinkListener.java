package com.expedia.analytics.appsflyer;

import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerDeepLinkListener.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkListener;", "Lcom/appsflyer/deeplink/DeepLinkListener;", "appsFlyerDeeplinkSource", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;", "<init>", "(Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;)V", "onDeepLinking", "", "result", "Lcom/appsflyer/deeplink/DeepLinkResult;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppsFlyerDeepLinkListener implements DeepLinkListener {

    @NotNull
    private final AppsFlyerDeepLinkSource appsFlyerDeeplinkSource;

    public AppsFlyerDeepLinkListener(@NotNull AppsFlyerDeepLinkSource appsFlyerDeeplinkSource) {
        Intrinsics.checkNotNullParameter(appsFlyerDeeplinkSource, "appsFlyerDeeplinkSource");
        this.appsFlyerDeeplinkSource = appsFlyerDeeplinkSource;
    }

    @Override // com.appsflyer.deeplink.DeepLinkListener
    public void onDeepLinking(@NotNull DeepLinkResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        DeepLink deepLink = result.getDeepLink();
        this.appsFlyerDeeplinkSource.updateState(deepLink != null ? deepLink.getDeepLinkValue() : null);
    }
}
