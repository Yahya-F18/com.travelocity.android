package p616ta;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46466c0;
import ma.C46480j0;
import ma.InterfaceC46460a;
import ma.InterfaceC46478i0;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import qa.C62146h;
import qa.C62147i;
import ua.C75303a;
import ua.C75307e;

/* compiled from: OperationCacheExtensions.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f\u001aM\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\"\b\b\u0000\u0010\u0001*\u00020\r*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u001b\u001a\u00020\u001a\"\b\b\u0000\u0010\u0001*\u00020\r*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aK\u0010\u001f\u001a\u00020\u001a\"\b\b\u0000\u0010\u0001*\u00020\r*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\"*\n\u0012\u0004\u0012\u00020\n\u0018\u00010!¢\u0006\u0004\b#\u0010$\u001a;\u0010'\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\r*\u00020\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/u0;", "data", "Lma/c0;", "customScalarAdapters", "Lta/d;", "cacheKeyGenerator", "", "", "Lta/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/u0;Lma/u0$a;Lma/c0;Lta/d;)Ljava/util/Map;", "Lma/i0$a;", "Lma/i0;", "rootKey", "b", "(Lma/i0;Lma/i0$a;Lma/c0;Lta/d;Ljava/lang/String;)Ljava/util/Map;", "Lta/r;", "cache", "Lta/f;", "cacheResolver", "Lta/b;", "cacheHeaders", "Lma/i0$b;", GraphQLAction.JSON_PROPERTY_VARIABLES, "Lta/a;", "d", "(Lma/i0;Lta/r;Lta/f;Lta/b;Lma/i0$b;)Lta/a;", "Lta/c;", "cacheKey", "e", "(Lma/i0;Lta/c;Lta/r;Lta/f;Lta/b;Lma/i0$b;)Lta/a;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Collection;)Ljava/util/Set;", "Lma/a;", "adapter", PhoneLaunchActivity.TAG, "(Lta/a;Lma/a;Lma/c0;Lma/i0$b;)Lma/i0$a;", "apollo-normalized-cache-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta.q */
/* loaded from: classes12.dex */
public final class C71952q {
    @NotNull
    /* renamed from: a */
    public static final Set<String> m224564a(Collection<C71954s> collection) {
        if (collection != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, ((C71954s) it.next()).m224571b());
            }
            Set<String> setV1 = CollectionsKt.m123362v1(arrayList);
            if (setV1 != null) {
                return setV1;
            }
        }
        return C41081x.m123629e();
    }

    @NotNull
    /* renamed from: b */
    public static final <D extends InterfaceC46478i0.a> Map<String, C71954s> m224565b(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull D data, @NotNull C46466c0 customScalarAdapters, @NotNull InterfaceC71939d cacheKeyGenerator, @NotNull String rootKey) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(cacheKeyGenerator, "cacheKeyGenerator");
        Intrinsics.checkNotNullParameter(rootKey, "rootKey");
        C62147i c62147i = new C62147i();
        interfaceC46478i0.adapter().toJson(c62147i, customScalarAdapters, data);
        C75307e c75307e = new C75307e(C46480j0.m146435d(interfaceC46478i0, customScalarAdapters, true), rootKey, cacheKeyGenerator);
        Object objM193626c = c62147i.m193626c();
        Intrinsics.m123813h(objM193626c, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return c75307e.m236147e((Map) objM193626c, interfaceC46478i0.rootField().m146478h(), interfaceC46478i0.rootField().getType().mo146334a().getName());
    }

    @NotNull
    /* renamed from: c */
    public static final <D extends InterfaceC46502u0.a> Map<String, C71954s> m224566c(@NotNull InterfaceC46502u0<D> interfaceC46502u0, @NotNull D data, @NotNull C46466c0 customScalarAdapters, @NotNull InterfaceC71939d cacheKeyGenerator) {
        Intrinsics.checkNotNullParameter(interfaceC46502u0, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(cacheKeyGenerator, "cacheKeyGenerator");
        return m224565b(interfaceC46502u0, data, customScalarAdapters, cacheKeyGenerator, CacheKey.INSTANCE.m224536c().getKey());
    }

    @NotNull
    /* renamed from: d */
    public static final <D extends InterfaceC46478i0.a> InterfaceC71936a m224567d(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull InterfaceC71953r cache, @NotNull InterfaceC71941f cacheResolver, @NotNull C71937b cacheHeaders, @NotNull InterfaceC46478i0.b variables) {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(cacheResolver, "cacheResolver");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        Intrinsics.checkNotNullParameter(variables, "variables");
        return m224568e(interfaceC46478i0, CacheKey.INSTANCE.m224536c(), cache, cacheResolver, cacheHeaders, variables);
    }

    /* renamed from: e */
    public static final <D extends InterfaceC46478i0.a> InterfaceC71936a m224568e(InterfaceC46478i0<D> interfaceC46478i0, CacheKey cacheKey, InterfaceC71953r interfaceC71953r, InterfaceC71941f interfaceC71941f, C71937b c71937b, InterfaceC46478i0.b bVar) {
        return new C75303a(interfaceC71953r, cacheKey.getKey(), bVar, interfaceC71941f, c71937b, interfaceC46478i0.rootField().m146478h(), interfaceC46478i0.rootField().getType().mo146334a().getName()).m236110c();
    }

    @NotNull
    /* renamed from: f */
    public static final <D extends InterfaceC46478i0.a> D m224569f(@NotNull InterfaceC71936a interfaceC71936a, @NotNull InterfaceC46460a<D> adapter, @NotNull C46466c0 customScalarAdapters, @NotNull InterfaceC46478i0.b variables) {
        Intrinsics.checkNotNullParameter(interfaceC71936a, "<this>");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(variables, "variables");
        C62146h c62146h = new C62146h(interfaceC71936a.mo224521a(), null, 2, null);
        C46466c0.a aVarM146362g = customScalarAdapters.m146362g();
        Map<String, Object> mapM146431a = variables.m146431a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : mapM146431a.entrySet()) {
            if (Intrinsics.m123810e(entry.getValue(), Boolean.FALSE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return adapter.fromJson(c62146h, aVarM146362g.m146368f(linkedHashMap.keySet()).m146364b());
    }
}
