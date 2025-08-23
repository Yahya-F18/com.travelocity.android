package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import android.net.NetworkRequest;
import com.google.gson.C19427e;
import com.p063eg.clickstream.ApplicationDataProvider;
import com.p063eg.clickstream.CachedEventPublisher;
import com.p063eg.clickstream.ClickstreamPayloadFactory2;
import com.p063eg.clickstream.ClickstreamTracker;
import com.p063eg.clickstream.DataCaptureTracker;
import com.p063eg.clickstream.JsonMerger;
import com.p063eg.clickstream.SchemaMerger;
import com.p063eg.clickstream.android.AndroidSdkDataProvider;
import com.p063eg.clickstream.android.ConnectivityObserver;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.dagger.scopes.ClickstreamScope;
import com.p063eg.clickstream.event.DataCaptureEvent;
import com.p063eg.clickstream.event_merger.EventMerger;
import com.p063eg.clickstream.event_merger.ServerClientEventMerger;
import com.p063eg.clickstream.serde.EventPacker;
import com.p063eg.clickstream.serde.Packer;
import com.p063eg.clickstream.time.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransportModule.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010.\u001a\u00020+2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\b\u0001\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-J\u001f\u00103\u001a\u0002002\u0006\u0010/\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0006H\u0001¢\u0006\u0004\b1\u00102J\u000f\u00106\u001a\u00020)H\u0001¢\u0006\u0004\b4\u00105J\u000f\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b8\u00109J)\u0010(\u001a\u00020'2\b\b\u0001\u0010&\u001a\u00020%2\u0006\u0010*\u001a\u00020)2\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lcom/eg/clickstream/dagger/modules/TransportModule;", "", "<init>", "()V", "Lcom/eg/clickstream/CachedEventPublisher;", "publisher", "Lcom/eg/clickstream/api/EventPublisher;", "provideCachedEventPublisher$clickstream_sdk_android_release", "(Lcom/eg/clickstream/CachedEventPublisher;)Lcom/eg/clickstream/api/EventPublisher;", "provideCachedEventPublisher", "Landroid/net/NetworkRequest;", "provideNetworkRequest$clickstream_sdk_android_release", "()Landroid/net/NetworkRequest;", "provideNetworkRequest", "Landroid/content/Context;", "context", "networkRequest", "Lcom/eg/clickstream/android/ConnectivityObserver;", "provideConnectivityObserver$clickstream_sdk_android_release", "(Landroid/content/Context;Landroid/net/NetworkRequest;)Lcom/eg/clickstream/android/ConnectivityObserver;", "provideConnectivityObserver", "eventPublisher", "Lcom/eg/clickstream/time/DateTimeSource;", "dateTimeSource", "Lcom/eg/clickstream/event/DataCaptureEvent$Builder;", "externalEventBuilder$clickstream_sdk_android_release", "(Lcom/eg/clickstream/api/EventPublisher;Lcom/eg/clickstream/time/DateTimeSource;)Lcom/eg/clickstream/event/DataCaptureEvent$Builder;", "externalEventBuilder", "dataCaptureEventBuilder", "Lcom/eg/clickstream/DataCaptureTracker;", "dataCaptureTracker$clickstream_sdk_android_release", "(Lcom/eg/clickstream/event/DataCaptureEvent$Builder;)Lcom/eg/clickstream/DataCaptureTracker;", "dataCaptureTracker", "Lcom/eg/clickstream/ApplicationDataProvider;", "applicationDataProvider", "Lcom/eg/clickstream/android/AndroidSdkDataProvider;", "sdkDataProvider", "Lcom/google/gson/e;", "gson", "Lcom/eg/clickstream/event_merger/EventMerger;", "eventMerger", "Lcom/eg/clickstream/JsonMerger;", "merger", "Lcom/eg/clickstream/ClickstreamPayloadFactory2;", "clickstreamPayloadFactory$clickstream_sdk_android_release", "(Lcom/eg/clickstream/ApplicationDataProvider;Lcom/eg/clickstream/android/AndroidSdkDataProvider;Lcom/google/gson/e;Lcom/eg/clickstream/event_merger/EventMerger;Lcom/eg/clickstream/JsonMerger;)Lcom/eg/clickstream/ClickstreamPayloadFactory2;", "clickstreamPayloadFactory", "payloadFactory", "Lcom/eg/clickstream/ClickstreamTracker;", "clickstreamTracker$clickstream_sdk_android_release", "(Lcom/eg/clickstream/ClickstreamPayloadFactory2;Lcom/eg/clickstream/api/EventPublisher;)Lcom/eg/clickstream/ClickstreamTracker;", "clickstreamTracker", "schemaMerger$clickstream_sdk_android_release", "()Lcom/eg/clickstream/JsonMerger;", "schemaMerger", "Lcom/eg/clickstream/serde/Packer;", "eventPacker$clickstream_sdk_android_release", "()Lcom/eg/clickstream/serde/Packer;", "eventPacker", "eventMerger$clickstream_sdk_android_release", "(Lcom/google/gson/e;Lcom/eg/clickstream/JsonMerger;Lcom/eg/clickstream/serde/Packer;)Lcom/eg/clickstream/event_merger/EventMerger;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class TransportModule {
    @ClickstreamScope
    @NotNull
    public final ClickstreamPayloadFactory2 clickstreamPayloadFactory$clickstream_sdk_android_release(@NotNull ApplicationDataProvider applicationDataProvider, @NotNull AndroidSdkDataProvider sdkDataProvider, @NotNull C19427e gson, @NotNull EventMerger eventMerger, @NotNull JsonMerger merger) {
        Intrinsics.checkNotNullParameter(applicationDataProvider, "applicationDataProvider");
        Intrinsics.checkNotNullParameter(sdkDataProvider, "sdkDataProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(eventMerger, "eventMerger");
        Intrinsics.checkNotNullParameter(merger, "merger");
        return new ClickstreamPayloadFactory2(gson, merger, applicationDataProvider, sdkDataProvider, eventMerger);
    }

    @ClickstreamScope
    @NotNull
    public final ClickstreamTracker clickstreamTracker$clickstream_sdk_android_release(@NotNull ClickstreamPayloadFactory2 payloadFactory, @NotNull EventPublisher eventPublisher) {
        Intrinsics.checkNotNullParameter(payloadFactory, "payloadFactory");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        return new ClickstreamTracker(payloadFactory, eventPublisher);
    }

    @NotNull
    public final DataCaptureTracker dataCaptureTracker$clickstream_sdk_android_release(@NotNull DataCaptureEvent.Builder dataCaptureEventBuilder) {
        Intrinsics.checkNotNullParameter(dataCaptureEventBuilder, "dataCaptureEventBuilder");
        return new DataCaptureTracker(dataCaptureEventBuilder);
    }

    @ClickstreamScope
    @NotNull
    public final EventMerger eventMerger$clickstream_sdk_android_release(@NotNull C19427e gson, @NotNull JsonMerger merger, @NotNull Packer eventPacker) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(merger, "merger");
        Intrinsics.checkNotNullParameter(eventPacker, "eventPacker");
        return new ServerClientEventMerger(gson, merger, eventPacker);
    }

    @ClickstreamScope
    @NotNull
    public final Packer eventPacker$clickstream_sdk_android_release() {
        return new EventPacker();
    }

    @NotNull
    public final DataCaptureEvent.Builder externalEventBuilder$clickstream_sdk_android_release(@NotNull EventPublisher eventPublisher, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return new DataCaptureEvent.Builder(eventPublisher, dateTimeSource);
    }

    @ClickstreamScope
    @NotNull
    public final EventPublisher provideCachedEventPublisher$clickstream_sdk_android_release(@NotNull CachedEventPublisher publisher) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        return publisher;
    }

    @ClickstreamScope
    @NotNull
    public final ConnectivityObserver provideConnectivityObserver$clickstream_sdk_android_release(@NotNull Context context, @NotNull NetworkRequest networkRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        return new ConnectivityObserver(context, networkRequest);
    }

    @ClickstreamScope
    @NotNull
    public final NetworkRequest provideNetworkRequest$clickstream_sdk_android_release() {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(0);
        builder.addTransportType(1);
        NetworkRequest networkRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(networkRequestBuild, "build(...)");
        return networkRequestBuild;
    }

    @ClickstreamScope
    @NotNull
    public final JsonMerger schemaMerger$clickstream_sdk_android_release() {
        return new SchemaMerger();
    }
}
