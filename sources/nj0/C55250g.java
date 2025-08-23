package nj0;

import com.davidehrmann.vcdiff.util.VarInt;
import java.io.IOException;
import java.nio.ByteBuffer;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: VCDiffHeaderParser.java */
/* renamed from: nj0.g */
/* loaded from: classes17.dex */
public class C55250g {

    /* renamed from: f */
    public static final InterfaceC70230a f218648f = C70231b.m219083i(C55250g.class);

    /* renamed from: b */
    public IOException f218650b;

    /* renamed from: d */
    public final ByteBuffer f218652d;

    /* renamed from: e */
    public ByteBuffer f218653e;

    /* renamed from: a */
    public short f218649a = 0;

    /* renamed from: c */
    public Integer f218651c = 0;

    /* compiled from: VCDiffHeaderParser.java */
    /* renamed from: nj0.g$a */
    public static final class a {

        /* renamed from: a */
        public final byte f218654a;

        /* renamed from: b */
        public final int f218655b;

        /* renamed from: c */
        public final int f218656c;

        public a(byte b14, int i14, int i15) {
            this.f218654a = b14;
            this.f218655b = i14;
            this.f218656c = i15;
        }
    }

    /* compiled from: VCDiffHeaderParser.java */
    /* renamed from: nj0.g$b */
    public static final class b {

        /* renamed from: a */
        public final int f218657a;

        /* renamed from: b */
        public final int f218658b;

        /* renamed from: c */
        public final int f218659c;

        /* renamed from: d */
        public final int f218660d;

        public b(int i14, int i15, int i16, int i17) {
            this.f218657a = i14;
            this.f218658b = i15;
            this.f218659c = i16;
            this.f218660d = i17;
        }
    }

    public C55250g(ByteBuffer byteBuffer) {
        this.f218652d = byteBuffer.duplicate();
    }

    /* renamed from: a */
    public Integer m171912a() throws IOException {
        if (this.f218653e != null) {
            IOException iOException = new IOException("Internal error: VCDiffHeaderParser.ParseWindowLengths was called twice for the same delta window");
            this.f218650b = iOException;
            throw iOException;
        }
        Integer numM171919h = m171919h("length of the delta encoding");
        this.f218651c = numM171919h;
        if (numM171919h == null) {
            return null;
        }
        this.f218653e = this.f218652d.duplicate();
        return m171919h("size of the target window");
    }

    /* renamed from: b */
    public short m171913b() {
        return this.f218649a;
    }

    /* renamed from: c */
    public Byte m171914c() throws IOException {
        if (this.f218649a != 0) {
            return null;
        }
        IOException iOException = this.f218650b;
        if (iOException != null) {
            throw iOException;
        }
        if (this.f218652d.hasRemaining()) {
            return Byte.valueOf(this.f218652d.get());
        }
        this.f218649a = (short) -2;
        return null;
    }

    /* renamed from: d */
    public Integer m171915d(String str) throws IOException {
        return m171921j(str);
    }

    /* renamed from: e */
    public boolean m171916e() throws IOException {
        Byte bM171914c = m171914c();
        if (bM171914c == null) {
            return false;
        }
        if ((bM171914c.byteValue() & 7) == 0) {
            return true;
        }
        IOException iOException = new IOException("Secondary compression of delta file sections is not supported");
        this.f218650b = iOException;
        throw iOException;
    }

    /* renamed from: f */
    public Integer m171917f(String str) throws IOException {
        if (this.f218649a != 0) {
            return null;
        }
        IOException iOException = this.f218650b;
        if (iOException != null) {
            throw iOException;
        }
        this.f218652d.mark();
        try {
            return Integer.valueOf(VarInt.m35491b(this.f218652d));
        } catch (VarInt.VarIntEndOfBufferException unused) {
            this.f218652d.reset();
            this.f218649a = (short) -2;
            return null;
        } catch (VarInt.VarIntParseException unused2) {
            this.f218652d.reset();
            IOException iOException2 = new IOException("Expected " + str + "; found invalid variable-length integer");
            this.f218650b = iOException2;
            throw iOException2;
        }
    }

    /* renamed from: g */
    public b m171918g(boolean z14) throws IOException {
        Integer numM171919h = m171919h("length of data for ADDs and RUNs");
        Integer numM171919h2 = m171919h("length of instructions section");
        Integer numM171919h3 = m171919h("length of addresses for COPYs");
        Integer numM171915d = z14 ? m171915d("Adler32 checksum value") : null;
        if (this.f218649a != 0) {
            return null;
        }
        IOException iOException = this.f218650b;
        if (iOException != null) {
            throw iOException;
        }
        if (this.f218653e == null) {
            IOException iOException2 = new IOException("Internal error: VCDiffHeaderParser.parseSectionLengths was called before ParseWindowLengths");
            this.f218650b = iOException2;
            throw iOException2;
        }
        if (this.f218651c.intValue() == (this.f218652d.position() - this.f218653e.position()) + numM171919h.intValue() + numM171919h2.intValue() + numM171919h3.intValue()) {
            return new b(numM171919h.intValue(), numM171919h2.intValue(), numM171919h3.intValue(), numM171915d != null ? numM171915d.intValue() : 0);
        }
        IOException iOException3 = new IOException("The length of the delta encoding does not match the size of the header plus the sizes of the data sections");
        this.f218650b = iOException3;
        throw iOException3;
    }

    /* renamed from: h */
    public Integer m171919h(String str) throws IOException {
        return m171917f(str);
    }

    /* renamed from: i */
    public final a m171920i(long j14, byte b14, String str, String str2) throws IOException {
        Integer numM171919h = m171919h("source segment length");
        if (numM171919h == null) {
            return null;
        }
        if (numM171919h.intValue() > j14) {
            IOException iOException = new IOException(String.format("Source segment length (%d) is larger than %s (%d)", numM171919h, str2, Long.valueOf(j14)));
            this.f218650b = iOException;
            throw iOException;
        }
        Integer numM171919h2 = m171919h("source segment position");
        if (numM171919h2 == null) {
            return null;
        }
        if (numM171919h2.intValue() >= j14 && numM171919h.intValue() > 0) {
            IOException iOException2 = new IOException(String.format("Source segment position (%d) is past %s (%d)", numM171919h2, str, Long.valueOf(j14)));
            this.f218650b = iOException2;
            throw iOException2;
        }
        int iIntValue = numM171919h2.intValue() + numM171919h.intValue();
        if (iIntValue <= j14) {
            return new a(b14, numM171919h.intValue(), numM171919h2.intValue());
        }
        IOException iOException3 = new IOException(String.format("Source segment end position ({}) is past {} ({})", Integer.valueOf(iIntValue), str, Long.valueOf(j14)));
        this.f218650b = iOException3;
        throw iOException3;
    }

    /* renamed from: j */
    public Integer m171921j(String str) throws IOException {
        if (this.f218649a != 0) {
            return null;
        }
        IOException iOException = this.f218650b;
        if (iOException != null) {
            throw iOException;
        }
        try {
            this.f218652d.mark();
            long jM35492c = VarInt.m35492c(this.f218652d);
            if (((-4294967296L) & jM35492c) == 0) {
                return Integer.valueOf((int) jM35492c);
            }
            this.f218652d.reset();
            IOException iOException2 = new IOException(String.format("Value of {} ({}) is too large for unsigned 32-bit integer", str, Long.valueOf(jM35492c)));
            this.f218650b = iOException2;
            throw iOException2;
        } catch (VarInt.VarIntEndOfBufferException unused) {
            this.f218649a = (short) -2;
            this.f218652d.reset();
            return null;
        } catch (VarInt.VarIntParseException unused2) {
            this.f218652d.reset();
            IOException iOException3 = new IOException(String.format("Expected {}; found invalid variable-length integer", str));
            this.f218650b = iOException3;
            throw iOException3;
        }
    }

    /* renamed from: k */
    public a m171922k(int i14, int i15, boolean z14) throws IOException {
        Byte bM171914c = m171914c();
        if (bM171914c == null) {
            return null;
        }
        int iByteValue = bM171914c.byteValue() & 248;
        if (iByteValue != 0) {
            f218648f.mo219074h(String.format("Unrecognized win_indicator flags: 0x%02x", Integer.valueOf(iByteValue)));
        }
        int iByteValue2 = bM171914c.byteValue() & 3;
        if (iByteValue2 == 1) {
            return m171920i(i14, bM171914c.byteValue(), "end of dictionary", "dictionary");
        }
        if (iByteValue2 != 2) {
            if (iByteValue2 != 3) {
                return new a(bM171914c.byteValue(), 0, 0);
            }
            IOException iOException = new IOException("Win_Indicator must not have both VCD_SOURCE and VCD_TARGET set");
            this.f218650b = iOException;
            throw iOException;
        }
        if (z14) {
            return m171920i(i15, bM171914c.byteValue(), "current target position", "target file");
        }
        IOException iOException2 = new IOException("Delta file contains VCD_TARGET flag, which is not allowed by current decoder settings");
        this.f218650b = iOException2;
        throw iOException2;
    }

    /* renamed from: l */
    public ByteBuffer m171923l() {
        return this.f218652d.duplicate().asReadOnlyBuffer();
    }
}
