package com.android.volley.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: PoolingByteArrayOutputStream.java */
/* renamed from: com.android.volley.toolbox.m */
/* loaded from: classes12.dex */
public class C8665m extends ByteArrayOutputStream {

    /* renamed from: d */
    public final C8655c f43797d;

    public C8665m(C8655c c8655c, int i14) {
        this.f43797d = c8655c;
        ((ByteArrayOutputStream) this).buf = c8655c.m34934a(Math.max(i14, 256));
    }

    /* renamed from: a */
    public final void m34995a(int i14) {
        int i15 = ((ByteArrayOutputStream) this).count;
        if (i15 + i14 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        byte[] bArrM34934a = this.f43797d.m34934a((i15 + i14) * 2);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrM34934a, 0, ((ByteArrayOutputStream) this).count);
        this.f43797d.m34935b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrM34934a;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f43797d.m34935b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public void finalize() {
        this.f43797d.m34935b(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i14, int i15) {
        m34995a(i15);
        super.write(bArr, i14, i15);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i14) {
        m34995a(1);
        super.write(i14);
    }
}
