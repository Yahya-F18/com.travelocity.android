package p663v5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;
import p336j5.C36136e;
import p336j5.C36137f;

/* compiled from: DataChunk.java */
/* renamed from: v5.c */
/* loaded from: classes.dex */
public abstract class AbstractC77265c extends AbstractC77264b {

    /* renamed from: j */
    public byte[] f313984j;

    /* renamed from: k */
    public volatile boolean f313985k;

    public AbstractC77265c(InterfaceC4223a interfaceC4223a, C36137f c36137f, int i14, C4165a c4165a, int i15, Object obj, byte[] bArr) {
        super(interfaceC4223a, c36137f, i14, c4165a, i15, obj, -9223372036854775807L, -9223372036854775807L);
        this.f313984j = bArr == null ? C4197k0.f23025f : bArr;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
    /* renamed from: b */
    public final void mo21263b() {
        this.f313985k = true;
    }

    /* renamed from: f */
    public abstract void mo177701f(byte[] bArr, int i14) throws IOException;

    /* renamed from: g */
    public byte[] m242530g() {
        return this.f313984j;
    }

    /* renamed from: h */
    public final void m242531h(int i14) {
        byte[] bArr = this.f313984j;
        if (bArr.length < i14 + Http2.INITIAL_MAX_FRAME_SIZE) {
            this.f313984j = Arrays.copyOf(bArr, bArr.length + Http2.INITIAL_MAX_FRAME_SIZE);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
    public final void load() throws IOException {
        try {
            this.f313983i.mo19440a(this.f313976b);
            int i14 = 0;
            int i15 = 0;
            while (i14 != -1 && !this.f313985k) {
                m242531h(i15);
                i14 = this.f313983i.read(this.f313984j, i15, Http2.INITIAL_MAX_FRAME_SIZE);
                if (i14 != -1) {
                    i15 += i14;
                }
            }
            if (!this.f313985k) {
                mo177701f(this.f313984j, i15);
            }
            C36136e.m108184a(this.f313983i);
        } catch (Throwable th4) {
            C36136e.m108184a(this.f313983i);
            throw th4;
        }
    }
}
