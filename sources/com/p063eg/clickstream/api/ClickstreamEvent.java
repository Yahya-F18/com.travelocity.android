package com.p063eg.clickstream.api;

import com.p063eg.clickstream.serde.Key;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/api/ClickstreamEvent;", "Lcom/eg/clickstream/api/Event;", "event_category", "", "getEvent_category", "()Ljava/lang/String;", Key.EVENT_NAME, "getEvent_name", Key.EVENT_VERSION, "getEvent_version", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface ClickstreamEvent extends Event {
    @NotNull
    String getEvent_category();

    @NotNull
    String getEvent_name();

    @NotNull
    String getEvent_version();
}
