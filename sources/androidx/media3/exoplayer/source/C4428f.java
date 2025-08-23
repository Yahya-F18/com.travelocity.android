package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.InterfaceC4427e;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import com.google.common.util.concurrent.C19202j;
import com.google.common.util.concurrent.C19208p;
import com.google.common.util.concurrent.InterfaceC19201i;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import mm3.C52597e;
import p200e5.C24000c0;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;

/* compiled from: ExternallyLoadedMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.f */
/* loaded from: classes.dex */
public final class C4428f implements InterfaceC4433k {

    /* renamed from: d */
    public final Uri f24555d;

    /* renamed from: e */
    public final InterfaceC4427e f24556e;

    /* renamed from: f */
    public final C74788i0 f24557f;

    /* renamed from: g */
    public final byte[] f24558g;

    /* renamed from: h */
    public final AtomicBoolean f24559h;

    /* renamed from: i */
    public final AtomicReference<Throwable> f24560i;

    /* renamed from: j */
    public InterfaceFutureC19207o<?> f24561j;

    /* compiled from: ExternallyLoadedMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.f$a */
    public class a implements InterfaceC19201i<Object> {
        public a() {
        }

        @Override // com.google.common.util.concurrent.InterfaceC19201i
        public void onFailure(Throwable th4) {
            C4428f.this.f24560i.set(th4);
        }

        @Override // com.google.common.util.concurrent.InterfaceC19201i
        public void onSuccess(Object obj) {
            C4428f.this.f24559h.set(true);
        }
    }

    /* compiled from: ExternallyLoadedMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.f$b */
    public final class b implements InterfaceC74776c0 {

        /* renamed from: a */
        public int f24563a = 0;

        public b() {
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: a */
        public int mo21082a(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
            int i15 = this.f24563a;
            if (i15 == 2) {
                decoderInputBuffer.m135579l(4);
                return -4;
            }
            if ((i14 & 2) != 0 || i15 == 0) {
                c4350h1.f23928b = C4428f.this.f24557f.m235076b(0).m70547a(0);
                this.f24563a = 1;
                return -5;
            }
            if (!C4428f.this.f24559h.get()) {
                return -3;
            }
            int length = C4428f.this.f24558g.length;
            decoderInputBuffer.m135579l(1);
            decoderInputBuffer.f23227i = 0L;
            if ((i14 & 4) == 0) {
                decoderInputBuffer.m19541z(length);
                decoderInputBuffer.f23225g.put(C4428f.this.f24558g, 0, length);
            }
            if ((i14 & 1) == 0) {
                this.f24563a = 2;
            }
            return -4;
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: b */
        public void mo21083b() throws IOException {
            Throwable th4 = (Throwable) C4428f.this.f24560i.get();
            if (th4 != null) {
                throw new IOException(th4);
            }
        }

        @Override // p632u5.InterfaceC74776c0
        /* renamed from: c */
        public int mo21084c(long j14) {
            return 0;
        }

        @Override // p632u5.InterfaceC74776c0
        public boolean isReady() {
            return C4428f.this.f24559h.get();
        }
    }

    public C4428f(Uri uri, String str, InterfaceC4427e interfaceC4427e) {
        this.f24555d = uri;
        C4165a c4165aM18904H = new C4165a.b().m18931i0(str).m18904H();
        this.f24556e = interfaceC4427e;
        this.f24557f = new C74788i0(new C24000c0(c4165aM18904H));
        this.f24558g = uri.toString().getBytes(C52597e.f210590c);
        this.f24559h = new AtomicBoolean();
        this.f24560i = new AtomicReference<>();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        return this.f24559h.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        return !this.f24559h.get();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        return this.f24559h.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return !this.f24559h.get();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return this.f24557f;
    }

    /* renamed from: m */
    public void m21127m() {
        InterfaceFutureC19207o<?> interfaceFutureC19207o = this.f24561j;
        if (interfaceFutureC19207o != null) {
            interfaceFutureC19207o.cancel(false);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    public long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14) {
        for (int i14 = 0; i14 < interfaceC81602yArr.length; i14++) {
            if (interfaceC74776c0Arr[i14] != null && (interfaceC81602yArr[i14] == null || !zArr[i14])) {
                interfaceC74776c0Arr[i14] = null;
            }
            if (interfaceC74776c0Arr[i14] == null && interfaceC81602yArr[i14] != null) {
                interfaceC74776c0Arr[i14] = new b();
                zArr2[i14] = true;
            }
        }
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        aVar.mo20289f(this);
        InterfaceFutureC19207o<?> interfaceFutureC19207oM21122a = this.f24556e.m21122a(new InterfaceC4427e.a(this.f24555d));
        this.f24561j = interfaceFutureC19207oM21122a;
        C19202j.m52270a(interfaceFutureC19207oM21122a, new a(), C19208p.m52277a());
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
    /* renamed from: h */
    public long mo21070h(long j14) {
        return j14;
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
