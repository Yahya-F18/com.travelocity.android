package p612t6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;

/* compiled from: StreamReader.java */
/* renamed from: t6.i */
/* loaded from: classes12.dex */
public abstract class AbstractC71836i {

    /* renamed from: b */
    public InterfaceC6086n0 f287959b;

    /* renamed from: c */
    public InterfaceC6095s f287960c;

    /* renamed from: d */
    public InterfaceC71834g f287961d;

    /* renamed from: e */
    public long f287962e;

    /* renamed from: f */
    public long f287963f;

    /* renamed from: g */
    public long f287964g;

    /* renamed from: h */
    public int f287965h;

    /* renamed from: i */
    public int f287966i;

    /* renamed from: k */
    public long f287968k;

    /* renamed from: l */
    public boolean f287969l;

    /* renamed from: m */
    public boolean f287970m;

    /* renamed from: a */
    public final C71832e f287958a = new C71832e();

    /* renamed from: j */
    public b f287967j = new b();

    /* compiled from: StreamReader.java */
    /* renamed from: t6.i$b */
    public static class b {

        /* renamed from: a */
        public C4165a f287971a;

        /* renamed from: b */
        public InterfaceC71834g f287972b;
    }

    /* renamed from: a */
    public final void m224222a() {
        C4176a.m19078i(this.f287959b);
        C4197k0.m19260i(this.f287960c);
    }

    /* renamed from: b */
    public long m224223b(long j14) {
        return (j14 * 1000000) / this.f287966i;
    }

    /* renamed from: c */
    public long m224224c(long j14) {
        return (this.f287966i * j14) / 1000000;
    }

    /* renamed from: d */
    public void m224225d(InterfaceC6095s interfaceC6095s, InterfaceC6086n0 interfaceC6086n0) {
        this.f287960c = interfaceC6095s;
        this.f287959b = interfaceC6086n0;
        mo224204l(true);
    }

    /* renamed from: e */
    public void mo224226e(long j14) {
        this.f287964g = j14;
    }

    /* renamed from: f */
    public abstract long mo224202f(C4212y c4212y);

    /* renamed from: g */
    public final int m224227g(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        m224222a();
        int i14 = this.f287965h;
        if (i14 == 0) {
            return m224229j(interfaceC6093r);
        }
        if (i14 == 1) {
            interfaceC6093r.mo26888m((int) this.f287963f);
            this.f287965h = 2;
            return 0;
        }
        if (i14 == 2) {
            C4197k0.m19260i(this.f287961d);
            return m224230k(interfaceC6093r, c6076i0);
        }
        if (i14 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: h */
    public abstract boolean mo224203h(C4212y c4212y, long j14, b bVar) throws IOException;

    /* renamed from: i */
    public final boolean m224228i(InterfaceC6093r interfaceC6093r) throws IOException {
        while (this.f287958a.m224213d(interfaceC6093r)) {
            this.f287968k = interfaceC6093r.getPosition() - this.f287963f;
            if (!mo224203h(this.f287958a.m224212c(), this.f287963f, this.f287967j)) {
                return true;
            }
            this.f287963f = interfaceC6093r.getPosition();
        }
        this.f287965h = 3;
        return false;
    }

    /* renamed from: j */
    public final int m224229j(InterfaceC6093r interfaceC6093r) throws IOException {
        if (!m224228i(interfaceC6093r)) {
            return -1;
        }
        C4165a c4165a = this.f287967j.f287971a;
        this.f287966i = c4165a.f22790z;
        if (!this.f287970m) {
            this.f287959b.mo21330f(c4165a);
            this.f287970m = true;
        }
        InterfaceC71834g interfaceC71834g = this.f287967j.f287972b;
        if (interfaceC71834g != null) {
            this.f287961d = interfaceC71834g;
        } else if (interfaceC6093r.getLength() == -1) {
            this.f287961d = new c();
        } else {
            C71833f c71833fM224211b = this.f287958a.m224211b();
            this.f287961d = new C71828a(this, this.f287963f, interfaceC6093r.getLength(), c71833fM224211b.f287951h + c71833fM224211b.f287952i, c71833fM224211b.f287946c, (c71833fM224211b.f287945b & 4) != 0);
        }
        this.f287965h = 2;
        this.f287958a.m224215f();
        return 0;
    }

    /* renamed from: k */
    public final int m224230k(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        long jMo224193a = this.f287961d.mo224193a(interfaceC6093r);
        if (jMo224193a >= 0) {
            c6076i0.f31821a = jMo224193a;
            return 1;
        }
        if (jMo224193a < -1) {
            mo224226e(-(jMo224193a + 2));
        }
        if (!this.f287969l) {
            this.f287960c.mo21244a((InterfaceC6078j0) C4176a.m19078i(this.f287961d.mo224194b()));
            this.f287969l = true;
        }
        if (this.f287968k <= 0 && !this.f287958a.m224213d(interfaceC6093r)) {
            this.f287965h = 3;
            return -1;
        }
        this.f287968k = 0L;
        C4212y c4212yM224212c = this.f287958a.m224212c();
        long jMo224202f = mo224202f(c4212yM224212c);
        if (jMo224202f >= 0) {
            long j14 = this.f287964g;
            if (j14 + jMo224202f >= this.f287962e) {
                long jM224223b = m224223b(j14);
                this.f287959b.m27025b(c4212yM224212c, c4212yM224212c.m19410g());
                this.f287959b.mo21329e(jM224223b, 1, c4212yM224212c.m19410g(), 0, null);
                this.f287962e = -1L;
            }
        }
        this.f287964g += jMo224202f;
        return 0;
    }

    /* renamed from: l */
    public void mo224204l(boolean z14) {
        if (z14) {
            this.f287967j = new b();
            this.f287963f = 0L;
            this.f287965h = 0;
        } else {
            this.f287965h = 1;
        }
        this.f287962e = -1L;
        this.f287964g = 0L;
    }

    /* renamed from: m */
    public final void m224231m(long j14, long j15) {
        this.f287958a.m224214e();
        if (j14 == 0) {
            mo224204l(!this.f287969l);
        } else if (this.f287965h != 0) {
            this.f287962e = m224224c(j15);
            ((InterfaceC71834g) C4197k0.m19260i(this.f287961d)).mo224195c(this.f287962e);
            this.f287965h = 2;
        }
    }

    /* compiled from: StreamReader.java */
    /* renamed from: t6.i$c */
    public static final class c implements InterfaceC71834g {
        public c() {
        }

        @Override // p612t6.InterfaceC71834g
        /* renamed from: a */
        public long mo224193a(InterfaceC6093r interfaceC6093r) {
            return -1L;
        }

        @Override // p612t6.InterfaceC71834g
        /* renamed from: b */
        public InterfaceC6078j0 mo224194b() {
            return new InterfaceC6078j0.b(-9223372036854775807L);
        }

        @Override // p612t6.InterfaceC71834g
        /* renamed from: c */
        public void mo224195c(long j14) {
        }
    }
}
