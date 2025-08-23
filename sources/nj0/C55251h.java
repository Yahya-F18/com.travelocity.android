package nj0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import mj0.InterfaceC52313c;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: VCDiffStreamingDecoderImpl.java */
/* renamed from: nj0.h */
/* loaded from: classes17.dex */
public class C55251h implements InterfaceC52313c {

    /* renamed from: q */
    public static final InterfaceC70230a f218661q = C70231b.m219083i(C55251h.class);

    /* renamed from: a */
    public ByteBuffer f218662a;

    /* renamed from: d */
    public byte f218665d;

    /* renamed from: f */
    public AbstractC55245b f218667f;

    /* renamed from: g */
    public C55247d f218668g;

    /* renamed from: i */
    public C55251h f218670i;

    /* renamed from: j */
    public int f218671j;

    /* renamed from: m */
    public long f218674m;

    /* renamed from: n */
    public int f218675n;

    /* renamed from: o */
    public boolean f218676o;

    /* renamed from: b */
    public ByteBuffer f218663b = ByteBuffer.allocate(0);

    /* renamed from: c */
    public final a f218664c = new a(512);

    /* renamed from: h */
    public final ByteArrayOutputStream f218669h = new ByteArrayOutputStream(1024);

    /* renamed from: k */
    public long f218672k = 67108864;

    /* renamed from: l */
    public int f218673l = 67108864;

    /* renamed from: p */
    public boolean f218677p = true;

    /* renamed from: e */
    public C55249f f218666e = new C55249f(this);

    /* compiled from: VCDiffStreamingDecoderImpl.java */
    /* renamed from: nj0.h$a */
    public static class a extends ByteArrayOutputStream {
        public a(int i14) {
            super(i14);
        }

        /* renamed from: a */
        public byte[] m171946a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        /* renamed from: b */
        public synchronized ByteBuffer m171947b() {
            return ByteBuffer.wrap(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count).asReadOnlyBuffer();
        }
    }

    public C55251h() {
        m171944y();
    }

    /* renamed from: A */
    public void m171924A(byte[] bArr) {
        mo164538b(ByteBuffer.wrap(bArr));
    }

    /* renamed from: B */
    public void m171925B(int i14) throws IOException {
        if (i14 > this.f218673l) {
            throw new IOException(String.format("Length of target window (%d) exceeds limit of %d bytes", Integer.valueOf(i14), Integer.valueOf(this.f218673l)));
        }
        if (m171939t() && i14 > this.f218671j - this.f218674m) {
            throw new IOException(String.format("Length of target window (%d bytes) plus previous windows (%d bytes) would exceed planned size of %d bytes", Integer.valueOf(i14), Long.valueOf(this.f218674m), Integer.valueOf(this.f218671j)));
        }
        if (i14 > this.f218672k - this.f218674m) {
            throw new IOException(String.format("Length of target window (%d bytes) plus previous windows (%d bytes) would exceed maximum target file size of %d bytes", Integer.valueOf(i14), Long.valueOf(this.f218674m), Long.valueOf(this.f218672k)));
        }
    }

    @Override // mj0.InterfaceC52313c
    /* renamed from: a */
    public void mo164537a(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        if (!this.f218676o) {
            m171944y();
            throw new IOException("decodeChunk() called without startDecoding()");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f218663b.remaining() + byteBuffer.remaining());
        byteBufferAllocate.put(this.f218663b);
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        this.f218663b = byteBufferAllocate.duplicate();
        try {
            int iM171943x = m171943x(byteBufferAllocate);
            if (iM171943x == 0) {
                iM171943x = m171942w(byteBufferAllocate);
            }
            if (iM171943x == 0) {
                while (byteBufferAllocate.hasRemaining() && this.f218666e.m171894a(byteBufferAllocate) == 0 && !m171941v()) {
                    if (!m171932m()) {
                        m171937r(outputStream);
                    }
                }
            }
            this.f218663b = byteBufferAllocate;
            m171933n(outputStream);
        } catch (IOException e14) {
            m171944y();
            throw e14;
        }
    }

    @Override // mj0.InterfaceC52313c
    /* renamed from: b */
    public void mo164538b(ByteBuffer byteBuffer) {
        if (this.f218676o) {
            throw new IllegalStateException("startDecoding() called twice without finishDecoding()");
        }
        this.f218663b = ByteBuffer.allocate(0);
        this.f218664c.reset();
        m171944y();
        this.f218662a = byteBuffer;
        this.f218676o = true;
    }

    @Override // mj0.InterfaceC52313c
    /* renamed from: c */
    public void mo164539c() throws IOException {
        try {
            if (!this.f218676o) {
                throw new IOException("finishDecoding() called before startDecoding(), or called after decodeChunk() returned false");
            }
            if (!m171940u()) {
                throw new IOException("finishDecoding() called before parsing entire delta file window");
            }
            m171944y();
        } catch (Throwable th4) {
            m171944y();
            throw th4;
        }
    }

    @Override // mj0.InterfaceC52313c
    /* renamed from: d */
    public void mo164540d(boolean z14) {
        if (this.f218676o) {
            throw new IllegalStateException("setAllowVcdTarget() called after startDecoding()");
        }
        this.f218677p = z14;
    }

    @Override // mj0.InterfaceC52313c
    /* renamed from: e */
    public boolean mo164541e(long j14) {
        this.f218672k = j14;
        return true;
    }

    @Override // mj0.InterfaceC52313c
    /* renamed from: f */
    public boolean mo164542f(int i14) {
        this.f218673l = i14;
        return true;
    }

    /* renamed from: g */
    public final boolean m171926g() {
        return this.f218667f != null;
    }

    /* renamed from: h */
    public final int m171927h(byte[] bArr, int i14, int i15) throws IOException {
        C55250g c55250g = new C55250g(ByteBuffer.wrap(bArr, i14, i15).slice());
        Integer numM171917f = c55250g.m171917f("size of near cache");
        if (numM171917f == null) {
            f218661q.mo219074h("Failed to parse size of near cache");
            return c55250g.m171913b();
        }
        Integer numM171917f2 = c55250g.m171917f("size of same cache");
        if (numM171917f2 == null) {
            f218661q.mo219074h("Failed to parse size of same cache");
            return c55250g.m171913b();
        }
        this.f218668g = new C55247d();
        this.f218669h.reset();
        this.f218667f = new C55246c(numM171917f.shortValue(), numM171917f2.shortValue());
        this.f218670i = new C55251h();
        byte[] bArrM171889f = C55247d.f218619l.m171889f();
        this.f218670i.m171924A(bArrM171889f);
        this.f218670i.m171945z(bArrM171889f.length);
        return c55250g.m171923l().position();
    }

    /* renamed from: i */
    public void m171928i(int i14) {
        this.f218674m += i14;
    }

    /* renamed from: j */
    public AbstractC55245b m171929j() {
        return this.f218667f;
    }

    /* renamed from: k */
    public boolean m171930k() {
        return this.f218665d == 83;
    }

    /* renamed from: l */
    public boolean m171931l() {
        return this.f218665d == 83;
    }

    /* renamed from: m */
    public boolean m171932m() {
        return this.f218677p;
    }

    /* renamed from: n */
    public final void m171933n(OutputStream outputStream) throws IOException {
        ByteBuffer byteBufferM171947b = this.f218664c.m171947b();
        byteBufferM171947b.position(this.f218675n);
        while (byteBufferM171947b.hasRemaining()) {
            outputStream.write(byteBufferM171947b.get());
        }
        this.f218675n = byteBufferM171947b.limit();
    }

    /* renamed from: o */
    public void m171934o(byte[] bArr, int i14, int i15, OutputStream outputStream) throws IOException {
        mo164537a(ByteBuffer.wrap(bArr, i14, i15), outputStream);
    }

    /* renamed from: p */
    public a m171935p() {
        return this.f218664c;
    }

    /* renamed from: q */
    public ByteBuffer m171936q() {
        return this.f218662a;
    }

    /* renamed from: r */
    public final void m171937r(OutputStream outputStream) throws IOException {
        outputStream.write(this.f218664c.m171946a(), this.f218675n, this.f218664c.size() - this.f218675n);
        this.f218664c.reset();
        this.f218666e.m171906m(0);
        this.f218675n = 0;
    }

    /* renamed from: s */
    public final int m171938s() {
        return this.f218663b.remaining();
    }

    /* renamed from: t */
    public boolean m171939t() {
        return this.f218671j != -3;
    }

    /* renamed from: u */
    public final boolean m171940u() {
        boolean zHasRemaining;
        if (!m171926g()) {
            zHasRemaining = this.f218663b.hasRemaining();
        } else {
            if (this.f218670i != null || this.f218666e.m171895b()) {
                return false;
            }
            if (m171941v()) {
                return true;
            }
            zHasRemaining = this.f218663b.hasRemaining();
        }
        return !zHasRemaining;
    }

    /* renamed from: v */
    public boolean m171941v() {
        if (!m171939t()) {
            return false;
        }
        long j14 = this.f218674m;
        int i14 = this.f218671j;
        if (j14 <= i14) {
            return j14 == ((long) i14);
        }
        throw new IllegalStateException(String.format("Internal error: Decoded data size %d exceeds planned target file size %d", Long.valueOf(this.f218674m), Integer.valueOf(this.f218671j)));
    }

    /* renamed from: w */
    public final int m171942w(ByteBuffer byteBuffer) throws IOException {
        C55251h c55251h = this.f218670i;
        if (c55251h == null) {
            return 0;
        }
        if (this.f218668g == null) {
            throw new IllegalStateException("Internal error: custom_code_table_decoder_ is set, but custom_code_table_ is null");
        }
        try {
            c55251h.m171934o(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), this.f218669h);
            int size = this.f218669h.size();
            int i14 = C55247d.f218620m;
            if (size < i14) {
                byteBuffer.position(byteBuffer.limit());
                return -2;
            }
            this.f218670i.mo164539c();
            if (this.f218669h.size() != i14) {
                throw new IOException(String.format("Decoded custom code table size (%d) does not match size of a code table (%d)", Integer.valueOf(this.f218669h.size()), Integer.valueOf(i14)));
            }
            this.f218668g = new C55247d(this.f218669h.toByteArray());
            this.f218669h.reset();
            byteBuffer.position(byteBuffer.limit() - this.f218670i.m171938s());
            this.f218670i = null;
            this.f218666e.m171911r(this.f218668g, this.f218667f.m171882l());
            return 0;
        } catch (IOException e14) {
            IOException iOException = new IOException("Failed to write to custom_code_table_string_");
            iOException.initCause(e14);
            throw iOException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m171943x(java.nio.ByteBuffer r10) throws java.io.IOException {
        /*
            r9 = this;
            boolean r0 = r9.m171926g()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r10.remaining()
            r2 = 5
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteBuffer r4 = r10.slice()
            int r5 = r10.remaining()
            int r5 = java.lang.Math.min(r2, r5)
            java.nio.Buffer r4 = r4.limit(r5)
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            r3.put(r4)
            r3.rewind()
            nj0.a r4 = new nj0.a
            r4.<init>(r3)
            r3 = 2
            if (r0 == 0) goto L67
            r5 = 1
            if (r0 == r5) goto L5d
            if (r0 == r3) goto L54
            r6 = 3
            if (r0 == r6) goto L4c
            byte r6 = r4.f218613d
            r9.f218665d = r6
            if (r6 == 0) goto L4c
            r7 = 83
            if (r6 != r7) goto L44
            goto L4c
        L44:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r10 = "Unrecognized VCDIFF format version"
            r9.<init>(r10)
            throw r9
        L4c:
            byte r6 = r4.f218612c
            r7 = -60
            if (r6 == r7) goto L54
            r6 = r5
            goto L55
        L54:
            r6 = r1
        L55:
            byte r7 = r4.f218611b
            r8 = -61
            if (r7 == r8) goto L5e
            r6 = r5
            goto L5e
        L5d:
            r6 = r1
        L5e:
            byte r7 = r4.f218610a
            r8 = -42
            if (r7 == r8) goto L65
            goto L68
        L65:
            r5 = r6
            goto L68
        L67:
            r5 = r1
        L68:
            if (r5 != 0) goto Lcb
            r5 = -2
            if (r0 >= r2) goto L6e
            return r5
        L6e:
            byte r0 = r4.f218614e
            r4 = r0 & 252(0xfc, float:3.53E-43)
            if (r4 != 0) goto Lb7
            r4 = r0 & 1
            if (r4 != 0) goto Laf
            r0 = r0 & r3
            if (r0 == 0) goto L9f
            byte[] r0 = r10.array()
            int r3 = r10.arrayOffset()
            int r4 = r10.position()
            int r3 = r3 + r4
            int r3 = r3 + r2
            int r4 = r10.remaining()
            int r4 = r4 - r2
            int r9 = r9.m171927h(r0, r3, r4)
            if (r9 != r5) goto L95
            return r5
        L95:
            int r0 = r10.position()
            int r0 = r0 + r2
            int r0 = r0 + r9
            r10.position(r0)
            goto Lae
        L9f:
            nj0.c r0 = new nj0.c
            r0.<init>()
            r9.f218667f = r0
            int r9 = r10.position()
            int r9 = r9 + r2
            r10.position(r9)
        Lae:
            return r1
        Laf:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r10 = "Secondary compression is not supported"
            r9.<init>(r10)
            throw r9
        Lb7:
            java.io.IOException r9 = new java.io.IOException
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Unrecognized hdr_indicator flags: %02x"
            java.lang.String r10 = java.lang.String.format(r0, r10)
            r9.<init>(r10)
            throw r9
        Lcb:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r10 = "Did not find VCDIFF header bytes; input is not a VCDIFF delta file"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: nj0.C55251h.m171943x(java.nio.ByteBuffer):int");
    }

    /* renamed from: y */
    public void m171944y() {
        this.f218676o = false;
        this.f218662a = null;
        this.f218665d = (byte) 0;
        this.f218671j = -3;
        this.f218674m = 0L;
        this.f218667f = null;
        this.f218668g = null;
        this.f218670i = null;
        this.f218666e.m171896c();
        this.f218675n = 0;
    }

    /* renamed from: z */
    public void m171945z(int i14) {
        this.f218671j = i14;
    }
}
