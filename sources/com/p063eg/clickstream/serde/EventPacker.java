package com.p063eg.clickstream.serde;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import nw3.C56364y;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.AbstractC70110g0;
import sw3.AbstractC70113i;
import sw3.C70104d0;
import sw3.C70106e0;
import sw3.C70115j;
import sw3.C70116k;
import uw3.AbstractC76757e;

/* compiled from: Packer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002J\"\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, m122960d2 = {"Lcom/eg/clickstream/serde/EventPacker;", "Lcom/eg/clickstream/serde/Packer;", "()V", "pack", "", Key.EVENTS, "", "([Ljava/lang/String;)Ljava/lang/String;", "event", "parseMajorVersion", "version", "unpack", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "eg-clickstream-event-experience-api-serde"}, m122961k = 1, m122962mv = {1, 7, 1}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class EventPacker implements Packer {
    private final String parseMajorVersion(String version) {
        String majorVersion;
        if (version == null || StringsKt.m130339n0(version) || (majorVersion = VersionParser.INSTANCE.parseMajorVersion(version)) == null || StringsKt.m130339n0(majorVersion)) {
            return null;
        }
        return 'v' + majorVersion;
    }

    @Override // com.p063eg.clickstream.serde.Packer
    @NotNull
    public String pack(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return pack(new String[]{event});
    }

    @Override // com.p063eg.clickstream.serde.Packer
    public String unpack(@NotNull String serverPayload, @NotNull String eventName, @NotNull String eventVersion) {
        AbstractC70113i abstractC70113i;
        C70104d0 c70104d0M218806j;
        AbstractC70113i abstractC70113i2;
        C70104d0 c70104d0M218806j2;
        AbstractC70113i abstractC70113i3;
        Intrinsics.checkNotNullParameter(serverPayload, "serverPayload");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        try {
            AbstractC70113i abstractC70113i4 = (AbstractC70113i) C70116k.m218806j(AbstractC70099b.INSTANCE.m218743g(serverPayload)).get(Key.EVENTS);
            C70104d0 c70104d0M218806j3 = abstractC70113i4 != null ? C70116k.m218806j(abstractC70113i4) : null;
            String majorVersion = parseMajorVersion(eventVersion);
            System.out.println((Object) ("Find the event for: event_name: " + eventName + " \t event_version: " + eventVersion + " \t"));
            C70104d0 c70104d0M218806j4 = (majorVersion == null || c70104d0M218806j3 == null || (abstractC70113i = (AbstractC70113i) c70104d0M218806j3.get(eventName)) == null || (c70104d0M218806j = C70116k.m218806j(abstractC70113i)) == null || (abstractC70113i2 = (AbstractC70113i) c70104d0M218806j.get(majorVersion)) == null || (c70104d0M218806j2 = C70116k.m218806j(abstractC70113i2)) == null || (abstractC70113i3 = (AbstractC70113i) c70104d0M218806j2.get(Key.EVENT_DATA)) == null) ? null : C70116k.m218806j(abstractC70113i3);
            System.out.println((Object) ("Found event: " + c70104d0M218806j4));
            if (c70104d0M218806j4 != null) {
                return c70104d0M218806j4.toString();
            }
            return null;
        } catch (Exception e14) {
            System.out.println((Object) ("Error unpacking Clickstream event data: " + e14));
            return null;
        }
    }

    @Override // com.p063eg.clickstream.serde.Packer
    @NotNull
    public String pack(@NotNull String[] events) {
        C70104d0 c70104d0M218806j;
        AbstractC70113i abstractC70113i;
        AbstractC70110g0 abstractC70110g0M218807k;
        C70104d0 c70104d0M218806j2;
        AbstractC70113i abstractC70113i2;
        AbstractC70110g0 abstractC70110g0M218807k2;
        Intrinsics.checkNotNullParameter(events, "events");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : events) {
            try {
                AbstractC70113i abstractC70113iM218743g = AbstractC70099b.INSTANCE.m218743g(str);
                AbstractC70113i abstractC70113i3 = (AbstractC70113i) C70116k.m218806j(abstractC70113iM218743g).get("event");
                String strM218802f = null;
                String strM218802f2 = (abstractC70113i3 == null || (c70104d0M218806j2 = C70116k.m218806j(abstractC70113i3)) == null || (abstractC70113i2 = (AbstractC70113i) c70104d0M218806j2.get(Key.EVENT_NAME)) == null || (abstractC70110g0M218807k2 = C70116k.m218807k(abstractC70113i2)) == null) ? null : C70116k.m218802f(abstractC70110g0M218807k2);
                if (abstractC70113i3 != null && (c70104d0M218806j = C70116k.m218806j(abstractC70113i3)) != null && (abstractC70113i = (AbstractC70113i) c70104d0M218806j.get(Key.EVENT_VERSION)) != null && (abstractC70110g0M218807k = C70116k.m218807k(abstractC70113i)) != null) {
                    strM218802f = C70116k.m218802f(abstractC70110g0M218807k);
                }
                String majorVersion = parseMajorVersion(strM218802f);
                if (strM218802f2 != null && majorVersion != null) {
                    Object linkedHashMap2 = linkedHashMap.get(strM218802f2);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap.put(strM218802f2, linkedHashMap2);
                    }
                    C70106e0 c70106e0 = new C70106e0();
                    c70106e0.m218770b(Key.EVENT_DATA, abstractC70113iM218743g);
                    ((Map) linkedHashMap2).put(majorVersion, c70106e0.m218769a());
                }
            } catch (SerializationException e14) {
                System.out.println((Object) ("Failed to pack event: " + str + " \n " + e14));
            }
        }
        C70106e0 c70106e02 = new C70106e0();
        C70115j.m218796b(c70106e02, Key.METADATA, new Function1<C70106e0, Unit>() { // from class: com.eg.clickstream.serde.EventPacker$pack$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C70106e0 c70106e03) {
                invoke2(c70106e03);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C70106e0 putJsonObject) {
                Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
                C70115j.m218795a(putJsonObject, Key.PACKER_VERSION, "1.0.1");
            }
        });
        AbstractC70099b.Companion aVar = AbstractC70099b.INSTANCE;
        AbstractC76757e abstractC76757eMo175565a = aVar.getSerializersModule();
        KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
        InterfaceC56343d<Object> interfaceC56343dM175582c = C56364y.m175582c(abstractC76757eMo175565a, Reflection.m123842f(Reflection.m123853q(Map.class, companion.m124002d(Reflection.m123852p(String.class)), companion.m124002d(Reflection.m123842f(Reflection.m123853q(Map.class, companion.m124002d(Reflection.m123852p(String.class)), companion.m124002d(Reflection.m123852p(AbstractC70113i.class))))))));
        Intrinsics.m123813h(interfaceC56343dM175582c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        c70106e02.m218770b(Key.EVENTS, aVar.m218740d(interfaceC56343dM175582c, linkedHashMap));
        return c70106e02.m218769a().toString();
    }
}
