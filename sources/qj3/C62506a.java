package qj3;

import aj3.InterfaceC1140h;
import ak3.C1263h;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.C34817f;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import pj3.C60343f;

/* compiled from: JDK14Util.java */
/* renamed from: qj3.a */
/* loaded from: classes10.dex */
public class C62506a {

    /* compiled from: JDK14Util.java */
    /* renamed from: qj3.a$a */
    public static class a {

        /* renamed from: a */
        public final AbstractC34814c f248981a;

        /* renamed from: b */
        public final C34817f f248982b;

        /* renamed from: c */
        public final AbstractC34813b f248983c;

        /* renamed from: d */
        public final List<C60343f> f248984d;

        /* renamed from: e */
        public final C60343f f248985e;

        /* renamed from: f */
        public final b[] f248986f;

        public a(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c) throws IllegalArgumentException {
            C60343f c60343fMo103870d;
            this.f248981a = abstractC34814c;
            this.f248983c = abstractC34818g.m103964P();
            this.f248982b = abstractC34818g.mo103761l();
            b[] bVarArrM194674b = c.m194672c().m194674b(abstractC34814c.m103883q());
            this.f248986f = bVarArrM194674b;
            int length = bVarArrM194674b.length;
            if (length != 0) {
                List<C60343f> listMo103886t = abstractC34814c.mo103886t();
                this.f248984d = listMo103886t;
                Iterator<C60343f> it = listMo103886t.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        c60343fMo103870d = null;
                        break;
                    }
                    C60343f next = it.next();
                    if (next.mo188385w() == length) {
                        for (int i14 = 0; i14 < length; i14++) {
                            if (!next.mo188387y(i14).equals(this.f248986f[i14].f248987a)) {
                                break;
                            }
                        }
                        c60343fMo103870d = next;
                        break loop0;
                    }
                }
            } else {
                c60343fMo103870d = abstractC34814c.mo103870d();
                this.f248984d = Collections.singletonList(c60343fMo103870d);
            }
            if (c60343fMo103870d != null) {
                this.f248985e = c60343fMo103870d;
                return;
            }
            throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + C1263h.m3860G(this.f248981a.m103892z()));
        }

        /* renamed from: a */
        public C60343f m194671a(List<String> list) {
            for (C60343f c60343f : this.f248984d) {
                InterfaceC1140h.a aVarMo103825h = this.f248983c.mo103825h(this.f248982b, c60343f);
                if (aVarMo103825h != null && InterfaceC1140h.a.DISABLED != aVarMo103825h && (InterfaceC1140h.a.DELEGATING == aVarMo103825h || c60343f != this.f248985e)) {
                    return null;
                }
            }
            for (b bVar : this.f248986f) {
                list.add(bVar.f248988b);
            }
            return this.f248985e;
        }
    }

    /* compiled from: JDK14Util.java */
    /* renamed from: qj3.a$b */
    public static class b {

        /* renamed from: a */
        public final Class<?> f248987a;

        /* renamed from: b */
        public final String f248988b;

        public b(Class<?> cls, String str) {
            this.f248987a = cls;
            this.f248988b = str;
        }
    }

    /* compiled from: JDK14Util.java */
    /* renamed from: qj3.a$c */
    public static class c {

        /* renamed from: d */
        public static final c f248989d;

        /* renamed from: e */
        public static final RuntimeException f248990e;

        /* renamed from: a */
        public final Method f248991a;

        /* renamed from: b */
        public final Method f248992b;

        /* renamed from: c */
        public final Method f248993c;

        static {
            c cVar = null;
            try {
                e = null;
                cVar = new c();
            } catch (RuntimeException e14) {
                e = e14;
            }
            f248989d = cVar;
            f248990e = e;
        }

        public c() throws ClassNotFoundException, RuntimeException {
            try {
                this.f248991a = Class.class.getMethod("getRecordComponents", null);
                Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
                this.f248992b = cls.getMethod("getName", null);
                this.f248993c = cls.getMethod("getType", null);
            } catch (Exception e14) {
                throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e14.getClass().getName(), e14.getMessage()), e14);
            }
        }

        /* renamed from: c */
        public static c m194672c() {
            RuntimeException runtimeException = f248990e;
            if (runtimeException == null) {
                return f248989d;
            }
            throw runtimeException;
        }

        /* renamed from: a */
        public String[] m194673a(Class<?> cls) throws IllegalArgumentException {
            Object[] objArrM194675d = m194675d(cls);
            String[] strArr = new String[objArrM194675d.length];
            for (int i14 = 0; i14 < objArrM194675d.length; i14++) {
                try {
                    strArr[i14] = (String) this.f248992b.invoke(objArrM194675d[i14], null);
                } catch (Exception e14) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i14), Integer.valueOf(objArrM194675d.length), C1263h.m3877X(cls)), e14);
                }
            }
            return strArr;
        }

        /* renamed from: b */
        public b[] m194674b(Class<?> cls) throws IllegalArgumentException {
            Object[] objArrM194675d = m194675d(cls);
            b[] bVarArr = new b[objArrM194675d.length];
            for (int i14 = 0; i14 < objArrM194675d.length; i14++) {
                try {
                    try {
                        bVarArr[i14] = new b((Class) this.f248993c.invoke(objArrM194675d[i14], null), (String) this.f248992b.invoke(objArrM194675d[i14], null));
                    } catch (Exception e14) {
                        throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", Integer.valueOf(i14), Integer.valueOf(objArrM194675d.length), C1263h.m3877X(cls)), e14);
                    }
                } catch (Exception e15) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i14), Integer.valueOf(objArrM194675d.length), C1263h.m3877X(cls)), e15);
                }
            }
            return bVarArr;
        }

        /* renamed from: d */
        public Object[] m194675d(Class<?> cls) throws IllegalArgumentException {
            try {
                return (Object[]) this.f248991a.invoke(cls, null);
            } catch (Exception unused) {
                throw new IllegalArgumentException("Failed to access RecordComponents of type " + C1263h.m3877X(cls));
            }
        }
    }

    /* renamed from: a */
    public static C60343f m194669a(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, List<String> list) {
        return new a(abstractC34818g, abstractC34814c).m194671a(list);
    }

    /* renamed from: b */
    public static String[] m194670b(Class<?> cls) {
        return c.m194672c().m194673a(cls);
    }
}
