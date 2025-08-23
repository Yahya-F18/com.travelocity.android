package p008a6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC4310d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.nio.ByteBuffer;

/* compiled from: CameraMotionRenderer.java */
/* renamed from: a6.b */
/* loaded from: classes.dex */
public final class C0277b extends AbstractC4310d {

    /* renamed from: u */
    public final DecoderInputBuffer f1279u;

    /* renamed from: v */
    public final C4212y f1280v;

    /* renamed from: w */
    public long f1281w;

    /* renamed from: x */
    public InterfaceC0276a f1282x;

    /* renamed from: y */
    public long f1283y;

    public C0277b() {
        super(6);
        this.f1279u = new DecoderInputBuffer(1);
        this.f1280v = new C4212y();
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() {
        m792o0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: a */
    public int mo785a(C4165a c4165a) {
        return "application/x-camera-motion".equals(c4165a.f22776l) ? InterfaceC4370j2.m20567h(4) : InterfaceC4370j2.m20567h(0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        return mo19965j();
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) {
        this.f1283y = Long.MIN_VALUE;
        m792o0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: f */
    public void mo788f(long j14, long j15) {
        while (!mo19965j() && this.f1283y < 100000 + j14) {
            this.f1279u.mo19539m();
            if (m19967k0(m19954T(), this.f1279u, 0) != -4 || this.f1279u.m135584t()) {
                return;
            }
            long j16 = this.f1279u.f23227i;
            this.f1283y = j16;
            boolean z14 = j16 < m19956V();
            if (this.f1282x != null && !z14) {
                this.f1279u.m19536A();
                float[] fArrM791n0 = m791n0((ByteBuffer) C4197k0.m19260i(this.f1279u.f23225g));
                if (fArrM791n0 != null) {
                    ((InterfaceC0276a) C4197k0.m19260i(this.f1282x)).mo782a(this.f1283y - this.f1281w, fArrM791n0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: i0 */
    public void mo789i0(C4165a[] c4165aArr, long j14, long j15, InterfaceC4434l.b bVar) {
        this.f1281w = j15;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d, androidx.media3.exoplayer.C4347g2.b
    /* renamed from: n */
    public void mo790n(int i14, Object obj) throws ExoPlaybackException {
        if (i14 == 8) {
            this.f1282x = (InterfaceC0276a) obj;
        } else {
            super.mo790n(i14, obj);
        }
    }

    /* renamed from: n0 */
    public final float[] m791n0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f1280v.m19399S(byteBuffer.array(), byteBuffer.limit());
        this.f1280v.m19401U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i14 = 0; i14 < 3; i14++) {
            fArr[i14] = Float.intBitsToFloat(this.f1280v.m19424u());
        }
        return fArr;
    }

    /* renamed from: o0 */
    public final void m792o0() {
        InterfaceC0276a interfaceC0276a = this.f1282x;
        if (interfaceC0276a != null) {
            interfaceC0276a.mo783d();
        }
    }
}
