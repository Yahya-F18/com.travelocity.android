package androidx.media3.decoder;

import androidx.media3.common.C4165a;
import java.nio.ByteBuffer;
import p200e5.C24024u;
import p399l5.AbstractC42989a;
import p399l5.C42991c;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends AbstractC42989a {

    /* renamed from: e */
    public C4165a f23223e;

    /* renamed from: f */
    public final C42991c f23224f;

    /* renamed from: g */
    public ByteBuffer f23225g;

    /* renamed from: h */
    public boolean f23226h;

    /* renamed from: i */
    public long f23227i;

    /* renamed from: j */
    public ByteBuffer f23228j;

    /* renamed from: k */
    public final int f23229k;

    /* renamed from: l */
    public final int f23230l;

    public static final class InsufficientCapacityException extends IllegalStateException {

        /* renamed from: d */
        public final int f23231d;

        /* renamed from: e */
        public final int f23232e;

        public InsufficientCapacityException(int i14, int i15) {
            super("Buffer too small (" + i14 + " < " + i15 + ")");
            this.f23231d = i14;
            this.f23232e = i15;
        }
    }

    static {
        C24024u.m70747a("media3.decoder");
    }

    public DecoderInputBuffer(int i14) {
        this(i14, 0);
    }

    /* renamed from: C */
    public static DecoderInputBuffer m19535C() {
        return new DecoderInputBuffer(0);
    }

    /* renamed from: A */
    public final void m19536A() {
        ByteBuffer byteBuffer = this.f23225g;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f23228j;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* renamed from: B */
    public final boolean m19537B() {
        return m135581q(1073741824);
    }

    /* renamed from: D */
    public void m19538D(int i14) {
        ByteBuffer byteBuffer = this.f23228j;
        if (byteBuffer == null || byteBuffer.capacity() < i14) {
            this.f23228j = ByteBuffer.allocate(i14);
        } else {
            this.f23228j.clear();
        }
    }

    @Override // p399l5.AbstractC42989a
    /* renamed from: m */
    public void mo19539m() {
        super.mo19539m();
        ByteBuffer byteBuffer = this.f23225g;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f23228j;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f23226h = false;
    }

    /* renamed from: y */
    public final ByteBuffer m19540y(int i14) {
        int i15 = this.f23229k;
        if (i15 == 1) {
            return ByteBuffer.allocate(i14);
        }
        if (i15 == 2) {
            return ByteBuffer.allocateDirect(i14);
        }
        ByteBuffer byteBuffer = this.f23225g;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i14);
    }

    /* renamed from: z */
    public void m19541z(int i14) {
        int i15 = i14 + this.f23230l;
        ByteBuffer byteBuffer = this.f23225g;
        if (byteBuffer == null) {
            this.f23225g = m19540y(i15);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i16 = i15 + iPosition;
        if (iCapacity >= i16) {
            this.f23225g = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM19540y = m19540y(i16);
        byteBufferM19540y.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM19540y.put(byteBuffer);
        }
        this.f23225g = byteBufferM19540y;
    }

    public DecoderInputBuffer(int i14, int i15) {
        this.f23224f = new C42991c();
        this.f23229k = i14;
        this.f23230l = i15;
    }
}
