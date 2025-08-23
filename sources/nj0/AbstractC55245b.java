package nj0;

import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: VCDiffAddressCache.java */
/* renamed from: nj0.b */
/* loaded from: classes17.dex */
public abstract class AbstractC55245b {

    /* renamed from: a */
    public int f218615a;

    /* renamed from: b */
    public final int[] f218616b;

    /* renamed from: c */
    public final int[] f218617c;

    public AbstractC55245b() {
        this((short) 4, (short) 3);
    }

    /* renamed from: b */
    public static int m171871b(int i14, int i15) {
        return i15 - i14;
    }

    /* renamed from: h */
    public static boolean m171873h(short s14) {
        return s14 == 1;
    }

    /* renamed from: k */
    public static boolean m171874k(short s14) {
        return s14 == 0;
    }

    /* renamed from: a */
    public abstract int mo171875a(int i14, short s14, ByteBuffer byteBuffer) throws IOException;

    /* renamed from: c */
    public int m171876c(short s14, int i14) {
        return this.f218616b[s14 - 2] + i14;
    }

    /* renamed from: d */
    public final int m171877d(short s14, short s15) {
        return this.f218617c[((s14 - m171878f()) * 256) + s15];
    }

    /* renamed from: f */
    public short m171878f() {
        return (short) (this.f218616b.length + 2);
    }

    /* renamed from: g */
    public abstract void mo171879g();

    /* renamed from: i */
    public boolean m171880i(short s14) {
        return s14 >= 2 && s14 < m171878f();
    }

    /* renamed from: j */
    public boolean m171881j(short s14) {
        return s14 >= m171878f() && s14 <= m171882l();
    }

    /* renamed from: l */
    public short m171882l() {
        return (byte) ((m171878f() + (this.f218617c.length / 256)) - 1);
    }

    public AbstractC55245b(short s14, short s15) {
        if (s14 > 254 || s14 < 0) {
            throw new IllegalArgumentException("Near cache size " + ((int) s14) + " is invalid");
        }
        if (s15 > 254 || s15 < 0) {
            throw new IllegalArgumentException("Same cache size " + ((int) s15) + " is invalid");
        }
        if (s14 + s15 <= 254) {
            this.f218616b = new int[s14];
            this.f218617c = new int[s15 * 256];
            return;
        }
        throw new IllegalArgumentException("Using near cache size " + ((int) s14) + " and same cache size " + ((int) s15) + " would exceed maximum number of COPY modes (256");
    }

    /* renamed from: e */
    public static int m171872e(int i14) {
        return i14;
    }
}
