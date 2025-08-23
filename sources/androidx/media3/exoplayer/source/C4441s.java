package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.C4442t;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p037b6.InterfaceC6086n0;
import p200e5.InterfaceC24014k;
import p399l5.C42991c;
import p765y5.C84840a;
import p765y5.InterfaceC84841b;

/* compiled from: SampleDataQueue.java */
/* renamed from: androidx.media3.exoplayer.source.s */
/* loaded from: classes.dex */
public class C4441s {

    /* renamed from: a */
    public final InterfaceC84841b f24700a;

    /* renamed from: b */
    public final int f24701b;

    /* renamed from: c */
    public final C4212y f24702c;

    /* renamed from: d */
    public a f24703d;

    /* renamed from: e */
    public a f24704e;

    /* renamed from: f */
    public a f24705f;

    /* renamed from: g */
    public long f24706g;

    /* compiled from: SampleDataQueue.java */
    /* renamed from: androidx.media3.exoplayer.source.s$a */
    public static final class a implements InterfaceC84841b.a {

        /* renamed from: a */
        public long f24707a;

        /* renamed from: b */
        public long f24708b;

        /* renamed from: c */
        public C84840a f24709c;

        /* renamed from: d */
        public a f24710d;

        public a(long j14, int i14) {
            m21294d(j14, i14);
        }

        @Override // p765y5.InterfaceC84841b.a
        /* renamed from: a */
        public C84840a mo21291a() {
            return (C84840a) C4176a.m19074e(this.f24709c);
        }

        /* renamed from: b */
        public a m21292b() {
            this.f24709c = null;
            a aVar = this.f24710d;
            this.f24710d = null;
            return aVar;
        }

        /* renamed from: c */
        public void m21293c(C84840a c84840a, a aVar) {
            this.f24709c = c84840a;
            this.f24710d = aVar;
        }

        /* renamed from: d */
        public void m21294d(long j14, int i14) {
            C4176a.m19076g(this.f24709c == null);
            this.f24707a = j14;
            this.f24708b = j14 + i14;
        }

        /* renamed from: e */
        public int m21295e(long j14) {
            return ((int) (j14 - this.f24707a)) + this.f24709c.f349394b;
        }

        @Override // p765y5.InterfaceC84841b.a
        public InterfaceC84841b.a next() {
            a aVar = this.f24710d;
            if (aVar == null || aVar.f24709c == null) {
                return null;
            }
            return aVar;
        }
    }

    public C4441s(InterfaceC84841b interfaceC84841b) {
        this.f24700a = interfaceC84841b;
        int iMo267010e = interfaceC84841b.mo267010e();
        this.f24701b = iMo267010e;
        this.f24702c = new C4212y(32);
        a aVar = new a(0L, iMo267010e);
        this.f24703d = aVar;
        this.f24704e = aVar;
        this.f24705f = aVar;
    }

    /* renamed from: d */
    public static a m21274d(a aVar, long j14) {
        while (j14 >= aVar.f24708b) {
            aVar = aVar.f24710d;
        }
        return aVar;
    }

    /* renamed from: i */
    public static a m21275i(a aVar, long j14, ByteBuffer byteBuffer, int i14) {
        a aVarM21274d = m21274d(aVar, j14);
        while (i14 > 0) {
            int iMin = Math.min(i14, (int) (aVarM21274d.f24708b - j14));
            byteBuffer.put(aVarM21274d.f24709c.f349393a, aVarM21274d.m21295e(j14), iMin);
            i14 -= iMin;
            j14 += iMin;
            if (j14 == aVarM21274d.f24708b) {
                aVarM21274d = aVarM21274d.f24710d;
            }
        }
        return aVarM21274d;
    }

    /* renamed from: j */
    public static a m21276j(a aVar, long j14, byte[] bArr, int i14) {
        a aVarM21274d = m21274d(aVar, j14);
        int i15 = i14;
        while (i15 > 0) {
            int iMin = Math.min(i15, (int) (aVarM21274d.f24708b - j14));
            System.arraycopy(aVarM21274d.f24709c.f349393a, aVarM21274d.m21295e(j14), bArr, i14 - i15, iMin);
            i15 -= iMin;
            j14 += iMin;
            if (j14 == aVarM21274d.f24708b) {
                aVarM21274d = aVarM21274d.f24710d;
            }
        }
        return aVarM21274d;
    }

    /* renamed from: k */
    public static a m21277k(a aVar, DecoderInputBuffer decoderInputBuffer, C4442t.b bVar, C4212y c4212y) {
        long j14 = bVar.f24745b;
        int iM19394N = 1;
        c4212y.m19397Q(1);
        a aVarM21276j = m21276j(aVar, j14, c4212y.m19408e(), 1);
        long j15 = j14 + 1;
        byte b14 = c4212y.m19408e()[0];
        boolean z14 = (b14 & 128) != 0;
        int i14 = b14 & Byte.MAX_VALUE;
        C42991c c42991c = decoderInputBuffer.f23224f;
        byte[] bArr = c42991c.f171366a;
        if (bArr == null) {
            c42991c.f171366a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarM21276j2 = m21276j(aVarM21276j, j15, c42991c.f171366a, i14);
        long j16 = j15 + i14;
        if (z14) {
            c4212y.m19397Q(2);
            aVarM21276j2 = m21276j(aVarM21276j2, j16, c4212y.m19408e(), 2);
            j16 += 2;
            iM19394N = c4212y.m19394N();
        }
        int i15 = iM19394N;
        int[] iArr = c42991c.f171369d;
        if (iArr == null || iArr.length < i15) {
            iArr = new int[i15];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c42991c.f171370e;
        if (iArr3 == null || iArr3.length < i15) {
            iArr3 = new int[i15];
        }
        int[] iArr4 = iArr3;
        if (z14) {
            int i16 = i15 * 6;
            c4212y.m19397Q(i16);
            aVarM21276j2 = m21276j(aVarM21276j2, j16, c4212y.m19408e(), i16);
            j16 += i16;
            c4212y.m19401U(0);
            for (int i17 = 0; i17 < i15; i17++) {
                iArr2[i17] = c4212y.m19394N();
                iArr4[i17] = c4212y.m19392L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f24744a - ((int) (j16 - bVar.f24745b));
        }
        InterfaceC6086n0.a aVar2 = (InterfaceC6086n0.a) C4197k0.m19260i(bVar.f24746c);
        c42991c.m135591c(i15, iArr2, iArr4, aVar2.f31879b, c42991c.f171366a, aVar2.f31878a, aVar2.f31880c, aVar2.f31881d);
        long j17 = bVar.f24745b;
        int i18 = (int) (j16 - j17);
        bVar.f24745b = j17 + i18;
        bVar.f24744a -= i18;
        return aVarM21276j2;
    }

    /* renamed from: l */
    public static a m21278l(a aVar, DecoderInputBuffer decoderInputBuffer, C4442t.b bVar, C4212y c4212y) {
        if (decoderInputBuffer.m19537B()) {
            aVar = m21277k(aVar, decoderInputBuffer, bVar, c4212y);
        }
        if (!decoderInputBuffer.m135582r()) {
            decoderInputBuffer.m19541z(bVar.f24744a);
            return m21275i(aVar, bVar.f24745b, decoderInputBuffer.f23225g, bVar.f24744a);
        }
        c4212y.m19397Q(4);
        a aVarM21276j = m21276j(aVar, bVar.f24745b, c4212y.m19408e(), 4);
        int iM19392L = c4212y.m19392L();
        bVar.f24745b += 4;
        bVar.f24744a -= 4;
        decoderInputBuffer.m19541z(iM19392L);
        a aVarM21275i = m21275i(aVarM21276j, bVar.f24745b, decoderInputBuffer.f23225g, iM19392L);
        bVar.f24745b += iM19392L;
        int i14 = bVar.f24744a - iM19392L;
        bVar.f24744a = i14;
        decoderInputBuffer.m19538D(i14);
        return m21275i(aVarM21275i, bVar.f24745b, decoderInputBuffer.f23228j, bVar.f24744a);
    }

    /* renamed from: a */
    public final void m21279a(a aVar) {
        if (aVar.f24709c == null) {
            return;
        }
        this.f24700a.mo267008c(aVar);
        aVar.m21292b();
    }

    /* renamed from: b */
    public void m21280b(long j14) {
        a aVar;
        if (j14 == -1) {
            return;
        }
        while (true) {
            aVar = this.f24703d;
            if (j14 < aVar.f24708b) {
                break;
            }
            this.f24700a.mo267009d(aVar.f24709c);
            this.f24703d = this.f24703d.m21292b();
        }
        if (this.f24704e.f24707a < aVar.f24707a) {
            this.f24704e = aVar;
        }
    }

    /* renamed from: c */
    public void m21281c(long j14) {
        C4176a.m19070a(j14 <= this.f24706g);
        this.f24706g = j14;
        if (j14 != 0) {
            a aVar = this.f24703d;
            if (j14 != aVar.f24707a) {
                while (this.f24706g > aVar.f24708b) {
                    aVar = aVar.f24710d;
                }
                a aVar2 = (a) C4176a.m19074e(aVar.f24710d);
                m21279a(aVar2);
                a aVar3 = new a(aVar.f24708b, this.f24701b);
                aVar.f24710d = aVar3;
                if (this.f24706g == aVar.f24708b) {
                    aVar = aVar3;
                }
                this.f24705f = aVar;
                if (this.f24704e == aVar2) {
                    this.f24704e = aVar3;
                    return;
                }
                return;
            }
        }
        m21279a(this.f24703d);
        a aVar4 = new a(this.f24706g, this.f24701b);
        this.f24703d = aVar4;
        this.f24704e = aVar4;
        this.f24705f = aVar4;
    }

    /* renamed from: e */
    public long m21282e() {
        return this.f24706g;
    }

    /* renamed from: f */
    public void m21283f(DecoderInputBuffer decoderInputBuffer, C4442t.b bVar) {
        m21278l(this.f24704e, decoderInputBuffer, bVar, this.f24702c);
    }

    /* renamed from: g */
    public final void m21284g(int i14) {
        long j14 = this.f24706g + i14;
        this.f24706g = j14;
        a aVar = this.f24705f;
        if (j14 == aVar.f24708b) {
            this.f24705f = aVar.f24710d;
        }
    }

    /* renamed from: h */
    public final int m21285h(int i14) {
        a aVar = this.f24705f;
        if (aVar.f24709c == null) {
            aVar.m21293c(this.f24700a.mo267007b(), new a(this.f24705f.f24708b, this.f24701b));
        }
        return Math.min(i14, (int) (this.f24705f.f24708b - this.f24706g));
    }

    /* renamed from: m */
    public void m21286m(DecoderInputBuffer decoderInputBuffer, C4442t.b bVar) {
        this.f24704e = m21278l(this.f24704e, decoderInputBuffer, bVar, this.f24702c);
    }

    /* renamed from: n */
    public void m21287n() {
        m21279a(this.f24703d);
        this.f24703d.m21294d(0L, this.f24701b);
        a aVar = this.f24703d;
        this.f24704e = aVar;
        this.f24705f = aVar;
        this.f24706g = 0L;
        this.f24700a.mo267006a();
    }

    /* renamed from: o */
    public void m21288o() {
        this.f24704e = this.f24703d;
    }

    /* renamed from: p */
    public int m21289p(InterfaceC24014k interfaceC24014k, int i14, boolean z14) throws IOException {
        int iM21285h = m21285h(i14);
        a aVar = this.f24705f;
        int i15 = interfaceC24014k.read(aVar.f24709c.f349393a, aVar.m21295e(this.f24706g), iM21285h);
        if (i15 != -1) {
            m21284g(i15);
            return i15;
        }
        if (z14) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: q */
    public void m21290q(C4212y c4212y, int i14) {
        while (i14 > 0) {
            int iM21285h = m21285h(i14);
            a aVar = this.f24705f;
            c4212y.m19415l(aVar.f24709c.f349393a, aVar.m21295e(this.f24706g), iM21285h);
            i14 -= iM21285h;
            m21284g(iM21285h);
        }
    }
}
