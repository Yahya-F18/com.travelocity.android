package yj3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.C24968i;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;

/* compiled from: NumberSerializers.java */
/* renamed from: yj3.x */
/* loaded from: classes10.dex */
public class C85646x {

    /* compiled from: NumberSerializers.java */
    /* renamed from: yj3.x$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f353256a;

        static {
            int[] iArr = new int[InterfaceC1146k.c.values().length];
            f353256a = iArr;
            try {
                iArr[InterfaceC1146k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: NumberSerializers.java */
    /* renamed from: yj3.x$b */
    public static abstract class b<T> extends AbstractC85623i0<T> implements InterfaceC79581i {

        /* renamed from: f */
        public final AbstractC6657h.b f353257f;

        /* renamed from: g */
        public final String f353258g;

        /* renamed from: h */
        public final boolean f353259h;

        public b(Class<?> cls, AbstractC6657h.b bVar, String str) {
            super(cls, false);
            this.f353257f = bVar;
            this.f353258g = str;
            this.f353259h = bVar == AbstractC6657h.b.INT || bVar == AbstractC6657h.b.LONG || bVar == AbstractC6657h.b.BIG_INTEGER;
        }

        @Override // wj3.InterfaceC79581i
        /* renamed from: a */
        public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
            InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
            return (dVarM268990q == null || a.f353256a[dVarM268990q.m3661i().ordinal()] != 1) ? this : mo104078c() == BigDecimal.class ? C85645w.m269060w() : C85633n0.f353213f;
        }
    }

    /* compiled from: NumberSerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.x$c */
    public static class c extends b<Object> {
        public c(Class<?> cls) {
            super(cls, AbstractC6657h.b.DOUBLE, "number");
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4047E0(((Double) obj).doubleValue());
        }

        @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
        /* renamed from: g */
        public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
            Double d14 = (Double) obj;
            if (!C24968i.m74222o(d14.doubleValue())) {
                abstractC6655f.mo4047E0(d14.doubleValue());
                return;
            }
            C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(obj, EnumC6659j.VALUE_NUMBER_FLOAT));
            abstractC6655f.mo4047E0(d14.doubleValue());
            abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
        }
    }

    /* compiled from: NumberSerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.x$d */
    public static class d extends b<Object> {

        /* renamed from: i */
        public static final d f353260i = new d();

        public d() {
            super(Float.class, AbstractC6657h.b.FLOAT, "number");
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4053J0(((Float) obj).floatValue());
        }
    }

    /* compiled from: NumberSerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.x$e */
    public static class e extends b<Object> {

        /* renamed from: i */
        public static final e f353261i = new e();

        public e() {
            super(Number.class, AbstractC6657h.b.INT, "integer");
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4055K0(((Number) obj).intValue());
        }
    }

    /* compiled from: NumberSerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.x$f */
    public static class f extends b<Object> {
        public f(Class<?> cls) {
            super(cls, AbstractC6657h.b.INT, "integer");
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4055K0(((Integer) obj).intValue());
        }

        @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
        /* renamed from: g */
        public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
            mo74322f(obj, abstractC6655f, abstractC34812a0);
        }
    }

    /* compiled from: NumberSerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.x$g */
    public static class g extends b<Object> {
        public g(Class<?> cls) {
            super(cls, AbstractC6657h.b.LONG, "number");
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4057L0(((Long) obj).longValue());
        }
    }

    /* compiled from: NumberSerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.x$h */
    public static class h extends b<Object> {

        /* renamed from: i */
        public static final h f353262i = new h();

        public h() {
            super(Short.class, AbstractC6657h.b.INT, "number");
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4069Z0(((Short) obj).shortValue());
        }
    }

    /* renamed from: a */
    public static void m269063a(Map<String, AbstractC34825n<?>> map) {
        map.put(Integer.class.getName(), new f(Integer.class));
        Class cls = Integer.TYPE;
        map.put(cls.getName(), new f(cls));
        map.put(Long.class.getName(), new g(Long.class));
        Class cls2 = Long.TYPE;
        map.put(cls2.getName(), new g(cls2));
        String name = Byte.class.getName();
        e eVar = e.f353261i;
        map.put(name, eVar);
        map.put(Byte.TYPE.getName(), eVar);
        String name2 = Short.class.getName();
        h hVar = h.f353262i;
        map.put(name2, hVar);
        map.put(Short.TYPE.getName(), hVar);
        map.put(Double.class.getName(), new c(Double.class));
        Class cls3 = Double.TYPE;
        map.put(cls3.getName(), new c(cls3));
        String name3 = Float.class.getName();
        d dVar = d.f353260i;
        map.put(name3, dVar);
        map.put(Float.TYPE.getName(), dVar);
    }
}
