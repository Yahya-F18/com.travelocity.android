package p202e7;

import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.AbstractC6067e;
import p037b6.InterfaceC6093r;

/* compiled from: PsBinarySearchSeeker.java */
/* renamed from: e7.x */
/* loaded from: classes12.dex */
public final class C24287x extends AbstractC6067e {

    /* compiled from: PsBinarySearchSeeker.java */
    /* renamed from: e7.x$b */
    public static final class b implements AbstractC6067e.f {

        /* renamed from: a */
        public final C4185e0 f86143a;

        /* renamed from: b */
        public final C4212y f86144b;

        /* renamed from: d */
        public static void m71691d(C4212y c4212y) {
            int iM71690k;
            int iM19410g = c4212y.m19410g();
            if (c4212y.m19404a() < 10) {
                c4212y.m19401U(iM19410g);
                return;
            }
            c4212y.m19402V(9);
            int iM19388H = c4212y.m19388H() & 7;
            if (c4212y.m19404a() < iM19388H) {
                c4212y.m19401U(iM19410g);
                return;
            }
            c4212y.m19402V(iM19388H);
            if (c4212y.m19404a() < 4) {
                c4212y.m19401U(iM19410g);
                return;
            }
            if (C24287x.m71690k(c4212y.m19408e(), c4212y.m19409f()) == 443) {
                c4212y.m19402V(4);
                int iM19394N = c4212y.m19394N();
                if (c4212y.m19404a() < iM19394N) {
                    c4212y.m19401U(iM19410g);
                    return;
                }
                c4212y.m19402V(iM19394N);
            }
            while (c4212y.m19404a() >= 4 && (iM71690k = C24287x.m71690k(c4212y.m19408e(), c4212y.m19409f())) != 442 && iM71690k != 441 && (iM71690k >>> 8) == 1) {
                c4212y.m19402V(4);
                if (c4212y.m19404a() < 2) {
                    c4212y.m19401U(iM19410g);
                    return;
                }
                c4212y.m19401U(Math.min(c4212y.m19410g(), c4212y.m19409f() + c4212y.m19394N()));
            }
        }

        @Override // p037b6.AbstractC6067e.f
        /* renamed from: a */
        public AbstractC6067e.e mo26952a(InterfaceC6093r interfaceC6093r, long j14) throws IOException {
            long position = interfaceC6093r.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC6093r.getLength() - position);
            this.f86144b.m19397Q(iMin);
            interfaceC6093r.mo26883h(this.f86144b.m19408e(), 0, iMin);
            return m71692c(this.f86144b, j14, position);
        }

        @Override // p037b6.AbstractC6067e.f
        /* renamed from: b */
        public void mo26953b() {
            this.f86144b.m19398R(C4197k0.f23025f);
        }

        /* renamed from: c */
        public final AbstractC6067e.e m71692c(C4212y c4212y, long j14, long j15) {
            int iM19409f = -1;
            int iM19409f2 = -1;
            long j16 = -9223372036854775807L;
            while (c4212y.m19404a() >= 4) {
                if (C24287x.m71690k(c4212y.m19408e(), c4212y.m19409f()) != 442) {
                    c4212y.m19402V(1);
                } else {
                    c4212y.m19402V(4);
                    long jM71694l = C24288y.m71694l(c4212y);
                    if (jM71694l != -9223372036854775807L) {
                        long jM19133b = this.f86143a.m19133b(jM71694l);
                        if (jM19133b > j14) {
                            return j16 == -9223372036854775807L ? AbstractC6067e.e.m26949d(jM19133b, j15) : AbstractC6067e.e.m26950e(j15 + iM19409f2);
                        }
                        if (100000 + jM19133b > j14) {
                            return AbstractC6067e.e.m26950e(j15 + c4212y.m19409f());
                        }
                        iM19409f2 = c4212y.m19409f();
                        j16 = jM19133b;
                    }
                    m71691d(c4212y);
                    iM19409f = c4212y.m19409f();
                }
            }
            return j16 != -9223372036854775807L ? AbstractC6067e.e.m26951f(j16, j15 + iM19409f) : AbstractC6067e.e.f31778d;
        }

        public b(C4185e0 c4185e0) {
            this.f86143a = c4185e0;
            this.f86144b = new C4212y();
        }
    }

    public C24287x(C4185e0 c4185e0, long j14, long j15) {
        super(new AbstractC6067e.b(), new b(c4185e0), j14, 0L, j14 + 1, 0L, j15, 188L, 1000);
    }

    /* renamed from: k */
    public static int m71690k(byte[] bArr, int i14) {
        return (bArr[i14 + 3] & 255) | ((bArr[i14] & 255) << 24) | ((bArr[i14 + 1] & 255) << 16) | ((bArr[i14 + 2] & 255) << 8);
    }
}
