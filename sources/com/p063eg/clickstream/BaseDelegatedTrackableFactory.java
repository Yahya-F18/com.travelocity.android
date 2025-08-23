package com.p063eg.clickstream;

import com.p063eg.clickstream.api.Event;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.api.Experience;
import com.p063eg.clickstream.api.TimeStamp;
import com.p063eg.clickstream.api.Trackable;
import com.p063eg.clickstream.time.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DelegatedTrackableFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/eg/clickstream/BaseDelegatedTrackableFactory;", "", "publisher", "Lcom/eg/clickstream/api/EventPublisher;", "dateTimeSource", "Lcom/eg/clickstream/time/DateTimeSource;", "(Lcom/eg/clickstream/api/EventPublisher;Lcom/eg/clickstream/time/DateTimeSource;)V", "newInstanceEmptyContext", "Lcom/eg/clickstream/api/Trackable;", "event", "Lcom/eg/clickstream/api/Event;", "pageName", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public class BaseDelegatedTrackableFactory {

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final EventPublisher publisher;

    public BaseDelegatedTrackableFactory(@NotNull EventPublisher publisher, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.publisher = publisher;
        this.dateTimeSource = dateTimeSource;
    }

    @NotNull
    public final Trackable newInstanceEmptyContext(@NotNull Event event, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new DelegatedTrackable(new NonCompliantPayload(event, new Experience(pageName), new TimeStamp(this.dateTimeSource.now())), this.publisher);
    }
}
