package com.expedia.bookings.data.sdui;

import com.google.gson.C19427e;
import ke.ClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIClickstreamAnalyticsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalyticsFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalyticsFactory;", "<init>", "()V", "Lke/c;", "clickstreamAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "create", "(Lke/c;)Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIClickstreamAnalyticsFactoryImpl implements SDUIClickstreamAnalyticsFactory {
    @Override // com.expedia.bookings.data.sdui.SDUIClickstreamAnalyticsFactory
    @NotNull
    public SDUIClickstreamAnalytics create(@NotNull ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
        SDUIClickstreamEvent sDUIClickstreamEvent = new SDUIClickstreamEvent(clickstreamAnalytics.getEvent().getEventCategory(), clickstreamAnalytics.getEvent().getEventName(), clickstreamAnalytics.getEvent().getEventType());
        String strM53917x = new C19427e().m53917x(clickstreamAnalytics.getPayload().getOnTripRecommendationModule());
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return new SDUIClickstreamAnalytics(sDUIClickstreamEvent, strM53917x);
    }
}
