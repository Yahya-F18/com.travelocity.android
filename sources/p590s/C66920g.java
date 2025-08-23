package p590s;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import p590s.InterfaceC66917d;

/* compiled from: MutableOptionsBundle.java */
/* renamed from: s.g */
/* loaded from: classes.dex */
public final class C66920g extends C66922i implements InterfaceC66919f {

    /* renamed from: f */
    @NonNull
    public static final InterfaceC66917d.b f267917f = InterfaceC66917d.b.OPTIONAL;

    public C66920g(TreeMap<InterfaceC66917d.a<?>, Map<InterfaceC66917d.b, Object>> treeMap) {
        super(treeMap);
    }

    @NonNull
    /* renamed from: k */
    public static C66920g m209761k() {
        return new C66920g(new TreeMap(C66922i.f267918d));
    }

    @Override // p590s.InterfaceC66919f
    /* renamed from: g */
    public <ValueT> void mo209760g(@NonNull InterfaceC66917d.a<ValueT> aVar, ValueT valuet) {
        m209762l(aVar, f267917f, valuet);
    }

    /* renamed from: l */
    public <ValueT> void m209762l(@NonNull InterfaceC66917d.a<ValueT> aVar, @NonNull InterfaceC66917d.b bVar, ValueT valuet) {
        Map<InterfaceC66917d.b, Object> map = this.f267920c.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f267920c.put(aVar, arrayMap);
            arrayMap.put(bVar, valuet);
            return;
        }
        InterfaceC66917d.b bVar2 = (InterfaceC66917d.b) Collections.min(map.keySet());
        if (Objects.equals(map.get(bVar2), valuet) || !InterfaceC66917d.m209752f(bVar2, bVar)) {
            map.put(bVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.mo209749c() + ", existing value (" + bVar2 + ")=" + map.get(bVar2) + ", conflicting (" + bVar + ")=" + valuet);
    }
}
