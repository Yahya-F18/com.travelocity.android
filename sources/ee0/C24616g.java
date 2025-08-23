package ee0;

import ce0.C8015g;
import ce0.InterfaceC8012d;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8018j;
import ce0.InterfaceC8019k;
import com.bumptech.glide.C8782d;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.data.InterfaceC8798e;
import ee0.RunnableC24617h;
import fe0.InterfaceC27039b;
import ge0.InterfaceC29710a;
import ie0.InterfaceC34162n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke0.C40276c;

/* compiled from: DecodeHelper.java */
/* renamed from: ee0.g */
/* loaded from: classes17.dex */
public final class C24616g<Transcode> {

    /* renamed from: a */
    public final List<InterfaceC34162n.a<?>> f87759a = new ArrayList();

    /* renamed from: b */
    public final List<InterfaceC8013e> f87760b = new ArrayList();

    /* renamed from: c */
    public C8782d f87761c;

    /* renamed from: d */
    public Object f87762d;

    /* renamed from: e */
    public int f87763e;

    /* renamed from: f */
    public int f87764f;

    /* renamed from: g */
    public Class<?> f87765g;

    /* renamed from: h */
    public RunnableC24617h.e f87766h;

    /* renamed from: i */
    public C8015g f87767i;

    /* renamed from: j */
    public Map<Class<?>, InterfaceC8019k<?>> f87768j;

    /* renamed from: k */
    public Class<Transcode> f87769k;

    /* renamed from: l */
    public boolean f87770l;

    /* renamed from: m */
    public boolean f87771m;

    /* renamed from: n */
    public InterfaceC8013e f87772n;

    /* renamed from: o */
    public EnumC8785g f87773o;

    /* renamed from: p */
    public AbstractC24619j f87774p;

    /* renamed from: q */
    public boolean f87775q;

    /* renamed from: r */
    public boolean f87776r;

    /* renamed from: a */
    public void m72718a() {
        this.f87761c = null;
        this.f87762d = null;
        this.f87772n = null;
        this.f87765g = null;
        this.f87769k = null;
        this.f87767i = null;
        this.f87773o = null;
        this.f87768j = null;
        this.f87774p = null;
        this.f87759a.clear();
        this.f87770l = false;
        this.f87760b.clear();
        this.f87771m = false;
    }

    /* renamed from: b */
    public InterfaceC27039b m72719b() {
        return this.f87761c.m35179b();
    }

    /* renamed from: c */
    public List<InterfaceC8013e> m72720c() {
        if (!this.f87771m) {
            this.f87771m = true;
            this.f87760b.clear();
            List<InterfaceC34162n.a<?>> listM72724g = m72724g();
            int size = listM72724g.size();
            for (int i14 = 0; i14 < size; i14++) {
                InterfaceC34162n.a<?> aVar = listM72724g.get(i14);
                if (!this.f87760b.contains(aVar.f129725a)) {
                    this.f87760b.add(aVar.f129725a);
                }
                for (int i15 = 0; i15 < aVar.f129726b.size(); i15++) {
                    if (!this.f87760b.contains(aVar.f129726b.get(i15))) {
                        this.f87760b.add(aVar.f129726b.get(i15));
                    }
                }
            }
        }
        return this.f87760b;
    }

    /* renamed from: d */
    public InterfaceC29710a m72721d() {
        return this.f87766h.mo72778a();
    }

    /* renamed from: e */
    public AbstractC24619j m72722e() {
        return this.f87774p;
    }

    /* renamed from: f */
    public int m72723f() {
        return this.f87764f;
    }

    /* renamed from: g */
    public List<InterfaceC34162n.a<?>> m72724g() {
        if (!this.f87770l) {
            this.f87770l = true;
            this.f87759a.clear();
            List listM35145i = this.f87761c.m35186i().m35145i(this.f87762d);
            int size = listM35145i.size();
            for (int i14 = 0; i14 < size; i14++) {
                InterfaceC34162n.a<?> aVarMo101736b = ((InterfaceC34162n) listM35145i.get(i14)).mo101736b(this.f87762d, this.f87763e, this.f87764f, this.f87767i);
                if (aVarMo101736b != null) {
                    this.f87759a.add(aVarMo101736b);
                }
            }
        }
        return this.f87759a;
    }

    /* renamed from: h */
    public <Data> C24628s<Data, ?, Transcode> m72725h(Class<Data> cls) {
        return this.f87761c.m35186i().m35144h(cls, this.f87765g, this.f87769k);
    }

    /* renamed from: i */
    public Class<?> m72726i() {
        return this.f87762d.getClass();
    }

    /* renamed from: j */
    public List<InterfaceC34162n<File, ?>> m72727j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f87761c.m35186i().m35145i(file);
    }

    /* renamed from: k */
    public C8015g m72728k() {
        return this.f87767i;
    }

    /* renamed from: l */
    public EnumC8785g m72729l() {
        return this.f87773o;
    }

    /* renamed from: m */
    public List<Class<?>> m72730m() {
        return this.f87761c.m35186i().m35146j(this.f87762d.getClass(), this.f87765g, this.f87769k);
    }

    /* renamed from: n */
    public <Z> InterfaceC8018j<Z> m72731n(InterfaceC24630u<Z> interfaceC24630u) {
        return this.f87761c.m35186i().m35147k(interfaceC24630u);
    }

    /* renamed from: o */
    public <T> InterfaceC8798e<T> m72732o(T t14) {
        return this.f87761c.m35186i().m35148l(t14);
    }

    /* renamed from: p */
    public InterfaceC8013e m72733p() {
        return this.f87772n;
    }

    /* renamed from: q */
    public <X> InterfaceC8012d<X> m72734q(X x14) throws Registry.NoSourceEncoderAvailableException {
        return this.f87761c.m35186i().m35149m(x14);
    }

    /* renamed from: r */
    public Class<?> m72735r() {
        return this.f87769k;
    }

    /* renamed from: s */
    public <Z> InterfaceC8019k<Z> m72736s(Class<Z> cls) {
        InterfaceC8019k<Z> interfaceC8019k = (InterfaceC8019k) this.f87768j.get(cls);
        if (interfaceC8019k == null) {
            Iterator<Map.Entry<Class<?>, InterfaceC8019k<?>>> it = this.f87768j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, InterfaceC8019k<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    interfaceC8019k = (InterfaceC8019k) next.getValue();
                    break;
                }
            }
        }
        if (interfaceC8019k != null) {
            return interfaceC8019k;
        }
        if (!this.f87768j.isEmpty() || !this.f87775q) {
            return C40276c.m121007c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: t */
    public int m72737t() {
        return this.f87763e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public boolean m72738u(Class<?> cls) {
        return m72725h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public <R> void m72739v(C8782d c8782d, Object obj, InterfaceC8013e interfaceC8013e, int i14, int i15, AbstractC24619j abstractC24619j, Class<?> cls, Class<R> cls2, EnumC8785g enumC8785g, C8015g c8015g, Map<Class<?>, InterfaceC8019k<?>> map, boolean z14, boolean z15, RunnableC24617h.e eVar) {
        this.f87761c = c8782d;
        this.f87762d = obj;
        this.f87772n = interfaceC8013e;
        this.f87763e = i14;
        this.f87764f = i15;
        this.f87774p = abstractC24619j;
        this.f87765g = cls;
        this.f87766h = eVar;
        this.f87769k = cls2;
        this.f87773o = enumC8785g;
        this.f87767i = c8015g;
        this.f87768j = map;
        this.f87775q = z14;
        this.f87776r = z15;
    }

    /* renamed from: w */
    public boolean m72740w(InterfaceC24630u<?> interfaceC24630u) {
        return this.f87761c.m35186i().m35150n(interfaceC24630u);
    }

    /* renamed from: x */
    public boolean m72741x() {
        return this.f87776r;
    }

    /* renamed from: y */
    public boolean m72742y(InterfaceC8013e interfaceC8013e) {
        List<InterfaceC34162n.a<?>> listM72724g = m72724g();
        int size = listM72724g.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (listM72724g.get(i14).f129725a.equals(interfaceC8013e)) {
                return true;
            }
        }
        return false;
    }
}
