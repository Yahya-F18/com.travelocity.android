package p616ta;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import ua.C75309g;

/* compiled from: Record.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0004\u0018\u0000 62\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u001aB;\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0018\u00010\u0003j\u0002`\u00050\u0001\u0012\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0001¢\u0006\u0004\b\n\u0010\u000eJ3\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0096\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%R)\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0018\u00010\u0003j\u0002`\u00050\u00018\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b+\u0010,RJ\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00012\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00018\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010'\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010)R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R(\u00105\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003040\u00128\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010\u0018R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u0010\u0018R\u0014\u00109\u001a\u0002008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00102R\u001c\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030:8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m122960d2 = {"Lta/s;", "", "", "", Element.JSON_PROPERTY_KEY, "Lcom/apollographql/apollo/cache/normalized/api/RecordValue;", "fields", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "mutationId", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/UUID;)V", "", "date", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/UUID;Ljava/util/Map;)V", "newRecord", "newDate", "Lkotlin/Pair;", "", "q", "(Lta/s;Ljava/lang/Long;)Lkotlin/Pair;", "p", "(Lta/s;)Lkotlin/Pair;", "b", "()Ljava/util/Set;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "value", "containsValue", "(Ljava/lang/Object;)Z", "d", "(Ljava/lang/String;)Ljava/lang/Object;", "isEmpty", "()Z", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "e", "Ljava/util/Map;", PhoneLaunchActivity.TAG, "()Ljava/util/Map;", "Ljava/util/UUID;", "j", "()Ljava/util/UUID;", "getDate", "getDate$annotations", "()V", "", "n", "()I", "sizeInBytes", "", "entries", "h", C20312i.a.f69511n, "k", "size", "", "o", "()Ljava/util/Collection;", "values", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta.s */
/* loaded from: classes12.dex */
public final class C71954s implements Map<String, Object>, KMappedMarker {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> fields;

    /* renamed from: f, reason: from kotlin metadata */
    public final UUID mutationId;

    /* renamed from: g, reason: from kotlin metadata */
    public Map<String, Long> date;

    /* compiled from: Record.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lta/s$a;", "", "<init>", "()V", "Lta/s;", "record1", "record2", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lta/s;Lta/s;)Ljava/util/Set;", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ta.s$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m224583a(@NotNull C71954s record1, @NotNull C71954s record2) {
            Intrinsics.checkNotNullParameter(record1, "record1");
            Intrinsics.checkNotNullParameter(record2, "record2");
            if (!Intrinsics.m123810e(record1.getKey(), record2.getKey())) {
                throw new IllegalStateException(("Cannot compute changed keys on record with different keys: '" + record1.getKey() + "' - '" + record2.getKey() + '\'').toString());
            }
            Set<String> setKeySet = record1.m224574f().keySet();
            Set<String> setKeySet2 = record2.m224574f().keySet();
            Set setA0 = CollectionsKt.m123296A0(setKeySet, setKeySet2);
            Set setM123637m = C41082y.m123637m(C41082y.m123635k(setKeySet, setA0), C41082y.m123635k(setKeySet2, setA0));
            ArrayList arrayList = new ArrayList();
            for (Object obj : setA0) {
                String str = (String) obj;
                if (!Intrinsics.m123810e(record1.m224574f().get(str), record2.m224574f().get(str))) {
                    arrayList.add(obj);
                }
            }
            Set setM123637m2 = C41082y.m123637m(setM123637m, arrayList);
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(setM123637m2, 10));
            Iterator it = setM123637m2.iterator();
            while (it.hasNext()) {
                arrayList2.add(record1.getKey() + '.' + ((String) it.next()));
            }
            return CollectionsKt.m123362v1(arrayList2);
        }

        public Companion() {
        }
    }

    public C71954s(@NotNull String key, @NotNull Map<String, ? extends Object> fields, UUID uuid) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.key = key;
        this.fields = fields;
        this.mutationId = uuid;
    }

    /* renamed from: a */
    public boolean m224570a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.fields.containsKey(key);
    }

    @NotNull
    /* renamed from: b */
    public final Set<String> m224571b() {
        Set<String> setKeySet = this.fields.keySet();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(this.key + '.' + ((String) it.next()));
        }
        return CollectionsKt.m123362v1(arrayList);
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object compute(String str, BiFunction<? super String, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object computeIfAbsent(String str, Function<? super String, ? extends Object> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object computeIfPresent(String str, BiFunction<? super String, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return m224570a((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return this.fields.containsValue(value);
    }

    /* renamed from: d */
    public Object m224572d(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.fields.get(key);
    }

    @NotNull
    /* renamed from: e */
    public Set<Map.Entry<String, Object>> m224573e() {
        return this.fields.entrySet();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return m224573e();
    }

    @NotNull
    /* renamed from: f */
    public final Map<String, Object> m224574f() {
        return this.fields;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Override // java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof String) {
            return m224572d((String) obj);
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public Set<String> m224576h() {
        return this.fields.keySet();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.fields.isEmpty();
    }

    /* renamed from: j, reason: from getter */
    public final UUID getMutationId() {
        return this.mutationId;
    }

    /* renamed from: k */
    public int m224578k() {
        return this.fields.size();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return m224576h();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object merge(String str, Object obj, BiFunction<? super Object, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: n */
    public final int m224579n() {
        Map<String, Long> map = this.date;
        return C75309g.m236159a(this) + (map != null ? map.size() * 8 : 0);
    }

    @NotNull
    /* renamed from: o */
    public Collection<Object> m224580o() {
        return this.fields.values();
    }

    @NotNull
    /* renamed from: p */
    public final Pair<C71954s, Set<String>> m224581p(@NotNull C71954s newRecord) {
        Intrinsics.checkNotNullParameter(newRecord, "newRecord");
        return m224582q(newRecord, null);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(String str, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object putIfAbsent(String str, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    /* renamed from: q */
    public final Pair<C71954s, Set<String>> m224582q(@NotNull C71954s newRecord, Long newDate) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(newRecord, "newRecord");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Map mapM123589B = C41077t.m123589B(this.fields);
        Map<String, Long> map = this.date;
        if (map == null || (linkedHashMap = C41077t.m123589B(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        for (Map.Entry<String, Object> entry : newRecord.fields.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            boolean zContainsKey = this.fields.containsKey(key);
            Object obj = this.fields.get(key);
            if (!zContainsKey || !Intrinsics.m123810e(obj, value)) {
                mapM123589B.put(key, value);
                linkedHashSet.add(this.key + '.' + key);
            }
            if (newDate != null) {
                linkedHashMap.put(key, newDate);
            }
        }
        return TuplesKt.m122991a(new C71954s(this.key, mapM123589B, newRecord.mutationId, linkedHashMap), linkedHashSet);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object replace(String str, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super Object, ? extends Object> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m224578k();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return m224580o();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ boolean replace(String str, Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* synthetic */ C71954s(String str, Map map, UUID uuid, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, (i14 & 4) != 0 ? null : uuid);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C71954s(@NotNull String key, @NotNull Map<String, ? extends Object> fields, UUID uuid, @NotNull Map<String, Long> date) {
        this(key, fields, uuid);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
    }
}
