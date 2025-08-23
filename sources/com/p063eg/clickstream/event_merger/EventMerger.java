package com.p063eg.clickstream.event_merger;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.google.gson.C19435m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerClientEventMerger.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/eg/clickstream/event_merger/EventMerger;", "", "Lcom/google/gson/m;", "clientEventJson", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "merge", "(Lcom/google/gson/m;Ljava/lang/String;)Lcom/google/gson/m;", "findMatchingEvent", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public interface EventMerger {
    C19435m findMatchingEvent(@NotNull C19435m clientEventJson, @NotNull String serverPayload);

    @NotNull
    C19435m merge(@NotNull C19435m clientEventJson, String serverPayload);
}
