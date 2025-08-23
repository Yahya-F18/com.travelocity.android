package tj3;

import ak3.C1263h;
import ij3.AbstractC34816e;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;
import kj3.AbstractC40607m;
import sj3.AbstractC68907c;
import zj3.C87928o;

/* compiled from: ClassNameIdResolver.java */
/* renamed from: tj3.k */
/* loaded from: classes10.dex */
public class C72730k extends AbstractC72737r {

    /* renamed from: c */
    public final AbstractC68907c f293629c;

    public C72730k(AbstractC34821j abstractC34821j, C87928o c87928o, AbstractC68907c abstractC68907c) {
        super(abstractC34821j, c87928o);
        this.f293629c = abstractC68907c;
    }

    /* renamed from: i */
    public static C72730k m229088i(AbstractC34821j abstractC34821j, AbstractC40607m<?> abstractC40607m, AbstractC68907c abstractC68907c) {
        return new C72730k(abstractC34821j, abstractC40607m.m121984A(), abstractC68907c);
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: a */
    public String mo215304a(Object obj) {
        return m229089g(obj, obj.getClass(), this.f293653a);
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: b */
    public String mo215305b() {
        return "class name used as type id";
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: c */
    public AbstractC34821j mo215306c(AbstractC34816e abstractC34816e, String str) throws IOException {
        return mo229090h(str, abstractC34816e);
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: e */
    public String mo215308e(Object obj, Class<?> cls) {
        return m229089g(obj, cls, this.f293653a);
    }

    /* renamed from: g */
    public String m229089g(Object obj, Class<?> cls, C87928o c87928o) {
        if (C1263h.m3865L(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (name.startsWith("java.util.")) {
            if (obj instanceof EnumSet) {
                return c87928o.m276584A(EnumSet.class, C1263h.m3915u((EnumSet) obj)).mo49470c();
            }
            if (obj instanceof EnumMap) {
                return c87928o.m276588E(EnumMap.class, C1263h.m3914t((EnumMap) obj), Object.class).mo49470c();
            }
        } else if (name.indexOf(36) >= 0 && C1263h.m3858E(cls) != null && C1263h.m3858E(this.f293654b.m104054r()) == null) {
            return this.f293654b.m104054r().getName();
        }
        return name;
    }

    /* renamed from: h */
    public AbstractC34821j mo229090h(String str, AbstractC34816e abstractC34816e) throws IOException, IllegalArgumentException {
        AbstractC34821j abstractC34821jM103911s = abstractC34816e.m103911s(this.f293654b, str, this.f293629c);
        return (abstractC34821jM103911s == null && (abstractC34816e instanceof AbstractC34818g)) ? ((AbstractC34818g) abstractC34816e).m103993l0(this.f293654b, str, this, "no such class found") : abstractC34821jM103911s;
    }
}
