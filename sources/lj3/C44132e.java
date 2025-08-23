package lj3;

import aj3.InterfaceC1146k;
import ak3.C1263h;
import ak3.C1268m;
import ak3.InterfaceC1256b;
import com.fasterxml.jackson.databind.DatabindException;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import ij3.EnumC34827p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jj3.InterfaceC37009e;
import mj3.C52348c;
import mj3.C52353e0;
import mj3.C52367s;
import mj3.C52369u;
import pj3.AbstractC60351j;
import pj3.C60353k;

/* compiled from: BeanDeserializerBuilder.java */
/* renamed from: lj3.e */
/* loaded from: classes10.dex */
public class C44132e {

    /* renamed from: a */
    public final C34817f f176979a;

    /* renamed from: b */
    public final AbstractC34818g f176980b;

    /* renamed from: c */
    public final AbstractC34814c f176981c;

    /* renamed from: d */
    public final Map<String, AbstractC44148u> f176982d = new LinkedHashMap();

    /* renamed from: e */
    public List<C52353e0> f176983e;

    /* renamed from: f */
    public HashMap<String, AbstractC44148u> f176984f;

    /* renamed from: g */
    public HashSet<String> f176985g;

    /* renamed from: h */
    public HashSet<String> f176986h;

    /* renamed from: i */
    public AbstractC44150w f176987i;

    /* renamed from: j */
    public C52367s f176988j;

    /* renamed from: k */
    public C44147t f176989k;

    /* renamed from: l */
    public boolean f176990l;

    /* renamed from: m */
    public C60353k f176991m;

    /* renamed from: n */
    public InterfaceC37009e.a f176992n;

    public C44132e(AbstractC34814c abstractC34814c, AbstractC34818g abstractC34818g) {
        this.f176981c = abstractC34814c;
        this.f176980b = abstractC34818g;
        this.f176979a = abstractC34818g.mo103761l();
    }

    /* renamed from: A */
    public void m138799A(AbstractC44150w abstractC44150w) {
        this.f176987i = abstractC44150w;
    }

    /* renamed from: a */
    public Map<String, List<C34834w>> m138800a(Collection<AbstractC44148u> collection) {
        AbstractC34813b abstractC34813bM121997g = this.f176979a.m121997g();
        HashMap map = null;
        if (abstractC34813bM121997g != null) {
            for (AbstractC44148u abstractC44148u : collection) {
                List<C34834w> listMo103792H = abstractC34813bM121997g.mo103792H(abstractC44148u.mo103893a());
                if (listMo103792H != null && !listMo103792H.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(abstractC44148u.getName(), listMo103792H);
                }
            }
        }
        return map == null ? Collections.EMPTY_MAP : map;
    }

    /* renamed from: b */
    public boolean m138801b() {
        Boolean boolM3657e = this.f176981c.mo103873g(null).m3657e(InterfaceC1146k.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        return boolM3657e == null ? this.f176979a.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES) : boolM3657e.booleanValue();
    }

    /* renamed from: c */
    public void m138802c(Collection<AbstractC44148u> collection) throws SecurityException, DatabindException {
        if (this.f176979a.m121993b()) {
            Iterator<AbstractC44148u> it = collection.iterator();
            while (it.hasNext()) {
                try {
                    it.next().mo138872p(this.f176979a);
                } catch (IllegalArgumentException e14) {
                    m138803d(e14);
                }
            }
        }
        C44147t c44147t = this.f176989k;
        if (c44147t != null) {
            try {
                c44147t.m138923d(this.f176979a);
            } catch (IllegalArgumentException e15) {
                m138803d(e15);
            }
        }
        C60353k c60353k = this.f176991m;
        if (c60353k != null) {
            try {
                c60353k.m188478i(this.f176979a.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e16) {
                m138803d(e16);
            }
        }
    }

    /* renamed from: d */
    public void m138803d(IllegalArgumentException illegalArgumentException) throws DatabindException {
        try {
            this.f176980b.m103941D0(this.f176981c, illegalArgumentException.getMessage(), new Object[0]);
        } catch (DatabindException e14) {
            if (e14.getCause() == null) {
                e14.initCause(illegalArgumentException);
            }
            throw e14;
        }
    }

    /* renamed from: e */
    public void m138804e(String str, AbstractC44148u abstractC44148u) throws DatabindException {
        if (this.f176984f == null) {
            this.f176984f = new HashMap<>(4);
        }
        if (this.f176979a.m121993b()) {
            try {
                abstractC44148u.mo138872p(this.f176979a);
            } catch (IllegalArgumentException e14) {
                m138803d(e14);
            }
        }
        this.f176984f.put(str, abstractC44148u);
    }

    /* renamed from: f */
    public void m138805f(AbstractC44148u abstractC44148u) {
        m138810k(abstractC44148u);
    }

    /* renamed from: g */
    public void m138806g(String str) {
        if (this.f176985g == null) {
            this.f176985g = new HashSet<>();
        }
        this.f176985g.add(str);
    }

    /* renamed from: h */
    public void m138807h(String str) {
        if (this.f176986h == null) {
            this.f176986h = new HashSet<>();
        }
        this.f176986h.add(str);
    }

    /* renamed from: i */
    public void m138808i(C34834w c34834w, AbstractC34821j abstractC34821j, InterfaceC1256b interfaceC1256b, AbstractC60351j abstractC60351j, Object obj) throws SecurityException, DatabindException {
        if (this.f176983e == null) {
            this.f176983e = new ArrayList();
        }
        if (this.f176979a.m121993b()) {
            try {
                abstractC60351j.m188478i(this.f176979a.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e14) {
                m138803d(e14);
            }
        }
        this.f176983e.add(new C52353e0(c34834w, abstractC34821j, abstractC60351j, obj));
    }

    /* renamed from: j */
    public void m138809j(AbstractC44148u abstractC44148u, boolean z14) {
        this.f176982d.put(abstractC44148u.getName(), abstractC44148u);
    }

    /* renamed from: k */
    public void m138810k(AbstractC44148u abstractC44148u) {
        AbstractC44148u abstractC44148uPut = this.f176982d.put(abstractC44148u.getName(), abstractC44148u);
        if (abstractC44148uPut == null || abstractC44148uPut == abstractC44148u) {
            return;
        }
        throw new IllegalArgumentException("Duplicate property '" + abstractC44148u.getName() + "' for " + this.f176981c.m103892z());
    }

    /* renamed from: l */
    public AbstractC34822k<?> m138811l() throws SecurityException, DatabindException {
        Collection<AbstractC44148u> collectionValues = this.f176982d.values();
        m138802c(collectionValues);
        C52348c c52348cM164616s = C52348c.m164616s(this.f176979a, collectionValues, m138800a(collectionValues), m138801b());
        c52348cM164616s.m164633q();
        boolean zM121989F = this.f176979a.m121989F(EnumC34827p.DEFAULT_VIEW_INCLUSION);
        boolean z14 = !zM121989F;
        if (zM121989F) {
            Iterator<AbstractC44148u> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().mo138930A()) {
                    z14 = true;
                    break;
                }
            }
        }
        boolean z15 = z14;
        if (this.f176988j != null) {
            c52348cM164616s = c52348cM164616s.m164623F(new C52369u(this.f176988j, C34833v.f132494k));
        }
        return new C44130c(this, this.f176981c, c52348cM164616s, this.f176984f, this.f176985g, this.f176990l, this.f176986h, z15);
    }

    /* renamed from: m */
    public C44128a m138812m() {
        return new C44128a(this, this.f176981c, this.f176984f, this.f176982d);
    }

    /* renamed from: n */
    public AbstractC34822k<?> m138813n(AbstractC34821j abstractC34821j, String str) throws SecurityException, DatabindException {
        C60353k c60353k = this.f176991m;
        if (c60353k != null) {
            Class<?> clsM188513E = c60353k.m188513E();
            Class<?> clsM104054r = abstractC34821j.m104054r();
            if (clsM188513E != clsM104054r && !clsM188513E.isAssignableFrom(clsM104054r) && !clsM104054r.isAssignableFrom(clsM188513E)) {
                this.f176980b.mo103769q(this.f176981c.m103892z(), String.format("Build method `%s` has wrong return type (%s), not compatible with POJO type (%s)", this.f176991m.mo188480m(), C1263h.m3919y(clsM188513E), C1263h.m3860G(abstractC34821j)));
            }
        } else if (!str.isEmpty()) {
            this.f176980b.mo103769q(this.f176981c.m103892z(), String.format("Builder class %s does not have build method (name: '%s')", C1263h.m3860G(this.f176981c.m103892z()), str));
        }
        Collection<AbstractC44148u> collectionValues = this.f176982d.values();
        m138802c(collectionValues);
        C52348c c52348cM164616s = C52348c.m164616s(this.f176979a, collectionValues, m138800a(collectionValues), m138801b());
        c52348cM164616s.m164633q();
        boolean zM121989F = this.f176979a.m121989F(EnumC34827p.DEFAULT_VIEW_INCLUSION);
        boolean z14 = !zM121989F;
        if (zM121989F) {
            Iterator<AbstractC44148u> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().mo138930A()) {
                    z14 = true;
                    break;
                }
            }
        }
        if (this.f176988j != null) {
            c52348cM164616s = c52348cM164616s.m164623F(new C52369u(this.f176988j, C34833v.f132494k));
        }
        return m138814o(abstractC34821j, c52348cM164616s, z14);
    }

    /* renamed from: o */
    public AbstractC34822k<?> m138814o(AbstractC34821j abstractC34821j, C52348c c52348c, boolean z14) {
        return new C44135h(this, this.f176981c, abstractC34821j, c52348c, this.f176984f, this.f176985g, this.f176990l, this.f176986h, z14);
    }

    /* renamed from: p */
    public AbstractC44148u m138815p(C34834w c34834w) {
        return this.f176982d.get(c34834w.m104188c());
    }

    /* renamed from: q */
    public C44147t m138816q() {
        return this.f176989k;
    }

    /* renamed from: r */
    public C60353k m138817r() {
        return this.f176991m;
    }

    /* renamed from: s */
    public List<C52353e0> m138818s() {
        return this.f176983e;
    }

    /* renamed from: t */
    public C52367s m138819t() {
        return this.f176988j;
    }

    /* renamed from: u */
    public AbstractC44150w m138820u() {
        return this.f176987i;
    }

    /* renamed from: v */
    public boolean m138821v(String str) {
        return C1268m.m3962c(str, this.f176985g, this.f176986h);
    }

    /* renamed from: w */
    public void m138822w(C44147t c44147t) {
        if (this.f176989k != null && c44147t != null) {
            throw new IllegalStateException("_anySetter already set to non-null");
        }
        this.f176989k = c44147t;
    }

    /* renamed from: x */
    public void m138823x(boolean z14) {
        this.f176990l = z14;
    }

    /* renamed from: y */
    public void m138824y(C52367s c52367s) {
        this.f176988j = c52367s;
    }

    /* renamed from: z */
    public void m138825z(C60353k c60353k, InterfaceC37009e.a aVar) {
        this.f176991m = c60353k;
        this.f176992n = aVar;
    }
}
