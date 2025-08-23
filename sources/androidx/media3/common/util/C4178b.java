package androidx.media3.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: AtomicFile.java */
/* renamed from: androidx.media3.common.util.b */
/* loaded from: classes.dex */
public final class C4178b {

    /* renamed from: a */
    public final File f22971a;

    /* renamed from: b */
    public final File f22972b;

    /* compiled from: AtomicFile.java */
    /* renamed from: androidx.media3.common.util.b$a */
    public static final class a extends OutputStream {

        /* renamed from: d */
        public final FileOutputStream f22973d;

        /* renamed from: e */
        public boolean f22974e = false;

        public a(File file) throws FileNotFoundException {
            this.f22973d = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f22974e) {
                return;
            }
            this.f22974e = true;
            flush();
            try {
                this.f22973d.getFD().sync();
            } catch (IOException e14) {
                C4203p.m19343i("AtomicFile", "Failed to sync file descriptor:", e14);
            }
            this.f22973d.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f22973d.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i14) throws IOException {
            this.f22973d.write(i14);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f22973d.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i14, int i15) throws IOException {
            this.f22973d.write(bArr, i14, i15);
        }
    }

    public C4178b(File file) {
        this.f22971a = file;
        this.f22972b = new File(file.getPath() + ".bak");
    }

    /* renamed from: a */
    public void m19082a() {
        this.f22971a.delete();
        this.f22972b.delete();
    }

    /* renamed from: b */
    public void m19083b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f22972b.delete();
    }

    /* renamed from: c */
    public boolean m19084c() {
        return this.f22971a.exists() || this.f22972b.exists();
    }

    /* renamed from: d */
    public InputStream m19085d() throws FileNotFoundException {
        m19086e();
        return new FileInputStream(this.f22971a);
    }

    /* renamed from: e */
    public final void m19086e() {
        if (this.f22972b.exists()) {
            this.f22971a.delete();
            this.f22972b.renameTo(this.f22971a);
        }
    }

    /* renamed from: f */
    public OutputStream m19087f() throws IOException {
        if (this.f22971a.exists()) {
            if (this.f22972b.exists()) {
                this.f22971a.delete();
            } else if (!this.f22971a.renameTo(this.f22972b)) {
                C4203p.m19342h("AtomicFile", "Couldn't rename file " + this.f22971a + " to backup file " + this.f22972b);
            }
        }
        try {
            return new a(this.f22971a);
        } catch (FileNotFoundException e14) {
            File parentFile = this.f22971a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f22971a, e14);
            }
            try {
                return new a(this.f22971a);
            } catch (FileNotFoundException e15) {
                throw new IOException("Couldn't create " + this.f22971a, e15);
            }
        }
    }
}
