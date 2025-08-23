package yj3;

import ak3.C1263h;
import ak3.C1267l;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34837z;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;
import xj3.AbstractC83057k;

/* compiled from: StdKeySerializers.java */
/* renamed from: yj3.h0 */
/* loaded from: classes10.dex */
public abstract class AbstractC85621h0 {

    /* renamed from: a */
    public static final AbstractC34825n<Object> f353200a = new C85619g0();

    /* renamed from: b */
    public static final AbstractC34825n<Object> f353201b = new d();

    /* compiled from: StdKeySerializers.java */
    /* renamed from: yj3.h0$a */
    public static class a extends AbstractC85625j0<Object> {

        /* renamed from: f */
        public final int f353202f;

        public a(int i14, Class<?> cls) {
            super(cls, false);
            this.f353202f = i14;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            String strValueOf;
            switch (this.f353202f) {
                case 1:
                    abstractC34812a0.m103728E((Date) obj, abstractC6655f);
                    break;
                case 2:
                    abstractC34812a0.m103727D(((Calendar) obj).getTimeInMillis(), abstractC6655f);
                    break;
                case 3:
                    abstractC6655f.mo4102z0(((Class) obj).getName());
                    break;
                case 4:
                    if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_ENUMS_USING_TO_STRING)) {
                        strValueOf = obj.toString();
                    } else {
                        Enum r14 = (Enum) obj;
                        strValueOf = abstractC34812a0.m103767o0(EnumC34837z.WRITE_ENUM_KEYS_USING_INDEX) ? String.valueOf(r14.ordinal()) : r14.name();
                    }
                    abstractC6655f.mo4102z0(strValueOf);
                    break;
                case 5:
                case 6:
                    abstractC6655f.m28902w0(((Number) obj).longValue());
                    break;
                case 7:
                    abstractC6655f.mo4102z0(abstractC34812a0.mo103761l().m121998h().m28830i((byte[]) obj));
                    break;
                default:
                    abstractC6655f.mo4102z0(obj.toString());
                    break;
            }
        }
    }

    /* compiled from: StdKeySerializers.java */
    /* renamed from: yj3.h0$b */
    public static class b extends AbstractC85625j0<Object> {

        /* renamed from: f */
        public transient AbstractC83057k f353203f;

        public b() {
            super(String.class, false);
            this.f353203f = AbstractC83057k.m262241c();
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            Class<?> cls = obj.getClass();
            AbstractC83057k abstractC83057k = this.f353203f;
            AbstractC34825n<Object> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
            if (abstractC34825nMo262250j == null) {
                abstractC34825nMo262250j = m268976w(abstractC83057k, cls, abstractC34812a0);
            }
            abstractC34825nMo262250j.mo74322f(obj, abstractC6655f, abstractC34812a0);
        }

        public Object readResolve() {
            this.f353203f = AbstractC83057k.m262241c();
            return this;
        }

        /* renamed from: w */
        public AbstractC34825n<Object> m268976w(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
            if (cls == Object.class) {
                a aVar = new a(8, cls);
                this.f353203f = abstractC83057k.mo262249i(cls, aVar);
                return aVar;
            }
            AbstractC83057k.d dVarM262244d = abstractC83057k.m262244d(cls, abstractC34812a0, null);
            AbstractC83057k abstractC83057k2 = dVarM262244d.f342757b;
            if (abstractC83057k != abstractC83057k2) {
                this.f353203f = abstractC83057k2;
            }
            return dVarM262244d.f342756a;
        }
    }

    /* compiled from: StdKeySerializers.java */
    /* renamed from: yj3.h0$c */
    public static class c extends AbstractC85625j0<Object> {

        /* renamed from: f */
        public final C1267l f353204f;

        public c(Class<?> cls, C1267l c1267l) {
            super(cls, false);
            this.f353204f = c1267l;
        }

        /* renamed from: w */
        public static c m268977w(Class<?> cls, C1267l c1267l) {
            return new c(cls, c1267l);
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_ENUMS_USING_TO_STRING)) {
                abstractC6655f.mo4102z0(obj.toString());
                return;
            }
            Enum<?> r24 = (Enum) obj;
            if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_ENUM_KEYS_USING_INDEX)) {
                abstractC6655f.mo4102z0(String.valueOf(r24.ordinal()));
            } else {
                abstractC6655f.mo4100y0(this.f353204f.m3959d(r24));
            }
        }
    }

    /* compiled from: StdKeySerializers.java */
    /* renamed from: yj3.h0$d */
    public static class d extends AbstractC85625j0<Object> {
        public d() {
            super(String.class, false);
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4102z0((String) obj);
        }
    }

    /* renamed from: a */
    public static AbstractC34825n<Object> m268974a(C34836y c34836y, Class<?> cls) {
        if (cls != null) {
            if (cls == Enum.class) {
                return new b();
            }
            if (C1263h.m3865L(cls)) {
                return c.m268977w(cls, C1267l.m3957b(c34836y, cls));
            }
        }
        return new a(8, cls);
    }

    /* renamed from: b */
    public static AbstractC34825n<Object> m268975b(C34836y c34836y, Class<?> cls, boolean z14) {
        if (cls == null || cls == Object.class) {
            return new b();
        }
        if (cls == String.class) {
            return f353201b;
        }
        if (cls.isPrimitive()) {
            cls = C1263h.m3909o0(cls);
        }
        if (cls == Integer.class) {
            return new a(5, cls);
        }
        if (cls == Long.class) {
            return new a(6, cls);
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls)) {
            return new a(8, cls);
        }
        if (cls == Class.class) {
            return new a(3, cls);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return new a(1, cls);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return new a(2, cls);
        }
        if (cls == UUID.class) {
            return new a(8, cls);
        }
        if (cls == byte[].class) {
            return new a(7, cls);
        }
        if (z14) {
            return new a(8, cls);
        }
        return null;
    }
}
