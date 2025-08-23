package ae0;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import okio.Segment;

/* compiled from: StrictLineReader.java */
/* renamed from: ae0.b */
/* loaded from: classes17.dex */
public class C0676b implements Closeable {

    /* renamed from: d */
    public final InputStream f3266d;

    /* renamed from: e */
    public final Charset f3267e;

    /* renamed from: f */
    public byte[] f3268f;

    /* renamed from: g */
    public int f3269g;

    /* renamed from: h */
    public int f3270h;

    /* compiled from: StrictLineReader.java */
    /* renamed from: ae0.b$a */
    public class a extends ByteArrayOutputStream {
        public a(int i14) {
            super(i14);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i14 = ((ByteArrayOutputStream) this).count;
            if (i14 > 0 && ((ByteArrayOutputStream) this).buf[i14 - 1] == 13) {
                i14--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i14, C0676b.this.f3267e.name());
            } catch (UnsupportedEncodingException e14) {
                throw new AssertionError(e14);
            }
        }
    }

    public C0676b(InputStream inputStream, Charset charset) {
        this(inputStream, Segment.SIZE, charset);
    }

    /* renamed from: b */
    public final void m2159b() throws IOException {
        InputStream inputStream = this.f3266d;
        byte[] bArr = this.f3268f;
        int i14 = inputStream.read(bArr, 0, bArr.length);
        if (i14 == -1) {
            throw new EOFException();
        }
        this.f3269g = 0;
        this.f3270h = i14;
    }

    /* renamed from: c */
    public boolean m2160c() {
        return this.f3270h == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f3266d) {
            try {
                if (this.f3268f != null) {
                    this.f3268f = null;
                    this.f3266d.close();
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
    public java.lang.String m2161d() throws java.io.IOException {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.f3266d
            monitor-enter(r0)
            byte[] r1 = r7.f3268f     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L83
            int r1 = r7.f3269g     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f3270h     // Catch: java.lang.Throwable -> L11
            if (r1 < r2) goto L14
            r7.m2159b()     // Catch: java.lang.Throwable -> L11
            goto L14
        L11:
            r7 = move-exception
            goto L8b
        L14:
            int r1 = r7.f3269g     // Catch: java.lang.Throwable -> L11
        L16:
            int r2 = r7.f3270h     // Catch: java.lang.Throwable -> L11
            r3 = 10
            if (r1 == r2) goto L45
            byte[] r2 = r7.f3268f     // Catch: java.lang.Throwable -> L11
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L11
            if (r4 != r3) goto L42
            int r3 = r7.f3269g     // Catch: java.lang.Throwable -> L11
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
            java.nio.charset.Charset r6 = r7.f3267e     // Catch: java.lang.Throwable -> L11
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L11
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L11
            int r1 = r1 + 1
            r7.f3269g = r1     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r5
        L42:
            int r1 = r1 + 1
            goto L16
        L45:
            ae0.b$a r1 = new ae0.b$a     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f3270h     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f3269g     // Catch: java.lang.Throwable -> L11
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L11
        L51:
            byte[] r2 = r7.f3268f     // Catch: java.lang.Throwable -> L11
            int r4 = r7.f3269g     // Catch: java.lang.Throwable -> L11
            int r5 = r7.f3270h     // Catch: java.lang.Throwable -> L11
            int r5 = r5 - r4
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L11
            r2 = -1
            r7.f3270h = r2     // Catch: java.lang.Throwable -> L11
            r7.m2159b()     // Catch: java.lang.Throwable -> L11
            int r2 = r7.f3269g     // Catch: java.lang.Throwable -> L11
        L63:
            int r4 = r7.f3270h     // Catch: java.lang.Throwable -> L11
            if (r2 == r4) goto L51
            byte[] r4 = r7.f3268f     // Catch: java.lang.Throwable -> L11
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L11
            if (r5 != r3) goto L80
            int r3 = r7.f3269g     // Catch: java.lang.Throwable -> L11
            if (r2 == r3) goto L76
            int r5 = r2 - r3
            r1.write(r4, r3, r5)     // Catch: java.lang.Throwable -> L11
        L76:
            int r2 = r2 + 1
            r7.f3269g = r2     // Catch: java.lang.Throwable -> L11
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r7
        L80:
            int r2 = r2 + 1
            goto L63
        L83:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L11
            java.lang.String r1 = "LineReader is closed"
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L11
            throw r7     // Catch: java.lang.Throwable -> L11
        L8b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ae0.C0676b.m2161d():java.lang.String");
    }

    public C0676b(InputStream inputStream, int i14, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C0677c.f3272a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f3266d = inputStream;
        this.f3267e = charset;
        this.f3268f = new byte[i14];
    }
}
