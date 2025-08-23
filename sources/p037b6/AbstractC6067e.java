package p037b6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.io.IOException;
import p037b6.InterfaceC6078j0;

/* compiled from: BinarySearchSeeker.java */
/* renamed from: b6.e */
/* loaded from: classes12.dex */
public abstract class AbstractC6067e {

    /* renamed from: a */
    public final a f31759a;

    /* renamed from: b */
    public final f f31760b;

    /* renamed from: c */
    public c f31761c;

    /* renamed from: d */
    public final int f31762d;

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b6.e$a */
    public static class a implements InterfaceC6078j0 {

        /* renamed from: a */
        public final d f31763a;

        /* renamed from: b */
        public final long f31764b;

        /* renamed from: c */
        public final long f31765c;

        /* renamed from: d */
        public final long f31766d;

        /* renamed from: e */
        public final long f31767e;

        /* renamed from: f */
        public final long f31768f;

        /* renamed from: g */
        public final long f31769g;

        public a(d dVar, long j14, long j15, long j16, long j17, long j18, long j19) {
            this.f31763a = dVar;
            this.f31764b = j14;
            this.f31765c = j15;
            this.f31766d = j16;
            this.f31767e = j17;
            this.f31768f = j18;
            this.f31769g = j19;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: c */
        public InterfaceC6078j0.a mo26900c(long j14) {
            return new InterfaceC6078j0.a(new C6080k0(j14, c.m26937h(this.f31763a.mo26929a(j14), this.f31765c, this.f31766d, this.f31767e, this.f31768f, this.f31769g)));
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: f */
        public boolean mo26901f() {
            return true;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: j */
        public long mo21257j() {
            return this.f31764b;
        }

        /* renamed from: k */
        public long m26928k(long j14) {
            return this.f31763a.mo26929a(j14);
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b6.e$c */
    public static class c {

        /* renamed from: a */
        public final long f31770a;

        /* renamed from: b */
        public final long f31771b;

        /* renamed from: c */
        public final long f31772c;

        /* renamed from: d */
        public long f31773d;

        /* renamed from: e */
        public long f31774e;

        /* renamed from: f */
        public long f31775f;

        /* renamed from: g */
        public long f31776g;

        /* renamed from: h */
        public long f31777h;

        public c(long j14, long j15, long j16, long j17, long j18, long j19, long j24) {
            this.f31770a = j14;
            this.f31771b = j15;
            this.f31773d = j16;
            this.f31774e = j17;
            this.f31775f = j18;
            this.f31776g = j19;
            this.f31772c = j24;
            this.f31777h = m26937h(j15, j16, j17, j18, j19, j24);
        }

        /* renamed from: h */
        public static long m26937h(long j14, long j15, long j16, long j17, long j18, long j19) {
            if (j17 + 1 >= j18 || j15 + 1 >= j16) {
                return j17;
            }
            long j24 = (long) ((j14 - j15) * ((j18 - j17) / (j16 - j15)));
            return C4197k0.m19284q(((j24 + j17) - j19) - (j24 / 20), j17, j18 - 1);
        }

        /* renamed from: i */
        public final long m26938i() {
            return this.f31776g;
        }

        /* renamed from: j */
        public final long m26939j() {
            return this.f31775f;
        }

        /* renamed from: k */
        public final long m26940k() {
            return this.f31777h;
        }

        /* renamed from: l */
        public final long m26941l() {
            return this.f31770a;
        }

        /* renamed from: m */
        public final long m26942m() {
            return this.f31771b;
        }

        /* renamed from: n */
        public final void m26943n() {
            this.f31777h = m26937h(this.f31771b, this.f31773d, this.f31774e, this.f31775f, this.f31776g, this.f31772c);
        }

        /* renamed from: o */
        public final void m26944o(long j14, long j15) {
            this.f31774e = j14;
            this.f31776g = j15;
            m26943n();
        }

        /* renamed from: p */
        public final void m26945p(long j14, long j15) {
            this.f31773d = j14;
            this.f31775f = j15;
            m26943n();
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b6.e$d */
    public interface d {
        /* renamed from: a */
        long mo26929a(long j14);
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b6.e$e */
    public static final class e {

        /* renamed from: d */
        public static final e f31778d = new e(-3, -9223372036854775807L, -1);

        /* renamed from: a */
        public final int f31779a;

        /* renamed from: b */
        public final long f31780b;

        /* renamed from: c */
        public final long f31781c;

        public e(int i14, long j14, long j15) {
            this.f31779a = i14;
            this.f31780b = j14;
            this.f31781c = j15;
        }

        /* renamed from: d */
        public static e m26949d(long j14, long j15) {
            return new e(-1, j14, j15);
        }

        /* renamed from: e */
        public static e m26950e(long j14) {
            return new e(0, -9223372036854775807L, j14);
        }

        /* renamed from: f */
        public static e m26951f(long j14, long j15) {
            return new e(-2, j14, j15);
        }
    }

    public AbstractC6067e(d dVar, f fVar, long j14, long j15, long j16, long j17, long j18, long j19, int i14) {
        this.f31760b = fVar;
        this.f31762d = i14;
        this.f31759a = new a(dVar, j14, j15, j16, j17, j18, j19);
    }

    /* renamed from: a */
    public c m26914a(long j14) {
        return new c(j14, this.f31759a.m26928k(j14), this.f31759a.f31765c, this.f31759a.f31766d, this.f31759a.f31767e, this.f31759a.f31768f, this.f31759a.f31769g);
    }

    /* renamed from: b */
    public final InterfaceC6078j0 m26915b() {
        return this.f31759a;
    }

    /* renamed from: c */
    public int m26916c(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        while (true) {
            c cVar = (c) C4176a.m19078i(this.f31761c);
            long jM26939j = cVar.m26939j();
            long jM26938i = cVar.m26938i();
            long jM26940k = cVar.m26940k();
            if (jM26938i - jM26939j <= this.f31762d) {
                m26918e(false, jM26939j);
                return m26920g(interfaceC6093r, jM26939j, c6076i0);
            }
            if (!m26922i(interfaceC6093r, jM26940k)) {
                return m26920g(interfaceC6093r, jM26940k, c6076i0);
            }
            interfaceC6093r.mo26885j();
            e eVarMo26952a = this.f31760b.mo26952a(interfaceC6093r, cVar.m26942m());
            int i14 = eVarMo26952a.f31779a;
            if (i14 == -3) {
                m26918e(false, jM26940k);
                return m26920g(interfaceC6093r, jM26940k, c6076i0);
            }
            if (i14 == -2) {
                cVar.m26945p(eVarMo26952a.f31780b, eVarMo26952a.f31781c);
            } else {
                if (i14 != -1) {
                    if (i14 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m26922i(interfaceC6093r, eVarMo26952a.f31781c);
                    m26918e(true, eVarMo26952a.f31781c);
                    return m26920g(interfaceC6093r, eVarMo26952a.f31781c, c6076i0);
                }
                cVar.m26944o(eVarMo26952a.f31780b, eVarMo26952a.f31781c);
            }
        }
    }

    /* renamed from: d */
    public final boolean m26917d() {
        return this.f31761c != null;
    }

    /* renamed from: e */
    public final void m26918e(boolean z14, long j14) {
        this.f31761c = null;
        this.f31760b.mo26953b();
        m26919f(z14, j14);
    }

    /* renamed from: g */
    public final int m26920g(InterfaceC6093r interfaceC6093r, long j14, C6076i0 c6076i0) {
        if (j14 == interfaceC6093r.getPosition()) {
            return 0;
        }
        c6076i0.f31821a = j14;
        return 1;
    }

    /* renamed from: h */
    public final void m26921h(long j14) {
        c cVar = this.f31761c;
        if (cVar == null || cVar.m26941l() != j14) {
            this.f31761c = m26914a(j14);
        }
    }

    /* renamed from: i */
    public final boolean m26922i(InterfaceC6093r interfaceC6093r, long j14) throws IOException {
        long position = j14 - interfaceC6093r.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC6093r.mo26888m((int) position);
        return true;
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b6.e$f */
    public interface f {
        /* renamed from: a */
        e mo26952a(InterfaceC6093r interfaceC6093r, long j14) throws IOException;

        /* renamed from: b */
        default void mo26953b() {
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b6.e$b */
    public static final class b implements d {
        @Override // p037b6.AbstractC6067e.d
        /* renamed from: a */
        public long mo26929a(long j14) {
            return j14;
        }
    }

    /* renamed from: f */
    public void m26919f(boolean z14, long j14) {
    }
}
