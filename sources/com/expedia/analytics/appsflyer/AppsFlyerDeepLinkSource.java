package com.expedia.analytics.appsflyer;

import aw3.InterfaceC5605i0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerDeepLinkSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;", "", "", "deepLinkValue", "", "updateState", "(Ljava/lang/String;)V", "Law3/i0;", "getDeeplinkFlow", "()Law3/i0;", "deeplinkFlow", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AppsFlyerDeepLinkSource {
    @NotNull
    InterfaceC5605i0<String> getDeeplinkFlow();

    void updateState(String deepLinkValue);
}
