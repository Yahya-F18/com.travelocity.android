package pj3;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: AnnotatedMethodMap.java */
/* renamed from: pj3.m */
/* loaded from: classes10.dex */
public final class C60355m implements Iterable<C60353k> {

    /* renamed from: d */
    public Map<C60368z, C60353k> f240033d;

    public C60355m() {
    }

    /* renamed from: b */
    public C60353k m188521b(String str, Class<?>[] clsArr) {
        Map<C60368z, C60353k> map = this.f240033d;
        if (map == null) {
            return null;
        }
        return map.get(new C60368z(str, clsArr));
    }

    @Override // java.lang.Iterable
    public Iterator<C60353k> iterator() {
        Map<C60368z, C60353k> map = this.f240033d;
        return map == null ? Collections.emptyIterator() : map.values().iterator();
    }

    public C60355m(Map<C60368z, C60353k> map) {
        this.f240033d = map;
    }
}
