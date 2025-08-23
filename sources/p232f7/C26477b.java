package p232f7;

import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.IOException;
import okhttp3.internal.http.StatusLine;
import p037b6.C6076i0;
import p037b6.C6094r0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;

/* compiled from: WavExtractor.java */
/* renamed from: f7.b */
/* loaded from: classes12.dex */
public final class C26477b implements InterfaceC6091q {

    /* renamed from: h */
    public static final InterfaceC6098v f96603h = new InterfaceC6098v() { // from class: f7.a
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C26477b.m78698c();
        }
    };

    /* renamed from: a */
    public InterfaceC6095s f96604a;

    /* renamed from: b */
    public InterfaceC6086n0 f96605b;

    /* renamed from: e */
    public b f96608e;

    /* renamed from: c */
    public int f96606c = 0;

    /* renamed from: d */
    public long f96607d = -1;

    /* renamed from: f */
    public int f96609f = -1;

    /* renamed from: g */
    public long f96610g = -1;

    /* compiled from: WavExtractor.java */
    /* renamed from: f7.b$a */
    public static final class a implements b {

        /* renamed from: m */
        public static final int[] f96611m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: n */
        public static final int[] f96612n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: a */
        public final InterfaceC6095s f96613a;

        /* renamed from: b */
        public final InterfaceC6086n0 f96614b;

        /* renamed from: c */
        public final C26478c f96615c;

        /* renamed from: d */
        public final int f96616d;

        /* renamed from: e */
        public final byte[] f96617e;

        /* renamed from: f */
        public final C4212y f96618f;

        /* renamed from: g */
        public final int f96619g;

        /* renamed from: h */
        public final C4165a f96620h;

        /* renamed from: i */
        public int f96621i;

        /* renamed from: j */
        public long f96622j;

        /* renamed from: k */
        public int f96623k;

        /* renamed from: l */
        public long f96624l;

        public a(InterfaceC6095s interfaceC6095s, InterfaceC6086n0 interfaceC6086n0, C26478c c26478c) throws ParserException {
            this.f96613a = interfaceC6095s;
            this.f96614b = interfaceC6086n0;
            this.f96615c = c26478c;
            int iMax = Math.max(1, c26478c.f96635c / 10);
            this.f96619g = iMax;
            C4212y c4212y = new C4212y(c26478c.f96639g);
            c4212y.m19429z();
            int iM19429z = c4212y.m19429z();
            this.f96616d = iM19429z;
            int i14 = c26478c.f96634b;
            int i15 = (((c26478c.f96637e - (i14 * 4)) * 8) / (c26478c.f96638f * i14)) + 1;
            if (iM19429z == i15) {
                int iM19266k = C4197k0.m19266k(iMax, iM19429z);
                this.f96617e = new byte[c26478c.f96637e * iM19266k];
                this.f96618f = new C4212y(iM19266k * m78705h(iM19429z, i14));
                int i16 = ((c26478c.f96635c * c26478c.f96637e) * 8) / iM19429z;
                this.f96620h = new C4165a.b().m18931i0("audio/raw").m18906J(i16).m18926d0(i16).m18923a0(m78705h(iMax, i14)).m18907K(c26478c.f96634b).m18932j0(c26478c.f96635c).m18925c0(2).m18904H();
                return;
            }
            throw ParserException.m18851a("Expected frames per block: " + i15 + "; got: " + iM19429z, null);
        }

        /* renamed from: h */
        public static int m78705h(int i14, int i15) {
            return i14 * 2 * i15;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // p232f7.C26477b.b
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean mo78706a(p037b6.InterfaceC6093r r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f96619g
                int r1 = r6.f96623k
                int r1 = r6.m78711f(r1)
                int r0 = r0 - r1
                int r1 = r6.f96616d
                int r0 = androidx.media3.common.util.C4197k0.m19266k(r0, r1)
                f7.c r1 = r6.f96615c
                int r1 = r1.f96637e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f96621i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f96617e
                int r5 = r6.f96621i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f96621i
                int r4 = r4 + r3
                r6.f96621i = r4
                goto L1e
            L3e:
                int r7 = r6.f96621i
                f7.c r8 = r6.f96615c
                int r8 = r8.f96637e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f96617e
                androidx.media3.common.util.y r9 = r6.f96618f
                r6.m78709d(r8, r7, r9)
                int r8 = r6.f96621i
                f7.c r9 = r6.f96615c
                int r9 = r9.f96637e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f96621i = r8
                androidx.media3.common.util.y r7 = r6.f96618f
                int r7 = r7.m19410g()
                b6.n0 r8 = r6.f96614b
                androidx.media3.common.util.y r9 = r6.f96618f
                r8.m27025b(r9, r7)
                int r8 = r6.f96623k
                int r8 = r8 + r7
                r6.f96623k = r8
                int r7 = r6.m78711f(r8)
                int r8 = r6.f96619g
                if (r7 < r8) goto L75
                r6.m78713i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f96623k
                int r7 = r6.m78711f(r7)
                if (r7 <= 0) goto L82
                r6.m78713i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p232f7.C26477b.a.mo78706a(b6.r, long):boolean");
        }

        @Override // p232f7.C26477b.b
        /* renamed from: b */
        public void mo78707b(int i14, long j14) {
            this.f96613a.mo21244a(new C26480e(this.f96615c, this.f96616d, i14, j14));
            this.f96614b.mo21330f(this.f96620h);
        }

        @Override // p232f7.C26477b.b
        /* renamed from: c */
        public void mo78708c(long j14) {
            this.f96621i = 0;
            this.f96622j = j14;
            this.f96623k = 0;
            this.f96624l = 0L;
        }

        /* renamed from: d */
        public final void m78709d(byte[] bArr, int i14, C4212y c4212y) {
            for (int i15 = 0; i15 < i14; i15++) {
                for (int i16 = 0; i16 < this.f96615c.f96634b; i16++) {
                    m78710e(bArr, i15, i16, c4212y.m19408e());
                }
            }
            int iM78712g = m78712g(this.f96616d * i14);
            c4212y.m19401U(0);
            c4212y.m19400T(iM78712g);
        }

        /* renamed from: e */
        public final void m78710e(byte[] bArr, int i14, int i15, byte[] bArr2) {
            C26478c c26478c = this.f96615c;
            int i16 = c26478c.f96637e;
            int i17 = c26478c.f96634b;
            int i18 = (i14 * i16) + (i15 * 4);
            int i19 = (i17 * 4) + i18;
            int i24 = (i16 / i17) - 4;
            int iM19281p = (short) (((bArr[i18 + 1] & 255) << 8) | (bArr[i18] & 255));
            int iMin = Math.min(bArr[i18 + 2] & 255, 88);
            int i25 = f96612n[iMin];
            int i26 = ((i14 * this.f96616d * i17) + i15) * 2;
            bArr2[i26] = (byte) (iM19281p & SuggestionResultType.REGION);
            bArr2[i26 + 1] = (byte) (iM19281p >> 8);
            for (int i27 = 0; i27 < i24 * 2; i27++) {
                byte b14 = bArr[((i27 / 8) * i17 * 4) + i19 + ((i27 / 2) % 4)];
                int i28 = i27 % 2 == 0 ? b14 & 15 : (b14 & 255) >> 4;
                int i29 = ((((i28 & 7) * 2) + 1) * i25) >> 3;
                if ((i28 & 8) != 0) {
                    i29 = -i29;
                }
                iM19281p = C4197k0.m19281p(iM19281p + i29, -32768, 32767);
                i26 += i17 * 2;
                bArr2[i26] = (byte) (iM19281p & SuggestionResultType.REGION);
                bArr2[i26 + 1] = (byte) (iM19281p >> 8);
                int i34 = iMin + f96611m[i28];
                int[] iArr = f96612n;
                iMin = C4197k0.m19281p(i34, 0, iArr.length - 1);
                i25 = iArr[iMin];
            }
        }

        /* renamed from: f */
        public final int m78711f(int i14) {
            return i14 / (this.f96615c.f96634b * 2);
        }

        /* renamed from: g */
        public final int m78712g(int i14) {
            return m78705h(i14, this.f96615c.f96634b);
        }

        /* renamed from: i */
        public final void m78713i(int i14) {
            long jM19247d1 = this.f96622j + C4197k0.m19247d1(this.f96624l, 1000000L, this.f96615c.f96635c);
            int iM78712g = m78712g(i14);
            this.f96614b.mo21329e(jM19247d1, 1, iM78712g, this.f96623k - iM78712g, null);
            this.f96624l += i14;
            this.f96623k -= iM78712g;
        }
    }

    /* compiled from: WavExtractor.java */
    /* renamed from: f7.b$b */
    public interface b {
        /* renamed from: a */
        boolean mo78706a(InterfaceC6093r interfaceC6093r, long j14) throws IOException;

        /* renamed from: b */
        void mo78707b(int i14, long j14) throws ParserException;

        /* renamed from: c */
        void mo78708c(long j14);
    }

    /* compiled from: WavExtractor.java */
    /* renamed from: f7.b$c */
    public static final class c implements b {

        /* renamed from: a */
        public final InterfaceC6095s f96625a;

        /* renamed from: b */
        public final InterfaceC6086n0 f96626b;

        /* renamed from: c */
        public final C26478c f96627c;

        /* renamed from: d */
        public final C4165a f96628d;

        /* renamed from: e */
        public final int f96629e;

        /* renamed from: f */
        public long f96630f;

        /* renamed from: g */
        public int f96631g;

        /* renamed from: h */
        public long f96632h;

        public c(InterfaceC6095s interfaceC6095s, InterfaceC6086n0 interfaceC6086n0, C26478c c26478c, String str, int i14) throws ParserException {
            this.f96625a = interfaceC6095s;
            this.f96626b = interfaceC6086n0;
            this.f96627c = c26478c;
            int i15 = (c26478c.f96634b * c26478c.f96638f) / 8;
            if (c26478c.f96637e == i15) {
                int i16 = c26478c.f96635c;
                int i17 = i16 * i15 * 8;
                int iMax = Math.max(i15, (i16 * i15) / 10);
                this.f96629e = iMax;
                this.f96628d = new C4165a.b().m18931i0(str).m18906J(i17).m18926d0(i17).m18923a0(iMax).m18907K(c26478c.f96634b).m18932j0(c26478c.f96635c).m18925c0(i14).m18904H();
                return;
            }
            throw ParserException.m18851a("Expected block size: " + i15 + "; got: " + c26478c.f96637e, null);
        }

        @Override // p232f7.C26477b.b
        /* renamed from: a */
        public boolean mo78706a(InterfaceC6093r interfaceC6093r, long j14) throws IOException {
            int i14;
            int i15;
            long j15 = j14;
            while (j15 > 0 && (i14 = this.f96631g) < (i15 = this.f96629e)) {
                int iM27026d = this.f96626b.m27026d(interfaceC6093r, (int) Math.min(i15 - i14, j15), true);
                if (iM27026d == -1) {
                    j15 = 0;
                } else {
                    this.f96631g += iM27026d;
                    j15 -= iM27026d;
                }
            }
            int i16 = this.f96627c.f96637e;
            int i17 = this.f96631g / i16;
            if (i17 > 0) {
                long jM19247d1 = this.f96630f + C4197k0.m19247d1(this.f96632h, 1000000L, r1.f96635c);
                int i18 = i17 * i16;
                int i19 = this.f96631g - i18;
                this.f96626b.mo21329e(jM19247d1, 1, i18, i19, null);
                this.f96632h += i17;
                this.f96631g = i19;
            }
            return j15 <= 0;
        }

        @Override // p232f7.C26477b.b
        /* renamed from: b */
        public void mo78707b(int i14, long j14) {
            this.f96625a.mo21244a(new C26480e(this.f96627c, 1, i14, j14));
            this.f96626b.mo21330f(this.f96628d);
        }

        @Override // p232f7.C26477b.b
        /* renamed from: c */
        public void mo78708c(long j14) {
            this.f96630f = j14;
            this.f96631g = 0;
            this.f96632h = 0L;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m78698c() {
        return new InterfaceC6091q[]{new C26477b()};
    }

    /* renamed from: f */
    private void m78699f() {
        C4176a.m19078i(this.f96605b);
        C4197k0.m19260i(this.f96604a);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f96606c = j14 == 0 ? 0 : 4;
        b bVar = this.f96608e;
        if (bVar != null) {
            bVar.mo78708c(j15);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f96604a = interfaceC6095s;
        this.f96605b = interfaceC6095s.mo21255m(0, 1);
        interfaceC6095s.mo21254k();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        m78699f();
        int i14 = this.f96606c;
        if (i14 == 0) {
            m78700h(interfaceC6093r);
            return 0;
        }
        if (i14 == 1) {
            m78702j(interfaceC6093r);
            return 0;
        }
        if (i14 == 2) {
            m78701i(interfaceC6093r);
            return 0;
        }
        if (i14 == 3) {
            m78704l(interfaceC6093r);
            return 0;
        }
        if (i14 == 4) {
            return m78703k(interfaceC6093r);
        }
        throw new IllegalStateException();
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return C26479d.m78714a(interfaceC6093r);
    }

    /* renamed from: h */
    public final void m78700h(InterfaceC6093r interfaceC6093r) throws IOException {
        C4176a.m19076g(interfaceC6093r.getPosition() == 0);
        int i14 = this.f96609f;
        if (i14 != -1) {
            interfaceC6093r.mo26888m(i14);
            this.f96606c = 4;
        } else {
            if (!C26479d.m78714a(interfaceC6093r)) {
                throw ParserException.m18851a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC6093r.mo26888m((int) (interfaceC6093r.mo26886k() - interfaceC6093r.getPosition()));
            this.f96606c = 1;
        }
    }

    /* renamed from: i */
    public final void m78701i(InterfaceC6093r interfaceC6093r) throws IOException {
        C26478c c26478cM78715b = C26479d.m78715b(interfaceC6093r);
        int i14 = c26478cM78715b.f96633a;
        if (i14 == 17) {
            this.f96608e = new a(this.f96604a, this.f96605b, c26478cM78715b);
        } else if (i14 == 6) {
            this.f96608e = new c(this.f96604a, this.f96605b, c26478cM78715b, "audio/g711-alaw", -1);
        } else if (i14 == 7) {
            this.f96608e = new c(this.f96604a, this.f96605b, c26478cM78715b, "audio/g711-mlaw", -1);
        } else {
            int iM27052a = C6094r0.m27052a(i14, c26478cM78715b.f96638f);
            if (iM27052a == 0) {
                throw ParserException.m18854d("Unsupported WAV format type: " + c26478cM78715b.f96633a);
            }
            this.f96608e = new c(this.f96604a, this.f96605b, c26478cM78715b, "audio/raw", iM27052a);
        }
        this.f96606c = 3;
    }

    /* renamed from: j */
    public final void m78702j(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f96607d = C26479d.m78716c(interfaceC6093r);
        this.f96606c = 2;
    }

    /* renamed from: k */
    public final int m78703k(InterfaceC6093r interfaceC6093r) throws IOException {
        C4176a.m19076g(this.f96610g != -1);
        return ((b) C4176a.m19074e(this.f96608e)).mo78706a(interfaceC6093r, this.f96610g - interfaceC6093r.getPosition()) ? -1 : 0;
    }

    /* renamed from: l */
    public final void m78704l(InterfaceC6093r interfaceC6093r) throws IOException {
        Pair<Long, Long> pairM78718e = C26479d.m78718e(interfaceC6093r);
        this.f96609f = ((Long) pairM78718e.first).intValue();
        long jLongValue = ((Long) pairM78718e.second).longValue();
        long j14 = this.f96607d;
        if (j14 != -1 && jLongValue == 4294967295L) {
            jLongValue = j14;
        }
        this.f96610g = this.f96609f + jLongValue;
        long length = interfaceC6093r.getLength();
        if (length != -1 && this.f96610g > length) {
            C4203p.m19342h("WavExtractor", "Data exceeds input length: " + this.f96610g + ", " + length);
            this.f96610g = length;
        }
        ((b) C4176a.m19074e(this.f96608e)).mo78707b(this.f96609f, this.f96610g);
        this.f96606c = 4;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
