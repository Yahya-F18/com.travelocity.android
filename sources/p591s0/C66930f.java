package p591s0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61734f;
import p627u0.C74602e;
import p627u0.DeltaCounter;

/* compiled from: PersistentHashMapBuilder.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0014\u0010\u0015\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR*\u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*\"\u0004\b+\u0010,R$\u00103\u001a\u0004\u0018\u00018\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b.\u00102R\"\u00109\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00105\u001a\u0004\b6\u00107\"\u0004\b(\u00108R*\u0010=\u001a\u0002042\u0006\u0010\u0011\u001a\u0002048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00108R&\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010AR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, m122960d2 = {"Ls0/f;", "K", "V", "Lq0/f$a;", "Lkotlin/collections/AbstractMutableMap;", "Ls0/d;", "map", "<init>", "(Ls0/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls0/d;", Element.JSON_PROPERTY_KEY, "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", UrlParamsAndKeys.originKey, "", "putAll", "(Ljava/util/Map;)V", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "clear", "()V", "d", "Ls0/d;", "Lu0/e;", "<set-?>", "e", "Lu0/e;", "()Lu0/e;", "h", "(Lu0/e;)V", "ownership", "Ls0/t;", PhoneLaunchActivity.TAG, "Ls0/t;", "()Ls0/t;", "setNode$runtime_release", "(Ls0/t;)V", "node", "g", "Ljava/lang/Object;", "getOperationResult$runtime_release", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "operationResult", "", "I", "b", "()I", "(I)V", "modCount", "i", "getSize", "j", "size", "", "", "getEntries", "()Ljava/util/Set;", "entries", "getKeys", C20312i.a.f69511n, "", "getValues", "()Ljava/util/Collection;", "values", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.f */
/* loaded from: classes.dex */
public class C66930f<K, V> extends AbstractMutableMap<K, V> implements InterfaceC61734f.a<K, V> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C66928d<K, V> map;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C74602e ownership = new C74602e();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C66944t<K, V> node;

    /* renamed from: g, reason: from kotlin metadata */
    public V operationResult;

    /* renamed from: h, reason: from kotlin metadata */
    public int modCount;

    /* renamed from: i, reason: from kotlin metadata */
    public int size;

    public C66930f(@NotNull C66928d<K, V> c66928d) {
        this.map = c66928d;
        this.node = this.map.m209775s();
        this.size = this.map.size();
    }

    @Override // p523q0.InterfaceC61734f.a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C66928d<K, V> build2() {
        C66928d<K, V> c66928d;
        if (this.node == this.map.m209775s()) {
            c66928d = this.map;
        } else {
            this.ownership = new C74602e();
            c66928d = new C66928d<>(this.node, size());
        }
        this.map = c66928d;
        return c66928d;
    }

    /* renamed from: b, reason: from getter */
    public final int getModCount() {
        return this.modCount;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        C66944t<K, V> c66944tM209851a = C66944t.INSTANCE.m209851a();
        Intrinsics.m123813h(c66944tM209851a, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.node = c66944tM209851a;
        m209793j(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(K key) {
        return this.node.m209835k(key != null ? key.hashCode() : 0, key, 0);
    }

    @NotNull
    /* renamed from: d */
    public final C66944t<K, V> m209788d() {
        return this.node;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C74602e getOwnership() {
        return this.ownership;
    }

    /* renamed from: f */
    public final void m209790f(int i14) {
        this.modCount = i14;
    }

    /* renamed from: g */
    public final void m209791g(V v14) {
        this.operationResult = v14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(K key) {
        return this.node.m209839o(key != null ? key.hashCode() : 0, key, 0);
    }

    @Override // kotlin.collections.AbstractMutableMap
    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        return new C66932h(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    @NotNull
    public Set<K> getKeys() {
        return new C66934j(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractMutableMap
    @NotNull
    public Collection<V> getValues() {
        return new C66936l(this);
    }

    /* renamed from: h */
    public final void m209792h(@NotNull C74602e c74602e) {
        this.ownership = c74602e;
    }

    /* renamed from: j */
    public void m209793j(int i14) {
        this.size = i14;
        this.modCount++;
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        this.operationResult = null;
        this.node = this.node.m209806D(key != null ? key.hashCode() : 0, key, value, 0, this);
        return this.operationResult;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        C66928d<K, V> c66928dBuild = from instanceof C66928d ? (C66928d) from : null;
        if (c66928dBuild == null) {
            C66930f c66930f = from instanceof C66930f ? (C66930f) from : null;
            c66928dBuild = c66930f != null ? c66930f.build2() : null;
        }
        if (c66928dBuild == null) {
            super.putAll(from);
            return;
        }
        DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
        int size = size();
        C66944t<K, V> c66944t = this.node;
        C66944t<K, V> c66944tM209775s = c66928dBuild.m209775s();
        Intrinsics.m123813h(c66944tM209775s, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.node = c66944t.m209807E(c66944tM209775s, 0, deltaCounter, this);
        int size2 = (c66928dBuild.size() + size) - deltaCounter.getCount();
        if (size != size2) {
            m209793j(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(K key) {
        this.operationResult = null;
        C66944t c66944tM209809G = this.node.m209809G(key != null ? key.hashCode() : 0, key, 0, this);
        if (c66944tM209809G == null) {
            c66944tM209809G = C66944t.INSTANCE.m209851a();
            Intrinsics.m123813h(c66944tM209809G, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.node = c66944tM209809G;
        return this.operationResult;
    }

    @Override // java.util.Map
    public final boolean remove(Object key, Object value) {
        int size = size();
        C66944t c66944tM209810H = this.node.m209810H(key != null ? key.hashCode() : 0, key, value, 0, this);
        if (c66944tM209810H == null) {
            c66944tM209810H = C66944t.INSTANCE.m209851a();
            Intrinsics.m123813h(c66944tM209810H, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.node = c66944tM209810H;
        return size != size();
    }
}
