package sa;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p616ta.AbstractC71951p;
import p616ta.C71954s;
import p616ta.CacheKey;
import p616ta.InterfaceC71939d;
import p616ta.InterfaceC71941f;
import qa.C62143e;
import va.C77506i;

/* compiled from: ApolloStore.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001aK\u0010\u000f\u001a:\u00126\u00124\u0012\u0004\u0012\u00020\u000b\u0012*\u0012(\u0012\u0004\u0012\u00020\u000b\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\r\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n0\f0\n0\n0\t*\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lta/p;", "normalizedCacheFactory", "Lta/d;", "cacheKeyGenerator", "Lta/f;", "cacheResolver", "Lsa/a;", "b", "(Lta/p;Lta/d;Lta/f;)Lsa/a;", "Lkotlin/Function0;", "", "", "Lkotlin/Pair;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsa/a;)Lkotlin/jvm/functions/Function0;", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "apollo-normalized-cache"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sa.d */
/* loaded from: classes12.dex */
public final class C68103d {
    @NotNull
    /* renamed from: b */
    public static final InterfaceC68100a m213761b(@NotNull AbstractC71951p normalizedCacheFactory, @NotNull InterfaceC71939d cacheKeyGenerator, @NotNull InterfaceC71941f cacheResolver) {
        Intrinsics.checkNotNullParameter(normalizedCacheFactory, "normalizedCacheFactory");
        Intrinsics.checkNotNullParameter(cacheKeyGenerator, "cacheKeyGenerator");
        Intrinsics.checkNotNullParameter(cacheResolver, "cacheResolver");
        return new C77506i(normalizedCacheFactory, cacheKeyGenerator, cacheResolver);
    }

    @NotNull
    /* renamed from: c */
    public static final Function0<Map<String, Map<String, Pair<Integer, Map<String, Object>>>>> m213762c(@NotNull final InterfaceC68100a interfaceC68100a) {
        Intrinsics.checkNotNullParameter(interfaceC68100a, "<this>");
        return new Function0() { // from class: sa.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C68103d.m213763d(interfaceC68100a);
            }
        };
    }

    /* renamed from: d */
    public static final Map m213763d(InterfaceC68100a interfaceC68100a) {
        Map<KClass<?>, Map<String, C71954s>> mapMo213750a = interfaceC68100a.mo213750a();
        ArrayList arrayList = new ArrayList(mapMo213750a.size());
        for (Map.Entry<KClass<?>, Map<String, C71954s>> entry : mapMo213750a.entrySet()) {
            KClass<?> key = entry.getKey();
            Map<String, C71954s> value = entry.getValue();
            String strM213765a = C68104e.m213765a(key);
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(value.size()));
            Iterator<T> it = value.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                Object key2 = entry2.getKey();
                C71954s c71954s = (C71954s) entry2.getValue();
                Integer numValueOf = Integer.valueOf(c71954s.size());
                Map<String, Object> mapM224574f = c71954s.m224574f();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(mapM224574f.size()));
                Iterator<T> it4 = mapM224574f.entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it4.next();
                    linkedHashMap2.put(entry3.getKey(), m213764e(entry3.getValue()));
                }
                linkedHashMap.put(key2, TuplesKt.m122991a(numValueOf, linkedHashMap2));
            }
            arrayList.add(TuplesKt.m122991a(strM213765a, linkedHashMap));
        }
        return C41077t.m123602v(arrayList);
    }

    /* renamed from: e */
    public static final Object m213764e(Object obj) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof C62143e)) {
            return obj;
        }
        if (obj instanceof CacheKey) {
            return ((CacheKey) obj).m224533d();
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(m213764e(it.next()));
            }
            return arrayList;
        }
        if (!(obj instanceof Map)) {
            throw new IllegalStateException(("Unsupported record value type: '" + obj + '\'').toString());
        }
        Map map = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), m213764e(entry.getValue()));
        }
        return linkedHashMap;
    }
}
