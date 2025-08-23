package xe0;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.internal.http2.Http2;

/* compiled from: ByteBufferUtil.java */
/* renamed from: xe0.a */
/* loaded from: classes17.dex */
public final class C82577a {

    /* renamed from: a */
    public static final AtomicReference<byte[]> f340862a = new AtomicReference<>();

    /* compiled from: ByteBufferUtil.java */
    /* renamed from: xe0.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f340865a;

        /* renamed from: b */
        public final int f340866b;

        /* renamed from: c */
        public final byte[] f340867c;

        public b(@NonNull byte[] bArr, int i14, int i15) {
            this.f340867c = bArr;
            this.f340865a = i14;
            this.f340866b = i15;
        }
    }

    @NonNull
    /* renamed from: a */
    public static ByteBuffer m260846a(@NonNull File file) throws Throwable {
        Throwable th4;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                    try {
                        channel.close();
                    } catch (IOException unused) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    return mappedByteBufferLoad;
                } catch (Throwable th5) {
                    th4 = th5;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th4;
                    }
                    try {
                        randomAccessFile.close();
                        throw th4;
                    } catch (IOException unused4) {
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                th4 = th6;
            }
        } catch (Throwable th7) {
            th4 = th7;
            randomAccessFile = null;
        }
    }

    @NonNull
    /* renamed from: b */
    public static ByteBuffer m260847b(@NonNull InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);
        byte[] andSet = f340862a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        }
        while (true) {
            int i14 = inputStream.read(andSet);
            if (i14 < 0) {
                f340862a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m260849d(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(andSet, 0, i14);
        }
    }

    /* renamed from: c */
    public static b m260848c(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* renamed from: d */
    public static ByteBuffer m260849d(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    @NonNull
    /* renamed from: e */
    public static byte[] m260850e(@NonNull ByteBuffer byteBuffer) {
        b bVarM260848c = m260848c(byteBuffer);
        if (bVarM260848c != null && bVarM260848c.f340865a == 0 && bVarM260848c.f340866b == bVarM260848c.f340867c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m260849d(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: f */
    public static void m260851f(@NonNull ByteBuffer byteBuffer, @NonNull File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m260849d(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th4) {
                th = th4;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            randomAccessFile = null;
        }
    }

    @NonNull
    /* renamed from: g */
    public static InputStream m260852g(@NonNull ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    /* compiled from: ByteBufferUtil.java */
    /* renamed from: xe0.a$a */
    public static class a extends InputStream {

        /* renamed from: d */
        @NonNull
        public final ByteBuffer f340863d;

        /* renamed from: e */
        public int f340864e = -1;

        public a(@NonNull ByteBuffer byteBuffer) {
            this.f340863d = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f340863d.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i14) {
            this.f340864e = this.f340863d.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f340863d.hasRemaining()) {
                return this.f340863d.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            int i14 = this.f340864e;
            if (i14 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f340863d.position(i14);
        }

        @Override // java.io.InputStream
        public long skip(long j14) {
            if (!this.f340863d.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j14, available());
            this.f340863d.position((int) (r2.position() + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(@NonNull byte[] bArr, int i14, int i15) {
            if (!this.f340863d.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i15, available());
            this.f340863d.get(bArr, i14, iMin);
            return iMin;
        }
    }
}
