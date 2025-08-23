package ua;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LruCache.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u001bB=\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012,\b\u0002\u0010\b\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u00040\u0006j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0014J-\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\u000f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u000f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R8\u0010\b\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u00040\u0006j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"RH\u0010&\u001a6\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a0#j\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R$\u0010(\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010'R$\u0010)\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!¨\u0006+"}, m122960d2 = {"Lua/d;", "Key", "Value", "", "", "maxSize", "Lkotlin/Function2;", "Lcom/apollographql/apollo/cache/normalized/api/internal/Weigher;", "weigher", "<init>", "(ILkotlin/jvm/functions/Function2;)V", Element.JSON_PROPERTY_KEY, "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "", "h", "(Ljava/lang/Object;Ljava/lang/Object;)V", PhoneLaunchActivity.TAG, "b", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "g", "i", "Lua/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Lua/d$a;", "node", "e", "(Lua/d$a;)V", "j", "I", "Lkotlin/jvm/functions/Function2;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "cache", "Lua/d$a;", "headNode", "tailNode", "size", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua.d */
/* loaded from: classes12.dex */
public final class C75306d<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int maxSize;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<Key, Value, Integer> weigher;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<Key, a<Key, Value>> cache;

    /* renamed from: d, reason: from kotlin metadata */
    public a<Key, Value> headNode;

    /* renamed from: e, reason: from kotlin metadata */
    public a<Key, Value> tailNode;

    /* renamed from: f, reason: from kotlin metadata */
    public int size;

    /* compiled from: LruCache.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003BG\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0000\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\tR$\u0010\u0004\u001a\u0004\u0018\u00018\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00018\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014\"\u0004\b\u0015\u0010\u0016R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lua/d$a;", "Key", "Value", "", Element.JSON_PROPERTY_KEY, "value", "next", "prev", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Lua/d$a;Lua/d$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "b", "d", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lua/d$a;", "()Lua/d$a;", PhoneLaunchActivity.TAG, "(Lua/d$a;)V", "g", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ua.d$a */
    public static final class a<Key, Value> {

        /* renamed from: a, reason: from kotlin metadata */
        public Key key;

        /* renamed from: b, reason: from kotlin metadata */
        public Value value;

        /* renamed from: c, reason: from kotlin metadata */
        public a<Key, Value> next;

        /* renamed from: d, reason: from kotlin metadata */
        public a<Key, Value> prev;

        public a(Key key, Value value, a<Key, Value> aVar, a<Key, Value> aVar2) {
            this.key = key;
            this.value = value;
            this.next = aVar;
            this.prev = aVar2;
        }

        /* renamed from: a */
        public final Key m236135a() {
            return this.key;
        }

        /* renamed from: b */
        public final a<Key, Value> m236136b() {
            return this.next;
        }

        /* renamed from: c */
        public final a<Key, Value> m236137c() {
            return this.prev;
        }

        /* renamed from: d */
        public final Value m236138d() {
            return this.value;
        }

        /* renamed from: e */
        public final void m236139e(Key key) {
            this.key = key;
        }

        /* renamed from: f */
        public final void m236140f(a<Key, Value> aVar) {
            this.next = aVar;
        }

        /* renamed from: g */
        public final void m236141g(a<Key, Value> aVar) {
            this.prev = aVar;
        }

        /* renamed from: h */
        public final void m236142h(Value value) {
            this.value = value;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C75306d(int i14, @NotNull Function2<? super Key, ? super Value, Integer> weigher) {
        Intrinsics.checkNotNullParameter(weigher, "weigher");
        this.maxSize = i14;
        this.weigher = weigher;
        this.cache = new LinkedHashMap<>(0, 0.75f);
    }

    /* renamed from: a */
    public final a<Key, Value> m236125a(Key key, Value value) {
        a<Key, Value> aVar = new a<>(key, value, this.headNode, null);
        this.headNode = aVar;
        if (aVar.m236136b() == null) {
            this.tailNode = this.headNode;
        } else {
            a<Key, Value> aVarM236136b = aVar.m236136b();
            if (aVarM236136b != null) {
                aVarM236136b.m236141g(this.headNode);
            }
        }
        this.size += this.weigher.invoke(key, value).intValue();
        return aVar;
    }

    /* renamed from: b */
    public final void m236126b() {
        this.cache.clear();
        this.headNode = null;
        this.tailNode = null;
        this.size = 0;
    }

    @NotNull
    /* renamed from: c */
    public final Map<Key, Value> m236127c() {
        LinkedHashMap<Key, a<Key, Value>> linkedHashMap = this.cache;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        Iterator<T> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap2.put(entry.getKey(), ((a) entry.getValue()).m236138d());
        }
        return linkedHashMap2;
    }

    /* renamed from: d */
    public final Value m236128d(Key key) {
        a<Key, Value> aVar = this.cache.get(key);
        if (aVar != null) {
            m236129e(aVar);
        }
        if (aVar != null) {
            return aVar.m236138d();
        }
        return null;
    }

    /* renamed from: e */
    public final void m236129e(a<Key, Value> node) {
        if (node.m236137c() == null) {
            return;
        }
        a<Key, Value> aVarM236137c = node.m236137c();
        if (aVarM236137c != null) {
            aVarM236137c.m236140f(node.m236136b());
        }
        if (node.m236136b() == null) {
            this.tailNode = node.m236137c();
        } else {
            a<Key, Value> aVarM236136b = node.m236136b();
            if (aVarM236136b != null) {
                aVarM236136b.m236141g(node.m236137c());
            }
        }
        node.m236140f(this.headNode);
        node.m236141g(null);
        a<Key, Value> aVar = this.headNode;
        if (aVar != null) {
            aVar.m236141g(node);
        }
        this.headNode = node;
    }

    /* renamed from: f */
    public final Value m236130f(Key key) {
        return m236131g(key);
    }

    /* renamed from: g */
    public final Value m236131g(Key key) {
        a<Key, Value> aVarRemove = this.cache.remove(key);
        Value valueM236138d = aVarRemove != null ? aVarRemove.m236138d() : null;
        if (aVarRemove != null) {
            m236134j(aVarRemove);
        }
        return valueM236138d;
    }

    /* renamed from: h */
    public final void m236132h(Key key, Value value) {
        a<Key, Value> aVar = this.cache.get(key);
        if (aVar == null) {
            this.cache.put(key, m236125a(key, value));
        } else {
            aVar.m236142h(value);
            m236129e(aVar);
        }
        m236133i();
    }

    /* renamed from: i */
    public final void m236133i() {
        a<Key, Value> aVar = this.tailNode;
        while (aVar != null && this.size > this.maxSize) {
            LinkedHashMap<Key, a<Key, Value>> linkedHashMap = this.cache;
            TypeIntrinsics.m123875d(linkedHashMap).remove(aVar.m236135a());
            m236134j(aVar);
            aVar = this.tailNode;
        }
    }

    /* renamed from: j */
    public final void m236134j(a<Key, Value> node) {
        if (node.m236137c() == null) {
            this.headNode = node.m236136b();
        } else {
            a<Key, Value> aVarM236137c = node.m236137c();
            if (aVarM236137c != null) {
                aVarM236137c.m236140f(node.m236136b());
            }
        }
        if (node.m236136b() == null) {
            this.tailNode = node.m236137c();
        } else {
            a<Key, Value> aVarM236136b = node.m236136b();
            if (aVarM236136b != null) {
                aVarM236136b.m236141g(node.m236137c());
            }
        }
        int i14 = this.size;
        Function2<Key, Value, Integer> function2 = this.weigher;
        Key keyM236135a = node.m236135a();
        Intrinsics.m123812g(keyM236135a);
        this.size = i14 - function2.invoke(keyM236135a, node.m236138d()).intValue();
        node.m236139e(null);
        node.m236142h(null);
        node.m236140f(null);
        node.m236141g(null);
    }
}
