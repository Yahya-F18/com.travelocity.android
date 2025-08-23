package com.expedia.bookings.utils;

import com.expedia.bookings.extensions.TryExtensionsKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.KCallablesJvm;

/* compiled from: ReflectionExt.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a,\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0003*\u0002H\u0004H\u0086\b¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"reflectAllFieldsIntoMap", "", "", "", "T", "(Ljava/lang/Object;)Ljava/util/Map;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ReflectionExtKt {
    public static final /* synthetic */ <T> Map<String, Object> reflectAllFieldsIntoMap(final T t14) throws SecurityException {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Collection<KProperty1> collectionM124016a = KClasses.m124016a(Reflection.m123839c(t14.getClass()));
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(collectionM124016a, 10)), 16));
        for (final KProperty1 kProperty1 : collectionM124016a) {
            boolean zM124023a = KCallablesJvm.m124023a(kProperty1);
            KCallablesJvm.m124024b(kProperty1, true);
            Pair pairM122991a = TuplesKt.m122991a(kProperty1.getName(), TryExtensionsKt.tryOrNull(new Function0<Object>() { // from class: com.expedia.bookings.utils.ReflectionExtKt$reflectAllFieldsIntoMap$1$associatedEntry$1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return kProperty1.mo124293p0().call(t14);
                }
            }));
            KCallablesJvm.m124024b(kProperty1, zM124023a);
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }
}
