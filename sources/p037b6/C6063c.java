package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import java.nio.ByteBuffer;

/* compiled from: Ac4Util.java */
/* renamed from: b6.c */
/* loaded from: classes12.dex */
public final class C6063c {

    /* renamed from: a */
    public static final int[] f31728a = {2002, 2000, 1920, 1601, Constants.DEFAULT_MAX_OFFER_COUNT, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* compiled from: Ac4Util.java */
    /* renamed from: b6.c$b */
    public static final class b {

        /* renamed from: a */
        public final int f31729a;

        /* renamed from: b */
        public final int f31730b;

        /* renamed from: c */
        public final int f31731c;

        /* renamed from: d */
        public final int f31732d;

        /* renamed from: e */
        public final int f31733e;

        public b(int i14, int i15, int i16, int i17, int i18) {
            this.f31729a = i14;
            this.f31731c = i15;
            this.f31730b = i16;
            this.f31732d = i17;
            this.f31733e = i18;
        }
    }

    /* renamed from: a */
    public static void m26902a(int i14, C4212y c4212y) {
        c4212y.m19397Q(7);
        byte[] bArrM19408e = c4212y.m19408e();
        bArrM19408e[0] = -84;
        bArrM19408e[1] = 64;
        bArrM19408e[2] = -1;
        bArrM19408e[3] = -1;
        bArrM19408e[4] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
        bArrM19408e[5] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
        bArrM19408e[6] = (byte) (i14 & SuggestionResultType.REGION);
    }

    /* renamed from: b */
    public static C4165a m26903b(C4212y c4212y, String str, String str2, DrmInitData drmInitData) {
        c4212y.m19402V(1);
        return new C4165a.b().m18919W(str).m18931i0("audio/ac4").m18907K(2).m18932j0(((c4212y.m19388H() & 32) >> 5) == 1 ? 48000 : 44100).m18913Q(drmInitData).m18922Z(str2).m18904H();
    }

    /* renamed from: c */
    public static int m26904c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m26905d(new C4211x(bArr)).f31733e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        if (r11 != 8) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p037b6.C6063c.b m26905d(androidx.media3.common.util.C4211x r11) {
        /*
            r0 = 16
            int r1 = r11.m19369h(r0)
            int r0 = r11.m19369h(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.m19369h(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.m19369h(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = m26907f(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.m19369h(r1)
            boolean r4 = r11.m19368g()
            if (r4 == 0) goto L45
            int r4 = r11.m19369h(r2)
            if (r4 <= 0) goto L45
            r11.m19379r(r0)
        L45:
            boolean r4 = r11.m19368g()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r4 == 0) goto L53
            r4 = r7
            goto L55
        L53:
            r4 = r7
            r7 = r6
        L55:
            int r11 = r11.m19369h(r3)
            if (r7 != r6) goto L65
            r6 = 13
            if (r11 != r6) goto L65
            int[] r0 = p037b6.C6063c.f31728a
            r11 = r0[r11]
        L63:
            r9 = r11
            goto L95
        L65:
            if (r7 != r4) goto L93
            int[] r4 = p037b6.C6063c.f31728a
            int r6 = r4.length
            if (r11 >= r6) goto L93
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r9 = 1
            if (r1 == r9) goto L8c
            r9 = 11
            if (r1 == r0) goto L87
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L7e
            goto L91
        L7e:
            if (r11 == r2) goto L84
            if (r11 == r6) goto L84
            if (r11 != r9) goto L91
        L84:
            int r11 = r4 + 1
            goto L63
        L87:
            if (r11 == r6) goto L84
            if (r11 != r9) goto L91
            goto L84
        L8c:
            if (r11 == r2) goto L84
            if (r11 != r6) goto L91
            goto L84
        L91:
            r9 = r4
            goto L95
        L93:
            r11 = 0
            goto L63
        L95:
            b6.c$b r4 = new b6.c$b
            r6 = 2
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p037b6.C6063c.m26905d(androidx.media3.common.util.x):b6.c$b");
    }

    /* renamed from: e */
    public static int m26906e(byte[] bArr, int i14) {
        int i15 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i16 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i16 == 65535) {
            i16 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i15 = 4;
        }
        if (i14 == 44097) {
            i15 += 2;
        }
        return i16 + i15;
    }

    /* renamed from: f */
    public static int m26907f(C4211x c4211x, int i14) {
        int i15 = 0;
        while (true) {
            int iM19369h = i15 + c4211x.m19369h(i14);
            if (!c4211x.m19368g()) {
                return iM19369h;
            }
            i15 = (iM19369h + 1) << i14;
        }
    }
}
