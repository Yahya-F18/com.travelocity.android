package com.p063eg.clickstream.event_merger;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.p063eg.clickstream.JsonMerger;
import com.p063eg.clickstream.serde.Packer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: ServerClientEventMerger.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\b\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/clickstream/event_merger/ServerClientEventMerger;", "Lcom/eg/clickstream/event_merger/EventMerger;", "Lcom/google/gson/e;", "gson", "Lcom/eg/clickstream/JsonMerger;", "merger", "Lcom/eg/clickstream/serde/Packer;", "eventPacker", "<init>", "(Lcom/google/gson/e;Lcom/eg/clickstream/JsonMerger;Lcom/eg/clickstream/serde/Packer;)V", "Lcom/google/gson/m;", "clientEventJson", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "merge", "(Lcom/google/gson/m;Ljava/lang/String;)Lcom/google/gson/m;", "findMatchingEvent", "Lcom/google/gson/e;", "Lcom/eg/clickstream/JsonMerger;", "Lcom/eg/clickstream/serde/Packer;", "Lcom/google/gson/n;", "jsonParser$delegate", "Lkotlin/Lazy;", "getJsonParser", "()Lcom/google/gson/n;", "jsonParser", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class ServerClientEventMerger implements EventMerger {

    @NotNull
    private final Packer eventPacker;

    @NotNull
    private final C19427e gson;

    /* renamed from: jsonParser$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy jsonParser;

    @NotNull
    private final JsonMerger merger;

    public ServerClientEventMerger(@NotNull C19427e gson, @NotNull JsonMerger merger, @NotNull Packer eventPacker) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(merger, "merger");
        Intrinsics.checkNotNullParameter(eventPacker, "eventPacker");
        this.gson = gson;
        this.merger = merger;
        this.eventPacker = eventPacker;
        this.jsonParser = LazyKt__LazyJVMKt.m122956b(new Function0<C19436n>() { // from class: com.eg.clickstream.event_merger.ServerClientEventMerger$jsonParser$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C19436n invoke() {
                return new C19436n();
            }
        });
    }

    private final C19436n getJsonParser() {
        return (C19436n) this.jsonParser.getValue();
    }

    @Override // com.p063eg.clickstream.event_merger.EventMerger
    public C19435m findMatchingEvent(@NotNull C19435m clientEventJson, @NotNull String serverPayload) {
        Intrinsics.checkNotNullParameter(clientEventJson, "clientEventJson");
        Intrinsics.checkNotNullParameter(serverPayload, "serverPayload");
        Event event = ((EventContainer) this.gson.m53901g(clientEventJson, EventContainer.class)).getEvent();
        String strUnpack = this.eventPacker.unpack(serverPayload, event.getEventName(), event.getEventVersion());
        if (strUnpack != null) {
            return getJsonParser().m53979a(strUnpack).m53956k();
        }
        C78546a.m246633c("Could not find a matching version of the clientEvent in the serverPayload. event_name: " + event.getEventName() + " event_version: " + event.getEventVersion() + ". Please ensure the serverPayload from the Experience API is valid.", new Object[0]);
        return null;
    }

    @Override // com.p063eg.clickstream.event_merger.EventMerger
    @NotNull
    public C19435m merge(@NotNull C19435m clientEventJson, String serverPayload) {
        Intrinsics.checkNotNullParameter(clientEventJson, "clientEventJson");
        if (serverPayload == null) {
            return clientEventJson;
        }
        try {
            C19435m c19435mFindMatchingEvent = findMatchingEvent(clientEventJson, serverPayload);
            if (c19435mFindMatchingEvent == null) {
                return clientEventJson;
            }
            AbstractC19433k abstractC19433kDeepMerge = this.merger.deepMerge(clientEventJson, c19435mFindMatchingEvent);
            Intrinsics.m123813h(abstractC19433kDeepMerge, "null cannot be cast to non-null type com.google.gson.JsonObject");
            return (C19435m) abstractC19433kDeepMerge;
        } catch (Exception e14) {
            C78546a.m246634d(e14);
            return clientEventJson;
        }
    }
}
