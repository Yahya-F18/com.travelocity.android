package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4176a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import java.io.IOException;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;

/* compiled from: TimeOffsetMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.x */
/* loaded from: classes.dex */
public final class C4446x implements InterfaceC4433k, InterfaceC4433k.a {

    /* renamed from: d */
    public final InterfaceC4433k f24784d;

    /* renamed from: e */
    public final long f24785e;

    /* renamed from: f */
    public InterfaceC4433k.a f24786f;

    /* compiled from: TimeOffsetMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.x$a */
    public static final class a implements InterfaceC74776c0 {

        /* renamed from: a */
        public final InterfaceC74776c0 f24787a;

        /* renamed from: b */
        public final long f24788b;

        public a(InterfaceC74776c0 interfaceC74776c0, long j14) {
            this.f24787a = interfaceC74776c0;
            this.f24788b = j14;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: a */
        public int mo21082a(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
            int iMo21082a = this.f24787a.mo21082a(c4350h1, decoderInputBuffer, i14);
            if (iMo21082a == -4) {
                decoderInputBuffer.f23227i += this.f24788b;
            }
            return iMo21082a;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: b */
        public void mo21083b() throws IOException {
            this.f24787a.mo21083b();
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: c */
        public int mo21084c(long j14) {
            return this.f24787a.mo21084c(j14 - this.f24788b);
        }

        /* renamed from: d */
        public InterfaceC74776c0 m21362d() {
            return this.f24787a;
        }

        @Override // p632u5.InterfaceC74776c0
        public boolean isReady() {
            return this.f24787a.isReady();
        }
    }

    public C4446x(InterfaceC4433k interfaceC4433k, long j14) {
        this.f24784d = interfaceC4433k;
        this.f24785e = j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        long jMo21065b = this.f24784d.mo21065b();
        if (jMo21065b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo21065b + this.f24785e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        this.f24784d.mo21066c(j14 - this.f24785e);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        return this.f24784d.mo21067d(c4373k1.m20592a().m20598f(c4373k1.f24173a - this.f24785e).m20596d());
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        long jMo21068e = this.f24784d.mo21068e();
        if (jMo21068e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo21068e + this.f24785e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k.a
    /* renamed from: f */
    public void mo20289f(InterfaceC4433k interfaceC4433k) {
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24786f)).mo20289f(this);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        return this.f24784d.mo21069g(j14 - this.f24785e, c4382m2) + this.f24785e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    public long mo21070h(long j14) {
        return this.f24784d.mo21070h(j14 - this.f24785e) + this.f24785e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        long jMo21071i = this.f24784d.mo21071i();
        if (jMo21071i == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jMo21071i + this.f24785e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f24784d.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return this.f24784d.mo21072l();
    }

    /* renamed from: m */
    public InterfaceC4433k m21360m() {
        return this.f24784d;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u.a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo20298j(InterfaceC4433k interfaceC4433k) {
        ((InterfaceC4433k.a) C4176a.m19074e(this.f24786f)).mo20298j(this);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    public long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14) {
        InterfaceC74776c0[] interfaceC74776c0Arr2 = new InterfaceC74776c0[interfaceC74776c0Arr.length];
        int i14 = 0;
        while (true) {
            InterfaceC74776c0 interfaceC74776c0M21362d = null;
            if (i14 >= interfaceC74776c0Arr.length) {
                break;
            }
            a aVar = (a) interfaceC74776c0Arr[i14];
            if (aVar != null) {
                interfaceC74776c0M21362d = aVar.m21362d();
            }
            interfaceC74776c0Arr2[i14] = interfaceC74776c0M21362d;
            i14++;
        }
        long jMo21076p = this.f24784d.mo21076p(interfaceC81602yArr, zArr, interfaceC74776c0Arr2, zArr2, j14 - this.f24785e);
        for (int i15 = 0; i15 < interfaceC74776c0Arr.length; i15++) {
            InterfaceC74776c0 interfaceC74776c0 = interfaceC74776c0Arr2[i15];
            if (interfaceC74776c0 == null) {
                interfaceC74776c0Arr[i15] = null;
            } else {
                InterfaceC74776c0 interfaceC74776c02 = interfaceC74776c0Arr[i15];
                if (interfaceC74776c02 == null || ((a) interfaceC74776c02).m21362d() != interfaceC74776c0) {
                    interfaceC74776c0Arr[i15] = new a(interfaceC74776c0, this.f24785e);
                }
            }
        }
        return jMo21076p + this.f24785e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() throws IOException {
        this.f24784d.mo21077q();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        this.f24786f = aVar;
        this.f24784d.mo21078r(this, j14 - this.f24785e);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
        this.f24784d.mo21080t(j14 - this.f24785e, z14);
    }
}
