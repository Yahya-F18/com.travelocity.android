package nn3;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;
import qn3.AbstractC62696f0;

/* compiled from: FileBackedNativeSessionFile.java */
/* renamed from: nn3.i0 */
/* loaded from: classes10.dex */
public class C55699i0 implements InterfaceC55709n0 {

    /* renamed from: a */
    @NonNull
    public final File f220788a;

    /* renamed from: b */
    @NonNull
    public final String f220789b;

    /* renamed from: c */
    @NonNull
    public final String f220790c;

    public C55699i0(@NonNull String str, @NonNull String str2, @NonNull File file) {
        this.f220789b = str;
        this.f220790c = str2;
        this.f220788a = file;
    }

    /* renamed from: c */
    private byte[] m173760c() throws IOException {
        byte[] bArr = new byte[Segment.SIZE];
        try {
            InputStream inputStreamMo173716g = mo173716g();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamMo173716g == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamMo173716g != null) {
                            inputStreamMo173716g.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i14 = inputStreamMo173716g.read(bArr);
                            if (i14 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamMo173716g.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i14);
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // nn3.InterfaceC55709n0
    @NonNull
    /* renamed from: a */
    public String mo173712a() {
        return this.f220790c;
    }

    @Override // nn3.InterfaceC55709n0
    /* renamed from: b */
    public AbstractC62696f0.d.b mo173713b() throws IOException {
        byte[] bArrM173760c = m173760c();
        if (bArrM173760c != null) {
            return AbstractC62696f0.d.b.m195180a().mo195184b(bArrM173760c).mo195185c(this.f220789b).mo195183a();
        }
        return null;
    }

    @Override // nn3.InterfaceC55709n0
    /* renamed from: g */
    public InputStream mo173716g() {
        if (this.f220788a.exists() && this.f220788a.isFile()) {
            try {
                return new FileInputStream(this.f220788a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
