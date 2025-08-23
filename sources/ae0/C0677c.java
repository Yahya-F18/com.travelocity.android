package ae0;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: Util.java */
/* renamed from: ae0.c */
/* loaded from: classes17.dex */
public final class C0677c {

    /* renamed from: a */
    public static final Charset f3272a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f3273b = Charset.forName("UTF-8");

    /* renamed from: a */
    public static void m2162a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e14) {
                throw e14;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m2163b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m2163b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }
}
