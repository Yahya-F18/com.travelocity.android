package p760y0;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61732d;
import p523q0.InterfaceC61734f;
import p760y0.SnapshotStateMap;

/* compiled from: SnapshotStateMap.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u00142\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u00020\u00142\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J$\u0010\u001a\u001a\u00020\u00142\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Ly0/q;", "K", "V", "Ly0/s;", "", "Ly0/x;", "map", "<init>", "(Ly0/x;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "k", "(Ljava/util/Map$Entry;)Ljava/lang/Void;", "", "elements", "n", "(Ljava/util/Collection;)Ljava/lang/Void;", "", "iterator", "()Ljava/util/Iterator;", "", "p", "(Ljava/util/Map$Entry;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "o", "containsAll", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.q */
/* loaded from: classes.dex */
public final class C84462q<K, V> extends AbstractC84464s<K, V, Map.Entry<K, V>> {
    public C84462q(@NotNull SnapshotStateMap<K, V> c84469x) {
        super(c84469x);
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) m265878k((Map.Entry) obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) m265879n(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (TypeIntrinsics.m123887p(obj)) {
            return m265880o((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Collection<? extends Object> collection = elements;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<Map.Entry<K, V>> iterator() {
        return new C84439c0(m265885b(), ((InterfaceC61732d) m265885b().m265916e().m265920i().entrySet()).iterator());
    }

    @NotNull
    /* renamed from: k */
    public Void m265878k(@NotNull Map.Entry<K, V> element) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: n */
    public Void m265879n(@NotNull Collection<? extends Map.Entry<K, V>> elements) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    /* renamed from: o */
    public boolean m265880o(@NotNull Map.Entry<K, V> element) {
        return Intrinsics.m123810e(m265885b().get(element.getKey()), element.getValue());
    }

    /* renamed from: p */
    public boolean m265881p(@NotNull Map.Entry<K, V> element) {
        return m265885b().remove(element.getKey()) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (TypeIntrinsics.m123887p(obj)) {
            return m265881p((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Iterator<? extends Object> it = elements.iterator();
        while (true) {
            boolean z14 = false;
            while (it.hasNext()) {
                if (m265885b().remove(((Map.Entry) it.next()).getKey()) != null || z14) {
                    z14 = true;
                }
            }
            return z14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        InterfaceC61734f<K, V> interfaceC61734fM265920i;
        int iM265921j;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        Collection<? extends Object> collection = elements;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(collection, 10)), 16));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairM122991a = TuplesKt.m122991a(entry.getKey(), entry.getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        SnapshotStateMap<K, V> c84469xM265885b = m265885b();
        boolean z15 = false;
        do {
            synchronized (C84470y.f348093a) {
                AbstractC84451i0 firstStateRecord = c84469xM265885b.getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                SnapshotStateMap.a aVar = (SnapshotStateMap.a) C84461p.m265818F((SnapshotStateMap.a) firstStateRecord);
                interfaceC61734fM265920i = aVar.m265920i();
                iM265921j = aVar.getModification();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61734fM265920i);
            InterfaceC61734f.a<K, V> aVarBuilder = interfaceC61734fM265920i.builder2();
            Iterator<Map.Entry<K, V>> it4 = c84469xM265885b.entrySet().iterator();
            while (true) {
                z14 = true;
                if (!it4.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it4.next();
                if (!linkedHashMap.containsKey(next.getKey()) || !Intrinsics.m123810e(linkedHashMap.get(next.getKey()), next.getValue())) {
                    aVarBuilder.remove(next.getKey());
                    z15 = true;
                }
            }
            Unit unit2 = Unit.f159932a;
            InterfaceC61734f<K, V> interfaceC61734fBuild = aVarBuilder.build2();
            if (Intrinsics.m123810e(interfaceC61734fBuild, interfaceC61734fM265920i)) {
                break;
            }
            AbstractC84451i0 firstStateRecord2 = c84469xM265885b.getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            SnapshotStateMap.a aVar2 = (SnapshotStateMap.a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                SnapshotStateMap.a aVar3 = (SnapshotStateMap.a) C84461p.m265854h0(aVar2, c84469xM265885b, abstractC84454kM265767c);
                synchronized (C84470y.f348093a) {
                    if (aVar3.getModification() == iM265921j) {
                        aVar3.m265922k(interfaceC61734fBuild);
                        aVar3.m265923l(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, c84469xM265885b);
        } while (!z14);
        return z15;
    }
}
