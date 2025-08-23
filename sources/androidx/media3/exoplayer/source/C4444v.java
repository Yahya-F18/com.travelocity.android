package androidx.media3.exoplayer.source;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p200e5.C24000c0;
import p200e5.C24025v;
import p336j5.C36136e;
import p336j5.C36137f;
import p336j5.C36144m;
import p336j5.InterfaceC36146o;
import p632u5.C74788i0;
import p632u5.C74793n;
import p632u5.C74794o;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;

/* compiled from: SingleSampleMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.v */
/* loaded from: classes.dex */
public final class C4444v implements InterfaceC4433k, Loader.InterfaceC4455b<c> {

    /* renamed from: d */
    public final C36137f f24749d;

    /* renamed from: e */
    public final InterfaceC4223a.a f24750e;

    /* renamed from: f */
    public final InterfaceC36146o f24751f;

    /* renamed from: g */
    public final InterfaceC4462b f24752g;

    /* renamed from: h */
    public final InterfaceC4435m.a f24753h;

    /* renamed from: i */
    public final C74788i0 f24754i;

    /* renamed from: k */
    public final long f24756k;

    /* renamed from: m */
    public final C4165a f24758m;

    /* renamed from: n */
    public final boolean f24759n;

    /* renamed from: o */
    public boolean f24760o;

    /* renamed from: p */
    public byte[] f24761p;

    /* renamed from: q */
    public int f24762q;

    /* renamed from: j */
    public final ArrayList<b> f24755j = new ArrayList<>();

    /* renamed from: l */
    public final Loader f24757l = new Loader("SingleSampleMediaPeriod");

    /* compiled from: SingleSampleMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.v$b */
    public final class b implements InterfaceC74776c0 {

        /* renamed from: a */
        public int f24763a;

        /* renamed from: b */
        public boolean f24764b;

        public b() {
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: a */
        public int mo21082a(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
            m21354d();
            C4444v c4444v = C4444v.this;
            boolean z14 = c4444v.f24760o;
            if (z14 && c4444v.f24761p == null) {
                this.f24763a = 2;
            }
            int i15 = this.f24763a;
            if (i15 == 2) {
                decoderInputBuffer.m135579l(4);
                return -4;
            }
            if ((i14 & 2) != 0 || i15 == 0) {
                c4350h1.f23928b = c4444v.f24758m;
                this.f24763a = 1;
                return -5;
            }
            if (!z14) {
                return -3;
            }
            C4176a.m19074e(c4444v.f24761p);
            decoderInputBuffer.m135579l(1);
            decoderInputBuffer.f23227i = 0L;
            if ((i14 & 4) == 0) {
                decoderInputBuffer.m19541z(C4444v.this.f24762q);
                ByteBuffer byteBuffer = decoderInputBuffer.f23225g;
                C4444v c4444v2 = C4444v.this;
                byteBuffer.put(c4444v2.f24761p, 0, c4444v2.f24762q);
            }
            if ((i14 & 1) == 0) {
                this.f24763a = 2;
            }
            return -4;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: b */
        public void mo21083b() throws IOException {
            C4444v c4444v = C4444v.this;
            if (c4444v.f24759n) {
                return;
            }
            c4444v.f24757l.m21380j();
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: c */
        public int mo21084c(long j14) {
            m21354d();
            if (j14 <= 0 || this.f24763a == 2) {
                return 0;
            }
            this.f24763a = 2;
            return 1;
        }

        /* renamed from: d */
        public final void m21354d() {
            if (this.f24764b) {
                return;
            }
            C4444v.this.f24753h.m21163h(C24025v.m70759k(C4444v.this.f24758m.f22776l), C4444v.this.f24758m, 0, null, 0L);
            this.f24764b = true;
        }

        /* renamed from: e */
        public void m21355e() {
            if (this.f24763a == 2) {
                this.f24763a = 1;
            }
        }

        @Override // p632u5.InterfaceC74776c0
        public boolean isReady() {
            return C4444v.this.f24760o;
        }
    }

    public C4444v(C36137f c36137f, InterfaceC4223a.a aVar, InterfaceC36146o interfaceC36146o, C4165a c4165a, long j14, InterfaceC4462b interfaceC4462b, InterfaceC4435m.a aVar2, boolean z14) {
        this.f24749d = c36137f;
        this.f24750e = aVar;
        this.f24751f = interfaceC36146o;
        this.f24758m = c4165a;
        this.f24756k = j14;
        this.f24752g = interfaceC4462b;
        this.f24753h = aVar2;
        this.f24759n = z14;
        this.f24754i = new C74788i0(new C24000c0(c4165a));
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        return this.f24760o ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        if (this.f24760o || this.f24757l.m21379i() || this.f24757l.m21378h()) {
            return false;
        }
        InterfaceC4223a interfaceC4223aMo19446a = this.f24750e.mo19446a();
        InterfaceC36146o interfaceC36146o = this.f24751f;
        if (interfaceC36146o != null) {
            interfaceC4223aMo19446a.mo19452d(interfaceC36146o);
        }
        c cVar = new c(this.f24749d, interfaceC4223aMo19446a);
        this.f24753h.m21175t(new C74793n(cVar.f24766a, this.f24749d, this.f24757l.m21384n(cVar, this, this.f24752g.mo21396d(1))), 1, -1, this.f24758m, 0, null, 0L, this.f24756k);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        return (this.f24760o || this.f24757l.m21379i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    public long mo21070h(long j14) {
        for (int i14 = 0; i14 < this.f24755j.size(); i14++) {
            this.f24755j.get(i14).m21355e();
        }
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f24757l.m21379i();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo20503n(c cVar, long j14, long j15, boolean z14) {
        C36144m c36144m = cVar.f24768c;
        C74793n c74793n = new C74793n(cVar.f24766a, cVar.f24767b, c36144m.m108207p(), c36144m.m108208q(), j14, j15, c36144m.m108206o());
        this.f24752g.m21398a(cVar.f24766a);
        this.f24753h.m21166k(c74793n, 1, -1, null, 0, null, 0L, this.f24756k);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo20504s(c cVar, long j14, long j15) {
        this.f24762q = (int) cVar.f24768c.m108206o();
        this.f24761p = (byte[]) C4176a.m19074e(cVar.f24769d);
        this.f24760o = true;
        C36144m c36144m = cVar.f24768c;
        C74793n c74793n = new C74793n(cVar.f24766a, cVar.f24767b, c36144m.m108207p(), c36144m.m108208q(), j14, j15, this.f24762q);
        this.f24752g.m21398a(cVar.f24766a);
        this.f24753h.m21169n(c74793n, 1, -1, this.f24758m, 0, null, 0L, this.f24756k);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return this.f24754i;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Loader.C4456c mo20502f(c cVar, long j14, long j15, IOException iOException, int i14) {
        Loader.C4456c c4456cM21375g;
        C36144m c36144m = cVar.f24768c;
        C74793n c74793n = new C74793n(cVar.f24766a, cVar.f24767b, c36144m.m108207p(), c36144m.m108208q(), j14, j15, c36144m.m108206o());
        long jMo21395c = this.f24752g.mo21395c(new InterfaceC4462b.c(c74793n, new C74794o(1, -1, this.f24758m, 0, null, 0L, C4197k0.m19307x1(this.f24756k)), iOException, i14));
        boolean z14 = jMo21395c == -9223372036854775807L || i14 >= this.f24752g.mo21396d(1);
        if (this.f24759n && z14) {
            C4203p.m19343i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f24760o = true;
            c4456cM21375g = Loader.f24800f;
        } else {
            c4456cM21375g = jMo21395c != -9223372036854775807L ? Loader.m21375g(false, jMo21395c) : Loader.f24801g;
        }
        Loader.C4456c c4456c = c4456cM21375g;
        boolean zM21387c = c4456c.m21387c();
        this.f24753h.m21171p(c74793n, 1, -1, this.f24758m, 0, null, 0L, this.f24756k, iOException, !zM21387c);
        if (!zM21387c) {
            this.f24752g.m21398a(cVar.f24766a);
        }
        return c4456c;
    }

    /* renamed from: o */
    public void m21353o() {
        this.f24757l.m21382l();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    public long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14) {
        for (int i14 = 0; i14 < interfaceC81602yArr.length; i14++) {
            InterfaceC74776c0 interfaceC74776c0 = interfaceC74776c0Arr[i14];
            if (interfaceC74776c0 != null && (interfaceC81602yArr[i14] == null || !zArr[i14])) {
                this.f24755j.remove(interfaceC74776c0);
                interfaceC74776c0Arr[i14] = null;
            }
            if (interfaceC74776c0Arr[i14] == null && interfaceC81602yArr[i14] != null) {
                b bVar = new b();
                this.f24755j.add(bVar);
                interfaceC74776c0Arr[i14] = bVar;
                zArr2[i14] = true;
            }
        }
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        aVar.mo20289f(this);
    }

    /* compiled from: SingleSampleMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.v$c */
    public static final class c implements Loader.InterfaceC4458e {

        /* renamed from: a */
        public final long f24766a = C74793n.m235080a();

        /* renamed from: b */
        public final C36137f f24767b;

        /* renamed from: c */
        public final C36144m f24768c;

        /* renamed from: d */
        public byte[] f24769d;

        public c(C36137f c36137f, InterfaceC4223a interfaceC4223a) {
            this.f24767b = c36137f;
            this.f24768c = new C36144m(interfaceC4223a);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
        public void load() throws IOException {
            this.f24768c.m108209r();
            try {
                this.f24768c.mo19440a(this.f24767b);
                int i14 = 0;
                while (i14 != -1) {
                    int iM108206o = (int) this.f24768c.m108206o();
                    byte[] bArr = this.f24769d;
                    if (bArr == null) {
                        this.f24769d = new byte[1024];
                    } else if (iM108206o == bArr.length) {
                        this.f24769d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    C36144m c36144m = this.f24768c;
                    byte[] bArr2 = this.f24769d;
                    i14 = c36144m.read(bArr2, iM108206o, bArr2.length - iM108206o);
                }
                C36136e.m108184a(this.f24768c);
            } catch (Throwable th4) {
                C36136e.m108184a(this.f24768c);
                throw th4;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
        /* renamed from: b */
        public void mo21263b() {
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() {
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
    }
}
