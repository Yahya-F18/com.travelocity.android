package androidx.media3.exoplayer.source;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import mm3.InterfaceC52600h;
import nm3.C55537v0;
import p200e5.C24000c0;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p632u5.InterfaceC74777d;
import p663v5.AbstractC77264b;
import p663v5.AbstractC77266d;
import p663v5.InterfaceC77267e;
import p728x5.InterfaceC81602y;

/* compiled from: MergingMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.o */
/* loaded from: classes.dex */
public final class C4437o implements InterfaceC4433k, InterfaceC4433k.a {

    /* renamed from: d */
    public final InterfaceC4433k[] f24608d;

    /* renamed from: f */
    public final InterfaceC74777d f24610f;

    /* renamed from: i */
    public InterfaceC4433k.a f24613i;

    /* renamed from: j */
    public C74788i0 f24614j;

    /* renamed from: l */
    public InterfaceC4443u f24616l;

    /* renamed from: g */
    public final ArrayList<InterfaceC4433k> f24611g = new ArrayList<>();

    /* renamed from: h */
    public final HashMap<C24000c0, C24000c0> f24612h = new HashMap<>();

    /* renamed from: e */
    public final IdentityHashMap<InterfaceC74776c0, Integer> f24609e = new IdentityHashMap<>();

    /* renamed from: k */
    public InterfaceC4433k[] f24615k = new InterfaceC4433k[0];

    /* compiled from: MergingMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.o$a */
    public static final class a implements InterfaceC81602y {

        /* renamed from: a */
        public final InterfaceC81602y f24617a;

        /* renamed from: b */
        public final C24000c0 f24618b;

        public a(InterfaceC81602y interfaceC81602y, C24000c0 c24000c0) {
            this.f24617a = interfaceC81602y;
            this.f24618b = c24000c0;
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: a */
        public boolean mo21186a(int i14, long j14) {
            return this.f24617a.mo21186a(i14, j14);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: b */
        public int mo21187b() {
            return this.f24617a.mo21187b();
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: c */
        public void mo21188c() {
            this.f24617a.mo21188c();
        }

        @Override // p728x5.InterfaceC81576b0
        /* renamed from: d */
        public int mo21189d(int i14) {
            return this.f24617a.mo21189d(i14);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: e */
        public boolean mo21190e(int i14, long j14) {
            return this.f24617a.mo21190e(i14, j14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f24617a.equals(aVar.f24617a) && this.f24618b.equals(aVar.f24618b);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: f */
        public void mo21191f() {
            this.f24617a.mo21191f();
        }

        @Override // p728x5.InterfaceC81576b0
        /* renamed from: g */
        public int mo21192g(int i14) {
            return this.f24617a.mo21192g(i14);
        }

        @Override // p728x5.InterfaceC81576b0
        /* renamed from: h */
        public C24000c0 mo21193h() {
            return this.f24618b;
        }

        public int hashCode() {
            return ((527 + this.f24618b.hashCode()) * 31) + this.f24617a.hashCode();
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: i */
        public void mo21194i() {
            this.f24617a.mo21194i();
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: j */
        public int mo21195j(long j14, List<? extends AbstractC77266d> list) {
            return this.f24617a.mo21195j(j14, list);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: k */
        public int mo21196k() {
            return this.f24617a.mo21196k();
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: l */
        public C4165a mo21197l() {
            return this.f24618b.m70547a(this.f24617a.mo21196k());
        }

        @Override // p728x5.InterfaceC81576b0
        public int length() {
            return this.f24617a.length();
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: m */
        public boolean mo21198m(long j14, AbstractC77264b abstractC77264b, List<? extends AbstractC77266d> list) {
            return this.f24617a.mo21198m(j14, abstractC77264b, list);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: n */
        public void mo21199n() {
            this.f24617a.mo21199n();
        }

        @Override // p728x5.InterfaceC81576b0
        /* renamed from: o */
        public C4165a mo21200o(int i14) {
            return this.f24618b.m70547a(this.f24617a.mo21189d(i14));
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: p */
        public void mo21201p(long j14, long j15, long j16, List<? extends AbstractC77266d> list, InterfaceC77267e[] interfaceC77267eArr) {
            this.f24617a.mo21201p(j14, j15, j16, list, interfaceC77267eArr);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: q */
        public void mo21202q(float f14) {
            this.f24617a.mo21202q(f14);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: r */
        public Object mo21203r() {
            return this.f24617a.mo21203r();
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: s */
        public void mo21204s(boolean z14) {
            this.f24617a.mo21204s(z14);
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: t */
        public int mo21205t() {
            return this.f24617a.mo21205t();
        }
    }

    public C4437o(InterfaceC74777d interfaceC74777d, long[] jArr, InterfaceC4433k... interfaceC4433kArr) {
        this.f24610f = interfaceC74777d;
        this.f24608d = interfaceC4433kArr;
        this.f24616l = interfaceC74777d.empty();
        for (int i14 = 0; i14 < interfaceC4433kArr.length; i14++) {
            long j14 = jArr[i14];
            if (j14 != 0) {
                this.f24608d[i14] = new C4446x(interfaceC4433kArr[i14], j14);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        return this.f24616l.mo21065b();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        this.f24616l.mo21066c(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        if (this.f24611g.isEmpty()) {
            return this.f24616l.mo21067d(c4373k1);
        }
        int size = this.f24611g.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f24611g.get(i14).mo21067d(c4373k1);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        return this.f24616l.mo21068e();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k.a
    /* renamed from: f */
    public void mo20289f(InterfaceC4433k interfaceC4433k) {
        this.f24611g.remove(interfaceC4433k);
        if (!this.f24611g.isEmpty()) {
            return;
        }
        int i14 = 0;
        for (InterfaceC4433k interfaceC4433k2 : this.f24608d) {
            i14 += interfaceC4433k2.mo21072l().f302374a;
        }
        C24000c0[] c24000c0Arr = new C24000c0[i14];
        int i15 = 0;
        int i16 = 0;
        while (true) {
            InterfaceC4433k[] interfaceC4433kArr = this.f24608d;
            if (i15 >= interfaceC4433kArr.length) {
                this.f24614j = new C74788i0(c24000c0Arr);
                ((InterfaceC4433k.a) C4176a.m19074e(this.f24613i)).mo20289f(this);
                return;
            }
            C74788i0 c74788i0Mo21072l = interfaceC4433kArr[i15].mo21072l();
            int i17 = c74788i0Mo21072l.f302374a;
            int i18 = 0;
            while (i18 < i17) {
                C24000c0 c24000c0M235076b = c74788i0Mo21072l.m235076b(i18);
                C4165a[] c4165aArr = new C4165a[c24000c0M235076b.f84345a];
                for (int i19 = 0; i19 < c24000c0M235076b.f84345a; i19++) {
                    C4165a c4165aM70547a = c24000c0M235076b.m70547a(i19);
                    C4165a.b bVarM18866a = c4165aM70547a.m18866a();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(i15);
                    sb4.append(":");
                    String str = c4165aM70547a.f22765a;
                    if (str == null) {
                        str = "";
                    }
                    sb4.append(str);
                    c4165aArr[i19] = bVarM18866a.m18919W(sb4.toString()).m18904H();
                }
                C24000c0 c24000c0 = new C24000c0(i15 + ":" + c24000c0M235076b.f84346b, c4165aArr);
                this.f24612h.put(c24000c0, c24000c0M235076b);
                c24000c0Arr[i16] = c24000c0;
                i18++;
                i16++;
            }
            i15++;
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        InterfaceC4433k[] interfaceC4433kArr = this.f24615k;
        return (interfaceC4433kArr.length > 0 ? interfaceC4433kArr[0] : this.f24608d[0]).mo21069g(j14, c4382m2);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    public long mo21070h(long j14) {
        long jMo21070h = this.f24615k[0].mo21070h(j14);
        int i14 = 1;
        while (true) {
            InterfaceC4433k[] interfaceC4433kArr = this.f24615k;
            if (i14 >= interfaceC4433kArr.length) {
                return jMo21070h;
            }
            if (interfaceC4433kArr[i14].mo21070h(jMo21070h) != jMo21070h) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i14++;
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        long j14 = -9223372036854775807L;
        for (InterfaceC4433k interfaceC4433k : this.f24615k) {
            long jMo21071i = interfaceC4433k.mo21071i();
            if (jMo21071i == -9223372036854775807L) {
                if (j14 != -9223372036854775807L && interfaceC4433k.mo21070h(j14) != j14) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j14 == -9223372036854775807L) {
                for (InterfaceC4433k interfaceC4433k2 : this.f24615k) {
                    if (interfaceC4433k2 == interfaceC4433k) {
                        break;
                    }
                    if (interfaceC4433k2.mo21070h(jMo21071i) != jMo21071i) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j14 = jMo21071i;
            } else if (jMo21071i != j14) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f24616l.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return (C74788i0) C4176a.m19074e(this.f24614j);
    }

    /* renamed from: n */
    public InterfaceC4433k m21184n(int i14) {
        InterfaceC4433k interfaceC4433k = this.f24608d[i14];
        return interfaceC4433k instanceof C4446x ? ((C4446x) interfaceC4433k).m21360m() : interfaceC4433k;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo20298j(InterfaceC4433k interfaceC4433k) {
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24613i)).mo20298j(this);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    public long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14) {
        int[] iArr = new int[interfaceC81602yArr.length];
        int[] iArr2 = new int[interfaceC81602yArr.length];
        int i14 = 0;
        for (int i15 = 0; i15 < interfaceC81602yArr.length; i15++) {
            InterfaceC74776c0 interfaceC74776c0 = interfaceC74776c0Arr[i15];
            Integer num = interfaceC74776c0 == null ? null : this.f24609e.get(interfaceC74776c0);
            iArr[i15] = num == null ? -1 : num.intValue();
            InterfaceC81602y interfaceC81602y = interfaceC81602yArr[i15];
            if (interfaceC81602y != null) {
                String str = interfaceC81602y.mo21193h().f84346b;
                iArr2[i15] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i15] = -1;
            }
        }
        this.f24609e.clear();
        int length = interfaceC81602yArr.length;
        InterfaceC74776c0[] interfaceC74776c0Arr2 = new InterfaceC74776c0[length];
        InterfaceC74776c0[] interfaceC74776c0Arr3 = new InterfaceC74776c0[interfaceC81602yArr.length];
        InterfaceC81602y[] interfaceC81602yArr2 = new InterfaceC81602y[interfaceC81602yArr.length];
        ArrayList arrayList = new ArrayList(this.f24608d.length);
        long j15 = j14;
        int i16 = 0;
        while (i16 < this.f24608d.length) {
            for (int i17 = i14; i17 < interfaceC81602yArr.length; i17++) {
                interfaceC74776c0Arr3[i17] = iArr[i17] == i16 ? interfaceC74776c0Arr[i17] : null;
                if (iArr2[i17] == i16) {
                    InterfaceC81602y interfaceC81602y2 = (InterfaceC81602y) C4176a.m19074e(interfaceC81602yArr[i17]);
                    interfaceC81602yArr2[i17] = new a(interfaceC81602y2, (C24000c0) C4176a.m19074e(this.f24612h.get(interfaceC81602y2.mo21193h())));
                } else {
                    interfaceC81602yArr2[i17] = null;
                }
            }
            int i18 = i16;
            long jMo21076p = this.f24608d[i16].mo21076p(interfaceC81602yArr2, zArr, interfaceC74776c0Arr3, zArr2, j15);
            if (i18 == 0) {
                j15 = jMo21076p;
            } else if (jMo21076p != j15) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z14 = false;
            for (int i19 = 0; i19 < interfaceC81602yArr.length; i19++) {
                if (iArr2[i19] == i18) {
                    InterfaceC74776c0 interfaceC74776c02 = (InterfaceC74776c0) C4176a.m19074e(interfaceC74776c0Arr3[i19]);
                    interfaceC74776c0Arr2[i19] = interfaceC74776c0Arr3[i19];
                    this.f24609e.put(interfaceC74776c02, Integer.valueOf(i18));
                    z14 = true;
                } else if (iArr[i19] == i18) {
                    C4176a.m19076g(interfaceC74776c0Arr3[i19] == null);
                }
            }
            if (z14) {
                arrayList.add(this.f24608d[i18]);
            }
            i16 = i18 + 1;
            i14 = 0;
        }
        int i24 = i14;
        System.arraycopy(interfaceC74776c0Arr2, i24, interfaceC74776c0Arr, i24, length);
        this.f24615k = (InterfaceC4433k[]) arrayList.toArray(new InterfaceC4433k[i24]);
        this.f24616l = this.f24610f.mo235059a(arrayList, C55537v0.m173082l(arrayList, new InterfaceC52600h() { // from class: u5.v
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return ((InterfaceC4433k) obj).mo21072l().m235077c();
            }
        }));
        return j15;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() throws IOException {
        for (InterfaceC4433k interfaceC4433k : this.f24608d) {
            interfaceC4433k.mo21077q();
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        this.f24613i = aVar;
        Collections.addAll(this.f24611g, this.f24608d);
        for (InterfaceC4433k interfaceC4433k : this.f24608d) {
            interfaceC4433k.mo21078r(this, j14);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
        for (InterfaceC4433k interfaceC4433k : this.f24615k) {
            interfaceC4433k.mo21080t(j14, z14);
        }
    }
}
