package p728x5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4182d;
import com.expedia.bookings.utils.Constants;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import nm3.AbstractC55476b1;
import nm3.AbstractC55507l0;
import nm3.C55528s0;
import nm3.InterfaceC55472a1;
import p200e5.C24000c0;
import p663v5.AbstractC77266d;
import p663v5.InterfaceC77267e;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84843d;

/* compiled from: AdaptiveTrackSelection.java */
/* renamed from: x5.a */
/* loaded from: classes.dex */
public class C81573a extends AbstractC81577c {

    /* renamed from: h */
    public final InterfaceC84843d f337172h;

    /* renamed from: i */
    public final long f337173i;

    /* renamed from: j */
    public final long f337174j;

    /* renamed from: k */
    public final long f337175k;

    /* renamed from: l */
    public final int f337176l;

    /* renamed from: m */
    public final int f337177m;

    /* renamed from: n */
    public final float f337178n;

    /* renamed from: o */
    public final float f337179o;

    /* renamed from: p */
    public final AbstractC55507l0<a> f337180p;

    /* renamed from: q */
    public final InterfaceC4182d f337181q;

    /* renamed from: r */
    public float f337182r;

    /* renamed from: s */
    public int f337183s;

    /* renamed from: t */
    public int f337184t;

    /* renamed from: u */
    public long f337185u;

    /* renamed from: v */
    public AbstractC77266d f337186v;

    /* renamed from: w */
    public long f337187w;

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: x5.a$a */
    public static final class a {

        /* renamed from: a */
        public final long f337188a;

        /* renamed from: b */
        public final long f337189b;

        public a(long j14, long j15) {
            this.f337188a = j14;
            this.f337189b = j15;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f337188a == aVar.f337188a && this.f337189b == aVar.f337189b;
        }

        public int hashCode() {
            return (((int) this.f337188a) * 31) + ((int) this.f337189b);
        }
    }

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: x5.a$b */
    public static class b implements InterfaceC81602y.b {

        /* renamed from: a */
        public final int f337190a;

        /* renamed from: b */
        public final int f337191b;

        /* renamed from: c */
        public final int f337192c;

        /* renamed from: d */
        public final int f337193d;

        /* renamed from: e */
        public final int f337194e;

        /* renamed from: f */
        public final float f337195f;

        /* renamed from: g */
        public final float f337196g;

        /* renamed from: h */
        public final InterfaceC4182d f337197h;

        public b() {
            this(Constants.LX_LAST_PAGE_INDEX, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @Override // p728x5.InterfaceC81602y.b
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final p728x5.InterfaceC81602y[] mo258290a(p728x5.InterfaceC81602y.a[] r10, p765y5.InterfaceC84843d r11, androidx.media3.exoplayer.source.InterfaceC4434l.b r12, p200e5.AbstractC23998b0 r13) {
            /*
                r9 = this;
                nm3.l0 r12 = p728x5.C81573a.m258279w(r10)
                int r13 = r10.length
                x5.y[] r13 = new p728x5.InterfaceC81602y[r13]
                r0 = 0
                r1 = r0
            L9:
                int r2 = r10.length
                if (r1 >= r2) goto L44
                r2 = r10[r1]
                if (r2 == 0) goto L15
                int[] r5 = r2.f337359b
                int r3 = r5.length
                if (r3 != 0) goto L18
            L15:
                r3 = r9
                r7 = r11
                goto L3f
            L18:
                int r3 = r5.length
                r4 = 1
                if (r3 != r4) goto L2c
                x5.z r3 = new x5.z
                e5.c0 r4 = r2.f337358a
                r5 = r5[r0]
                int r2 = r2.f337360c
                r3.<init>(r4, r5, r2)
                r7 = r3
                r3 = r9
                r9 = r7
                r7 = r11
                goto L3d
            L2c:
                e5.c0 r4 = r2.f337358a
                int r6 = r2.f337360c
                java.lang.Object r2 = r12.get(r1)
                r8 = r2
                nm3.l0 r8 = (nm3.AbstractC55507l0) r8
                r3 = r9
                r7 = r11
                x5.a r9 = r3.m258291b(r4, r5, r6, r7, r8)
            L3d:
                r13[r1] = r9
            L3f:
                int r1 = r1 + 1
                r9 = r3
                r11 = r7
                goto L9
            L44:
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: p728x5.C81573a.b.mo258290a(x5.y$a[], y5.d, androidx.media3.exoplayer.source.l$b, e5.b0):x5.y[]");
        }

        /* renamed from: b */
        public C81573a m258291b(C24000c0 c24000c0, int[] iArr, int i14, InterfaceC84843d interfaceC84843d, AbstractC55507l0<a> abstractC55507l0) {
            return new C81573a(c24000c0, iArr, i14, interfaceC84843d, this.f337190a, this.f337191b, this.f337192c, this.f337193d, this.f337194e, this.f337195f, this.f337196g, abstractC55507l0, this.f337197h);
        }

        public b(int i14, int i15, int i16, float f14) {
            this(i14, i15, i16, 1279, 719, f14, 0.75f, InterfaceC4182d.f22979a);
        }

        public b(int i14, int i15, int i16, int i17, int i18, float f14, float f15, InterfaceC4182d interfaceC4182d) {
            this.f337190a = i14;
            this.f337191b = i15;
            this.f337192c = i16;
            this.f337193d = i17;
            this.f337194e = i18;
            this.f337195f = f14;
            this.f337196g = f15;
            this.f337197h = interfaceC4182d;
        }
    }

    public C81573a(C24000c0 c24000c0, int[] iArr, int i14, InterfaceC84843d interfaceC84843d, long j14, long j15, long j16, int i15, int i16, float f14, float f15, List<a> list, InterfaceC4182d interfaceC4182d) {
        long j17;
        super(c24000c0, iArr, i14);
        if (j16 < j14) {
            C4203p.m19342h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j17 = j14;
        } else {
            j17 = j16;
        }
        this.f337172h = interfaceC84843d;
        this.f337173i = j14 * 1000;
        this.f337174j = j15 * 1000;
        this.f337175k = j17 * 1000;
        this.f337176l = i15;
        this.f337177m = i16;
        this.f337178n = f14;
        this.f337179o = f15;
        this.f337180p = AbstractC55507l0.m172900u(list);
        this.f337181q = interfaceC4182d;
        this.f337182r = 1.0f;
        this.f337184t = 0;
        this.f337185u = -9223372036854775807L;
        this.f337187w = -2147483647L;
    }

    /* renamed from: A */
    public static AbstractC55507l0<AbstractC55507l0<a>> m258276A(InterfaceC81602y.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC81602y.a aVar : aVarArr) {
            if (aVar == null || aVar.f337359b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
                aVarM172898s.mo172869a(new a(0L, 0L));
                arrayList.add(aVarM172898s);
            }
        }
        long[][] jArrM258277F = m258277F(aVarArr);
        int[] iArr = new int[jArrM258277F.length];
        long[] jArr = new long[jArrM258277F.length];
        for (int i14 = 0; i14 < jArrM258277F.length; i14++) {
            long[] jArr2 = jArrM258277F[i14];
            jArr[i14] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m258280x(arrayList, jArr);
        AbstractC55507l0<Integer> abstractC55507l0M258278G = m258278G(jArrM258277F);
        for (int i15 = 0; i15 < abstractC55507l0M258278G.size(); i15++) {
            int iIntValue = abstractC55507l0M258278G.get(i15).intValue();
            int i16 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i16;
            jArr[iIntValue] = jArrM258277F[iIntValue][i16];
            m258280x(arrayList, jArr);
        }
        for (int i17 = 0; i17 < aVarArr.length; i17++) {
            if (arrayList.get(i17) != null) {
                jArr[i17] = jArr[i17] * 2;
            }
        }
        m258280x(arrayList, jArr);
        AbstractC55507l0.a aVarM172898s2 = AbstractC55507l0.m172898s();
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            AbstractC55507l0.a aVar2 = (AbstractC55507l0.a) arrayList.get(i18);
            aVarM172898s2.mo172869a(aVar2 == null ? AbstractC55507l0.m172888A() : aVar2.m172910k());
        }
        return aVarM172898s2.m172910k();
    }

    /* renamed from: F */
    public static long[][] m258277F(InterfaceC81602y.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i14 = 0; i14 < aVarArr.length; i14++) {
            InterfaceC81602y.a aVar = aVarArr[i14];
            if (aVar == null) {
                jArr[i14] = new long[0];
            } else {
                jArr[i14] = new long[aVar.f337359b.length];
                int i15 = 0;
                while (true) {
                    int[] iArr = aVar.f337359b;
                    if (i15 >= iArr.length) {
                        break;
                    }
                    long j14 = aVar.f337358a.m70547a(iArr[i15]).f22772h;
                    long[] jArr2 = jArr[i14];
                    if (j14 == -1) {
                        j14 = 0;
                    }
                    jArr2[i15] = j14;
                    i15++;
                }
                Arrays.sort(jArr[i14]);
            }
        }
        return jArr;
    }

    /* renamed from: G */
    public static AbstractC55507l0<Integer> m258278G(long[][] jArr) {
        InterfaceC55472a1 interfaceC55472a1Mo172757e = AbstractC55476b1.m172753c().m172758a().mo172757e();
        for (int i14 = 0; i14 < jArr.length; i14++) {
            long[] jArr2 = jArr[i14];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i15 = 0;
                while (true) {
                    long[] jArr3 = jArr[i14];
                    int length2 = jArr3.length;
                    double dLog = MapConstants.DEFAULT_COORDINATE;
                    if (i15 >= length2) {
                        break;
                    }
                    long j14 = jArr3[i15];
                    if (j14 != -1) {
                        dLog = Math.log(j14);
                    }
                    dArr[i15] = dLog;
                    i15++;
                }
                int i16 = length - 1;
                double d14 = dArr[i16] - dArr[0];
                int i17 = 0;
                while (i17 < i16) {
                    double d15 = dArr[i17];
                    i17++;
                    interfaceC55472a1Mo172757e.put(Double.valueOf(d14 == MapConstants.DEFAULT_COORDINATE ? 1.0d : (((d15 + dArr[i17]) * 0.5d) - dArr[0]) / d14), Integer.valueOf(i14));
                }
            }
        }
        return AbstractC55507l0.m172900u(interfaceC55472a1Mo172757e.values());
    }

    /* renamed from: x */
    public static void m258280x(List<AbstractC55507l0.a<a>> list, long[] jArr) {
        long j14 = 0;
        for (long j15 : jArr) {
            j14 += j15;
        }
        for (int i14 = 0; i14 < list.size(); i14++) {
            AbstractC55507l0.a<a> aVar = list.get(i14);
            if (aVar != null) {
                aVar.mo172869a(new a(j14, jArr[i14]));
            }
        }
    }

    /* renamed from: B */
    public final long m258281B(long j14) {
        long jM258285H = m258285H(j14);
        if (this.f337180p.isEmpty()) {
            return jM258285H;
        }
        int i14 = 1;
        while (i14 < this.f337180p.size() - 1 && this.f337180p.get(i14).f337188a < jM258285H) {
            i14++;
        }
        a aVar = this.f337180p.get(i14 - 1);
        a aVar2 = this.f337180p.get(i14);
        long j15 = aVar.f337188a;
        float f14 = (jM258285H - j15) / (aVar2.f337188a - j15);
        return aVar.f337189b + ((long) (f14 * (aVar2.f337189b - r0)));
    }

    /* renamed from: C */
    public final long m258282C(List<? extends AbstractC77266d> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        AbstractC77266d abstractC77266d = (AbstractC77266d) C55528s0.m173034e(list);
        long j14 = abstractC77266d.f313981g;
        if (j14 != -9223372036854775807L) {
            long j15 = abstractC77266d.f313982h;
            if (j15 != -9223372036854775807L) {
                return j15 - j14;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: D */
    public long m258283D() {
        return this.f337175k;
    }

    /* renamed from: E */
    public final long m258284E(InterfaceC77267e[] interfaceC77267eArr, List<? extends AbstractC77266d> list) {
        int i14 = this.f337183s;
        if (i14 < interfaceC77267eArr.length && interfaceC77267eArr[i14].next()) {
            InterfaceC77267e interfaceC77267e = interfaceC77267eArr[this.f337183s];
            return interfaceC77267e.mo177704a() - interfaceC77267e.mo177705b();
        }
        for (InterfaceC77267e interfaceC77267e2 : interfaceC77267eArr) {
            if (interfaceC77267e2.next()) {
                return interfaceC77267e2.mo177704a() - interfaceC77267e2.mo177705b();
            }
        }
        return m258282C(list);
    }

    /* renamed from: H */
    public final long m258285H(long j14) {
        long jMo267012e = this.f337172h.mo267012e();
        this.f337187w = jMo267012e;
        long j15 = (long) (jMo267012e * this.f337178n);
        long jM267013f = this.f337172h.m267013f();
        if (jM267013f == -9223372036854775807L || j14 == -9223372036854775807L) {
            return (long) (j15 / this.f337182r);
        }
        float f14 = j14;
        return (long) ((j15 * Math.max((f14 / this.f337182r) - jM267013f, 0.0f)) / f14);
    }

    /* renamed from: I */
    public final long m258286I(long j14, long j15) {
        if (j14 == -9223372036854775807L) {
            return this.f337173i;
        }
        if (j15 != -9223372036854775807L) {
            j14 -= j15;
        }
        return Math.min((long) (j14 * this.f337179o), this.f337173i);
    }

    /* renamed from: J */
    public boolean m258287J(long j14, List<? extends AbstractC77266d> list) {
        long j15 = this.f337185u;
        if (j15 == -9223372036854775807L || j14 - j15 >= 1000) {
            return true;
        }
        return (list.isEmpty() || ((AbstractC77266d) C55528s0.m173034e(list)).equals(this.f337186v)) ? false : true;
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: b */
    public int mo21187b() {
        return this.f337183s;
    }

    @Override // p728x5.AbstractC81577c, p728x5.InterfaceC81602y
    /* renamed from: c */
    public void mo21188c() {
        this.f337186v = null;
    }

    @Override // p728x5.AbstractC81577c, p728x5.InterfaceC81602y
    /* renamed from: i */
    public void mo21194i() {
        this.f337185u = -9223372036854775807L;
        this.f337186v = null;
    }

    @Override // p728x5.AbstractC81577c, p728x5.InterfaceC81602y
    /* renamed from: j */
    public int mo21195j(long j14, List<? extends AbstractC77266d> list) {
        int i14;
        int i15;
        long jElapsedRealtime = this.f337181q.elapsedRealtime();
        if (!m258287J(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f337185u = jElapsedRealtime;
        this.f337186v = list.isEmpty() ? null : (AbstractC77266d) C55528s0.m173034e(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jM19273m0 = C4197k0.m19273m0(list.get(size - 1).f313981g - j14, this.f337182r);
        long jM258283D = m258283D();
        if (jM19273m0 >= jM258283D) {
            C4165a c4165aMo21200o = mo21200o(m258289z(jElapsedRealtime, m258282C(list)));
            for (int i16 = 0; i16 < size; i16++) {
                AbstractC77266d abstractC77266d = list.get(i16);
                C4165a c4165a = abstractC77266d.f313978d;
                if (C4197k0.m19273m0(abstractC77266d.f313981g - j14, this.f337182r) >= jM258283D && c4165a.f22772h < c4165aMo21200o.f22772h && (i14 = c4165a.f22782r) != -1 && i14 <= this.f337177m && (i15 = c4165a.f22781q) != -1 && i15 <= this.f337176l && i14 < c4165aMo21200o.f22782r) {
                    return i16;
                }
            }
        }
        return size;
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: p */
    public void mo21201p(long j14, long j15, long j16, List<? extends AbstractC77266d> list, InterfaceC77267e[] interfaceC77267eArr) {
        long jElapsedRealtime = this.f337181q.elapsedRealtime();
        long jM258284E = m258284E(interfaceC77267eArr, list);
        int i14 = this.f337184t;
        if (i14 == 0) {
            this.f337184t = 1;
            this.f337183s = m258289z(jElapsedRealtime, jM258284E);
            return;
        }
        int i15 = this.f337183s;
        int iM258307v = list.isEmpty() ? -1 : m258307v(((AbstractC77266d) C55528s0.m173034e(list)).f313978d);
        if (iM258307v != -1) {
            i14 = ((AbstractC77266d) C55528s0.m173034e(list)).f313979e;
            i15 = iM258307v;
        }
        int iM258289z = m258289z(jElapsedRealtime, jM258284E);
        if (iM258289z != i15 && !mo21186a(i15, jElapsedRealtime)) {
            C4165a c4165aMo21200o = mo21200o(i15);
            C4165a c4165aMo21200o2 = mo21200o(iM258289z);
            long jM258286I = m258286I(j16, jM258284E);
            int i16 = c4165aMo21200o2.f22772h;
            int i17 = c4165aMo21200o.f22772h;
            if ((i16 > i17 && j15 < jM258286I) || (i16 < i17 && j15 >= this.f337174j)) {
                iM258289z = i15;
            }
        }
        if (iM258289z != i15) {
            i14 = 3;
        }
        this.f337184t = i14;
        this.f337183s = iM258289z;
    }

    @Override // p728x5.AbstractC81577c, p728x5.InterfaceC81602y
    /* renamed from: q */
    public void mo21202q(float f14) {
        this.f337182r = f14;
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: r */
    public Object mo21203r() {
        return null;
    }

    @Override // p728x5.InterfaceC81602y
    /* renamed from: t */
    public int mo21205t() {
        return this.f337184t;
    }

    /* renamed from: y */
    public boolean m258288y(C4165a c4165a, int i14, long j14) {
        return ((long) i14) <= j14;
    }

    /* renamed from: z */
    public final int m258289z(long j14, long j15) {
        long jM258281B = m258281B(j15);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f337207b; i15++) {
            if (j14 == Long.MIN_VALUE || !mo21186a(i15, j14)) {
                C4165a c4165aMo21200o = mo21200o(i15);
                if (m258288y(c4165aMo21200o, c4165aMo21200o.f22772h, jM258281B)) {
                    return i15;
                }
                i14 = i15;
            }
        }
        return i14;
    }
}
