package com.p063eg.clickstream.api;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Event.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/clickstream/api/Event;", "Ljava/io/Serializable;", GoogleEngageTelemetry.EVENT_TYPE, "", "getEvent_type", "()Ljava/lang/String;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface Event extends Serializable {
    @NotNull
    String getEvent_type();
}
