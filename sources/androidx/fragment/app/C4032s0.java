package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* compiled from: LogWriter.java */
/* renamed from: androidx.fragment.app.s0 */
/* loaded from: classes.dex */
public final class C4032s0 extends Writer {

    /* renamed from: d */
    public final String f22296d;

    /* renamed from: e */
    public StringBuilder f22297e = new StringBuilder(128);

    public C4032s0(String str) {
        this.f22296d = str;
    }

    /* renamed from: a */
    public final void m18443a() {
        if (this.f22297e.length() > 0) {
            Log.d(this.f22296d, this.f22297e.toString());
            StringBuilder sb4 = this.f22297e;
            sb4.delete(0, sb4.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m18443a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m18443a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i14, int i15) {
        for (int i16 = 0; i16 < i15; i16++) {
            char c14 = cArr[i14 + i16];
            if (c14 == '\n') {
                m18443a();
            } else {
                this.f22297e.append(c14);
            }
        }
    }
}
