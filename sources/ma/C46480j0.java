package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46478i0;
import org.jetbrains.annotations.NotNull;
import qa.C62147i;
import qa.InterfaceC62144f;

/* compiled from: Executables.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u000e\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001am\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lma/i0$a;", "D", "Lma/i0;", "Lma/c0;", "customScalarAdapters", "Lma/i0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/i0;Lma/c0;)Lma/i0$b;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/i0;Lma/c0;)Ljava/util/Set;", "", "withDefaultValues", "d", "(Lma/i0;Lma/c0;Z)Lma/i0$b;", "Lqa/f;", "jsonReader", "falseVariables", "Lma/e0;", "deferredFragmentIds", "", "Lma/h0;", "errors", "b", "(Lma/i0;Lqa/f;Lma/c0;Ljava/util/Set;Ljava/util/Set;Ljava/util/List;)Lma/i0$a;", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: ma.j0 */
/* loaded from: classes12.dex */
public final class C46480j0 {
    @NotNull
    /* renamed from: a */
    public static final <D extends InterfaceC46478i0.a> Set<String> m146432a(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Map<String, Object> mapM146431a = m146435d(interfaceC46478i0, customScalarAdapters, true).m146431a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : mapM146431a.entrySet()) {
            if (Intrinsics.m123810e(entry.getValue(), Boolean.FALSE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }

    @JvmOverloads
    /* renamed from: b */
    public static final <D extends InterfaceC46478i0.a> D m146433b(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull InterfaceC62144f jsonReader, @NotNull C46466c0 customScalarAdapters, Set<String> set, Set<DeferredFragmentIdentifier> set2, List<Error> list) {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        return (D) C46463b.m146338b(interfaceC46478i0.adapter()).fromJson(jsonReader, customScalarAdapters.m146362g().m146368f(set).m146366d(set2).m146367e(list).m146364b());
    }

    @NotNull
    /* renamed from: c */
    public static final <D extends InterfaceC46478i0.a> InterfaceC46478i0.b m146434c(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        return m146435d(interfaceC46478i0, customScalarAdapters, false);
    }

    @NotNull
    /* renamed from: d */
    public static final <D extends InterfaceC46478i0.a> InterfaceC46478i0.b m146435d(@NotNull InterfaceC46478i0<D> interfaceC46478i0, @NotNull C46466c0 customScalarAdapters, boolean z14) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC46478i0, "<this>");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C62147i c62147i = new C62147i();
        c62147i.beginObject();
        interfaceC46478i0.serializeVariables(c62147i, customScalarAdapters, z14);
        c62147i.endObject();
        Object objM193626c = c62147i.m193626c();
        Intrinsics.m123813h(objM193626c, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return new InterfaceC46478i0.b((Map) objM193626c);
    }
}
