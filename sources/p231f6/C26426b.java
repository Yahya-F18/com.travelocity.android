package p231f6;

import java.io.IOException;
import java.util.Objects;
import p037b6.AbstractC6067e;
import p037b6.C6099w;
import p037b6.C6102z;
import p037b6.InterfaceC6093r;

/* compiled from: FlacBinarySearchSeeker.java */
/* renamed from: f6.b */
/* loaded from: classes12.dex */
public final class C26426b extends AbstractC6067e {

    /* compiled from: FlacBinarySearchSeeker.java */
    /* renamed from: f6.b$b */
    public static final class b implements AbstractC6067e.f {

        /* renamed from: a */
        public final C6102z f96348a;

        /* renamed from: b */
        public final int f96349b;

        /* renamed from: c */
        public final C6099w.a f96350c;

        @Override // p037b6.AbstractC6067e.f
        /* renamed from: a */
        public AbstractC6067e.e mo26952a(InterfaceC6093r interfaceC6093r, long j14) throws IOException {
            long position = interfaceC6093r.getPosition();
            long jM78608c = m78608c(interfaceC6093r);
            long jMo26886k = interfaceC6093r.mo26886k();
            interfaceC6093r.mo26887l(Math.max(6, this.f96348a.f31919c));
            long jM78608c2 = m78608c(interfaceC6093r);
            return (jM78608c > j14 || jM78608c2 <= j14) ? jM78608c2 <= j14 ? AbstractC6067e.e.m26951f(jM78608c2, interfaceC6093r.mo26886k()) : AbstractC6067e.e.m26949d(jM78608c, position) : AbstractC6067e.e.m26950e(jMo26886k);
        }

        /* renamed from: c */
        public final long m78608c(InterfaceC6093r interfaceC6093r) throws IOException {
            while (interfaceC6093r.mo26886k() < interfaceC6093r.getLength() - 6 && !C6099w.m27066h(interfaceC6093r, this.f96348a, this.f96349b, this.f96350c)) {
                interfaceC6093r.mo26887l(1);
            }
            if (interfaceC6093r.mo26886k() < interfaceC6093r.getLength() - 6) {
                return this.f96350c.f31913a;
            }
            interfaceC6093r.mo26887l((int) (interfaceC6093r.getLength() - interfaceC6093r.mo26886k()));
            return this.f96348a.f31926j;
        }

        public b(C6102z c6102z, int i14) {
            this.f96348a = c6102z;
            this.f96349b = i14;
            this.f96350c = new C6099w.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26426b(final C6102z c6102z, int i14, long j14, long j15) {
        super(new AbstractC6067e.d() { // from class: f6.a
            @Override // p037b6.AbstractC6067e.d
            /* renamed from: a */
            public final long mo26929a(long j16) {
                return c6102z.m27089i(j16);
            }
        }, new b(c6102z, i14), c6102z.m27086f(), 0L, c6102z.f31926j, j14, j15, c6102z.m27085d(), Math.max(6, c6102z.f31919c));
        Objects.requireNonNull(c6102z);
    }
}
