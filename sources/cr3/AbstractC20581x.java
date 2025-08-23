package cr3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import okio.BufferedSource;

/* compiled from: ResponseBody.java */
/* renamed from: cr3.x */
/* loaded from: classes11.dex */
public abstract class AbstractC20581x implements Closeable {
    /* renamed from: a */
    public final InputStream m60355a() throws IOException {
        return mo60086c().inputStream();
    }

    /* renamed from: b */
    public abstract long mo60085b() throws IOException;

    /* renamed from: c */
    public abstract BufferedSource mo60086c() throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo60086c().close();
    }
}
