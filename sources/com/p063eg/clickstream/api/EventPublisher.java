package com.p063eg.clickstream.api;

import com.google.gson.AbstractC19433k;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventPublisher.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\bJ\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH&¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/api/EventPublisher;", "", "Lcom/google/gson/k;", "event", "", "publish", "(Lcom/google/gson/k;)V", "Lcom/eg/clickstream/api/EventPayload;", "(Lcom/eg/clickstream/api/EventPayload;)V", "", Key.EVENTS, "(Ljava/util/List;)V", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface EventPublisher {
    @Deprecated
    void publish(@NotNull EventPayload event);

    void publish(@NotNull AbstractC19433k event);

    void publish(@NotNull List<? extends AbstractC19433k> events);
}
