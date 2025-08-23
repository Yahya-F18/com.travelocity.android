package p590s;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p590s.InterfaceC66917d;

/* compiled from: OptionsBundle.java */
/* renamed from: s.i */
/* loaded from: classes.dex */
public class C66922i implements InterfaceC66917d {

    /* renamed from: d */
    public static final Comparator<InterfaceC66917d.a<?>> f267918d;

    /* renamed from: e */
    public static final C66922i f267919e;

    /* renamed from: c */
    public final TreeMap<InterfaceC66917d.a<?>, Map<InterfaceC66917d.b, Object>> f267920c;

    static {
        Comparator<InterfaceC66917d.a<?>> comparator = new Comparator() { // from class: s.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((InterfaceC66917d.a) obj).mo209749c().compareTo(((InterfaceC66917d.a) obj2).mo209749c());
            }
        };
        f267918d = comparator;
        f267919e = new C66922i(new TreeMap(comparator));
    }

    public C66922i(TreeMap<InterfaceC66917d.a<?>, Map<InterfaceC66917d.b, Object>> treeMap) {
        this.f267920c = treeMap;
    }

    @NonNull
    /* renamed from: i */
    public static C66922i m209764i(@NonNull InterfaceC66917d interfaceC66917d) {
        if (C66922i.class.equals(interfaceC66917d.getClass())) {
            return (C66922i) interfaceC66917d;
        }
        TreeMap treeMap = new TreeMap(f267918d);
        for (InterfaceC66917d.a<?> aVar : interfaceC66917d.mo209754b()) {
            Set<InterfaceC66917d.b> setMo209753a = interfaceC66917d.mo209753a(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (InterfaceC66917d.b bVar : setMo209753a) {
                arrayMap.put(bVar, interfaceC66917d.mo209755c(aVar, bVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new C66922i(treeMap);
    }

    @Override // p590s.InterfaceC66917d
    @NonNull
    /* renamed from: a */
    public Set<InterfaceC66917d.b> mo209753a(@NonNull InterfaceC66917d.a<?> aVar) {
        Map<InterfaceC66917d.b, Object> map = this.f267920c.get(aVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // p590s.InterfaceC66917d
    @NonNull
    /* renamed from: b */
    public Set<InterfaceC66917d.a<?>> mo209754b() {
        return Collections.unmodifiableSet(this.f267920c.keySet());
    }

    @Override // p590s.InterfaceC66917d
    /* renamed from: c */
    public <ValueT> ValueT mo209755c(@NonNull InterfaceC66917d.a<ValueT> aVar, @NonNull InterfaceC66917d.b bVar) {
        Map<InterfaceC66917d.b, Object> map = this.f267920c.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(bVar)) {
            return (ValueT) map.get(bVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + bVar);
    }

    @Override // p590s.InterfaceC66917d
    /* renamed from: d */
    public <ValueT> ValueT mo209756d(@NonNull InterfaceC66917d.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) m209765j(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    /* renamed from: j */
    public <ValueT> ValueT m209765j(@NonNull InterfaceC66917d.a<ValueT> aVar) {
        Map<InterfaceC66917d.b, Object> map = this.f267920c.get(aVar);
        if (map != null) {
            return (ValueT) map.get((InterfaceC66917d.b) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}
