package nn3;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* compiled from: NativeSessionFileGzipper.java */
/* renamed from: nn3.o0 */
/* loaded from: classes10.dex */
public class C55711o0 {
    /* renamed from: a */
    public static void m173790a(InputStream inputStream, @NonNull File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[Segment.SIZE];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i14 = inputStream.read(bArr);
                    if (i14 <= 0) {
                        gZIPOutputStream2.finish();
                        C55698i.m173738g(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i14);
                } catch (Throwable th4) {
                    th = th4;
                    gZIPOutputStream = gZIPOutputStream2;
                    C55698i.m173738g(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: b */
    public static void m173791b(File file, List<InterfaceC55709n0> list) throws IOException {
        for (InterfaceC55709n0 interfaceC55709n0 : list) {
            InputStream inputStreamMo173716g = null;
            try {
                inputStreamMo173716g = interfaceC55709n0.mo173716g();
                if (inputStreamMo173716g != null) {
                    m173790a(inputStreamMo173716g, new File(file, interfaceC55709n0.mo173712a()));
                }
            } catch (IOException unused) {
            } catch (Throwable th4) {
                C55698i.m173738g(null);
                throw th4;
            }
            C55698i.m173738g(inputStreamMo173716g);
        }
    }
}
