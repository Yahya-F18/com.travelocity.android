package p202e7;

import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.AbstractC6067e;
import p037b6.InterfaceC6093r;

/* compiled from: TsBinarySearchSeeker.java */
/* renamed from: e7.e0 */
/* loaded from: classes12.dex */
public final class C24262e0 extends AbstractC6067e {

    /* compiled from: TsBinarySearchSeeker.java */
    /* renamed from: e7.e0$a */
    public static final class a implements AbstractC6067e.f {

        /* renamed from: a */
        public final C4185e0 f85826a;

        /* renamed from: b */
        public final C4212y f85827b = new C4212y();

        /* renamed from: c */
        public final int f85828c;

        /* renamed from: d */
        public final int f85829d;

        public a(int i14, C4185e0 c4185e0, int i15) {
            this.f85828c = i14;
            this.f85826a = c4185e0;
            this.f85829d = i15;
        }

        @Override // p037b6.AbstractC6067e.f
        /* renamed from: a */
        public AbstractC6067e.e mo26952a(InterfaceC6093r interfaceC6093r, long j14) throws IOException {
            long position = interfaceC6093r.getPosition();
            int iMin = (int) Math.min(this.f85829d, interfaceC6093r.getLength() - position);
            this.f85827b.m19397Q(iMin);
            interfaceC6093r.mo26883h(this.f85827b.m19408e(), 0, iMin);
            return m71541c(this.f85827b, j14, position);
        }

        @Override // p037b6.AbstractC6067e.f
        /* renamed from: b */
        public void mo26953b() {
            this.f85827b.m19398R(C4197k0.f23025f);
        }

        /* renamed from: c */
        public final AbstractC6067e.e m71541c(C4212y c4212y, long j14, long j15) {
            int iM71611a;
            int iM71611a2;
            int iM19410g = c4212y.m19410g();
            long j16 = -1;
            long j17 = -1;
            long j18 = -9223372036854775807L;
            while (c4212y.m19404a() >= 188 && (iM71611a2 = (iM71611a = C24272j0.m71611a(c4212y.m19408e(), c4212y.m19409f(), iM19410g)) + 188) <= iM19410g) {
                long jM71613c = C24272j0.m71613c(c4212y, iM71611a, this.f85828c);
                if (jM71613c != -9223372036854775807L) {
                    long jM19133b = this.f85826a.m19133b(jM71613c);
                    if (jM19133b > j14) {
                        return j18 == -9223372036854775807L ? AbstractC6067e.e.m26949d(jM19133b, j15) : AbstractC6067e.e.m26950e(j15 + j17);
                    }
                    if (100000 + jM19133b > j14) {
                        return AbstractC6067e.e.m26950e(iM71611a + j15);
                    }
                    j17 = iM71611a;
                    j18 = jM19133b;
                }
                c4212y.m19401U(iM71611a2);
                j16 = iM71611a2;
            }
            return j18 != -9223372036854775807L ? AbstractC6067e.e.m26951f(j18, j15 + j16) : AbstractC6067e.e.f31778d;
        }
    }

    public C24262e0(C4185e0 c4185e0, long j14, long j15, int i14, int i15) {
        super(new AbstractC6067e.b(), new a(i14, c4185e0, i15), j14, 0L, j14 + 1, 0L, j15, 188L, 940);
    }
}
