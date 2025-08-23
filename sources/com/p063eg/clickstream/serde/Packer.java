package com.p063eg.clickstream.serde;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Packer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H'¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H'J\"\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/serde/Packer;", "", "pack", "", Key.EVENTS, "", "([Ljava/lang/String;)Ljava/lang/String;", "event", "unpack", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "eg-clickstream-event-experience-api-serde"}, m122961k = 1, m122962mv = {1, 7, 1}, m122964xi = 48)
/* loaded from: classes13.dex */
public interface Packer {
    @NotNull
    String pack(@NotNull String event);

    @NotNull
    String pack(@NotNull String[] events);

    String unpack(@NotNull String serverPayload, @NotNull String eventName, @NotNull String eventVersion);
}
