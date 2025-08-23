package p612t6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p037b6.C6080k0;
import p037b6.C6096t;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6093r;

/* compiled from: DefaultOggSeeker.java */
/* renamed from: t6.a */
/* loaded from: classes12.dex */
public final class C71828a implements InterfaceC71834g {

    /* renamed from: a */
    public final C71833f f287916a;

    /* renamed from: b */
    public final long f287917b;

    /* renamed from: c */
    public final long f287918c;

    /* renamed from: d */
    public final AbstractC71836i f287919d;

    /* renamed from: e */
    public int f287920e;

    /* renamed from: f */
    public long f287921f;

    /* renamed from: g */
    public long f287922g;

    /* renamed from: h */
    public long f287923h;

    /* renamed from: i */
    public long f287924i;

    /* renamed from: j */
    public long f287925j;

    /* renamed from: k */
    public long f287926k;

    /* renamed from: l */
    public long f287927l;

    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: t6.a$b */
    public final class b implements InterfaceC6078j0 {
        public b() {
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: c */
        public InterfaceC6078j0.a mo26900c(long j14) {
            return new InterfaceC6078j0.a(new C6080k0(j14, C4197k0.m19284q((C71828a.this.f287917b + BigInteger.valueOf(C71828a.this.f287919d.m224224c(j14)).multiply(BigInteger.valueOf(C71828a.this.f287918c - C71828a.this.f287917b)).divide(BigInteger.valueOf(C71828a.this.f287921f)).longValue()) - 30000, C71828a.this.f287917b, C71828a.this.f287918c - 1)));
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: f */
        public boolean mo26901f() {
            return true;
        }

        @Override // p037b6.InterfaceC6078j0
        /* renamed from: j */
        public long mo21257j() {
            return C71828a.this.f287919d.m224223b(C71828a.this.f287921f);
        }
    }

    public C71828a(AbstractC71836i abstractC71836i, long j14, long j15, long j16, long j17, boolean z14) {
        C4176a.m19070a(j14 >= 0 && j15 > j14);
        this.f287919d = abstractC71836i;
        this.f287917b = j14;
        this.f287918c = j15;
        if (j16 == j15 - j14 || z14) {
            this.f287921f = j17;
            this.f287920e = 4;
        } else {
            this.f287920e = 0;
        }
        this.f287916a = new C71833f();
    }

    @Override // p612t6.InterfaceC71834g
    /* renamed from: a */
    public long mo224193a(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14 = this.f287920e;
        if (i14 == 0) {
            long position = interfaceC6093r.getPosition();
            this.f287922g = position;
            this.f287920e = 1;
            long j14 = this.f287918c - 65307;
            if (j14 > position) {
                return j14;
            }
        } else if (i14 != 1) {
            if (i14 == 2) {
                long jM224197i = m224197i(interfaceC6093r);
                if (jM224197i != -1) {
                    return jM224197i;
                }
                this.f287920e = 3;
            } else if (i14 != 3) {
                if (i14 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m224199k(interfaceC6093r);
            this.f287920e = 4;
            return -(this.f287926k + 2);
        }
        this.f287921f = m224198j(interfaceC6093r);
        this.f287920e = 4;
        return this.f287922g;
    }

    @Override // p612t6.InterfaceC71834g
    /* renamed from: c */
    public void mo224195c(long j14) {
        this.f287923h = C4197k0.m19284q(j14, 0L, this.f287921f - 1);
        this.f287920e = 2;
        this.f287924i = this.f287917b;
        this.f287925j = this.f287918c;
        this.f287926k = 0L;
        this.f287927l = this.f287921f;
    }

    @Override // p612t6.InterfaceC71834g
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b mo224194b() {
        if (this.f287921f != 0) {
            return new b();
        }
        return null;
    }

    /* renamed from: i */
    public final long m224197i(InterfaceC6093r interfaceC6093r) throws IOException {
        if (this.f287924i == this.f287925j) {
            return -1L;
        }
        long position = interfaceC6093r.getPosition();
        if (!this.f287916a.m224219d(interfaceC6093r, this.f287925j)) {
            long j14 = this.f287924i;
            if (j14 != position) {
                return j14;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f287916a.m224216a(interfaceC6093r, false);
        interfaceC6093r.mo26885j();
        long j15 = this.f287923h;
        C71833f c71833f = this.f287916a;
        long j16 = c71833f.f287946c;
        long j17 = j15 - j16;
        int i14 = c71833f.f287951h + c71833f.f287952i;
        if (0 <= j17 && j17 < 72000) {
            return -1L;
        }
        if (j17 < 0) {
            this.f287925j = position;
            this.f287927l = j16;
        } else {
            this.f287924i = interfaceC6093r.getPosition() + i14;
            this.f287926k = this.f287916a.f287946c;
        }
        long j18 = this.f287925j;
        long j19 = this.f287924i;
        if (j18 - j19 < 100000) {
            this.f287925j = j19;
            return j19;
        }
        long position2 = interfaceC6093r.getPosition() - (i14 * (j17 <= 0 ? 2L : 1L));
        long j24 = this.f287925j;
        long j25 = this.f287924i;
        return C4197k0.m19284q(position2 + ((j17 * (j24 - j25)) / (this.f287927l - this.f287926k)), j25, j24 - 1);
    }

    /* renamed from: j */
    public long m224198j(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f287916a.m224217b();
        if (!this.f287916a.m224218c(interfaceC6093r)) {
            throw new EOFException();
        }
        this.f287916a.m224216a(interfaceC6093r, false);
        C71833f c71833f = this.f287916a;
        interfaceC6093r.mo26888m(c71833f.f287951h + c71833f.f287952i);
        long j14 = this.f287916a.f287946c;
        while (true) {
            C71833f c71833f2 = this.f287916a;
            if ((c71833f2.f287945b & 4) == 4 || !c71833f2.m224218c(interfaceC6093r) || interfaceC6093r.getPosition() >= this.f287918c || !this.f287916a.m224216a(interfaceC6093r, true)) {
                break;
            }
            C71833f c71833f3 = this.f287916a;
            if (!C6096t.m27057e(interfaceC6093r, c71833f3.f287951h + c71833f3.f287952i)) {
                break;
            }
            j14 = this.f287916a.f287946c;
        }
        return j14;
    }

    /* renamed from: k */
    public final void m224199k(InterfaceC6093r interfaceC6093r) throws IOException {
        while (true) {
            this.f287916a.m224218c(interfaceC6093r);
            this.f287916a.m224216a(interfaceC6093r, false);
            C71833f c71833f = this.f287916a;
            if (c71833f.f287946c > this.f287923h) {
                interfaceC6093r.mo26885j();
                return;
            } else {
                interfaceC6093r.mo26888m(c71833f.f287951h + c71833f.f287952i);
                this.f287924i = interfaceC6093r.getPosition();
                this.f287926k = this.f287916a.f287946c;
            }
        }
    }
}
