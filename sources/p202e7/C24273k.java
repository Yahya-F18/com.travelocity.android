package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.concurrent.atomic.AtomicInteger;
import p037b6.C6085n;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;
import qm3.C62655e;

/* compiled from: DtsReader.java */
/* renamed from: e7.k */
/* loaded from: classes12.dex */
public final class C24273k implements InterfaceC24276m {

    /* renamed from: a */
    public final C4212y f85933a;

    /* renamed from: c */
    public final String f85935c;

    /* renamed from: d */
    public final int f85936d;

    /* renamed from: e */
    public String f85937e;

    /* renamed from: f */
    public InterfaceC6086n0 f85938f;

    /* renamed from: h */
    public int f85940h;

    /* renamed from: i */
    public int f85941i;

    /* renamed from: j */
    public long f85942j;

    /* renamed from: k */
    public C4165a f85943k;

    /* renamed from: l */
    public int f85944l;

    /* renamed from: m */
    public int f85945m;

    /* renamed from: g */
    public int f85939g = 0;

    /* renamed from: p */
    public long f85948p = -9223372036854775807L;

    /* renamed from: b */
    public final AtomicInteger f85934b = new AtomicInteger();

    /* renamed from: n */
    public int f85946n = -1;

    /* renamed from: o */
    public int f85947o = -1;

    public C24273k(String str, int i14, int i15) {
        this.f85933a = new C4212y(new byte[i15]);
        this.f85935c = str;
        this.f85936d = i14;
    }

    /* renamed from: f */
    private boolean m71615f(C4212y c4212y, byte[] bArr, int i14) {
        int iMin = Math.min(c4212y.m19404a(), i14 - this.f85940h);
        c4212y.m19415l(bArr, this.f85940h, iMin);
        int i15 = this.f85940h + iMin;
        this.f85940h = i15;
        return i15 == i14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) throws ParserException {
        C4176a.m19078i(this.f85938f);
        while (c4212y.m19404a() > 0) {
            switch (this.f85939g) {
                case 0:
                    if (!m71619j(c4212y)) {
                        break;
                    } else {
                        int i14 = this.f85945m;
                        if (i14 != 3 && i14 != 4) {
                            if (i14 != 1) {
                                this.f85939g = 2;
                                break;
                            } else {
                                this.f85939g = 1;
                                break;
                            }
                        } else {
                            this.f85939g = 4;
                            break;
                        }
                    }
                    break;
                case 1:
                    if (!m71615f(c4212y, this.f85933a.m19408e(), 18)) {
                        break;
                    } else {
                        m71616g();
                        this.f85933a.m19401U(0);
                        this.f85938f.m27025b(this.f85933a, 18);
                        this.f85939g = 6;
                        break;
                    }
                case 2:
                    if (!m71615f(c4212y, this.f85933a.m19408e(), 7)) {
                        break;
                    } else {
                        this.f85946n = C6085n.m27021j(this.f85933a.m19408e());
                        this.f85939g = 3;
                        break;
                    }
                case 3:
                    if (!m71615f(c4212y, this.f85933a.m19408e(), this.f85946n)) {
                        break;
                    } else {
                        m71617h();
                        this.f85933a.m19401U(0);
                        this.f85938f.m27025b(this.f85933a, this.f85946n);
                        this.f85939g = 6;
                        break;
                    }
                case 4:
                    if (!m71615f(c4212y, this.f85933a.m19408e(), 6)) {
                        break;
                    } else {
                        int iM27023l = C6085n.m27023l(this.f85933a.m19408e());
                        this.f85947o = iM27023l;
                        int i15 = this.f85940h;
                        if (i15 > iM27023l) {
                            int i16 = i15 - iM27023l;
                            this.f85940h = i15 - i16;
                            c4212y.m19401U(c4212y.m19409f() - i16);
                        }
                        this.f85939g = 5;
                        break;
                    }
                case 5:
                    if (!m71615f(c4212y, this.f85933a.m19408e(), this.f85947o)) {
                        break;
                    } else {
                        m71618i();
                        this.f85933a.m19401U(0);
                        this.f85938f.m27025b(this.f85933a, this.f85947o);
                        this.f85939g = 6;
                        break;
                    }
                case 6:
                    int iMin = Math.min(c4212y.m19404a(), this.f85944l - this.f85940h);
                    this.f85938f.m27025b(c4212y, iMin);
                    int i17 = this.f85940h + iMin;
                    this.f85940h = i17;
                    if (i17 == this.f85944l) {
                        C4176a.m19076g(this.f85948p != -9223372036854775807L);
                        this.f85938f.mo21329e(this.f85948p, this.f85945m == 4 ? 0 : 1, this.f85944l, 0, null);
                        this.f85948p += this.f85942j;
                        this.f85939g = 0;
                        break;
                    } else {
                        break;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f85939g = 0;
        this.f85940h = 0;
        this.f85941i = 0;
        this.f85948p = -9223372036854775807L;
        this.f85934b.set(0);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f85937e = dVar.m71604b();
        this.f85938f = interfaceC6095s.mo21255m(dVar.m71605c(), 1);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f85948p = j14;
    }

    /* renamed from: g */
    public final void m71616g() {
        byte[] bArrM19408e = this.f85933a.m19408e();
        if (this.f85943k == null) {
            C4165a c4165aM27019h = C6085n.m27019h(bArrM19408e, this.f85937e, this.f85935c, this.f85936d, null);
            this.f85943k = c4165aM27019h;
            this.f85938f.mo21330f(c4165aM27019h);
        }
        this.f85944l = C6085n.m27013b(bArrM19408e);
        this.f85942j = C62655e.m194980d(C4197k0.m19244c1(C6085n.m27018g(bArrM19408e), this.f85943k.f22790z));
    }

    /* renamed from: h */
    public final void m71617h() throws ParserException {
        C6085n.b bVarM27020i = C6085n.m27020i(this.f85933a.m19408e());
        m71620k(bVarM27020i);
        this.f85944l = bVarM27020i.f31875d;
        long j14 = bVarM27020i.f31876e;
        if (j14 == -9223372036854775807L) {
            j14 = 0;
        }
        this.f85942j = j14;
    }

    /* renamed from: i */
    public final void m71618i() throws ParserException {
        C6085n.b bVarM27022k = C6085n.m27022k(this.f85933a.m19408e(), this.f85934b);
        if (this.f85945m == 3) {
            m71620k(bVarM27022k);
        }
        this.f85944l = bVarM27022k.f31875d;
        long j14 = bVarM27022k.f31876e;
        if (j14 == -9223372036854775807L) {
            j14 = 0;
        }
        this.f85942j = j14;
    }

    /* renamed from: j */
    public final boolean m71619j(C4212y c4212y) {
        while (c4212y.m19404a() > 0) {
            int i14 = this.f85941i << 8;
            this.f85941i = i14;
            int iM19388H = i14 | c4212y.m19388H();
            this.f85941i = iM19388H;
            int iM27014c = C6085n.m27014c(iM19388H);
            this.f85945m = iM27014c;
            if (iM27014c != 0) {
                byte[] bArrM19408e = this.f85933a.m19408e();
                int i15 = this.f85941i;
                bArrM19408e[0] = (byte) ((i15 >> 24) & SuggestionResultType.REGION);
                bArrM19408e[1] = (byte) ((i15 >> 16) & SuggestionResultType.REGION);
                bArrM19408e[2] = (byte) ((i15 >> 8) & SuggestionResultType.REGION);
                bArrM19408e[3] = (byte) (i15 & SuggestionResultType.REGION);
                this.f85940h = 4;
                this.f85941i = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final void m71620k(C6085n.b bVar) {
        int i14;
        int i15 = bVar.f31873b;
        if (i15 == -2147483647 || (i14 = bVar.f31874c) == -1) {
            return;
        }
        C4165a c4165a = this.f85943k;
        if (c4165a != null && i14 == c4165a.f22789y && i15 == c4165a.f22790z && C4197k0.m19242c(bVar.f31872a, c4165a.f22776l)) {
            return;
        }
        C4165a c4165a2 = this.f85943k;
        C4165a c4165aM18904H = (c4165a2 == null ? new C4165a.b() : c4165a2.m18866a()).m18919W(this.f85937e).m18931i0(bVar.f31872a).m18907K(bVar.f31874c).m18932j0(bVar.f31873b).m18922Z(this.f85935c).m18929g0(this.f85936d).m18904H();
        this.f85943k = c4165aM18904H;
        this.f85938f.mo21330f(c4165aM18904H);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
    }
}
