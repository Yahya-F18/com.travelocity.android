package p465o5;

import androidx.media3.common.util.C4176a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.hls.SampleQueueMappingException;
import java.io.IOException;
import p632u5.InterfaceC74776c0;

/* compiled from: HlsSampleStream.java */
/* renamed from: o5.n */
/* loaded from: classes.dex */
public final class C56997n implements InterfaceC74776c0 {

    /* renamed from: a */
    public final int f225869a;

    /* renamed from: b */
    public final C57001r f225870b;

    /* renamed from: c */
    public int f225871c = -1;

    public C56997n(C57001r c57001r, int i14) {
        this.f225870b = c57001r;
        this.f225869a = i14;
    }

    @Override // p632u5.InterfaceC74776c0
    /* renamed from: a */
    public int mo21082a(C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i14) {
        if (this.f225871c == -3) {
            decoderInputBuffer.m135579l(4);
            return -4;
        }
        if (m177740e()) {
            return this.f225870b.m177773d0(this.f225871c, c4350h1, decoderInputBuffer, i14);
        }
        return -3;
    }

    @Override // p632u5.InterfaceC74776c0
    /* renamed from: b */
    public void mo21083b() throws IOException {
        int i14 = this.f225871c;
        if (i14 == -2) {
            throw new SampleQueueMappingException(this.f225870b.m177782l().m235076b(this.f225869a).m70547a(0).f22776l);
        }
        if (i14 == -1) {
            this.f225870b.m177763T();
        } else if (i14 != -3) {
            this.f225870b.m177764U(i14);
        }
    }

    @Override // p632u5.InterfaceC74776c0
    /* renamed from: c */
    public int mo21084c(long j14) {
        if (m177740e()) {
            return this.f225870b.m177785n0(this.f225871c, j14);
        }
        return 0;
    }

    /* renamed from: d */
    public void m177739d() {
        C4176a.m19070a(this.f225871c == -1);
        this.f225871c = this.f225870b.m177791x(this.f225869a);
    }

    /* renamed from: e */
    public final boolean m177740e() {
        int i14 = this.f225871c;
        return (i14 == -1 || i14 == -3 || i14 == -2) ? false : true;
    }

    /* renamed from: f */
    public void m177741f() {
        if (this.f225871c != -1) {
            this.f225870b.m177786o0(this.f225869a);
            this.f225871c = -1;
        }
    }

    @Override // p632u5.InterfaceC74776c0
    public boolean isReady() {
        if (this.f225871c != -3) {
            return m177740e() && this.f225870b.m177759P(this.f225871c);
        }
        return true;
    }
}
