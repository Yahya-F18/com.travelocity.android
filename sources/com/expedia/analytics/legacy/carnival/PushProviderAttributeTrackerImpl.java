package com.expedia.analytics.legacy.carnival;

import com.expedia.analytics.legacy.marketing.model.PushProviderAttributeMap;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushProviderAttributeTracker.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTrackerImpl;", "Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTracker;", "pushNotificationsBySalesforceSource", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "trackAttributes", "", C20314k.a.f69536h, "Lcom/expedia/analytics/legacy/marketing/model/PushProviderAttributeMap;", "eventName", "", "toSalesforceAttributeMap", "", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class PushProviderAttributeTrackerImpl implements PushProviderAttributeTracker {

    @NotNull
    private final PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PushProviderAttributeTrackerImpl(@NotNull PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(pushNotificationsBySalesforceSource, "pushNotificationsBySalesforceSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.pushNotificationsBySalesforceSource = pushNotificationsBySalesforceSource;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final Map<String, Object> toSalesforceAttributeMap(PushProviderAttributeMap pushProviderAttributeMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Integer> entry : pushProviderAttributeMap.getIntMap().entrySet()) {
            linkedHashMap.put(entry.getKey(), Integer.valueOf(entry.getValue().intValue()));
        }
        for (Map.Entry<String, String> entry2 : pushProviderAttributeMap.getStringMap().entrySet()) {
            linkedHashMap.put(entry2.getKey(), entry2.getValue());
        }
        for (Map.Entry<String, Boolean> entry3 : pushProviderAttributeMap.getBooleanMap().entrySet()) {
            String key = entry3.getKey();
            Boolean value = entry3.getValue();
            value.booleanValue();
            linkedHashMap.put(key, value);
        }
        for (Map.Entry<String, ArrayList<String>> entry4 : pushProviderAttributeMap.getStringArrayMap().entrySet()) {
            linkedHashMap.put(entry4.getKey(), entry4.getValue());
        }
        for (Map.Entry<String, Date> entry5 : pushProviderAttributeMap.getDateMap().entrySet()) {
            linkedHashMap.put(entry5.getKey(), entry5.getValue().toInstant().toString());
        }
        return linkedHashMap;
    }

    @Override // com.expedia.analytics.legacy.carnival.PushProviderAttributeTracker
    public void trackAttributes(@NotNull PushProviderAttributeMap attributes, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.SUPPRESS_PUSH_SDK_CUSTOM_EVENTING, false, 2, null)) {
            this.pushNotificationsBySalesforceSource.trackEvent(eventName, toSalesforceAttributeMap(attributes));
        }
    }
}
