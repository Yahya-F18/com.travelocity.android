package nj0;

import com.davidehrmann.vcdiff.util.VarInt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: VCDiffAddressCacheImpl.java */
/* renamed from: nj0.c */
/* loaded from: classes17.dex */
public class C55246c extends AbstractC55245b {
    public C55246c() {
    }

    /* renamed from: n */
    public static void m171883n(int i14, int i15) throws IOException {
        if (i14 >= 0) {
            if (i14 >= i15) {
                throw new IOException(String.format("Decoded address (%d) is beyond location in target file (%d)", Integer.valueOf(i14), Integer.valueOf(i15)));
            }
        } else {
            throw new IOException("Decoded address " + i14 + " is invalid");
        }
    }

    @Override // nj0.AbstractC55245b
    /* renamed from: a */
    public int mo171875a(int i14, short s14, ByteBuffer byteBuffer) throws IOException {
        int iM171876c;
        if (i14 < 0) {
            throw new IllegalStateException("DecodeAddress was passed a negative value for here_address: " + i14);
        }
        if (byteBuffer.remaining() == 0) {
            return -2;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        if (m171881j(s14)) {
            iM171876c = m171877d(s14, (short) (byteBufferDuplicate.get() & 255));
        } else {
            try {
                int iM35491b = VarInt.m35491b(byteBufferDuplicate);
                if (AbstractC55245b.m171874k(s14)) {
                    iM171876c = AbstractC55245b.m171872e(iM35491b);
                } else if (AbstractC55245b.m171873h(s14)) {
                    iM171876c = AbstractC55245b.m171871b(iM35491b, i14);
                } else {
                    if (!m171880i(s14)) {
                        throw new IllegalArgumentException("Invalid mode value (" + ((int) s14) + ") passed to DecodeAddress; maximum mode value = " + ((int) m171882l()));
                    }
                    iM171876c = m171876c(s14, iM35491b);
                }
            } catch (VarInt.VarIntEndOfBufferException unused) {
                return -2;
            } catch (VarInt.VarIntParseException unused2) {
                throw new IOException("Found invalid variable-length integer as encoded address value");
            }
        }
        m171883n(iM171876c, i14);
        m171884m(iM171876c);
        byteBuffer.position(byteBufferDuplicate.position());
        return iM171876c;
    }

    @Override // nj0.AbstractC55245b
    /* renamed from: g */
    public void mo171879g() {
        Arrays.fill(this.f218616b, 0);
        Arrays.fill(this.f218617c, 0);
        this.f218615a = 0;
    }

    /* renamed from: m */
    public void m171884m(int i14) {
        int[] iArr = this.f218616b;
        if (iArr.length > 0) {
            int i15 = this.f218615a;
            iArr[i15] = i14;
            this.f218615a = (i15 + 1) % iArr.length;
        }
        int[] iArr2 = this.f218617c;
        if (iArr2.length > 0) {
            iArr2[i14 % iArr2.length] = i14;
        }
    }

    public C55246c(short s14, short s15) {
        super(s14, s15);
    }
}
