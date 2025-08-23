package p371k5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* compiled from: ReusableBufferedOutputStream.java */
/* renamed from: k5.m */
/* loaded from: classes.dex */
public final class C38704m extends BufferedOutputStream {

    /* renamed from: d */
    public boolean f149670d;

    public C38704m(OutputStream outputStream) {
        super(outputStream);
    }

    /* renamed from: a */
    public void m115759a(OutputStream outputStream) {
        C4176a.m19076g(this.f149670d);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f149670d = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f149670d = true;
        try {
            flush();
            th = null;
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th5) {
            if (th == null) {
                th = th5;
            }
        }
        if (th != null) {
            C4197k0.m19265j1(th);
        }
    }

    public C38704m(OutputStream outputStream, int i14) {
        super(outputStream, i14);
    }
}
