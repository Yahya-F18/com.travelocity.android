package pj3;

import aj3.InterfaceC1136f;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import pj3.InterfaceC60352j0;

/* compiled from: VisibilityChecker.java */
/* renamed from: pj3.j0 */
/* loaded from: classes10.dex */
public interface InterfaceC60352j0<T extends InterfaceC60352j0<T>> {

    /* compiled from: VisibilityChecker.java */
    /* renamed from: pj3.j0$a */
    public static class a implements InterfaceC60352j0<a>, Serializable {

        /* renamed from: i */
        public static final a f240015i;

        /* renamed from: j */
        public static final a f240016j;
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final InterfaceC1136f.c f240017d;

        /* renamed from: e */
        public final InterfaceC1136f.c f240018e;

        /* renamed from: f */
        public final InterfaceC1136f.c f240019f;

        /* renamed from: g */
        public final InterfaceC1136f.c f240020g;

        /* renamed from: h */
        public final InterfaceC1136f.c f240021h;

        static {
            InterfaceC1136f.c cVar = InterfaceC1136f.c.PUBLIC_ONLY;
            InterfaceC1136f.c cVar2 = InterfaceC1136f.c.ANY;
            f240015i = new a(cVar, cVar, cVar2, cVar2, cVar);
            f240016j = new a(cVar, cVar, cVar, cVar, cVar);
        }

        public a(InterfaceC1136f.c cVar, InterfaceC1136f.c cVar2, InterfaceC1136f.c cVar3, InterfaceC1136f.c cVar4, InterfaceC1136f.c cVar5) {
            this.f240017d = cVar;
            this.f240018e = cVar2;
            this.f240019f = cVar3;
            this.f240020g = cVar4;
            this.f240021h = cVar5;
        }

        /* renamed from: p */
        public static a m188493p() {
            return f240016j;
        }

        /* renamed from: q */
        public static a m188494q() {
            return f240015i;
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public a mo188483c(InterfaceC1136f.c cVar) {
            if (cVar == InterfaceC1136f.c.DEFAULT) {
                cVar = f240015i.f240018e;
            }
            InterfaceC1136f.c cVar2 = cVar;
            return this.f240018e == cVar2 ? this : new a(this.f240017d, cVar2, this.f240019f, this.f240020g, this.f240021h);
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public a mo188491l(InterfaceC1136f.b bVar) {
            return bVar != null ? m188499o(m188498n(this.f240017d, bVar.m3642e()), m188498n(this.f240018e, bVar.m3643f()), m188498n(this.f240019f, bVar.m3644g()), m188498n(this.f240020g, bVar.m3640c()), m188498n(this.f240021h, bVar.m3641d())) : this;
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public a mo188482b(InterfaceC1136f.c cVar) {
            if (cVar == InterfaceC1136f.c.DEFAULT) {
                cVar = f240015i.f240019f;
            }
            InterfaceC1136f.c cVar2 = cVar;
            return this.f240019f == cVar2 ? this : new a(this.f240017d, this.f240018e, cVar2, this.f240020g, this.f240021h);
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: a */
        public boolean mo188481a(C60353k c60353k) {
            return m188504v(c60353k.mo188293b());
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: e */
        public boolean mo188485e(C60353k c60353k) {
            return m188503u(c60353k.mo188293b());
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: g */
        public boolean mo188487g(C60347h c60347h) {
            return m188501s(c60347h.mo188293b());
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: h */
        public boolean mo188488h(AbstractC60351j abstractC60351j) {
            return m188500r(abstractC60351j.mo188378n());
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: i */
        public boolean mo188489i(C60353k c60353k) {
            return m188502t(c60353k.mo188293b());
        }

        /* renamed from: n */
        public final InterfaceC1136f.c m188498n(InterfaceC1136f.c cVar, InterfaceC1136f.c cVar2) {
            return cVar2 == InterfaceC1136f.c.DEFAULT ? cVar : cVar2;
        }

        /* renamed from: o */
        public a m188499o(InterfaceC1136f.c cVar, InterfaceC1136f.c cVar2, InterfaceC1136f.c cVar3, InterfaceC1136f.c cVar4, InterfaceC1136f.c cVar5) {
            return (cVar == this.f240017d && cVar2 == this.f240018e && cVar3 == this.f240019f && cVar4 == this.f240020g && cVar5 == this.f240021h) ? this : new a(cVar, cVar2, cVar3, cVar4, cVar5);
        }

        /* renamed from: r */
        public boolean m188500r(Member member) {
            return this.f240020g.m3645a(member);
        }

        /* renamed from: s */
        public boolean m188501s(Field field) {
            return this.f240021h.m3645a(field);
        }

        /* renamed from: t */
        public boolean m188502t(Method method) {
            return this.f240017d.m3645a(method);
        }

        public String toString() {
            return String.format("[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]", this.f240017d, this.f240018e, this.f240019f, this.f240020g, this.f240021h);
        }

        /* renamed from: u */
        public boolean m188503u(Method method) {
            return this.f240018e.m3645a(method);
        }

        /* renamed from: v */
        public boolean m188504v(Method method) {
            return this.f240019f.m3645a(method);
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public a mo188492m(InterfaceC1136f interfaceC1136f) {
            return interfaceC1136f != null ? m188499o(m188498n(this.f240017d, interfaceC1136f.getterVisibility()), m188498n(this.f240018e, interfaceC1136f.isGetterVisibility()), m188498n(this.f240019f, interfaceC1136f.setterVisibility()), m188498n(this.f240020g, interfaceC1136f.creatorVisibility()), m188498n(this.f240021h, interfaceC1136f.fieldVisibility())) : this;
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public a mo188484d(InterfaceC1136f.c cVar) {
            if (cVar == InterfaceC1136f.c.DEFAULT) {
                cVar = f240015i.f240020g;
            }
            InterfaceC1136f.c cVar2 = cVar;
            return this.f240020g == cVar2 ? this : new a(this.f240017d, this.f240018e, this.f240019f, cVar2, this.f240021h);
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public a mo188490j(InterfaceC1136f.c cVar) {
            if (cVar == InterfaceC1136f.c.DEFAULT) {
                cVar = f240015i.f240021h;
            }
            InterfaceC1136f.c cVar2 = cVar;
            return this.f240021h == cVar2 ? this : new a(this.f240017d, this.f240018e, this.f240019f, this.f240020g, cVar2);
        }

        @Override // pj3.InterfaceC60352j0
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public a mo188486f(InterfaceC1136f.c cVar) {
            if (cVar == InterfaceC1136f.c.DEFAULT) {
                cVar = f240015i.f240017d;
            }
            InterfaceC1136f.c cVar2 = cVar;
            return this.f240017d == cVar2 ? this : new a(cVar2, this.f240018e, this.f240019f, this.f240020g, this.f240021h);
        }
    }

    /* renamed from: a */
    boolean mo188481a(C60353k c60353k);

    /* renamed from: b */
    T mo188482b(InterfaceC1136f.c cVar);

    /* renamed from: c */
    T mo188483c(InterfaceC1136f.c cVar);

    /* renamed from: d */
    T mo188484d(InterfaceC1136f.c cVar);

    /* renamed from: e */
    boolean mo188485e(C60353k c60353k);

    /* renamed from: f */
    T mo188486f(InterfaceC1136f.c cVar);

    /* renamed from: g */
    boolean mo188487g(C60347h c60347h);

    /* renamed from: h */
    boolean mo188488h(AbstractC60351j abstractC60351j);

    /* renamed from: i */
    boolean mo188489i(C60353k c60353k);

    /* renamed from: j */
    T mo188490j(InterfaceC1136f.c cVar);

    /* renamed from: l */
    T mo188491l(InterfaceC1136f.b bVar);

    /* renamed from: m */
    T mo188492m(InterfaceC1136f interfaceC1136f);
}
