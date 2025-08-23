package nm3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.Serializable;
import java.lang.Comparable;
import mm3.C52609q;
import mm3.InterfaceC52610r;

/* compiled from: Range.java */
/* renamed from: nm3.k1 */
/* loaded from: classes10.dex */
public final class C55505k1<C extends Comparable> extends AbstractC55508l1 implements InterfaceC52610r<C>, Serializable {

    /* renamed from: f */
    public static final C55505k1<Comparable> f219721f = new C55505k1<>(AbstractC55483d0.m172823i(), AbstractC55483d0.m172821a());
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final AbstractC55483d0<C> f219722d;

    /* renamed from: e */
    public final AbstractC55483d0<C> f219723e;

    /* compiled from: Range.java */
    /* renamed from: nm3.k1$a */
    public static class a extends AbstractC55496h1<C55505k1<?>> implements Serializable {

        /* renamed from: d */
        public static final AbstractC55496h1<?> f219724d = new a();
        private static final long serialVersionUID = 0;

        @Override // nm3.AbstractC55496h1, java.util.Comparator
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compare(C55505k1<?> c55505k1, C55505k1<?> c55505k12) {
            return AbstractC55475b0.m172742k().mo172745f(c55505k1.f219722d, c55505k12.f219722d).mo172745f(c55505k1.f219723e, c55505k12.f219723e).mo172749j();
        }
    }

    public C55505k1(AbstractC55483d0<C> abstractC55483d0, AbstractC55483d0<C> abstractC55483d02) {
        this.f219722d = (AbstractC55483d0) C52609q.m165296q(abstractC55483d0);
        this.f219723e = (AbstractC55483d0) C52609q.m165296q(abstractC55483d02);
        if (abstractC55483d0.compareTo(abstractC55483d02) > 0 || abstractC55483d0 == AbstractC55483d0.m172821a() || abstractC55483d02 == AbstractC55483d0.m172823i()) {
            throw new IllegalArgumentException("Invalid range: " + m172880o(abstractC55483d0, abstractC55483d02));
        }
    }

    /* renamed from: a */
    public static <C extends Comparable<?>> C55505k1<C> m172873a() {
        return (C55505k1<C>) f219721f;
    }

    /* renamed from: c */
    public static <C extends Comparable<?>> C55505k1<C> m172874c(C c14) {
        return m172878h(AbstractC55483d0.m172824l(c14), AbstractC55483d0.m172821a());
    }

    /* renamed from: d */
    public static <C extends Comparable<?>> C55505k1<C> m172875d(C c14, C c15) {
        return m172878h(AbstractC55483d0.m172824l(c14), AbstractC55483d0.m172822b(c15));
    }

    /* renamed from: e */
    public static <C extends Comparable<?>> C55505k1<C> m172876e(C c14, C c15) {
        return m172878h(AbstractC55483d0.m172824l(c14), AbstractC55483d0.m172824l(c15));
    }

    /* renamed from: f */
    public static int m172877f(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: h */
    public static <C extends Comparable<?>> C55505k1<C> m172878h(AbstractC55483d0<C> abstractC55483d0, AbstractC55483d0<C> abstractC55483d02) {
        return new C55505k1<>(abstractC55483d0, abstractC55483d02);
    }

    /* renamed from: m */
    public static <C extends Comparable<?>> AbstractC55496h1<C55505k1<C>> m172879m() {
        return (AbstractC55496h1<C55505k1<C>>) a.f219724d;
    }

    /* renamed from: o */
    public static String m172880o(AbstractC55483d0<?> abstractC55483d0, AbstractC55483d0<?> abstractC55483d02) {
        StringBuilder sb4 = new StringBuilder(16);
        abstractC55483d0.mo172826p(sb4);
        sb4.append(TypeaheadConstants.TWO_DOT_VALUE);
        abstractC55483d02.mo172827q(sb4);
        return sb4.toString();
    }

    @Override // mm3.InterfaceC52610r
    @Deprecated
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean apply(C c14) {
        return m172882g(c14);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C55505k1) {
            C55505k1 c55505k1 = (C55505k1) obj;
            if (this.f219722d.equals(c55505k1.f219722d) && this.f219723e.equals(c55505k1.f219723e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m172882g(C c14) {
        C52609q.m165296q(c14);
        return this.f219722d.mo172828r(c14) && !this.f219723e.mo172828r(c14);
    }

    public int hashCode() {
        return (this.f219722d.hashCode() * 31) + this.f219723e.hashCode();
    }

    /* renamed from: i */
    public C55505k1<C> m172883i(C55505k1<C> c55505k1) {
        int iMo172825m = this.f219722d.compareTo(c55505k1.f219722d);
        int iMo172825m2 = this.f219723e.compareTo(c55505k1.f219723e);
        if (iMo172825m >= 0 && iMo172825m2 <= 0) {
            return this;
        }
        if (iMo172825m <= 0 && iMo172825m2 >= 0) {
            return c55505k1;
        }
        AbstractC55483d0<C> abstractC55483d0 = iMo172825m >= 0 ? this.f219722d : c55505k1.f219722d;
        AbstractC55483d0<C> abstractC55483d02 = iMo172825m2 <= 0 ? this.f219723e : c55505k1.f219723e;
        C52609q.m165292m(abstractC55483d0.compareTo(abstractC55483d02) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, c55505k1);
        return m172878h(abstractC55483d0, abstractC55483d02);
    }

    /* renamed from: j */
    public boolean m172884j(C55505k1<C> c55505k1) {
        return this.f219722d.compareTo(c55505k1.f219723e) <= 0 && c55505k1.f219722d.compareTo(this.f219723e) <= 0;
    }

    /* renamed from: l */
    public boolean m172885l() {
        return this.f219722d.equals(this.f219723e);
    }

    /* renamed from: n */
    public C55505k1<C> m172886n(C55505k1<C> c55505k1) {
        int iMo172825m = this.f219722d.compareTo(c55505k1.f219722d);
        int iMo172825m2 = this.f219723e.compareTo(c55505k1.f219723e);
        if (iMo172825m <= 0 && iMo172825m2 >= 0) {
            return this;
        }
        if (iMo172825m < 0 || iMo172825m2 > 0) {
            return m172878h(iMo172825m <= 0 ? this.f219722d : c55505k1.f219722d, iMo172825m2 >= 0 ? this.f219723e : c55505k1.f219723e);
        }
        return c55505k1;
    }

    public Object readResolve() {
        return equals(f219721f) ? m172873a() : this;
    }

    public String toString() {
        return m172880o(this.f219722d, this.f219723e);
    }
}
