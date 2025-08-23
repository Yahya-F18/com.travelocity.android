package nm3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mm3.C52609q;
import nm3.AbstractC55507l0;

/* compiled from: ImmutableRangeSet.java */
/* renamed from: nm3.o0 */
/* loaded from: classes10.dex */
public final class C55516o0<C extends Comparable> extends AbstractC55491g<C> implements Serializable {

    /* renamed from: e */
    public static final C55516o0<Comparable<?>> f219766e = new C55516o0<>(AbstractC55507l0.m172888A());

    /* renamed from: f */
    public static final C55516o0<Comparable<?>> f219767f = new C55516o0<>(AbstractC55507l0.m172889B(C55505k1.m172873a()));

    /* renamed from: d */
    public final transient AbstractC55507l0<C55505k1<C>> f219768d;

    /* compiled from: ImmutableRangeSet.java */
    /* renamed from: nm3.o0$a */
    public static class a<C extends Comparable<?>> {

        /* renamed from: a */
        public final List<C55505k1<C>> f219769a = C55537v0.m173078h();

        /* renamed from: a */
        public a<C> m172956a(C55505k1<C> c55505k1) {
            C52609q.m165291l(!c55505k1.m172885l(), "range must not be empty, but was %s", c55505k1);
            this.f219769a.add(c55505k1);
            return this;
        }

        /* renamed from: b */
        public a<C> m172957b(Iterable<C55505k1<C>> iterable) {
            Iterator<C55505k1<C>> it = iterable.iterator();
            while (it.hasNext()) {
                m172956a(it.next());
            }
            return this;
        }

        /* renamed from: c */
        public C55516o0<C> m172958c() {
            AbstractC55507l0.a aVar = new AbstractC55507l0.a(this.f219769a.size());
            Collections.sort(this.f219769a, C55505k1.m172879m());
            InterfaceC55499i1 interfaceC55499i1M173060s = C55531t0.m173060s(this.f219769a.iterator());
            while (interfaceC55499i1M173060s.hasNext()) {
                C55505k1 c55505k1M172886n = (C55505k1) interfaceC55499i1M173060s.next();
                while (interfaceC55499i1M173060s.hasNext()) {
                    C55505k1<C> c55505k1 = (C55505k1) interfaceC55499i1M173060s.peek();
                    if (c55505k1M172886n.m172884j(c55505k1)) {
                        C52609q.m165292m(c55505k1M172886n.m172883i(c55505k1).m172885l(), "Overlapping ranges not permitted but found %s overlapping %s", c55505k1M172886n, c55505k1);
                        c55505k1M172886n = c55505k1M172886n.m172886n((C55505k1) interfaceC55499i1M173060s.next());
                    }
                }
                aVar.mo172869a(c55505k1M172886n);
            }
            AbstractC55507l0 abstractC55507l0M172910k = aVar.m172910k();
            return abstractC55507l0M172910k.isEmpty() ? C55516o0.m172954e() : (abstractC55507l0M172910k.size() == 1 && ((C55505k1) C55528s0.m173037h(abstractC55507l0M172910k)).equals(C55505k1.m172873a())) ? C55516o0.m172952b() : new C55516o0<>(abstractC55507l0M172910k);
        }

        /* renamed from: d */
        public a<C> m172959d(a<C> aVar) {
            m172957b(aVar.f219769a);
            return this;
        }
    }

    /* compiled from: ImmutableRangeSet.java */
    /* renamed from: nm3.o0$b */
    public static final class b<C extends Comparable> implements Serializable {

        /* renamed from: d */
        public final AbstractC55507l0<C55505k1<C>> f219770d;

        public b(AbstractC55507l0<C55505k1<C>> abstractC55507l0) {
            this.f219770d = abstractC55507l0;
        }

        public Object readResolve() {
            return this.f219770d.isEmpty() ? C55516o0.m172954e() : this.f219770d.equals(AbstractC55507l0.m172889B(C55505k1.m172873a())) ? C55516o0.m172952b() : new C55516o0(this.f219770d);
        }
    }

    public C55516o0(AbstractC55507l0<C55505k1<C>> abstractC55507l0) {
        this.f219768d = abstractC55507l0;
    }

    /* renamed from: b */
    public static <C extends Comparable> C55516o0<C> m172952b() {
        return f219767f;
    }

    /* renamed from: d */
    public static <C extends Comparable<?>> a<C> m172953d() {
        return new a<>();
    }

    /* renamed from: e */
    public static <C extends Comparable> C55516o0<C> m172954e() {
        return f219766e;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // nm3.InterfaceC55511m1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC55519p0<C55505k1<C>> mo172943a() {
        return this.f219768d.isEmpty() ? AbstractC55519p0.m172969C() : new C55523q1(this.f219768d, C55505k1.m172879m());
    }

    @Override // nm3.AbstractC55491g
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Object writeReplace() {
        return new b(this.f219768d);
    }
}
