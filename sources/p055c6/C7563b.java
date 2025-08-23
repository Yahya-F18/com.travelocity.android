package p055c6;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import p037b6.C6073h;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;

/* compiled from: AmrExtractor.java */
/* renamed from: c6.b */
/* loaded from: classes12.dex */
public final class C7563b implements InterfaceC6091q {

    /* renamed from: r */
    public static final int[] f38889r;

    /* renamed from: u */
    public static final int f38892u;

    /* renamed from: a */
    public final byte[] f38893a;

    /* renamed from: b */
    public final int f38894b;

    /* renamed from: c */
    public boolean f38895c;

    /* renamed from: d */
    public long f38896d;

    /* renamed from: e */
    public int f38897e;

    /* renamed from: f */
    public int f38898f;

    /* renamed from: g */
    public boolean f38899g;

    /* renamed from: h */
    public long f38900h;

    /* renamed from: i */
    public int f38901i;

    /* renamed from: j */
    public int f38902j;

    /* renamed from: k */
    public long f38903k;

    /* renamed from: l */
    public InterfaceC6095s f38904l;

    /* renamed from: m */
    public InterfaceC6086n0 f38905m;

    /* renamed from: n */
    public InterfaceC6078j0 f38906n;

    /* renamed from: o */
    public boolean f38907o;

    /* renamed from: p */
    public static final InterfaceC6098v f38887p = new InterfaceC6098v() { // from class: c6.a
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C7563b.m31543c();
        }
    };

    /* renamed from: q */
    public static final int[] f38888q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: s */
    public static final byte[] f38890s = C4197k0.m19303w0("#!AMR\n");

    /* renamed from: t */
    public static final byte[] f38891t = C4197k0.m19303w0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f38889r = iArr;
        f38892u = iArr[8];
    }

    public C7563b() {
        this(0);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m31543c() {
        return new InterfaceC6091q[]{new C7563b()};
    }

    /* renamed from: h */
    public static int m31544h(int i14, long j14) {
        return (int) ((i14 * 8000000) / j14);
    }

    /* renamed from: p */
    public static boolean m31545p(InterfaceC6093r interfaceC6093r, byte[] bArr) throws IOException {
        interfaceC6093r.mo26885j();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC6093r.mo26883h(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f38896d = 0L;
        this.f38897e = 0;
        this.f38898f = 0;
        if (j14 != 0) {
            InterfaceC6078j0 interfaceC6078j0 = this.f38906n;
            if (interfaceC6078j0 instanceof C6073h) {
                this.f38903k = ((C6073h) interfaceC6078j0).m26975b(j14);
                return;
            }
        }
        this.f38903k = 0L;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f38904l = interfaceC6095s;
        this.f38905m = interfaceC6095s.mo21255m(0, 1);
        interfaceC6095s.mo21254k();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        m31546f();
        if (interfaceC6093r.getPosition() == 0 && !m31555r(interfaceC6093r)) {
            throw ParserException.m18851a("Could not find AMR header.", null);
        }
        m31552n();
        int iM31556s = m31556s(interfaceC6093r);
        m31553o(interfaceC6093r.getLength(), iM31556s);
        return iM31556s;
    }

    /* renamed from: f */
    public final void m31546f() {
        C4176a.m19078i(this.f38905m);
        C4197k0.m19260i(this.f38904l);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return m31555r(interfaceC6093r);
    }

    /* renamed from: i */
    public final InterfaceC6078j0 m31547i(long j14, boolean z14) {
        return new C6073h(j14, this.f38900h, m31544h(this.f38901i, 20000L), this.f38901i, z14);
    }

    /* renamed from: j */
    public final int m31548j(int i14) throws ParserException {
        if (m31550l(i14)) {
            return this.f38895c ? f38889r[i14] : f38888q[i14];
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Illegal AMR ");
        sb4.append(this.f38895c ? "WB" : "NB");
        sb4.append(" frame type ");
        sb4.append(i14);
        throw ParserException.m18851a(sb4.toString(), null);
    }

    /* renamed from: k */
    public final boolean m31549k(int i14) {
        if (this.f38895c) {
            return false;
        }
        return i14 < 12 || i14 > 14;
    }

    /* renamed from: l */
    public final boolean m31550l(int i14) {
        if (i14 < 0 || i14 > 15) {
            return false;
        }
        return m31551m(i14) || m31549k(i14);
    }

    /* renamed from: m */
    public final boolean m31551m(int i14) {
        if (this.f38895c) {
            return i14 < 10 || i14 > 13;
        }
        return false;
    }

    /* renamed from: n */
    public final void m31552n() {
        if (this.f38907o) {
            return;
        }
        this.f38907o = true;
        boolean z14 = this.f38895c;
        this.f38905m.mo21330f(new C4165a.b().m18931i0(z14 ? "audio/amr-wb" : "audio/3gpp").m18923a0(f38892u).m18907K(1).m18932j0(z14 ? 16000 : SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG).m18904H());
    }

    /* renamed from: o */
    public final void m31553o(long j14, int i14) {
        int i15;
        if (this.f38899g) {
            return;
        }
        int i16 = this.f38894b;
        if ((i16 & 1) == 0 || j14 == -1 || !((i15 = this.f38901i) == -1 || i15 == this.f38897e)) {
            InterfaceC6078j0.b bVar = new InterfaceC6078j0.b(-9223372036854775807L);
            this.f38906n = bVar;
            this.f38904l.mo21244a(bVar);
            this.f38899g = true;
            return;
        }
        if (this.f38902j >= 20 || i14 == -1) {
            InterfaceC6078j0 interfaceC6078j0M31547i = m31547i(j14, (i16 & 2) != 0);
            this.f38906n = interfaceC6078j0M31547i;
            this.f38904l.mo21244a(interfaceC6078j0M31547i);
            this.f38899g = true;
        }
    }

    /* renamed from: q */
    public final int m31554q(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26883h(this.f38893a, 0, 1);
        byte b14 = this.f38893a[0];
        if ((b14 & 131) <= 0) {
            return m31548j((b14 >> 3) & 15);
        }
        throw ParserException.m18851a("Invalid padding bits for frame header " + ((int) b14), null);
    }

    /* renamed from: r */
    public final boolean m31555r(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArr = f38890s;
        if (m31545p(interfaceC6093r, bArr)) {
            this.f38895c = false;
            interfaceC6093r.mo26888m(bArr.length);
            return true;
        }
        byte[] bArr2 = f38891t;
        if (!m31545p(interfaceC6093r, bArr2)) {
            return false;
        }
        this.f38895c = true;
        interfaceC6093r.mo26888m(bArr2.length);
        return true;
    }

    /* renamed from: s */
    public final int m31556s(InterfaceC6093r interfaceC6093r) throws IOException {
        if (this.f38898f == 0) {
            try {
                int iM31554q = m31554q(interfaceC6093r);
                this.f38897e = iM31554q;
                this.f38898f = iM31554q;
                if (this.f38901i == -1) {
                    this.f38900h = interfaceC6093r.getPosition();
                    this.f38901i = this.f38897e;
                }
                if (this.f38901i == this.f38897e) {
                    this.f38902j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iM27026d = this.f38905m.m27026d(interfaceC6093r, this.f38898f, true);
        if (iM27026d == -1) {
            return -1;
        }
        int i14 = this.f38898f - iM27026d;
        this.f38898f = i14;
        if (i14 > 0) {
            return 0;
        }
        this.f38905m.mo21329e(this.f38903k + this.f38896d, 1, this.f38897e, 0, null);
        this.f38896d += 20000;
        return 0;
    }

    public C7563b(int i14) {
        this.f38894b = (i14 & 2) != 0 ? i14 | 1 : i14;
        this.f38893a = new byte[1];
        this.f38901i = -1;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
