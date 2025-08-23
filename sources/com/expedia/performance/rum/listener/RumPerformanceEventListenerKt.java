package com.expedia.performance.rum.listener;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumPerformanceEventListener.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "toMillisSinceEpoch", "(J)J", "Ltj0/x;", "Ltj0/x$a;", "attributeType", "", "", "", "getAllAttributes", "(Ltj0/x;Ltj0/x$a;)Ljava/util/Map;", "PerformanceTracker_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RumPerformanceEventListenerKt {
    @NotNull
    public static final Map<String, Object> getAllAttributes(@NotNull InterfaceC72669x interfaceC72669x, @NotNull InterfaceC72669x.a attributeType) {
        Map<String, Object> mapM123590j;
        Map<String, Object> mapM123590j2;
        Intrinsics.checkNotNullParameter(interfaceC72669x, "<this>");
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        Map<InterfaceC72669x.a, Map<String, Object>> attributes = interfaceC72669x.getAttributes();
        if (attributes == null || (mapM123590j = attributes.get(InterfaceC72669x.a.f293464d)) == null) {
            mapM123590j = C41077t.m123590j();
        }
        Map<InterfaceC72669x.a, Map<String, Object>> attributes2 = interfaceC72669x.getAttributes();
        if (attributes2 == null || (mapM123590j2 = attributes2.get(attributeType)) == null) {
            mapM123590j2 = C41077t.m123590j();
        }
        Map mapM123597q = C41077t.m123597q(mapM123590j, mapM123590j2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM123597q.size()));
        for (Map.Entry entry : mapM123597q.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }

    public static final long toMillisSinceEpoch(long j14) {
        return (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + j14;
    }
}
