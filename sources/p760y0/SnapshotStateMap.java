package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;
import p523q0.C61729a;
import p523q0.InterfaceC61734f;

/* compiled from: SnapshotStateMap.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\b\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001+B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0006J!\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\t2\u0014\u0010\u001c\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\b\u001a\u00028\u0001H\u0000¢\u0006\u0004\b \u0010\u000fR$\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R,\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u00100\u001a\b\u0012\u0004\u0012\u00028\u00000'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,R \u00105\u001a\b\u0012\u0004\u0012\u00028\u0001018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0014\u00108\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u00107R\u0014\u00109\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u00107R&\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:8@X\u0080\u0004¢\u0006\f\u0012\u0004\b<\u0010\u0006\u001a\u0004\b)\u0010;¨\u0006>"}, m122960d2 = {"Ly0/x;", "K", "V", "Ly0/g0;", "", "<init>", "()V", "Ly0/i0;", "value", "", "prependStateRecord", "(Ly0/i0;)V", Element.JSON_PROPERTY_KEY, "", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "", "toString", "()Ljava/lang/String;", "clear", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", UrlParamsAndKeys.originKey, "putAll", "(Ljava/util/Map;)V", "remove", "h", "<set-?>", "d", "Ly0/i0;", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", "", "", "e", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "entries", PhoneLaunchActivity.TAG, "b", C20312i.a.f69511n, "", "g", "Ljava/util/Collection;", "()Ljava/util/Collection;", "values", "", "()I", "size", "modification", "Ly0/x$a;", "()Ly0/x$a;", "getReadable$runtime_release$annotations", "readable", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.x, reason: from toString */
/* loaded from: classes.dex */
public final class SnapshotStateMap<K, V> implements InterfaceC84447g0, Map<K, V>, KMutableMap {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC84451i0 firstStateRecord;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<Map.Entry<K, V>> entries;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<K> keys;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Collection<V> values;

    /* compiled from: SnapshotStateMap.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007R\"\u0010\u0018\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ly0/x$a;", "K", "V", "Ly0/i0;", "Lq0/f;", "map", "<init>", "(Lq0/f;)V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "Lq0/f;", "i", "()Lq0/f;", "k", "", "I", "j", "()I", "l", "(I)V", "modification", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y0.x$a */
    public static final class a<K, V> extends AbstractC84451i0 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public InterfaceC61734f<K, ? extends V> map;

        /* renamed from: d, reason: from kotlin metadata */
        public int modification;

        public a(@NotNull InterfaceC61734f<K, ? extends V> interfaceC61734f) {
            this.map = interfaceC61734f;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            a aVar = (a) value;
            synchronized (C84470y.f348093a) {
                this.map = aVar.map;
                this.modification = aVar.modification;
                Unit unit = Unit.f159932a;
            }
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new a(this.map);
        }

        @NotNull
        /* renamed from: i */
        public final InterfaceC61734f<K, V> m265920i() {
            return this.map;
        }

        /* renamed from: j, reason: from getter */
        public final int getModification() {
            return this.modification;
        }

        /* renamed from: k */
        public final void m265922k(@NotNull InterfaceC61734f<K, ? extends V> interfaceC61734f) {
            this.map = interfaceC61734f;
        }

        /* renamed from: l */
        public final void m265923l(int i14) {
            this.modification = i14;
        }
    }

    public SnapshotStateMap() {
        InterfaceC61734f interfaceC61734fM192527a = C61729a.m192527a();
        a aVar = new a(interfaceC61734fM192527a);
        if (AbstractC84454k.INSTANCE.m265769e()) {
            a aVar2 = new a(interfaceC61734fM192527a);
            aVar2.m265743h(1);
            aVar.m265742g(aVar2);
        }
        this.firstStateRecord = aVar;
        this.entries = new C84462q(this);
        this.keys = new C84463r(this);
        this.values = new C84465t(this);
    }

    @NotNull
    /* renamed from: a */
    public Set<Map.Entry<K, V>> m265913a() {
        return this.entries;
    }

    @NotNull
    /* renamed from: b */
    public Set<K> m265914b() {
        return this.keys;
    }

    @Override // java.util.Map
    public void clear() {
        AbstractC84454k abstractC84454kM265767c;
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) C84461p.m265818F((a) firstStateRecord);
        aVar.m265920i();
        InterfaceC61734f<K, V> interfaceC61734fM192527a = C61729a.m192527a();
        if (interfaceC61734fM192527a != aVar.m265920i()) {
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84470y.f348093a) {
                    aVar3.m265922k(interfaceC61734fM192527a);
                    aVar3.m265923l(aVar3.getModification() + 1);
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return m265916e().m265920i().containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return m265916e().m265920i().containsValue(value);
    }

    /* renamed from: d */
    public final int m265915d() {
        return m265916e().getModification();
    }

    @NotNull
    /* renamed from: e */
    public final a<K, V> m265916e() {
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (a) C84461p.m265836X((a) firstStateRecord, this);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m265913a();
    }

    /* renamed from: f */
    public int m265917f() {
        return m265916e().m265920i().size();
    }

    @NotNull
    /* renamed from: g */
    public Collection<V> m265918g() {
        return this.values;
    }

    @Override // java.util.Map
    public V get(Object key) {
        return m265916e().m265920i().get(key);
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.firstStateRecord;
    }

    /* renamed from: h */
    public final boolean m265919h(V value) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((Map.Entry) next).getValue(), value)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return m265916e().m265920i().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m265914b();
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.firstStateRecord = (a) value;
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        InterfaceC61734f<K, V> interfaceC61734fM265920i;
        int modification;
        V vPut;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        do {
            synchronized (C84470y.f348093a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                interfaceC61734fM265920i = aVar.m265920i();
                modification = aVar.getModification();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61734fM265920i);
            InterfaceC61734f.a<K, V> aVarBuilder = interfaceC61734fM265920i.builder();
            vPut = aVarBuilder.put(key, value);
            InterfaceC61734f<K, V> interfaceC61734fBuild = aVarBuilder.build();
            if (Intrinsics.m123810e(interfaceC61734fBuild, interfaceC61734fM265920i)) {
                break;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84470y.f348093a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265922k(interfaceC61734fBuild);
                        z14 = true;
                        aVar3.m265923l(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return vPut;
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        InterfaceC61734f<K, V> interfaceC61734fM265920i;
        int modification;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        do {
            synchronized (C84470y.f348093a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                interfaceC61734fM265920i = aVar.m265920i();
                modification = aVar.getModification();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61734fM265920i);
            InterfaceC61734f.a<K, V> aVarBuilder = interfaceC61734fM265920i.builder();
            aVarBuilder.putAll(from);
            InterfaceC61734f<K, V> interfaceC61734fBuild = aVarBuilder.build();
            if (Intrinsics.m123810e(interfaceC61734fBuild, interfaceC61734fM265920i)) {
                return;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84470y.f348093a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265922k(interfaceC61734fBuild);
                        z14 = true;
                        aVar3.m265923l(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
    }

    @Override // java.util.Map
    public V remove(Object key) {
        InterfaceC61734f<K, V> interfaceC61734fM265920i;
        int modification;
        V vRemove;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        do {
            synchronized (C84470y.f348093a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                interfaceC61734fM265920i = aVar.m265920i();
                modification = aVar.getModification();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61734fM265920i);
            InterfaceC61734f.a<K, V> aVarBuilder = interfaceC61734fM265920i.builder();
            vRemove = aVarBuilder.remove(key);
            InterfaceC61734f<K, V> interfaceC61734fBuild = aVarBuilder.build();
            if (Intrinsics.m123810e(interfaceC61734fBuild, interfaceC61734fM265920i)) {
                break;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84470y.f348093a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265922k(interfaceC61734fBuild);
                        z14 = true;
                        aVar3.m265923l(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return vRemove;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m265917f();
    }

    @NotNull
    public String toString() {
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((a) C84461p.m265818F((a) firstStateRecord)).m265920i() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m265918g();
    }
}
