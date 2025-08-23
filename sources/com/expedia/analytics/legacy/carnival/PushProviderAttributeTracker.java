package com.expedia.analytics.legacy.carnival;

import com.expedia.analytics.legacy.marketing.model.PushProviderAttributeMap;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushProviderAttributeTracker.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTracker;", "", "trackAttributes", "", C20314k.a.f69536h, "Lcom/expedia/analytics/legacy/marketing/model/PushProviderAttributeMap;", "eventName", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PushProviderAttributeTracker {
    void trackAttributes(@NotNull PushProviderAttributeMap attributes, @NotNull String eventName);
}
