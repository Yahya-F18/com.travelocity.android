package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* compiled from: IterableByteBufferInputStream.java */
/* renamed from: com.google.protobuf.b0 */
/* loaded from: classes11.dex */
public class C19462b0 extends InputStream {

    /* renamed from: d */
    public Iterator<ByteBuffer> f64348d;

    /* renamed from: e */
    public ByteBuffer f64349e;

    /* renamed from: f */
    public int f64350f = 0;

    /* renamed from: g */
    public int f64351g;

    /* renamed from: h */
    public int f64352h;

    /* renamed from: i */
    public boolean f64353i;

    /* renamed from: j */
    public byte[] f64354j;

    /* renamed from: k */
    public int f64355k;

    /* renamed from: l */
    public long f64356l;

    public C19462b0(Iterable<ByteBuffer> iterable) {
        this.f64348d = iterable.iterator();
        for (ByteBuffer byteBuffer : iterable) {
            this.f64350f++;
        }
        this.f64351g = -1;
        if (m54171a()) {
            return;
        }
        this.f64349e = C19531z.f64757e;
        this.f64351g = 0;
        this.f64352h = 0;
        this.f64356l = 0L;
    }

    /* renamed from: a */
    public final boolean m54171a() {
        this.f64351g++;
        if (!this.f64348d.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f64348d.next();
        this.f64349e = next;
        this.f64352h = next.position();
        if (this.f64349e.hasArray()) {
            this.f64353i = true;
            this.f64354j = this.f64349e.array();
            this.f64355k = this.f64349e.arrayOffset();
        } else {
            this.f64353i = false;
            this.f64356l = C19517t1.m54840k(this.f64349e);
            this.f64354j = null;
        }
        return true;
    }

    /* renamed from: b */
    public final void m54172b(int i14) {
        int i15 = this.f64352h + i14;
        this.f64352h = i15;
        if (i15 == this.f64349e.limit()) {
            m54171a();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f64351g == this.f64350f) {
            return -1;
        }
        if (this.f64353i) {
            int i14 = this.f64354j[this.f64352h + this.f64355k] & 255;
            m54172b(1);
            return i14;
        }
        int iM54852w = C19517t1.m54852w(this.f64352h + this.f64356l) & 255;
        m54172b(1);
        return iM54852w;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (this.f64351g == this.f64350f) {
            return -1;
        }
        int iLimit = this.f64349e.limit();
        int i16 = this.f64352h;
        int i17 = iLimit - i16;
        if (i15 > i17) {
            i15 = i17;
        }
        if (this.f64353i) {
            System.arraycopy(this.f64354j, i16 + this.f64355k, bArr, i14, i15);
            m54172b(i15);
            return i15;
        }
        int iPosition = this.f64349e.position();
        C19465c0.m54178b(this.f64349e, this.f64352h);
        this.f64349e.get(bArr, i14, i15);
        C19465c0.m54178b(this.f64349e, iPosition);
        m54172b(i15);
        return i15;
    }
}
