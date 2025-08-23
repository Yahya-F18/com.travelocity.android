package p202e7;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import org.msgpack.core.MessagePack;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p202e7.InterfaceC24270i0;

/* compiled from: PsExtractor.java */
/* renamed from: e7.a0 */
/* loaded from: classes12.dex */
public final class C24254a0 implements InterfaceC6091q {

    /* renamed from: l */
    public static final InterfaceC6098v f85777l = new InterfaceC6098v() { // from class: e7.z
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C24254a0.m71518c();
        }
    };

    /* renamed from: a */
    public final C4185e0 f85778a;

    /* renamed from: b */
    public final SparseArray<a> f85779b;

    /* renamed from: c */
    public final C4212y f85780c;

    /* renamed from: d */
    public final C24288y f85781d;

    /* renamed from: e */
    public boolean f85782e;

    /* renamed from: f */
    public boolean f85783f;

    /* renamed from: g */
    public boolean f85784g;

    /* renamed from: h */
    public long f85785h;

    /* renamed from: i */
    public C24287x f85786i;

    /* renamed from: j */
    public InterfaceC6095s f85787j;

    /* renamed from: k */
    public boolean f85788k;

    /* compiled from: PsExtractor.java */
    /* renamed from: e7.a0$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC24276m f85789a;

        /* renamed from: b */
        public final C4185e0 f85790b;

        /* renamed from: c */
        public final C4211x f85791c = new C4211x(new byte[64]);

        /* renamed from: d */
        public boolean f85792d;

        /* renamed from: e */
        public boolean f85793e;

        /* renamed from: f */
        public boolean f85794f;

        /* renamed from: g */
        public int f85795g;

        /* renamed from: h */
        public long f85796h;

        public a(InterfaceC24276m interfaceC24276m, C4185e0 c4185e0) {
            this.f85789a = interfaceC24276m;
            this.f85790b = c4185e0;
        }

        /* renamed from: a */
        public void m71520a(C4212y c4212y) throws ParserException {
            c4212y.m19415l(this.f85791c.f23068a, 0, 3);
            this.f85791c.m19377p(0);
            m71521b();
            c4212y.m19415l(this.f85791c.f23068a, 0, this.f85795g);
            this.f85791c.m19377p(0);
            m71522c();
            this.f85789a.mo71530d(this.f85796h, 4);
            this.f85789a.mo71527a(c4212y);
            this.f85789a.mo71531e(false);
        }

        /* renamed from: b */
        public final void m71521b() {
            this.f85791c.m19379r(8);
            this.f85792d = this.f85791c.m19368g();
            this.f85793e = this.f85791c.m19368g();
            this.f85791c.m19379r(6);
            this.f85795g = this.f85791c.m19369h(8);
        }

        /* renamed from: c */
        public final void m71522c() {
            this.f85796h = 0L;
            if (this.f85792d) {
                this.f85791c.m19379r(4);
                this.f85791c.m19379r(1);
                this.f85791c.m19379r(1);
                long jM19369h = (this.f85791c.m19369h(3) << 30) | (this.f85791c.m19369h(15) << 15) | this.f85791c.m19369h(15);
                this.f85791c.m19379r(1);
                if (!this.f85794f && this.f85793e) {
                    this.f85791c.m19379r(4);
                    this.f85791c.m19379r(1);
                    this.f85791c.m19379r(1);
                    this.f85791c.m19379r(1);
                    this.f85790b.m19133b((this.f85791c.m19369h(3) << 30) | (this.f85791c.m19369h(15) << 15) | this.f85791c.m19369h(15));
                    this.f85794f = true;
                }
                this.f85796h = this.f85790b.m19133b(jM19369h);
            }
        }

        /* renamed from: d */
        public void m71523d() {
            this.f85794f = false;
            this.f85789a.mo71528b();
        }
    }

    public C24254a0() {
        this(new C4185e0(0L));
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m71518c() {
        return new InterfaceC6091q[]{new C24254a0()};
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        boolean z14 = this.f85778a.m19137f() == -9223372036854775807L;
        if (!z14) {
            long jM19135d = this.f85778a.m19135d();
            z14 = (jM19135d == -9223372036854775807L || jM19135d == 0 || jM19135d == j15) ? false : true;
        }
        if (z14) {
            this.f85778a.m19139i(j15);
        }
        C24287x c24287x = this.f85786i;
        if (c24287x != null) {
            c24287x.m26921h(j15);
        }
        for (int i14 = 0; i14 < this.f85779b.size(); i14++) {
            this.f85779b.valueAt(i14).m71523d();
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f85787j = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        InterfaceC24276m c24277n;
        C4176a.m19078i(this.f85787j);
        long length = interfaceC6093r.getLength();
        if (length != -1 && !this.f85781d.m71699e()) {
            return this.f85781d.m71701g(interfaceC6093r, c6076i0);
        }
        m71519f(length);
        C24287x c24287x = this.f85786i;
        if (c24287x != null && c24287x.m26917d()) {
            return this.f85786i.m26916c(interfaceC6093r, c6076i0);
        }
        interfaceC6093r.mo26885j();
        long jMo26886k = length != -1 ? length - interfaceC6093r.mo26886k() : -1L;
        if ((jMo26886k != -1 && jMo26886k < 4) || !interfaceC6093r.mo26884i(this.f85780c.m19408e(), 0, 4, true)) {
            return -1;
        }
        this.f85780c.m19401U(0);
        int iM19420q = this.f85780c.m19420q();
        if (iM19420q == 441) {
            return -1;
        }
        if (iM19420q == 442) {
            interfaceC6093r.mo26883h(this.f85780c.m19408e(), 0, 10);
            this.f85780c.m19401U(9);
            interfaceC6093r.mo26888m((this.f85780c.m19388H() & 7) + 14);
            return 0;
        }
        if (iM19420q == 443) {
            interfaceC6093r.mo26883h(this.f85780c.m19408e(), 0, 2);
            this.f85780c.m19401U(0);
            interfaceC6093r.mo26888m(this.f85780c.m19394N() + 6);
            return 0;
        }
        if (((iM19420q & (-256)) >> 8) != 1) {
            interfaceC6093r.mo26888m(1);
            return 0;
        }
        int i14 = iM19420q & SuggestionResultType.REGION;
        a aVar = this.f85779b.get(i14);
        if (!this.f85782e) {
            if (aVar == null) {
                if (i14 == 189) {
                    c24277n = new C24257c();
                    this.f85783f = true;
                    this.f85785h = interfaceC6093r.getPosition();
                } else if ((iM19420q & 224) == 192) {
                    c24277n = new C24283t();
                    this.f85783f = true;
                    this.f85785h = interfaceC6093r.getPosition();
                } else if ((iM19420q & 240) == 224) {
                    c24277n = new C24277n();
                    this.f85784g = true;
                    this.f85785h = interfaceC6093r.getPosition();
                } else {
                    c24277n = null;
                }
                if (c24277n != null) {
                    c24277n.mo71529c(this.f85787j, new InterfaceC24270i0.d(i14, 256));
                    aVar = new a(c24277n, this.f85778a);
                    this.f85779b.put(i14, aVar);
                }
            }
            if (interfaceC6093r.getPosition() > ((this.f85783f && this.f85784g) ? this.f85785h + 8192 : 1048576L)) {
                this.f85782e = true;
                this.f85787j.mo21254k();
            }
        }
        interfaceC6093r.mo26883h(this.f85780c.m19408e(), 0, 2);
        this.f85780c.m19401U(0);
        int iM19394N = this.f85780c.m19394N() + 6;
        if (aVar == null) {
            interfaceC6093r.mo26888m(iM19394N);
        } else {
            this.f85780c.m19397Q(iM19394N);
            interfaceC6093r.readFully(this.f85780c.m19408e(), 0, iM19394N);
            this.f85780c.m19401U(6);
            aVar.m71520a(this.f85780c);
            C4212y c4212y = this.f85780c;
            c4212y.m19400T(c4212y.m19405b());
        }
        return 0;
    }

    /* renamed from: f */
    public final void m71519f(long j14) {
        if (this.f85788k) {
            return;
        }
        this.f85788k = true;
        if (this.f85781d.m71697c() == -9223372036854775807L) {
            this.f85787j.mo21244a(new InterfaceC6078j0.b(this.f85781d.m71697c()));
            return;
        }
        C24287x c24287x = new C24287x(this.f85781d.m71698d(), this.f85781d.m71697c(), j14);
        this.f85786i = c24287x;
        this.f85787j.mo21244a(c24287x.m26915b());
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC6093r.mo26883h(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & MessagePack.Code.BIN8) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC6093r.mo26887l(bArr[13] & 7);
        interfaceC6093r.mo26883h(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public C24254a0(C4185e0 c4185e0) {
        this.f85778a = c4185e0;
        this.f85780c = new C4212y(4096);
        this.f85779b = new SparseArray<>();
        this.f85781d = new C24288y();
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
