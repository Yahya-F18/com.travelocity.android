package ak3;

import ij3.AbstractC34821j;
import ij3.C34834w;
import java.io.Serializable;
import kj3.AbstractC40607m;
import zj3.C87915b;

/* compiled from: RootNameLookup.java */
/* renamed from: ak3.v */
/* loaded from: classes10.dex */
public class C1277v implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public transient C1269n<C87915b, C34834w> f6462d = new C1269n<>(20, 200);

    /* renamed from: a */
    public C34834w m3996a(AbstractC34821j abstractC34821j, AbstractC40607m<?> abstractC40607m) {
        return m3997b(abstractC34821j.m104054r(), abstractC40607m);
    }

    /* renamed from: b */
    public C34834w m3997b(Class<?> cls, AbstractC40607m<?> abstractC40607m) {
        C87915b c87915b = new C87915b(cls);
        C34834w c34834w = this.f6462d.get(c87915b);
        if (c34834w != null) {
            return c34834w;
        }
        C34834w c34834wMo103804T = abstractC40607m.m121997g().mo103804T(abstractC40607m.m121987D(cls).mo103885s());
        if (c34834wMo103804T == null || !c34834wMo103804T.m104190e()) {
            c34834wMo103804T = C34834w.m104186a(cls.getSimpleName());
        }
        this.f6462d.m3966b(c87915b, c34834wMo103804T);
        return c34834wMo103804T;
    }

    public Object readResolve() {
        return new C1277v();
    }
}
