package p059cb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import ma.DeferredFragmentIdentifier;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import qa.C62139a;
import qa.C62142d;

/* compiled from: DeferredJsonMerger.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ9\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\b2\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0010\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0016\u001a\u00020\r2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012j\u0002`\u00132\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\b2\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\nJ9\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012j\u0002`\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR)\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006j\u0002`\b8\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\"R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020%0)8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b&\u0010+R$\u00101\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b \u00100R$\u00102\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b*\u00100¨\u00063"}, m122960d2 = {"Lcb/c;", "", "<init>", "()V", "Lokio/BufferedSource;", "payload", "", "", "Lcom/apollographql/apollo/internal/JsonMap;", "g", "(Lokio/BufferedSource;)Ljava/util/Map;", PhoneLaunchActivity.TAG, "(Ljava/util/Map;)Ljava/util/Map;", "", "j", "incrementalItem", "h", "(Ljava/util/Map;)V", "", "Lcom/apollographql/apollo/internal/MutableJsonMap;", "destination", "map", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ljava/util/Map;)V", TypeaheadConstants.RESPONSE_FORMAT, "e", "", "path", "i", "(Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "Ljava/util/Map;", "_merged", "b", "getMerged", "()Ljava/util/Map;", "merged", "", "Lma/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Set;", "_mergedFragmentIds", "", "d", "()Ljava/util/Set;", "mergedFragmentIds", "", "value", "Z", "()Z", "hasNext", "isEmptyPayload", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cb.c */
/* loaded from: classes12.dex */
public final class C7814c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> _merged;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> merged;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<DeferredFragmentIdentifier> _mergedFragmentIds;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<DeferredFragmentIdentifier> mergedFragmentIds;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean hasNext;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isEmptyPayload;

    public C7814c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this._merged = linkedHashMap;
        this.merged = linkedHashMap;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this._mergedFragmentIds = linkedHashSet;
        this.mergedFragmentIds = linkedHashSet;
        this.hasNext = true;
    }

    /* renamed from: a */
    public final void m32229a(Map<String, Object> destination, Map<String, ? extends Object> map) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (destination.containsKey(key) && TypeIntrinsics.m123886o(destination.get(key))) {
                Object obj = destination.get(key);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                Map<String, Object> mapM123875d = TypeIntrinsics.m123875d(obj);
                Map<String, ? extends Object> map2 = value instanceof Map ? (Map) value : null;
                if (map2 == null) {
                    throw new IllegalStateException(("'" + key + "' is an object in destination but not in map").toString());
                }
                m32229a(mapM123875d, map2);
            } else {
                destination.put(key, value);
            }
        }
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHasNext() {
        return this.hasNext;
    }

    @NotNull
    /* renamed from: c */
    public final Set<DeferredFragmentIdentifier> m32231c() {
        return this.mergedFragmentIds;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsEmptyPayload() {
        return this.isEmptyPayload;
    }

    /* renamed from: e */
    public final Map<String, Object> m32233e(BufferedSource json) {
        Object objM193572d = C62139a.m193572d(new C62142d(json));
        Intrinsics.m123813h(objM193572d, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return (Map) objM193572d;
    }

    @NotNull
    /* renamed from: f */
    public final Map<String, Object> m32234f(@NotNull Map<String, ? extends Object> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.merged.isEmpty()) {
            this._merged.putAll(payload);
            return this.merged;
        }
        Object obj = payload.get("incremental");
        List<Map<String, ? extends Object>> list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            this.isEmptyPayload = true;
        } else {
            this.isEmptyPayload = false;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map<String, ? extends Object> map : list) {
                m32236h(map);
                Object obj2 = map.get("errors");
                List list2 = obj2 instanceof List ? (List) obj2 : null;
                if (list2 != null) {
                    C41068k.m123544E(arrayList, list2);
                }
                Object obj3 = map.get(GraphQLAction.JSON_PROPERTY_EXTENSIONS);
                Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
                if (map2 != null) {
                    arrayList2.add(map2);
                }
            }
            if (arrayList.isEmpty()) {
                this._merged.remove("errors");
            } else {
                this._merged.put("errors", arrayList);
            }
            if (arrayList2.isEmpty()) {
                this._merged.remove(GraphQLAction.JSON_PROPERTY_EXTENSIONS);
            } else {
                this._merged.put(GraphQLAction.JSON_PROPERTY_EXTENSIONS, C41076s.m123584f(TuplesKt.m122991a("incremental", arrayList2)));
            }
        }
        Boolean bool = (Boolean) payload.get("hasNext");
        this.hasNext = bool != null ? bool.booleanValue() : false;
        return this.merged;
    }

    @NotNull
    /* renamed from: g */
    public final Map<String, Object> m32235g(@NotNull BufferedSource payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return m32234f(m32233e(payload));
    }

    /* renamed from: h */
    public final void m32236h(Map<String, ? extends Object> incrementalItem) {
        Map<String, ? extends Object> map = (Map) incrementalItem.get("data");
        Object obj = incrementalItem.get("path");
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List<? extends Object> list = (List) obj;
        Object obj2 = this.merged.get("data");
        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        Map<String, ? extends Object> map2 = (Map) obj2;
        if (map != null) {
            Object objM32237i = m32237i(map2, list);
            Intrinsics.m123813h(objM32237i, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
            m32229a(TypeIntrinsics.m123875d(objM32237i), map);
            this._mergedFragmentIds.add(new DeferredFragmentIdentifier(list, (String) incrementalItem.get(PillElement.JSON_PROPERTY_LABEL)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* renamed from: i */
    public final Object m32237i(Map<String, ? extends Object> map, List<? extends Object> path) {
        for (Object obj : path) {
            if (map instanceof List) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
                map = ((List) map).get(((Integer) obj).intValue());
            } else {
                Intrinsics.m123813h(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                map = ((Map) map).get(obj);
            }
        }
        return map;
    }

    /* renamed from: j */
    public final void m32238j() {
        this._merged.clear();
        this._mergedFragmentIds.clear();
        this.hasNext = true;
        this.isEmptyPayload = false;
    }
}
