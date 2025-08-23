package nj0;

import com.davidehrmann.vcdiff.util.VarInt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Adler32;
import nj0.C55250g;
import nj0.C55251h;
import oj0.C57805a;
import oj0.C57806b;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: VCDiffDeltaFileWindow.java */
/* renamed from: nj0.f */
/* loaded from: classes17.dex */
public class C55249f {

    /* renamed from: o */
    public static final InterfaceC70230a f218633o = C70231b.m219083i(C55249f.class);

    /* renamed from: a */
    public final C55251h f218634a;

    /* renamed from: b */
    public boolean f218635b;

    /* renamed from: c */
    public ByteBuffer f218636c;

    /* renamed from: e */
    public ByteBuffer f218638e;

    /* renamed from: f */
    public ByteBuffer f218639f;

    /* renamed from: g */
    public ByteBuffer f218640g;

    /* renamed from: h */
    public int f218641h;

    /* renamed from: i */
    public Integer f218642i;

    /* renamed from: j */
    public int f218643j;

    /* renamed from: k */
    public boolean f218644k;

    /* renamed from: d */
    public final AtomicInteger f218637d = new AtomicInteger(0);

    /* renamed from: l */
    public final AtomicInteger f218645l = new AtomicInteger(0);

    /* renamed from: m */
    public final Adler32 f218646m = new C57806b();

    /* renamed from: n */
    public C55248e f218647n = new C55248e();

    public C55249f(C55251h c55251h) {
        this.f218634a = (C55251h) C57805a.m180863b(c55251h, "parent was null");
        m171896c();
    }

    /* renamed from: a */
    public int m171894a(ByteBuffer byteBuffer) throws IOException {
        if (this.f218635b) {
            if (!m171902i()) {
                throw new IOException("Internal error: Resumed decoding of a delta file window when interleaved format is not being used");
            }
            m171910q(byteBuffer);
            this.f218647n.m171893d(this.f218638e);
        } else {
            if (m171904k(byteBuffer) == -2) {
                return -2;
            }
            this.f218634a.m171929j().mo171879g();
        }
        if (m171899f(byteBuffer) != -2) {
            m171896c();
            return 0;
        }
        if (m171903j()) {
            return -2;
        }
        throw new IOException("End of data reached while decoding VCDIFF delta file");
    }

    /* renamed from: b */
    public boolean m171895b() {
        return this.f218635b;
    }

    /* renamed from: c */
    public void m171896c() {
        this.f218635b = false;
        C55251h c55251h = this.f218634a;
        this.f218643j = c55251h != null ? c55251h.m171935p().size() : 0;
        this.f218642i = 0;
        this.f218636c = null;
        this.f218637d.set(0);
        this.f218638e = null;
        this.f218639f = null;
        this.f218640g = null;
        this.f218641h = 0;
        this.f218644k = false;
        this.f218645l.set(0);
    }

    /* renamed from: d */
    public final void m171897d(ByteBuffer byteBuffer, int i14) throws IOException {
        while (true) {
            int i15 = i14 - 1;
            if (i14 <= 0) {
                return;
            }
            this.f218634a.m171935p().write(byteBuffer.get());
            i14 = i15;
        }
    }

    /* renamed from: e */
    public final int m171898e(int i14) throws IOException {
        if (i14 > this.f218639f.remaining()) {
            return -2;
        }
        m171897d(this.f218639f, i14);
        return 0;
    }

    /* renamed from: f */
    public final int m171899f(ByteBuffer byteBuffer) throws IOException {
        int iM171898e;
        m171902i();
        while (m171908o() < this.f218642i.intValue()) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            AtomicInteger atomicInteger2 = new AtomicInteger(0);
            byte bM171890a = this.f218647n.m171890a(atomicInteger, atomicInteger2);
            if (bM171890a == 5) {
                m171909p(byteBuffer);
                return -2;
            }
            int i14 = atomicInteger.get();
            if (i14 > this.f218642i.intValue() || m171908o() + i14 > this.f218642i.intValue()) {
                throw new IOException(String.format("%s with size %d plus existing %d bytes of target data exceeds length of target window (%d bytes)", C55247d.m171885a(bM171890a), Integer.valueOf(i14), Integer.valueOf(m171908o()), this.f218642i));
            }
            if (bM171890a == 1) {
                iM171898e = m171898e(i14);
            } else if (bM171890a == 2) {
                iM171898e = m171901h(i14);
            } else {
                if (bM171890a != 3) {
                    throw new IOException("Unexpected instruction type " + ((int) bM171890a) + " in opcode stream");
                }
                iM171898e = m171900g(i14, (short) atomicInteger2.get());
            }
            if (iM171898e == -2) {
                this.f218647n.m171892c();
                m171909p(byteBuffer);
                return -2;
            }
        }
        if (m171908o() != this.f218642i.intValue()) {
            throw new IOException(String.format("Decoded target window size (%d bytes) does not match expected size (%d bytes)", Integer.valueOf(m171908o()), this.f218642i));
        }
        if (this.f218644k) {
            this.f218646m.update(this.f218634a.m171935p().m171946a(), this.f218643j, this.f218642i.intValue());
            int value = (int) this.f218646m.getValue();
            this.f218646m.reset();
            if (value != this.f218645l.get()) {
                throw new IOException("Target data does not match checksum; this could mean that the wrong dictionary was used");
            }
        }
        if (this.f218638e.hasRemaining()) {
            throw new IOException("Excess instructions and sizes left over after decoding target window");
        }
        if (m171902i()) {
            m171909p(byteBuffer);
        } else {
            if (this.f218639f.hasRemaining()) {
                throw new IOException("Excess ADD/RUN data left over after decoding target window");
            }
            if (this.f218640g.hasRemaining()) {
                throw new IOException("Excess COPY addresses left over after decoding target window");
            }
            byteBuffer.position(byteBuffer.position() + this.f218638e.limit() + this.f218639f.limit() + this.f218640g.limit());
        }
        return 0;
    }

    /* renamed from: g */
    public final int m171900g(int i14, short s14) throws IOException {
        int iM171908o = m171908o();
        int i15 = this.f218637d.get() + iM171908o;
        try {
            int iMo171875a = this.f218634a.m171929j().mo171875a(i15, s14, this.f218640g);
            if (iMo171875a == -2) {
                return -2;
            }
            if (iMo171875a < 0 || iMo171875a > i15) {
                throw new IllegalStateException(String.format("Internal error: unexpected address %d returned from DecodeAddress, with here_address = %d", Integer.valueOf(iMo171875a), Integer.valueOf(i15)));
            }
            if (iMo171875a + i14 <= this.f218637d.get()) {
                m171897d((ByteBuffer) this.f218636c.slice().position(iMo171875a), i14);
                return 0;
            }
            if (iMo171875a < this.f218637d.get()) {
                int i16 = this.f218637d.get() - iMo171875a;
                m171897d((ByteBuffer) this.f218636c.slice().position(iMo171875a), i16);
                iM171908o += i16;
                iMo171875a += i16;
                i14 -= i16;
            }
            int i17 = iMo171875a - this.f218637d.get();
            ByteBuffer byteBufferM171947b = this.f218634a.m171935p().m171947b();
            byteBufferM171947b.position(this.f218643j);
            while (true) {
                int i18 = iM171908o - i17;
                if (i14 <= i18) {
                    m171897d((ByteBuffer) byteBufferM171947b.slice().position(i17), i14);
                    return 0;
                }
                m171897d((ByteBuffer) byteBufferM171947b.slice().position(i17), i18);
                iM171908o += i18;
                i17 += i18;
                i14 -= i18;
                byteBufferM171947b = this.f218634a.m171935p().m171947b();
                byteBufferM171947b.position(this.f218643j);
            }
        } catch (IOException e14) {
            new IOException("Unable to decode address for COPY").initCause(e14);
            throw e14;
        }
    }

    /* renamed from: h */
    public final int m171901h(int i14) throws IOException {
        if (!this.f218639f.hasRemaining()) {
            return -2;
        }
        m171905l(this.f218639f.get(), i14);
        return 0;
    }

    /* renamed from: i */
    public final boolean m171902i() {
        ByteBuffer byteBuffer = this.f218640g;
        ByteBuffer byteBuffer2 = this.f218638e;
        return byteBuffer == byteBuffer2 && this.f218639f == byteBuffer2;
    }

    /* renamed from: j */
    public boolean m171903j() {
        return m171902i() && this.f218641h > 0;
    }

    /* renamed from: k */
    public final int m171904k(ByteBuffer byteBuffer) throws IOException {
        C55251h.a aVarM171935p = this.f218634a.m171935p();
        C55250g c55250g = new C55250g(byteBuffer.slice());
        C55250g.a aVarM171922k = c55250g.m171922k(this.f218634a.m171936q().limit(), aVarM171935p.size(), this.f218634a.m171932m());
        if (aVarM171922k == null) {
            return c55250g.m171913b();
        }
        this.f218637d.set(aVarM171922k.f218655b);
        this.f218644k = this.f218634a.m171930k() && (aVarM171922k.f218654a & 4) != 0;
        Integer numM171912a = c55250g.m171912a();
        this.f218642i = numM171912a;
        if (numM171912a == null) {
            return c55250g.m171913b();
        }
        this.f218634a.m171925B(numM171912a.intValue());
        c55250g.m171916e();
        int iM171907n = m171907n(c55250g);
        if (iM171907n != 0) {
            return iM171907n;
        }
        byte b14 = aVarM171922k.f218654a;
        if ((b14 & 1) != 0) {
            ByteBuffer byteBuffer2 = (ByteBuffer) this.f218634a.m171936q().duplicate().rewind();
            this.f218636c = byteBuffer2;
            byteBuffer2.position(aVarM171922k.f218656c);
        } else if ((b14 & 2) != 0) {
            ByteBuffer byteBufferM171947b = aVarM171935p.m171947b();
            this.f218636c = byteBufferM171947b;
            byteBufferM171947b.position(aVarM171922k.f218656c);
        }
        this.f218635b = true;
        byteBuffer.position(byteBuffer.position() + c55250g.m171923l().position());
        this.f218634a.m171928i(this.f218642i.intValue());
        return 0;
    }

    /* renamed from: l */
    public final void m171905l(byte b14, int i14) throws IOException {
        for (int i15 = 0; i15 < i14; i15++) {
            this.f218634a.m171935p().write(b14);
        }
    }

    /* renamed from: m */
    public void m171906m(int i14) {
        this.f218643j = i14;
    }

    /* renamed from: n */
    public final int m171907n(C55250g c55250g) throws IOException {
        C55250g.b bVarM171918g = c55250g.m171918g(this.f218644k);
        if (bVarM171918g == null) {
            return c55250g.m171913b();
        }
        int iM35490a = VarInt.m35490a(this.f218642i.intValue()) + 1 + VarInt.m35490a(bVarM171918g.f218657a) + VarInt.m35490a(bVarM171918g.f218659c) + VarInt.m35490a(bVarM171918g.f218658b) + bVarM171918g.f218657a + bVarM171918g.f218659c + bVarM171918g.f218658b;
        if (this.f218644k) {
            this.f218645l.set(bVarM171918g.f218660d);
            iM35490a += VarInt.m35490a(bVarM171918g.f218660d);
        }
        if (this.f218634a.m171931l() && bVarM171918g.f218657a == 0 && bVarM171918g.f218659c == 0) {
            this.f218641h = bVarM171918g.f218658b;
            m171910q(c55250g.m171923l());
        } else {
            if (c55250g.m171923l().remaining() < bVarM171918g.f218657a + bVarM171918g.f218658b + bVarM171918g.f218659c) {
                return -2;
            }
            ByteBuffer byteBufferSlice = c55250g.m171923l().slice();
            this.f218639f = byteBufferSlice;
            byteBufferSlice.position(bVarM171918g.f218657a);
            ByteBuffer byteBufferSlice2 = this.f218639f.slice();
            this.f218638e = byteBufferSlice2;
            byteBufferSlice2.position(bVarM171918g.f218658b);
            ByteBuffer byteBufferSlice3 = this.f218638e.slice();
            this.f218640g = byteBufferSlice3;
            byteBufferSlice3.position(bVarM171918g.f218659c);
            this.f218639f.flip();
            this.f218638e.flip();
            this.f218640g.flip();
            if (c55250g.f218651c.intValue() != iM35490a) {
                throw new IOException("The end of the instructions section does not match the end of the delta window");
            }
        }
        this.f218647n.m171891b(this.f218638e);
        return 0;
    }

    /* renamed from: o */
    public final int m171908o() {
        return this.f218634a.m171935p().size() - this.f218643j;
    }

    /* renamed from: p */
    public final void m171909p(ByteBuffer byteBuffer) {
        if (m171902i()) {
            int iPosition = this.f218638e.position();
            this.f218641h -= iPosition;
            byteBuffer.position(byteBuffer.position() + iPosition);
        }
    }

    /* renamed from: q */
    public final void m171910q(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.f218638e = byteBufferSlice;
        int iRemaining = byteBufferSlice.remaining();
        int i14 = this.f218641h;
        if (iRemaining > i14) {
            this.f218638e.limit(i14);
        }
        ByteBuffer byteBuffer2 = this.f218638e;
        this.f218639f = byteBuffer2;
        this.f218640g = byteBuffer2;
    }

    /* renamed from: r */
    public void m171911r(C55247d c55247d, short s14) {
        this.f218647n = new C55248e(c55247d, s14);
    }
}
