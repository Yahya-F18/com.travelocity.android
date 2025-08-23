package ie0;

import androidx.annotation.NonNull;
import java.util.Queue;
import xe0.C82584h;
import xe0.C82588l;

/* compiled from: ModelCache.java */
/* renamed from: ie0.m */
/* loaded from: classes17.dex */
public class C34161m<A, B> {

    /* renamed from: a */
    public final C82584h<b<A>, B> f129719a;

    /* compiled from: ModelCache.java */
    /* renamed from: ie0.m$a */
    public class a extends C82584h<b<A>, B> {
        public a(long j14) {
            super(j14);
        }

        @Override // xe0.C82584h
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo88605j(@NonNull b<A> bVar, B b14) {
            bVar.m101792c();
        }
    }

    /* compiled from: ModelCache.java */
    /* renamed from: ie0.m$b */
    public static final class b<A> {

        /* renamed from: d */
        public static final Queue<b<?>> f129721d = C82588l.m260882e(0);

        /* renamed from: a */
        public int f129722a;

        /* renamed from: b */
        public int f129723b;

        /* renamed from: c */
        public A f129724c;

        /* renamed from: a */
        public static <A> b<A> m101790a(A a14, int i14, int i15) {
            b<A> bVar;
            Queue<b<?>> queue = f129721d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.m101791b(a14, i14, i15);
            return bVar;
        }

        /* renamed from: b */
        public final void m101791b(A a14, int i14, int i15) {
            this.f129724c = a14;
            this.f129723b = i14;
            this.f129722a = i15;
        }

        /* renamed from: c */
        public void m101792c() {
            Queue<b<?>> queue = f129721d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f129723b == bVar.f129723b && this.f129722a == bVar.f129722a && this.f129724c.equals(bVar.f129724c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f129722a * 31) + this.f129723b) * 31) + this.f129724c.hashCode();
        }
    }

    public C34161m(long j14) {
        this.f129719a = new a(j14);
    }

    /* renamed from: a */
    public B m101787a(A a14, int i14, int i15) {
        b<A> bVarM101790a = b.m101790a(a14, i14, i15);
        B bM260865g = this.f129719a.m260865g(bVarM101790a);
        bVarM101790a.m101792c();
        return bM260865g;
    }

    /* renamed from: b */
    public void m101788b(A a14, int i14, int i15, B b14) {
        this.f129719a.m260867k(b.m101790a(a14, i14, i15), b14);
    }
}
