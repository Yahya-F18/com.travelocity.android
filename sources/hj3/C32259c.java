package hj3;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: ByteArrayBuilder.java */
/* renamed from: hj3.c */
/* loaded from: classes9.dex */
public final class C32259c extends OutputStream {

    /* renamed from: i */
    public static final byte[] f121258i = new byte[0];

    /* renamed from: d */
    public final C32257a f121259d;

    /* renamed from: e */
    public final LinkedList<byte[]> f121260e;

    /* renamed from: f */
    public int f121261f;

    /* renamed from: g */
    public byte[] f121262g;

    /* renamed from: h */
    public int f121263h;

    public C32259c() {
        this((C32257a) null);
    }

    /* renamed from: g */
    public static C32259c m95538g(byte[] bArr, int i14) {
        return new C32259c(null, bArr, i14);
    }

    /* renamed from: a */
    public final void m95539a() {
        int length = this.f121261f + this.f121262g.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.f121261f = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this.f121260e.add(this.f121262g);
        this.f121262g = new byte[iMax];
        this.f121263h = 0;
    }

    /* renamed from: b */
    public void m95540b(int i14) {
        if (this.f121263h >= this.f121262g.length) {
            m95539a();
        }
        byte[] bArr = this.f121262g;
        int i15 = this.f121263h;
        this.f121263h = i15 + 1;
        bArr[i15] = (byte) i14;
    }

    /* renamed from: c */
    public void m95541c(int i14) {
        int i15 = this.f121263h;
        int i16 = i15 + 2;
        byte[] bArr = this.f121262g;
        if (i16 >= bArr.length) {
            m95540b(i14 >> 16);
            m95540b(i14 >> 8);
            m95540b(i14);
            return;
        }
        int i17 = i15 + 1;
        this.f121263h = i17;
        bArr[i15] = (byte) (i14 >> 16);
        int i18 = i15 + 2;
        this.f121263h = i18;
        bArr[i17] = (byte) (i14 >> 8);
        this.f121263h = i15 + 3;
        bArr[i18] = (byte) i14;
    }

    /* renamed from: d */
    public void m95542d(int i14) {
        int i15 = this.f121263h;
        int i16 = i15 + 1;
        byte[] bArr = this.f121262g;
        if (i16 >= bArr.length) {
            m95540b(i14 >> 8);
            m95540b(i14);
            return;
        }
        int i17 = i15 + 1;
        this.f121263h = i17;
        bArr[i15] = (byte) (i14 >> 8);
        this.f121263h = i15 + 2;
        bArr[i17] = (byte) i14;
    }

    /* renamed from: e */
    public byte[] m95543e(int i14) {
        this.f121263h = i14;
        return m95550v();
    }

    /* renamed from: f */
    public byte[] m95544f() {
        m95539a();
        return this.f121262g;
    }

    /* renamed from: h */
    public byte[] m95545h() {
        return this.f121262g;
    }

    /* renamed from: l */
    public int m95546l() {
        return this.f121263h;
    }

    /* renamed from: m */
    public void m95547m() {
        this.f121261f = 0;
        this.f121263h = 0;
        if (this.f121260e.isEmpty()) {
            return;
        }
        this.f121260e.clear();
    }

    /* renamed from: r */
    public byte[] m95548r() {
        m95547m();
        return this.f121262g;
    }

    public void release() {
        byte[] bArr;
        m95547m();
        C32257a c32257a = this.f121259d;
        if (c32257a == null || (bArr = this.f121262g) == null) {
            return;
        }
        c32257a.m95535i(2, bArr);
        this.f121262g = null;
    }

    /* renamed from: s */
    public void m95549s(int i14) {
        this.f121263h = i14;
    }

    /* renamed from: v */
    public byte[] m95550v() {
        int i14 = this.f121261f + this.f121263h;
        if (i14 == 0) {
            return f121258i;
        }
        byte[] bArr = new byte[i14];
        Iterator<byte[]> it = this.f121260e.iterator();
        int i15 = 0;
        while (it.hasNext()) {
            byte[] next = it.next();
            int length = next.length;
            System.arraycopy(next, 0, bArr, i15, length);
            i15 += length;
        }
        System.arraycopy(this.f121262g, 0, bArr, i15, this.f121263h);
        int i16 = i15 + this.f121263h;
        if (i16 == i14) {
            if (!this.f121260e.isEmpty()) {
                m95547m();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i14 + ", copied " + i16 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public C32259c(C32257a c32257a) {
        this(c32257a, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i14, int i15) {
        while (true) {
            int iMin = Math.min(this.f121262g.length - this.f121263h, i15);
            if (iMin > 0) {
                System.arraycopy(bArr, i14, this.f121262g, this.f121263h, iMin);
                i14 += iMin;
                this.f121263h += iMin;
                i15 -= iMin;
            }
            if (i15 <= 0) {
                return;
            } else {
                m95539a();
            }
        }
    }

    public C32259c(int i14) {
        this(null, i14);
    }

    public C32259c(C32257a c32257a, int i14) {
        this.f121260e = new LinkedList<>();
        this.f121259d = c32257a;
        this.f121262g = c32257a == null ? new byte[i14 > 131072 ? 131072 : i14] : c32257a.m95527a(2);
    }

    @Override // java.io.OutputStream
    public void write(int i14) {
        m95540b(i14);
    }

    public C32259c(C32257a c32257a, byte[] bArr, int i14) {
        this.f121260e = new LinkedList<>();
        this.f121259d = null;
        this.f121262g = bArr;
        this.f121263h = i14;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
