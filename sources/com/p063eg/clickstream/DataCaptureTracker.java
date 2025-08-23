package com.p063eg.clickstream;

import com.p063eg.clickstream.api.Event;
import com.p063eg.clickstream.event.DataCaptureEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: DataCaptureTracker.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/DataCaptureTracker;", "", "dataCaptureEventBuilder", "Lcom/eg/clickstream/event/DataCaptureEvent$Builder;", "(Lcom/eg/clickstream/event/DataCaptureEvent$Builder;)V", "logError", "", "throwable", "", "trackEvent", "event", "Lcom/eg/clickstream/api/Event;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class DataCaptureTracker {

    @NotNull
    private final DataCaptureEvent.Builder dataCaptureEventBuilder;

    public DataCaptureTracker(@NotNull DataCaptureEvent.Builder dataCaptureEventBuilder) {
        Intrinsics.checkNotNullParameter(dataCaptureEventBuilder, "dataCaptureEventBuilder");
        this.dataCaptureEventBuilder = dataCaptureEventBuilder;
    }

    private final void logError(Throwable throwable) {
        C78546a.m246635e(throwable, "Event tracking failed", new Object[0]);
    }

    public final void trackEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.dataCaptureEventBuilder.event(event).track();
        } catch (Throwable th4) {
            logError(th4);
        }
    }
}
