package p760y0;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61732d;
import p523q0.InterfaceC61734f;
import p760y0.SnapshotStateMap;

/* compiled from: SnapshotStateMap.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Ly0/t;", "K", "V", "Ly0/s;", "Ly0/x;", "map", "<init>", "(Ly0/x;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "k", "(Ljava/lang/Object;)Ljava/lang/Void;", "", "elements", "n", "(Ljava/util/Collection;)Ljava/lang/Void;", "Ly0/f0;", "o", "()Ly0/f0;", "", "remove", "(Ljava/lang/Object;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "contains", "containsAll", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.t */
/* loaded from: classes.dex */
public final class C84465t<K, V> extends AbstractC84464s<K, V, V> {
    public C84465t(@NotNull SnapshotStateMap<K, V> c84469x) {
        super(c84469x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) m265887k(obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) m265888n(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object element) {
        return m265885b().containsValue(element);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Collection<? extends Object> collection = elements;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!m265885b().containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: k */
    public Void m265887k(V element) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: n */
    public Void m265888n(@NotNull Collection<? extends V> elements) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @NotNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C84445f0<K, V> iterator() {
        return new C84445f0<>(m265885b(), ((InterfaceC61732d) m265885b().m265916e().m265920i().entrySet()).iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object element) {
        return m265885b().m265919h(element);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        InterfaceC61734f<K, V> interfaceC61734fM265920i;
        int iM265921j;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        Set setV1 = CollectionsKt.m123362v1(elements);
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
            Iterator<Map.Entry<K, V>> it = c84469xM265885b.entrySet().iterator();
            while (true) {
                z14 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it.next();
                if (setV1.contains(next.getValue())) {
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

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        InterfaceC61734f<K, V> interfaceC61734fM265920i;
        int iM265921j;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        Set setV1 = CollectionsKt.m123362v1(elements);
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
            Iterator<Map.Entry<K, V>> it = c84469xM265885b.entrySet().iterator();
            while (true) {
                z14 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it.next();
                if (!setV1.contains(next.getValue())) {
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
