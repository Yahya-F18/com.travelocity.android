package com.salesforce.marketingcloud.util;

import android.annotation.SuppressLint;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import okio.Segment;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.util.i */
/* loaded from: classes11.dex */
public class C20353i implements Closeable {

    /* renamed from: f */
    private static final byte f69688f = 13;

    /* renamed from: g */
    private static final byte f69689g = 10;

    /* renamed from: a */
    private final InputStream f69690a;

    /* renamed from: b */
    final Charset f69691b;

    /* renamed from: c */
    private byte[] f69692c;

    /* renamed from: d */
    private int f69693d;

    /* renamed from: e */
    private int f69694e;

    /* renamed from: com.salesforce.marketingcloud.util.i$a */
    public class a extends ByteArrayOutputStream {
        public a(int i14) {
            super(i14);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i14 = ((ByteArrayOutputStream) this).count;
            if (i14 > 0) {
                int i15 = i14 - 1;
                if (((ByteArrayOutputStream) this).buf[i15] == 13) {
                    i14 = i15;
                }
            }
            return new String(((ByteArrayOutputStream) this).buf, 0, i14, C20353i.this.f69691b);
        }
    }

    public C20353i(InputStream inputStream) {
        this(inputStream, Segment.SIZE);
    }

    /* renamed from: a */
    private void m59064a() throws IOException {
        InputStream inputStream = this.f69690a;
        byte[] bArr = this.f69692c;
        int i14 = inputStream.read(bArr, 0, bArr.length);
        if (i14 == -1) {
            throw new EOFException();
        }
        this.f69693d = 0;
        this.f69694e = i14;
    }

    /* renamed from: b */
    public boolean m59065b() {
        return this.f69694e == -1;
    }

    /* renamed from: c */
    public int m59066c() throws IOException {
        String strM59067d = m59067d();
        try {
            return Integer.parseInt(strM59067d);
        } catch (NumberFormatException unused) {
            throw new IOException("expected an int but was \"" + strM59067d + "\"");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f69690a) {
            try {
                if (this.f69692c != null) {
                    this.f69692c = null;
                    this.f69690a.close();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m59067d() throws java.io.IOException {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.f69690a
            monitor-enter(r0)
            byte[] r1 = r7.f69692c     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L7f
            int r1 = r7.f69693d     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f69694e     // Catch: java.lang.Throwable -> L11
            if (r1 < r2) goto L14
            r7.m59064a()     // Catch: java.lang.Throwable -> L11
            goto L14
        L11:
            r7 = move-exception
            goto L87
        L14:
            int r1 = r7.f69693d     // Catch: java.lang.Throwable -> L11
        L16:
            int r2 = r7.f69694e     // Catch: java.lang.Throwable -> L11
            r3 = 10
            if (r1 == r2) goto L41
            byte[] r2 = r7.f69692c     // Catch: java.lang.Throwable -> L11
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L11
            if (r4 != r3) goto L3e
            int r3 = r7.f69693d     // Catch: java.lang.Throwable -> L11
            if (r1 == r3) goto L2f
            int r4 = r1 + (-1)
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L11
            r6 = 13
            if (r5 != r6) goto L2f
            goto L30
        L2f:
            r4 = r1
        L30:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L11
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r7.f69691b     // Catch: java.lang.Throwable -> L11
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L11
            int r1 = r1 + 1
            r7.f69693d = r1     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r5
        L3e:
            int r1 = r1 + 1
            goto L16
        L41:
            com.salesforce.marketingcloud.util.i$a r1 = new com.salesforce.marketingcloud.util.i$a     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f69694e     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f69693d     // Catch: java.lang.Throwable -> L11
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
        L4d:
            byte[] r2 = r7.f69692c     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f69693d     // Catch: java.lang.Throwable -> L11
            int r5 = r7.f69694e     // Catch: java.lang.Throwable -> L11
            int r5 = r5 - r4
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L11
            r2 = -1
            r7.f69694e = r2     // Catch: java.lang.Throwable -> L11
            r7.m59064a()     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f69693d     // Catch: java.lang.Throwable -> L11
        L5f:
            int r4 = r7.f69694e     // Catch: java.lang.Throwable -> L11
            if (r2 == r4) goto L4d
            byte[] r4 = r7.f69692c     // Catch: java.lang.Throwable -> L11
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L11
            if (r5 != r3) goto L7c
            int r3 = r7.f69693d     // Catch: java.lang.Throwable -> L11
            if (r2 == r3) goto L72
            int r5 = r2 - r3
            r1.write(r4, r3, r5)     // Catch: java.lang.Throwable -> L11
        L72:
            int r2 = r2 + 1
            r7.f69693d = r2     // Catch: java.lang.Throwable -> L11
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r7
        L7c:
            int r2 = r2 + 1
            goto L5f
        L7f:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L11
            java.lang.String r1 = "LineReader is closed"
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L11
            throw r7     // Catch: java.lang.Throwable -> L11
        L87:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.util.C20353i.m59067d():java.lang.String");
    }

    public C20353i(InputStream inputStream, int i14) {
        this(inputStream, i14, C20349e.f69682a);
    }

    public C20353i(InputStream inputStream, int i14, Charset charset) {
        if (inputStream == null) {
            throw new NullPointerException("in == null");
        }
        if (charset == null) {
            throw new NullPointerException("charset == null");
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C20349e.f69682a) && !charset.equals(C20349e.f69684c) && !charset.equals(C20349e.f69683b)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f69690a = inputStream;
        this.f69691b = charset;
        this.f69692c = new byte[i14];
    }

    public C20353i(InputStream inputStream, Charset charset) {
        this(inputStream, Segment.SIZE, charset);
    }
}
