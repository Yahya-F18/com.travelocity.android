package com.expedia.flights.results.sponsoredContent.tracking;

import com.expedia.analytics.tracking.uisPrime.EventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;

/* compiled from: InterstitialAdTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002¨\u0006\u0004"}, m122960d2 = {"getEventType", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "event", "", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InterstitialAdTrackingImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final EventType getEventType(String str) {
        return Intrinsics.m123810e(str, vr0.f205000g.getRawValue()) ? EventType.Click.INSTANCE : Intrinsics.m123810e(str, vr0.f205001h.getRawValue()) ? EventType.Impression.INSTANCE : Intrinsics.m123810e(str, vr0.f205002i.getRawValue()) ? EventType.Unknown.INSTANCE : EventType.Click.INSTANCE;
    }
}
