package pn3;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: QueueFile.java */
/* renamed from: pn3.h */
/* loaded from: classes10.dex */
public class C60637h implements Closeable {

    /* renamed from: j */
    public static final Logger f241050j = Logger.getLogger(C60637h.class.getName());

    /* renamed from: d */
    public final RandomAccessFile f241051d;

    /* renamed from: e */
    public int f241052e;

    /* renamed from: f */
    public int f241053f;

    /* renamed from: g */
    public b f241054g;

    /* renamed from: h */
    public b f241055h;

    /* renamed from: i */
    public final byte[] f241056i = new byte[16];

    /* compiled from: QueueFile.java */
    /* renamed from: pn3.h$a */
    public class a implements d {

        /* renamed from: a */
        public boolean f241057a = true;

        /* renamed from: b */
        public final /* synthetic */ StringBuilder f241058b;

        public a(StringBuilder sb4) {
            this.f241058b = sb4;
        }

        @Override // pn3.C60637h.d
        /* renamed from: a */
        public void mo189388a(InputStream inputStream, int i14) throws IOException {
            if (this.f241057a) {
                this.f241057a = false;
            } else {
                this.f241058b.append(", ");
            }
            this.f241058b.append(i14);
        }
    }

    /* compiled from: QueueFile.java */
    /* renamed from: pn3.h$b */
    public static class b {

        /* renamed from: c */
        public static final b f241060c = new b(0, 0);

        /* renamed from: a */
        public final int f241061a;

        /* renamed from: b */
        public final int f241062b;

        public b(int i14, int i15) {
            this.f241061a = i14;
            this.f241062b = i15;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f241061a + ", length = " + this.f241062b + "]";
        }
    }

    /* compiled from: QueueFile.java */
    /* renamed from: pn3.h$c */
    public final class c extends InputStream {

        /* renamed from: d */
        public int f241063d;

        /* renamed from: e */
        public int f241064e;

        public /* synthetic */ c(C60637h c60637h, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i14, int i15) throws IOException {
            C60637h.m189370r(bArr, "buffer");
            if ((i14 | i15) < 0 || i15 > bArr.length - i14) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i16 = this.f241064e;
            if (i16 <= 0) {
                return -1;
            }
            if (i15 > i16) {
                i15 = i16;
            }
            C60637h.this.m189374I(this.f241063d, bArr, i14, i15);
            this.f241063d = C60637h.this.m189378Y(this.f241063d + i15);
            this.f241064e -= i15;
            return i15;
        }

        public c(b bVar) {
            this.f241063d = C60637h.this.m189378Y(bVar.f241061a + 4);
            this.f241064e = bVar.f241062b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f241064e == 0) {
                return -1;
            }
            C60637h.this.f241051d.seek(this.f241063d);
            int i14 = C60637h.this.f241051d.read();
            this.f241063d = C60637h.this.m189378Y(this.f241063d + 1);
            this.f241064e--;
            return i14;
        }
    }

    /* compiled from: QueueFile.java */
    /* renamed from: pn3.h$d */
    public interface d {
        /* renamed from: a */
        void mo189388a(InputStream inputStream, int i14) throws IOException;
    }

    public C60637h(File file) throws IOException {
        if (!file.exists()) {
            m189369l(file);
        }
        this.f241051d = m189371s(file);
        m189386x();
    }

    /* renamed from: c0 */
    public static void m189366c0(byte[] bArr, int i14, int i15) {
        bArr[i14] = (byte) (i15 >> 24);
        bArr[i14 + 1] = (byte) (i15 >> 16);
        bArr[i14 + 2] = (byte) (i15 >> 8);
        bArr[i14 + 3] = (byte) i15;
    }

    /* renamed from: i0 */
    public static void m189368i0(byte[] bArr, int... iArr) {
        int i14 = 0;
        for (int i15 : iArr) {
            m189366c0(bArr, i14, i15);
            i14 += 4;
        }
    }

    /* renamed from: l */
    public static void m189369l(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileM189371s = m189371s(file2);
        try {
            randomAccessFileM189371s.setLength(4096L);
            randomAccessFileM189371s.seek(0L);
            byte[] bArr = new byte[16];
            m189368i0(bArr, 4096, 0, 0, 0);
            randomAccessFileM189371s.write(bArr);
            randomAccessFileM189371s.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th4) {
            randomAccessFileM189371s.close();
            throw th4;
        }
    }

    /* renamed from: r */
    public static <T> T m189370r(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: s */
    public static RandomAccessFile m189371s(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    /* renamed from: y */
    public static int m189372y(byte[] bArr, int i14) {
        return ((bArr[i14] & 255) << 24) + ((bArr[i14 + 1] & 255) << 16) + ((bArr[i14 + 2] & 255) << 8) + (bArr[i14 + 3] & 255);
    }

    /* renamed from: A */
    public synchronized void m189373A() throws IOException {
        try {
            if (m189384m()) {
                throw new NoSuchElementException();
            }
            if (this.f241053f == 1) {
                m189381f();
            } else {
                b bVar = this.f241054g;
                int iM189378Y = m189378Y(bVar.f241061a + 4 + bVar.f241062b);
                m189374I(iM189378Y, this.f241056i, 0, 4);
                int iM189372y = m189372y(this.f241056i, 0);
                m189379Z(this.f241052e, this.f241053f - 1, iM189378Y, this.f241055h.f241061a);
                this.f241053f--;
                this.f241054g = new b(iM189378Y, iM189372y);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: I */
    public final void m189374I(int i14, byte[] bArr, int i15, int i16) throws IOException {
        int iM189378Y = m189378Y(i14);
        int i17 = iM189378Y + i16;
        int i18 = this.f241052e;
        if (i17 <= i18) {
            this.f241051d.seek(iM189378Y);
            this.f241051d.readFully(bArr, i15, i16);
            return;
        }
        int i19 = i18 - iM189378Y;
        this.f241051d.seek(iM189378Y);
        this.f241051d.readFully(bArr, i15, i19);
        this.f241051d.seek(16L);
        this.f241051d.readFully(bArr, i15 + i19, i16 - i19);
    }

    /* renamed from: J */
    public final void m189375J(int i14, byte[] bArr, int i15, int i16) throws IOException {
        int iM189378Y = m189378Y(i14);
        int i17 = iM189378Y + i16;
        int i18 = this.f241052e;
        if (i17 <= i18) {
            this.f241051d.seek(iM189378Y);
            this.f241051d.write(bArr, i15, i16);
            return;
        }
        int i19 = i18 - iM189378Y;
        this.f241051d.seek(iM189378Y);
        this.f241051d.write(bArr, i15, i19);
        this.f241051d.seek(16L);
        this.f241051d.write(bArr, i15 + i19, i16 - i19);
    }

    /* renamed from: O */
    public final void m189376O(int i14) throws IOException {
        this.f241051d.setLength(i14);
        this.f241051d.getChannel().force(true);
    }

    /* renamed from: Q */
    public int m189377Q() {
        if (this.f241053f == 0) {
            return 16;
        }
        b bVar = this.f241055h;
        int i14 = bVar.f241061a;
        int i15 = this.f241054g.f241061a;
        return i14 >= i15 ? (i14 - i15) + 4 + bVar.f241062b + 16 : (((i14 + 4) + bVar.f241062b) + this.f241052e) - i15;
    }

    /* renamed from: Y */
    public final int m189378Y(int i14) {
        int i15 = this.f241052e;
        return i14 < i15 ? i14 : (i14 + 16) - i15;
    }

    /* renamed from: Z */
    public final void m189379Z(int i14, int i15, int i16, int i17) throws IOException {
        m189368i0(this.f241056i, i14, i15, i16, i17);
        this.f241051d.seek(0L);
        this.f241051d.write(this.f241056i);
    }

    public synchronized void add(byte[] bArr, int i14, int i15) throws IOException {
        int iM189378Y;
        try {
            m189370r(bArr, "buffer");
            if ((i14 | i15) < 0 || i15 > bArr.length - i14) {
                throw new IndexOutOfBoundsException();
            }
            m189382g(i15);
            boolean zM189384m = m189384m();
            if (zM189384m) {
                iM189378Y = 16;
            } else {
                b bVar = this.f241055h;
                iM189378Y = m189378Y(bVar.f241061a + 4 + bVar.f241062b);
            }
            b bVar2 = new b(iM189378Y, i15);
            m189366c0(this.f241056i, 0, i15);
            m189375J(bVar2.f241061a, this.f241056i, 0, 4);
            m189375J(bVar2.f241061a + 4, bArr, i14, i15);
            m189379Z(this.f241052e, this.f241053f + 1, zM189384m ? bVar2.f241061a : this.f241054g.f241061a, bVar2.f241061a);
            this.f241055h = bVar2;
            this.f241053f++;
            if (zM189384m) {
                this.f241054g = bVar2;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f241051d.close();
    }

    /* renamed from: e */
    public void m189380e(byte[] bArr) throws IOException {
        add(bArr, 0, bArr.length);
    }

    /* renamed from: f */
    public synchronized void m189381f() throws IOException {
        try {
            m189379Z(4096, 0, 0, 0);
            this.f241053f = 0;
            b bVar = b.f241060c;
            this.f241054g = bVar;
            this.f241055h = bVar;
            if (this.f241052e > 4096) {
                m189376O(4096);
            }
            this.f241052e = 4096;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: g */
    public final void m189382g(int i14) throws IOException {
        int i15 = i14 + 4;
        int iM189387z = m189387z();
        if (iM189387z >= i15) {
            return;
        }
        int i16 = this.f241052e;
        do {
            iM189387z += i16;
            i16 <<= 1;
        } while (iM189387z < i15);
        m189376O(i16);
        b bVar = this.f241055h;
        int iM189378Y = m189378Y(bVar.f241061a + 4 + bVar.f241062b);
        if (iM189378Y < this.f241054g.f241061a) {
            FileChannel channel = this.f241051d.getChannel();
            channel.position(this.f241052e);
            long j14 = iM189378Y - 4;
            if (channel.transferTo(16L, j14, channel) != j14) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i17 = this.f241055h.f241061a;
        int i18 = this.f241054g.f241061a;
        if (i17 < i18) {
            int i19 = (this.f241052e + i17) - 16;
            m189379Z(i16, this.f241053f, i18, i19);
            this.f241055h = new b(i19, this.f241055h.f241062b);
        } else {
            m189379Z(i16, this.f241053f, i18, i17);
        }
        this.f241052e = i16;
    }

    /* renamed from: h */
    public synchronized void m189383h(d dVar) throws IOException {
        int iM189378Y = this.f241054g.f241061a;
        for (int i14 = 0; i14 < this.f241053f; i14++) {
            b bVarM189385v = m189385v(iM189378Y);
            dVar.mo189388a(new c(this, bVarM189385v, null), bVarM189385v.f241062b);
            iM189378Y = m189378Y(bVarM189385v.f241061a + 4 + bVarM189385v.f241062b);
        }
    }

    /* renamed from: m */
    public synchronized boolean m189384m() {
        return this.f241053f == 0;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(getClass().getSimpleName());
        sb4.append('[');
        sb4.append("fileLength=");
        sb4.append(this.f241052e);
        sb4.append(", size=");
        sb4.append(this.f241053f);
        sb4.append(", first=");
        sb4.append(this.f241054g);
        sb4.append(", last=");
        sb4.append(this.f241055h);
        sb4.append(", element lengths=[");
        try {
            m189383h(new a(sb4));
        } catch (IOException e14) {
            f241050j.log(Level.WARNING, "read error", (Throwable) e14);
        }
        sb4.append("]]");
        return sb4.toString();
    }

    /* renamed from: v */
    public final b m189385v(int i14) throws IOException {
        if (i14 == 0) {
            return b.f241060c;
        }
        this.f241051d.seek(i14);
        return new b(i14, this.f241051d.readInt());
    }

    /* renamed from: x */
    public final void m189386x() throws IOException {
        this.f241051d.seek(0L);
        this.f241051d.readFully(this.f241056i);
        int iM189372y = m189372y(this.f241056i, 0);
        this.f241052e = iM189372y;
        if (iM189372y <= this.f241051d.length()) {
            this.f241053f = m189372y(this.f241056i, 4);
            int iM189372y2 = m189372y(this.f241056i, 8);
            int iM189372y3 = m189372y(this.f241056i, 12);
            this.f241054g = m189385v(iM189372y2);
            this.f241055h = m189385v(iM189372y3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f241052e + ", Actual length: " + this.f241051d.length());
    }

    /* renamed from: z */
    public final int m189387z() {
        return this.f241052e - m189377Q();
    }
}
