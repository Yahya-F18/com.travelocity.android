package p760y0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotStateMap.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004B5\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ly0/c0;", "K", "V", "Ly0/d0;", "", "", "Ly0/x;", "map", "", "", "iterator", "<init>", "(Ly0/x;Ljava/util/Iterator;)V", "j", "()Ljava/util/Map$Entry;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.c0 */
/* loaded from: classes.dex */
public final class C84439c0<K, V> extends AbstractC84441d0<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {

    /* compiled from: SnapshotStateMap.kt */
    @Metadata(m122959d1 = {"\u0000\r\n\u0000\n\u0002\u0010'\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000e\u001a\u00028\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"y0/c0$a", "", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "e", "getValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "value", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y0.c0$a */
    public static final class a implements Map.Entry<K, V>, KMutableMap.Entry {

        /* renamed from: d, reason: from kotlin metadata */
        public final K key;

        /* renamed from: e, reason: from kotlin metadata */
        public V value;

        /* renamed from: f */
        public final /* synthetic */ C84439c0<K, V> f347998f;

        public a(C84439c0<K, V> c84439c0) {
            this.f347998f = c84439c0;
            Map.Entry<K, V> entryM265730f = c84439c0.m265730f();
            Intrinsics.m123812g(entryM265730f);
            this.key = entryM265730f.getKey();
            Map.Entry<K, V> entryM265730f2 = c84439c0.m265730f();
            Intrinsics.m123812g(entryM265730f2);
            this.value = entryM265730f2.getValue();
        }

        /* renamed from: a */
        public void m265725a(V v14) {
            this.value = v14;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Map.Entry
        public V setValue(V newValue) {
            C84439c0<K, V> c84439c0 = this.f347998f;
            if (c84439c0.m265731g().m265915d() != c84439c0.modification) {
                throw new ConcurrentModificationException();
            }
            V v14 = (V) getValue();
            c84439c0.m265731g().put(getKey(), newValue);
            m265725a(newValue);
            return v14;
        }
    }

    public C84439c0(@NotNull SnapshotStateMap<K, V> snapshotStateMap, @NotNull Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(snapshotStateMap, it);
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> next() {
        m265729e();
        if (m265730f() != null) {
            return new a(this);
        }
        throw new IllegalStateException();
    }
}
