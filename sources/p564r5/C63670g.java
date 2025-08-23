package p564r5;

import androidx.media3.common.util.C4176a;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* compiled from: BatchBuffer.java */
/* renamed from: r5.g */
/* loaded from: classes.dex */
public final class C63670g extends DecoderInputBuffer {

    /* renamed from: m */
    public long f254057m;

    /* renamed from: n */
    public int f254058n;

    /* renamed from: o */
    public int f254059o;

    public C63670g() {
        super(2);
        this.f254059o = 32;
    }

    /* renamed from: E */
    public boolean m198248E(DecoderInputBuffer decoderInputBuffer) {
        C4176a.m19070a(!decoderInputBuffer.m19537B());
        C4176a.m19070a(!decoderInputBuffer.m135582r());
        C4176a.m19070a(!decoderInputBuffer.m135584t());
        if (!m198249F(decoderInputBuffer)) {
            return false;
        }
        int i14 = this.f254058n;
        this.f254058n = i14 + 1;
        if (i14 == 0) {
            this.f23227i = decoderInputBuffer.f23227i;
            if (decoderInputBuffer.m135586v()) {
                m135588x(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f23225g;
        if (byteBuffer != null) {
            m19541z(byteBuffer.remaining());
            this.f23225g.put(byteBuffer);
        }
        this.f254057m = decoderInputBuffer.f23227i;
        return true;
    }

    /* renamed from: F */
    public final boolean m198249F(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m198253J()) {
            return true;
        }
        if (this.f254058n >= this.f254059o) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f23225g;
        return byteBuffer2 == null || (byteBuffer = this.f23225g) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* renamed from: G */
    public long m198250G() {
        return this.f23227i;
    }

    /* renamed from: H */
    public long m198251H() {
        return this.f254057m;
    }

    /* renamed from: I */
    public int m198252I() {
        return this.f254058n;
    }

    /* renamed from: J */
    public boolean m198253J() {
        return this.f254058n > 0;
    }

    /* renamed from: K */
    public void m198254K(int i14) {
        C4176a.m19070a(i14 > 0);
        this.f254059o = i14;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, p399l5.AbstractC42989a
    /* renamed from: m */
    public void mo19539m() {
        super.mo19539m();
        this.f254058n = 0;
    }
}
