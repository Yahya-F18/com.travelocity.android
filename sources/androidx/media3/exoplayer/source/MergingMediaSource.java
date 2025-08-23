package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nm3.AbstractC55476b1;
import nm3.InterfaceC55472a1;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p336j5.InterfaceC36146o;
import p632u5.AbstractC74792m;
import p632u5.C74779e;
import p632u5.InterfaceC74777d;
import p765y5.InterfaceC84841b;

/* loaded from: classes.dex */
public final class MergingMediaSource extends AbstractC4425c<Integer> {

    /* renamed from: v */
    public static final C24023t f24488v = new C24023t.c().m70692d("MergingMediaSource").m70689a();

    /* renamed from: k */
    public final boolean f24489k;

    /* renamed from: l */
    public final boolean f24490l;

    /* renamed from: m */
    public final InterfaceC4434l[] f24491m;

    /* renamed from: n */
    public final AbstractC23998b0[] f24492n;

    /* renamed from: o */
    public final ArrayList<InterfaceC4434l> f24493o;

    /* renamed from: p */
    public final InterfaceC74777d f24494p;

    /* renamed from: q */
    public final Map<Object, Long> f24495q;

    /* renamed from: r */
    public final InterfaceC55472a1<Object, C4424b> f24496r;

    /* renamed from: s */
    public int f24497s;

    /* renamed from: t */
    public long[][] f24498t;

    /* renamed from: u */
    public IllegalMergeException f24499u;

    public static final class IllegalMergeException extends IOException {

        /* renamed from: d */
        public final int f24500d;

        public IllegalMergeException(int i14) {
            this.f24500d = i14;
        }
    }

    /* renamed from: androidx.media3.exoplayer.source.MergingMediaSource$a */
    public static final class C4422a extends AbstractC74792m {

        /* renamed from: g */
        public final long[] f24501g;

        /* renamed from: h */
        public final long[] f24502h;

        public C4422a(AbstractC23998b0 abstractC23998b0, Map<Object, Long> map) {
            super(abstractC23998b0);
            int iMo20394p = abstractC23998b0.mo20394p();
            this.f24502h = new long[abstractC23998b0.mo20394p()];
            AbstractC23998b0.c cVar = new AbstractC23998b0.c();
            for (int i14 = 0; i14 < iMo20394p; i14++) {
                this.f24502h[i14] = abstractC23998b0.m70500n(i14, cVar).f84306n;
            }
            int iMo20393i = abstractC23998b0.mo20393i();
            this.f24501g = new long[iMo20393i];
            AbstractC23998b0.b bVar = new AbstractC23998b0.b();
            for (int i15 = 0; i15 < iMo20393i; i15++) {
                abstractC23998b0.mo19574g(i15, bVar, true);
                long jLongValue = ((Long) C4176a.m19074e(map.get(bVar.f84270b))).longValue();
                long[] jArr = this.f24501g;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f84272d : jLongValue;
                jArr[i15] = jLongValue;
                long j14 = bVar.f84272d;
                if (j14 != -9223372036854775807L) {
                    long[] jArr2 = this.f24502h;
                    int i16 = bVar.f84271c;
                    jArr2[i16] = jArr2[i16] - (j14 - jLongValue);
                }
            }
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: g */
        public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
            super.mo19574g(i14, bVar, z14);
            bVar.f84272d = this.f24501g[i14];
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: o */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public p200e5.AbstractC23998b0.c mo19578o(int r3, p200e5.AbstractC23998b0.c r4, long r5) {
            /*
                r2 = this;
                super.mo19578o(r3, r4, r5)
                long[] r2 = r2.f24502h
                r2 = r2[r3]
                r4.f84306n = r2
                r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r0 == 0) goto L1e
                long r0 = r4.f84305m
                int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r2 = java.lang.Math.min(r0, r2)
                goto L20
            L1e:
                long r2 = r4.f84305m
            L20:
                r4.f84305m = r2
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.MergingMediaSource.C4422a.mo19578o(int, e5.b0$c, long):e5.b0$c");
        }
    }

    public MergingMediaSource(InterfaceC4434l... interfaceC4434lArr) {
        this(false, interfaceC4434lArr);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
        super.mo20398B();
        Arrays.fill(this.f24492n, (Object) null);
        this.f24497s = -1;
        this.f24499u = null;
        this.f24493o.clear();
        Collections.addAll(this.f24493o, this.f24491m);
    }

    /* renamed from: I */
    public final void m21043I() {
        AbstractC23998b0.b bVar = new AbstractC23998b0.b();
        for (int i14 = 0; i14 < this.f24497s; i14++) {
            long j14 = -this.f24492n[0].m70497f(i14, bVar).m70516n();
            int i15 = 1;
            while (true) {
                AbstractC23998b0[] abstractC23998b0Arr = this.f24492n;
                if (i15 < abstractC23998b0Arr.length) {
                    this.f24498t[i14][i15] = j14 - (-abstractC23998b0Arr[i15].m70497f(i14, bVar).m70516n());
                    i15++;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public InterfaceC4434l.b mo21041D(Integer num, InterfaceC4434l.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo21042G(Integer num, InterfaceC4434l interfaceC4434l, AbstractC23998b0 abstractC23998b0) {
        if (this.f24499u != null) {
            return;
        }
        if (this.f24497s == -1) {
            this.f24497s = abstractC23998b0.mo20393i();
        } else if (abstractC23998b0.mo20393i() != this.f24497s) {
            this.f24499u = new IllegalMergeException(0);
            return;
        }
        if (this.f24498t.length == 0) {
            this.f24498t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f24497s, this.f24492n.length);
        }
        this.f24493o.remove(interfaceC4434l);
        this.f24492n[num.intValue()] = abstractC23998b0;
        if (this.f24493o.isEmpty()) {
            if (this.f24489k) {
                m21043I();
            }
            AbstractC23998b0 c4422a = this.f24492n[0];
            if (this.f24490l) {
                m21046L();
                c4422a = new C4422a(c4422a, this.f24495q);
            }
            m21047A(c4422a);
        }
    }

    /* renamed from: L */
    public final void m21046L() {
        AbstractC23998b0[] abstractC23998b0Arr;
        AbstractC23998b0.b bVar = new AbstractC23998b0.b();
        for (int i14 = 0; i14 < this.f24497s; i14++) {
            int i15 = 0;
            long j14 = Long.MIN_VALUE;
            while (true) {
                abstractC23998b0Arr = this.f24492n;
                if (i15 >= abstractC23998b0Arr.length) {
                    break;
                }
                long jM70512j = abstractC23998b0Arr[i15].m70497f(i14, bVar).m70512j();
                if (jM70512j != -9223372036854775807L) {
                    long j15 = jM70512j + this.f24498t[i14][i15];
                    if (j14 == Long.MIN_VALUE || j15 < j14) {
                        j14 = j15;
                    }
                }
                i15++;
            }
            Object objMo19577m = abstractC23998b0Arr[0].mo19577m(i14);
            this.f24495q.put(objMo19577m, Long.valueOf(j14));
            Iterator<C4424b> it = this.f24496r.get(objMo19577m).iterator();
            while (it.hasNext()) {
                it.next().m21081v(0L, j14);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: b */
    public C24023t mo20404b() {
        InterfaceC4434l[] interfaceC4434lArr = this.f24491m;
        return interfaceC4434lArr.length > 0 ? interfaceC4434lArr[0].mo20404b() : f24488v;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        if (this.f24490l) {
            C4424b c4424b = (C4424b) interfaceC4433k;
            Iterator<Map.Entry<Object, C4424b>> it = this.f24496r.mo172731a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, C4424b> next = it.next();
                if (next.getValue().equals(c4424b)) {
                    this.f24496r.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            interfaceC4433k = c4424b.f24511d;
        }
        C4437o c4437o = (C4437o) interfaceC4433k;
        int i14 = 0;
        while (true) {
            InterfaceC4434l[] interfaceC4434lArr = this.f24491m;
            if (i14 >= interfaceC4434lArr.length) {
                return;
            }
            interfaceC4434lArr[i14].mo20405d(c4437o.m21184n(i14));
            i14++;
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() throws IOException {
        IllegalMergeException illegalMergeException = this.f24499u;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.mo20406f();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: k */
    public void mo20408k(C24023t c24023t) {
        this.f24491m[0].mo20408k(c24023t);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: q */
    public InterfaceC4433k mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        int length = this.f24491m.length;
        InterfaceC4433k[] interfaceC4433kArr = new InterfaceC4433k[length];
        int iMo19571b = this.f24492n[0].mo19571b(bVar.f24597a);
        for (int i14 = 0; i14 < length; i14++) {
            interfaceC4433kArr[i14] = this.f24491m[i14].mo20409q(bVar.m21154a(this.f24492n[i14].mo19577m(iMo19571b)), interfaceC84841b, j14 - this.f24498t[iMo19571b][i14]);
        }
        C4437o c4437o = new C4437o(this.f24494p, this.f24498t[iMo19571b], interfaceC4433kArr);
        if (!this.f24490l) {
            return c4437o;
        }
        C4424b c4424b = new C4424b(c4437o, true, 0L, ((Long) C4176a.m19074e(this.f24495q.get(bVar.f24597a))).longValue());
        this.f24496r.put(bVar.f24597a, c4424b);
        return c4424b;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public void mo20410z(InterfaceC36146o interfaceC36146o) {
        super.mo20410z(interfaceC36146o);
        for (int i14 = 0; i14 < this.f24491m.length; i14++) {
            m21089H(Integer.valueOf(i14), this.f24491m[i14]);
        }
    }

    public MergingMediaSource(boolean z14, InterfaceC4434l... interfaceC4434lArr) {
        this(z14, false, interfaceC4434lArr);
    }

    public MergingMediaSource(boolean z14, boolean z15, InterfaceC4434l... interfaceC4434lArr) {
        this(z14, z15, new C74779e(), interfaceC4434lArr);
    }

    public MergingMediaSource(boolean z14, boolean z15, InterfaceC74777d interfaceC74777d, InterfaceC4434l... interfaceC4434lArr) {
        this.f24489k = z14;
        this.f24490l = z15;
        this.f24491m = interfaceC4434lArr;
        this.f24494p = interfaceC74777d;
        this.f24493o = new ArrayList<>(Arrays.asList(interfaceC4434lArr));
        this.f24497s = -1;
        this.f24492n = new AbstractC23998b0[interfaceC4434lArr.length];
        this.f24498t = new long[0][];
        this.f24495q = new HashMap();
        this.f24496r = AbstractC55476b1.m172751a().m172758a().mo172757e();
    }
}
