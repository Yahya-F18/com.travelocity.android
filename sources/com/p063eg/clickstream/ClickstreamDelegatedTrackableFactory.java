package com.p063eg.clickstream;

import com.p063eg.clickstream.api.ClickstreamEvent;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.api.Trackable;
import com.p063eg.clickstream.time.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DelegatedTrackableFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/eg/clickstream/ClickstreamDelegatedTrackableFactory;", "Lcom/eg/clickstream/BaseDelegatedTrackableFactory;", "publisher", "Lcom/eg/clickstream/api/EventPublisher;", "clickstreamPayloadFactory", "Lcom/eg/clickstream/ClickstreamPayloadFactory;", "dateTimeSource", "Lcom/eg/clickstream/time/DateTimeSource;", "(Lcom/eg/clickstream/api/EventPublisher;Lcom/eg/clickstream/ClickstreamPayloadFactory;Lcom/eg/clickstream/time/DateTimeSource;)V", "newInstance", "Lcom/eg/clickstream/api/Trackable;", "clickstreamEvent", "Lcom/eg/clickstream/api/ClickstreamEvent;", "pageName", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamDelegatedTrackableFactory extends BaseDelegatedTrackableFactory {

    @NotNull
    private final ClickstreamPayloadFactory clickstreamPayloadFactory;

    @NotNull
    private final EventPublisher publisher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickstreamDelegatedTrackableFactory(@NotNull EventPublisher publisher, @NotNull ClickstreamPayloadFactory clickstreamPayloadFactory, @NotNull DateTimeSource dateTimeSource) {
        super(publisher, dateTimeSource);
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(clickstreamPayloadFactory, "clickstreamPayloadFactory");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.publisher = publisher;
        this.clickstreamPayloadFactory = clickstreamPayloadFactory;
    }

    @NotNull
    public final Trackable newInstance(@NotNull ClickstreamEvent clickstreamEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(clickstreamEvent, "clickstreamEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new DelegatedTrackable(this.clickstreamPayloadFactory.newPayload(clickstreamEvent, pageName), this.publisher);
    }
}
