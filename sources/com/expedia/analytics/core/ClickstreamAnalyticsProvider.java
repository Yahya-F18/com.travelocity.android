package com.expedia.analytics.core;

import com.p063eg.clickstream.Tracker;
import jz2.ClickStreamAnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mz2.ViewContext;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60320a;
import pj0.InterfaceC60321b;
import pj0.InterfaceC60322c;

/* compiled from: ClickstreamAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/analytics/core/ClickstreamAnalyticsProvider;", "Lpj0/c;", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "<init>", "(Lcom/eg/clickstream/Tracker;)V", "Lpj0/b;", "event", "Lpj0/a;", "context", "", "trackEvent", "(Lpj0/b;Lpj0/a;)V", "Lcom/eg/clickstream/Tracker;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ClickstreamAnalyticsProvider implements InterfaceC60322c {

    @NotNull
    private final Tracker clickstreamTracker;

    public ClickstreamAnalyticsProvider(@NotNull Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        this.clickstreamTracker = clickstreamTracker;
    }

    @Override // pj0.InterfaceC60322c
    public void trackEvent(@NotNull InterfaceC60321b event, InterfaceC60320a context) {
        Intrinsics.checkNotNullParameter(event, "event");
        ClickStreamAnalyticsEvent clickStreamAnalyticsEvent = event instanceof ClickStreamAnalyticsEvent ? (ClickStreamAnalyticsEvent) event : null;
        if (clickStreamAnalyticsEvent == null) {
            return;
        }
        if ((context instanceof ViewContext ? (ViewContext) context : null) != null) {
            this.clickstreamTracker.track(clickStreamAnalyticsEvent.getEvent(), ((ClickStreamAnalyticsEvent) event).getServerPayload());
        } else {
            this.clickstreamTracker.track(clickStreamAnalyticsEvent.getEvent(), ((ClickStreamAnalyticsEvent) event).getServerPayload());
        }
    }
}
