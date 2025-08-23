package com.expedia.analytics.legacy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppAnalyticsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m122960d2 = {"setLinkEventDefaults", "", "Lcom/expedia/analytics/legacy/AppAnalytics;", "link", "", "analytics_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppAnalyticsExtensionsKt {
    public static final void setLinkEventDefaults(@NotNull AppAnalytics appAnalytics, @NotNull String link) {
        Intrinsics.checkNotNullParameter(appAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(link, "link");
        appAnalytics.setEvar(28, link);
        appAnalytics.setProp(16, link);
    }
}
