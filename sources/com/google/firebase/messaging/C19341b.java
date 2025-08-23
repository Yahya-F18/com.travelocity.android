package com.google.firebase.messaging;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import okio.Segment;

/* compiled from: ByteStreams.java */
/* renamed from: com.google.firebase.messaging.b */
/* loaded from: classes10.dex */
public final class C19341b {
    /* renamed from: a */
    public static byte[] m53430a(Queue<byte[]> queue, int i14) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArrRemove = queue.remove();
        if (bArrRemove.length == i14) {
            return bArrRemove;
        }
        int length = i14 - bArrRemove.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArrRemove, i14);
        while (length > 0) {
            byte[] bArrRemove2 = queue.remove();
            int iMin = Math.min(length, bArrRemove2.length);
            System.arraycopy(bArrRemove2, 0, bArrCopyOf, i14 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* renamed from: b */
    public static InputStream m53431b(InputStream inputStream, long j14) {
        return new a(inputStream, j14);
    }

    /* renamed from: c */
    public static int m53432c(long j14) {
        if (j14 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j14 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j14;
    }

    /* renamed from: d */
    public static byte[] m53433d(InputStream inputStream) throws IOException {
        return m53434e(inputStream, new ArrayDeque(20), 0);
    }

    /* renamed from: e */
    public static byte[] m53434e(InputStream inputStream, Queue<byte[]> queue, int i14) throws IOException {
        int iMin = Math.min(Segment.SIZE, Math.max(128, Integer.highestOneBit(i14) * 2));
        while (i14 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i14);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i15 = 0;
            while (i15 < iMin2) {
                int i16 = inputStream.read(bArr, i15, iMin2 - i15);
                if (i16 == -1) {
                    return m53430a(queue, i14);
                }
                i15 += i16;
                i14 += i16;
            }
            iMin = m53432c(iMin * (iMin < 4096 ? 4 : 2));
        }
        if (inputStream.read() == -1) {
            return m53430a(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* compiled from: ByteStreams.java */
    /* renamed from: com.google.firebase.messaging.b$a */
    public static final class a extends FilterInputStream {

        /* renamed from: d */
        public long f63942d;

        /* renamed from: e */
        public long f63943e;

        public a(InputStream inputStream, long j14) {
            super(inputStream);
            this.f63943e = -1L;
            this.f63942d = j14;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() throws IOException {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f63942d);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i14) {
            ((FilterInputStream) this).in.mark(i14);
            this.f63943e = this.f63942d;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.f63942d == 0) {
                return -1;
            }
            int i14 = ((FilterInputStream) this).in.read();
            if (i14 != -1) {
                this.f63942d--;
            }
            return i14;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() throws IOException {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.f63943e == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.f63942d = this.f63943e;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j14) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(Math.min(j14, this.f63942d));
            this.f63942d -= jSkip;
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i14, int i15) throws IOException {
            long j14 = this.f63942d;
            if (j14 == 0) {
                return -1;
            }
            int i16 = ((FilterInputStream) this).in.read(bArr, i14, (int) Math.min(i15, j14));
            if (i16 != -1) {
                this.f63942d -= i16;
            }
            return i16;
        }
    }
}
