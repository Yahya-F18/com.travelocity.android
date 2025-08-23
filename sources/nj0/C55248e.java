package nj0;

import com.davidehrmann.vcdiff.util.VarInt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import oj0.C57805a;

/* compiled from: VCDiffCodeTableReader.java */
/* renamed from: nj0.e */
/* loaded from: classes17.dex */
public class C55248e {

    /* renamed from: a */
    public final C55247d f218628a;

    /* renamed from: b */
    public ByteBuffer f218629b;

    /* renamed from: c */
    public int f218630c;

    /* renamed from: d */
    public short f218631d;

    /* renamed from: e */
    public short f218632e;

    public C55248e() {
        this.f218630c = -1;
        this.f218628a = C55247d.f218619l;
    }

    /* renamed from: a */
    public byte m171890a(AtomicInteger atomicInteger, AtomicInteger atomicInteger2) throws IOException {
        byte b14;
        byte b15;
        byte b16;
        ByteBuffer byteBuffer = this.f218629b;
        if (byteBuffer == null) {
            throw new IllegalStateException("Internal error: getNextInstruction() called before init()");
        }
        this.f218630c = byteBuffer.position();
        this.f218632e = this.f218631d;
        while (true) {
            short s14 = this.f218631d;
            if (s14 != 256) {
                this.f218631d = (short) 256;
                C55247d c55247d = this.f218628a;
                int i14 = ((byte) s14) & 255;
                b14 = c55247d.f218622e[i14];
                b15 = c55247d.f218624g[i14];
                b16 = c55247d.f218626i[i14];
                break;
            }
            if (!this.f218629b.hasRemaining()) {
                return (byte) 5;
            }
            byte b17 = this.f218629b.get();
            C55247d c55247d2 = this.f218628a;
            int i15 = b17 & 255;
            if (c55247d2.f218622e[i15] != 0) {
                this.f218631d = b17;
            }
            b14 = c55247d2.f218621d[i15];
            byte b18 = c55247d2.f218623f[i15];
            byte b19 = c55247d2.f218625h[i15];
            if (b14 != 0) {
                b15 = b18;
                b16 = b19;
                break;
            }
        }
        if (b15 == 0) {
            try {
                atomicInteger.set(VarInt.m35491b(this.f218629b));
            } catch (VarInt.VarIntEndOfBufferException unused) {
                m171892c();
                return (byte) 5;
            } catch (VarInt.VarIntParseException unused2) {
                throw new IOException("Instruction size is not a valid variable-length integer");
            }
        } else {
            atomicInteger.set(b15);
        }
        atomicInteger2.set(b16);
        return b14;
    }

    /* renamed from: b */
    public void m171891b(ByteBuffer byteBuffer) {
        this.f218629b = byteBuffer;
        this.f218630c = -1;
        this.f218631d = (short) 256;
        this.f218632e = (short) 256;
    }

    /* renamed from: c */
    public void m171892c() {
        int i14 = this.f218630c;
        if (i14 >= 0) {
            if (i14 > this.f218629b.position()) {
                throw new IllegalStateException("Internal error: last_instruction_start past end of instructions_and_sizes in unGetInstruction");
            }
            this.f218629b.position(this.f218630c);
            if (this.f218631d != 256 && this.f218632e != 256) {
                throw new IllegalStateException("Internal error: two pending instructions in a row in unGetInstruction");
            }
            this.f218631d = this.f218632e;
        }
    }

    /* renamed from: d */
    public void m171893d(ByteBuffer byteBuffer) {
        this.f218629b = byteBuffer;
        this.f218630c = -1;
        this.f218632e = this.f218631d;
    }

    public C55248e(C55247d c55247d, short s14) {
        this.f218630c = -1;
        if (c55247d.m171887c(s14)) {
            this.f218628a = (C55247d) C57805a.m180863b(c55247d, "codeTableData was null");
            return;
        }
        throw new IllegalArgumentException("Invalid code table data.");
    }
}
