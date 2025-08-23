package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.HashMap;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import zj3.C87928o;

/* compiled from: StdArraySerializers.java */
/* renamed from: yj3.d0 */
/* loaded from: classes10.dex */
public class C85613d0 {

    /* renamed from: a */
    public static final HashMap<String, AbstractC34825n<?>> f353187a;

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$a */
    public static class a extends AbstractC85606a<boolean[]> {

        /* renamed from: h */
        public static final AbstractC34821j f353188h = C87928o.m276582K().m276598P(Boolean.class);

        public a() {
            super(boolean[].class);
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, boolean[] zArr) {
            return zArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void mo74322f(boolean[] zArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            int length = zArr.length;
            if (length == 1 && m268910y(abstractC34812a0)) {
                mo262261A(zArr, abstractC6655f, abstractC34812a0);
                return;
            }
            abstractC6655f.mo4086n1(zArr, length);
            mo262261A(zArr, abstractC6655f, abstractC34812a0);
            abstractC6655f.mo4090q0();
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void mo262261A(boolean[] zArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            for (boolean z14 : zArr) {
                abstractC6655f.mo4085n0(z14);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: z */
        public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
            return new a(this, interfaceC34815d, bool);
        }

        public a(a aVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(aVar, interfaceC34815d, bool);
        }

        @Override // wj3.AbstractC79580h
        /* renamed from: w */
        public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
            return this;
        }
    }

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$b */
    public static class b extends AbstractC85625j0<char[]> {
        public b() {
            super(char[].class);
        }

        /* renamed from: w */
        public final void m268940w(AbstractC6655f abstractC6655f, char[] cArr) throws IOException {
            int length = cArr.length;
            for (int i14 = 0; i14 < length; i14++) {
                abstractC6655f.mo4096t1(cArr, i14, 1);
            }
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, char[] cArr) {
            return cArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public void mo74322f(char[] cArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            if (!abstractC34812a0.m103767o0(EnumC34837z.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                abstractC6655f.mo4096t1(cArr, 0, cArr.length);
                return;
            }
            abstractC6655f.mo4086n1(cArr, cArr.length);
            m268940w(abstractC6655f, cArr);
            abstractC6655f.mo4090q0();
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public void mo74331g(char[] cArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
            C18756c c18756cMo215325g;
            if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(cArr, EnumC6659j.START_ARRAY));
                m268940w(abstractC6655f, cArr);
            } else {
                c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(cArr, EnumC6659j.VALUE_STRING));
                abstractC6655f.mo4096t1(cArr, 0, cArr.length);
            }
            abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
        }
    }

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$c */
    public static class c extends AbstractC85606a<double[]> {

        /* renamed from: h */
        public static final AbstractC34821j f353189h = C87928o.m276582K().m276598P(Double.TYPE);

        public c() {
            super(double[].class);
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, double[] dArr) {
            return dArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void mo74322f(double[] dArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            if (dArr.length == 1 && m268910y(abstractC34812a0)) {
                mo262261A(dArr, abstractC6655f, abstractC34812a0);
            } else {
                abstractC6655f.m28885Q(dArr, 0, dArr.length);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void mo262261A(double[] dArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            for (double d14 : dArr) {
                abstractC6655f.mo4047E0(d14);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: z */
        public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
            return new c(this, interfaceC34815d, bool);
        }

        public c(c cVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(cVar, interfaceC34815d, bool);
        }

        @Override // wj3.AbstractC79580h
        /* renamed from: w */
        public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
            return this;
        }
    }

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$d */
    public static class d extends h<float[]> {

        /* renamed from: h */
        public static final AbstractC34821j f353190h = C87928o.m276582K().m276598P(Float.TYPE);

        public d() {
            super(float[].class);
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, float[] fArr) {
            return fArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void mo74322f(float[] fArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            int length = fArr.length;
            if (length == 1 && m268910y(abstractC34812a0)) {
                mo262261A(fArr, abstractC6655f, abstractC34812a0);
                return;
            }
            abstractC6655f.mo4086n1(fArr, length);
            mo262261A(fArr, abstractC6655f, abstractC34812a0);
            abstractC6655f.mo4090q0();
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void mo262261A(float[] fArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            for (float f14 : fArr) {
                abstractC6655f.mo4053J0(f14);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: z */
        public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
            return new d(this, interfaceC34815d, bool);
        }

        public d(d dVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(dVar, interfaceC34815d, bool);
        }
    }

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$e */
    public static class e extends AbstractC85606a<int[]> {

        /* renamed from: h */
        public static final AbstractC34821j f353191h = C87928o.m276582K().m276598P(Integer.TYPE);

        public e() {
            super(int[].class);
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, int[] iArr) {
            return iArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void mo74322f(int[] iArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            if (iArr.length == 1 && m268910y(abstractC34812a0)) {
                mo262261A(iArr, abstractC6655f, abstractC34812a0);
            } else {
                abstractC6655f.m28886Y(iArr, 0, iArr.length);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void mo262261A(int[] iArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            for (int i14 : iArr) {
                abstractC6655f.mo4055K0(i14);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: z */
        public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
            return new e(this, interfaceC34815d, bool);
        }

        public e(e eVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(eVar, interfaceC34815d, bool);
        }

        @Override // wj3.AbstractC79580h
        /* renamed from: w */
        public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
            return this;
        }
    }

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$f */
    public static class f extends h<long[]> {

        /* renamed from: h */
        public static final AbstractC34821j f353192h = C87928o.m276582K().m276598P(Long.TYPE);

        public f() {
            super(long[].class);
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, long[] jArr) {
            return jArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void mo74322f(long[] jArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            if (jArr.length == 1 && m268910y(abstractC34812a0)) {
                mo262261A(jArr, abstractC6655f, abstractC34812a0);
            } else {
                abstractC6655f.m28887Z(jArr, 0, jArr.length);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void mo262261A(long[] jArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            for (long j14 : jArr) {
                abstractC6655f.mo4057L0(j14);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: z */
        public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
            return new f(this, interfaceC34815d, bool);
        }

        public f(f fVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(fVar, interfaceC34815d, bool);
        }
    }

    /* compiled from: StdArraySerializers.java */
    @InterfaceC37005a
    /* renamed from: yj3.d0$g */
    public static class g extends h<short[]> {

        /* renamed from: h */
        public static final AbstractC34821j f353193h = C87928o.m276582K().m276598P(Short.TYPE);

        public g() {
            super(short[].class);
        }

        @Override // ij3.AbstractC34825n
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public boolean mo104079d(AbstractC34812a0 abstractC34812a0, short[] sArr) {
            return sArr.length == 0;
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void mo74322f(short[] sArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            int length = sArr.length;
            if (length == 1 && m268910y(abstractC34812a0)) {
                mo262261A(sArr, abstractC6655f, abstractC34812a0);
                return;
            }
            abstractC6655f.mo4086n1(sArr, length);
            mo262261A(sArr, abstractC6655f, abstractC34812a0);
            abstractC6655f.mo4090q0();
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public void mo262261A(short[] sArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            for (short s14 : sArr) {
                abstractC6655f.mo4055K0(s14);
            }
        }

        @Override // yj3.AbstractC85606a
        /* renamed from: z */
        public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
            return new g(this, interfaceC34815d, bool);
        }

        public g(g gVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(gVar, interfaceC34815d, bool);
        }
    }

    /* compiled from: StdArraySerializers.java */
    /* renamed from: yj3.d0$h */
    public static abstract class h<T> extends AbstractC85606a<T> {
        public h(Class<T> cls) {
            super(cls);
        }

        public h(h<T> hVar, InterfaceC34815d interfaceC34815d, Boolean bool) {
            super(hVar, interfaceC34815d, bool);
        }

        @Override // wj3.AbstractC79580h
        /* renamed from: w */
        public final AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
            return this;
        }
    }

    static {
        HashMap<String, AbstractC34825n<?>> map = new HashMap<>();
        f353187a = map;
        map.put(boolean[].class.getName(), new a());
        map.put(byte[].class.getName(), new C85616f());
        map.put(char[].class.getName(), new b());
        map.put(short[].class.getName(), new g());
        map.put(int[].class.getName(), new e());
        map.put(long[].class.getName(), new f());
        map.put(float[].class.getName(), new d());
        map.put(double[].class.getName(), new c());
    }

    /* renamed from: a */
    public static AbstractC34825n<?> m268936a(Class<?> cls) {
        return f353187a.get(cls.getName());
    }
}
