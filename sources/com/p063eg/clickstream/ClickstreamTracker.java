package com.p063eg.clickstream;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.schema_v4.Event;
import com.p063eg.clickstream.schema_v4.android_application.PageProductLine;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: ClickstreamTracker.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0017J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/clickstream/ClickstreamTracker;", "Lcom/eg/clickstream/Tracker;", "payloadFactory", "Lcom/eg/clickstream/ClickstreamPayloadFactory2;", "publisher", "Lcom/eg/clickstream/api/EventPublisher;", "(Lcom/eg/clickstream/ClickstreamPayloadFactory2;Lcom/eg/clickstream/api/EventPublisher;)V", "track", "", "event", "Lcom/eg/clickstream/Event;", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", "Lcom/eg/clickstream/schema_v4/Event;", "pageProductLine", "Lcom/eg/clickstream/schema_v4/android_application/PageProductLine;", "Lcom/eg/clickstream/schema_v5/Event;", "Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamTracker implements Tracker {

    @NotNull
    private final ClickstreamPayloadFactory2 payloadFactory;

    @NotNull
    private final EventPublisher publisher;

    public ClickstreamTracker(@NotNull ClickstreamPayloadFactory2 payloadFactory, @NotNull EventPublisher publisher) {
        Intrinsics.checkNotNullParameter(payloadFactory, "payloadFactory");
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        this.payloadFactory = payloadFactory;
        this.publisher = publisher;
    }

    @Override // com.p063eg.clickstream.Tracker
    public void track(@NotNull Event event, String serverPayload) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof Event) {
            this.publisher.publish(ClickstreamPayloadFactory2.newPayload$clickstream_sdk_android_release$default(this.payloadFactory, (Event) event, (PageProductLine) null, serverPayload, 2, (Object) null));
            return;
        }
        if (event instanceof com.p063eg.clickstream.schema_v5.Event) {
            this.publisher.publish(ClickstreamPayloadFactory2.newPayload$clickstream_sdk_android_release$default(this.payloadFactory, (com.p063eg.clickstream.schema_v5.Event) event, (com.p063eg.clickstream.schema_v5.android_application.PageProductLine) null, serverPayload, 2, (Object) null));
        } else if (event instanceof com.p063eg.clickstream.partner_central_clickstream.schema_v1.Event) {
            this.publisher.publish(this.payloadFactory.newPayload$clickstream_sdk_android_release((com.p063eg.clickstream.partner_central_clickstream.schema_v1.Event) event, serverPayload));
        } else {
            C78546a.m246633c("There is a mismatch between Codegen plugin and the SDK for globals major version. Event globals version is not supported by the SDK.", new Object[0]);
        }
    }

    @Override // com.p063eg.clickstream.Tracker
    @Deprecated
    public void track(@NotNull Event event, PageProductLine pageProductLine, String serverPayload) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.publisher.publish(this.payloadFactory.newPayload$clickstream_sdk_android_release(event, pageProductLine, serverPayload));
    }

    @Override // com.p063eg.clickstream.Tracker
    @Deprecated
    public void track(@NotNull com.p063eg.clickstream.schema_v5.Event event, com.p063eg.clickstream.schema_v5.android_application.PageProductLine pageProductLine, String serverPayload) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.publisher.publish(this.payloadFactory.newPayload$clickstream_sdk_android_release(event, pageProductLine, serverPayload));
    }
}
