package be0;

import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: GifHeaderParser.java */
/* renamed from: be0.d */
/* loaded from: classes17.dex */
public class C6431d {

    /* renamed from: b */
    public ByteBuffer f33497b;

    /* renamed from: c */
    public C6430c f33498c;

    /* renamed from: a */
    public final byte[] f33496a = new byte[256];

    /* renamed from: d */
    public int f33499d = 0;

    /* renamed from: a */
    public void m27966a() {
        this.f33497b = null;
        this.f33498c = null;
    }

    /* renamed from: b */
    public final boolean m27967b() {
        return this.f33498c.f33484b != 0;
    }

    @NonNull
    /* renamed from: c */
    public C6430c m27968c() {
        if (this.f33497b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m27967b()) {
            return this.f33498c;
        }
        m27976k();
        if (!m27967b()) {
            m27973h();
            C6430c c6430c = this.f33498c;
            if (c6430c.f33485c < 0) {
                c6430c.f33484b = 1;
            }
        }
        return this.f33498c;
    }

    /* renamed from: d */
    public final int m27969d() {
        try {
            return this.f33497b.get() & 255;
        } catch (Exception unused) {
            this.f33498c.f33484b = 1;
            return 0;
        }
    }

    /* renamed from: e */
    public final void m27970e() {
        this.f33498c.f33486d.f33472a = m27979n();
        this.f33498c.f33486d.f33473b = m27979n();
        this.f33498c.f33486d.f33474c = m27979n();
        this.f33498c.f33486d.f33475d = m27979n();
        int iM27969d = m27969d();
        boolean z14 = (iM27969d & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM27969d & 7) + 1);
        C6429b c6429b = this.f33498c.f33486d;
        c6429b.f33476e = (iM27969d & 64) != 0;
        if (z14) {
            c6429b.f33482k = m27972g(iPow);
        } else {
            c6429b.f33482k = null;
        }
        this.f33498c.f33486d.f33481j = this.f33497b.position();
        m27983r();
        if (m27967b()) {
            return;
        }
        C6430c c6430c = this.f33498c;
        c6430c.f33485c++;
        c6430c.f33487e.add(c6430c.f33486d);
    }

    /* renamed from: f */
    public final void m27971f() {
        int iM27969d = m27969d();
        this.f33499d = iM27969d;
        if (iM27969d <= 0) {
            return;
        }
        int i14 = 0;
        int i15 = 0;
        while (true) {
            try {
                i15 = this.f33499d;
                if (i14 >= i15) {
                    return;
                }
                i15 -= i14;
                this.f33497b.get(this.f33496a, i14, i15);
                i14 += i15;
            } catch (Exception e14) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i14 + " count: " + i15 + " blockSize: " + this.f33499d, e14);
                }
                this.f33498c.f33484b = 1;
                return;
            }
        }
    }

    /* renamed from: g */
    public final int[] m27972g(int i14) {
        byte[] bArr = new byte[i14 * 3];
        int[] iArr = null;
        try {
            this.f33497b.get(bArr);
            iArr = new int[256];
            int i15 = 0;
            int i16 = 0;
            while (i15 < i14) {
                int i17 = bArr[i16] & 255;
                int i18 = i16 + 2;
                int i19 = bArr[i16 + 1] & 255;
                i16 += 3;
                int i24 = i15 + 1;
                iArr[i15] = (i19 << 8) | (i17 << 16) | DefaultPolylineConfiguration.color | (bArr[i18] & 255);
                i15 = i24;
            }
            return iArr;
        } catch (BufferUnderflowException e14) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e14);
            }
            this.f33498c.f33484b = 1;
            return iArr;
        }
    }

    /* renamed from: h */
    public final void m27973h() {
        m27974i(Integer.MAX_VALUE);
    }

    /* renamed from: i */
    public final void m27974i(int i14) {
        boolean z14 = false;
        while (!z14 && !m27967b() && this.f33498c.f33485c <= i14) {
            int iM27969d = m27969d();
            if (iM27969d == 33) {
                int iM27969d2 = m27969d();
                if (iM27969d2 == 1) {
                    m27982q();
                } else if (iM27969d2 == 249) {
                    this.f33498c.f33486d = new C6429b();
                    m27975j();
                } else if (iM27969d2 == 254) {
                    m27982q();
                } else if (iM27969d2 != 255) {
                    m27982q();
                } else {
                    m27971f();
                    StringBuilder sb4 = new StringBuilder();
                    for (int i15 = 0; i15 < 11; i15++) {
                        sb4.append((char) this.f33496a[i15]);
                    }
                    if (sb4.toString().equals("NETSCAPE2.0")) {
                        m27978m();
                    } else {
                        m27982q();
                    }
                }
            } else if (iM27969d == 44) {
                C6430c c6430c = this.f33498c;
                if (c6430c.f33486d == null) {
                    c6430c.f33486d = new C6429b();
                }
                m27970e();
            } else if (iM27969d != 59) {
                this.f33498c.f33484b = 1;
            } else {
                z14 = true;
            }
        }
    }

    /* renamed from: j */
    public final void m27975j() {
        m27969d();
        int iM27969d = m27969d();
        C6429b c6429b = this.f33498c.f33486d;
        int i14 = (iM27969d & 28) >> 2;
        c6429b.f33478g = i14;
        if (i14 == 0) {
            c6429b.f33478g = 1;
        }
        c6429b.f33477f = (iM27969d & 1) != 0;
        int iM27979n = m27979n();
        if (iM27979n < 2) {
            iM27979n = 10;
        }
        C6429b c6429b2 = this.f33498c.f33486d;
        c6429b2.f33480i = iM27979n * 10;
        c6429b2.f33479h = m27969d();
        m27969d();
    }

    /* renamed from: k */
    public final void m27976k() {
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < 6; i14++) {
            sb4.append((char) m27969d());
        }
        if (!sb4.toString().startsWith("GIF")) {
            this.f33498c.f33484b = 1;
            return;
        }
        m27977l();
        if (!this.f33498c.f33490h || m27967b()) {
            return;
        }
        C6430c c6430c = this.f33498c;
        c6430c.f33483a = m27972g(c6430c.f33491i);
        C6430c c6430c2 = this.f33498c;
        c6430c2.f33494l = c6430c2.f33483a[c6430c2.f33492j];
    }

    /* renamed from: l */
    public final void m27977l() {
        this.f33498c.f33488f = m27979n();
        this.f33498c.f33489g = m27979n();
        int iM27969d = m27969d();
        C6430c c6430c = this.f33498c;
        c6430c.f33490h = (iM27969d & 128) != 0;
        c6430c.f33491i = (int) Math.pow(2.0d, (iM27969d & 7) + 1);
        this.f33498c.f33492j = m27969d();
        this.f33498c.f33493k = m27969d();
    }

    /* renamed from: m */
    public final void m27978m() {
        do {
            m27971f();
            byte[] bArr = this.f33496a;
            if (bArr[0] == 1) {
                this.f33498c.f33495m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f33499d <= 0) {
                return;
            }
        } while (!m27967b());
    }

    /* renamed from: n */
    public final int m27979n() {
        return this.f33497b.getShort();
    }

    /* renamed from: o */
    public final void m27980o() {
        this.f33497b = null;
        Arrays.fill(this.f33496a, (byte) 0);
        this.f33498c = new C6430c();
        this.f33499d = 0;
    }

    /* renamed from: p */
    public C6431d m27981p(@NonNull ByteBuffer byteBuffer) {
        m27980o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f33497b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f33497b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: q */
    public final void m27982q() {
        int iM27969d;
        do {
            iM27969d = m27969d();
            this.f33497b.position(Math.min(this.f33497b.position() + iM27969d, this.f33497b.limit()));
        } while (iM27969d > 0);
    }

    /* renamed from: r */
    public final void m27983r() {
        m27969d();
        m27982q();
    }
}
