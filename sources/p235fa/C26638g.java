package p235fa;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p315ia.C33940d;

/* compiled from: NetworkCache.java */
/* renamed from: fa.g */
/* loaded from: classes12.dex */
public class C26638g {

    /* renamed from: a */
    @NonNull
    public final InterfaceC26636e f97158a;

    public C26638g(@NonNull InterfaceC26636e interfaceC26636e) {
        this.f97158a = interfaceC26636e;
    }

    /* renamed from: b */
    public static String m78989b(String str, EnumC26634c enumC26634c, boolean z14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("lottie_cache_");
        sb4.append(str.replaceAll("\\W+", ""));
        sb4.append(z14 ? enumC26634c.m78988b() : enumC26634c.f97157d);
        return sb4.toString();
    }

    /* renamed from: a */
    public Pair<EnumC26634c, InputStream> m78990a(String str) {
        try {
            File fileM78991c = m78991c(str);
            if (fileM78991c == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM78991c);
            EnumC26634c enumC26634c = fileM78991c.getAbsolutePath().endsWith(".zip") ? EnumC26634c.ZIP : EnumC26634c.JSON;
            C33940d.m100964a("Cache hit for " + str + " at " + fileM78991c.getAbsolutePath());
            return new Pair<>(enumC26634c, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final File m78991c(String str) throws FileNotFoundException {
        File file = new File(m78992d(), m78989b(str, EnumC26634c.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m78992d(), m78989b(str, EnumC26634c.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* renamed from: d */
    public final File m78992d() {
        File fileMo34840a = this.f97158a.mo34840a();
        if (fileMo34840a.isFile()) {
            fileMo34840a.delete();
        }
        if (!fileMo34840a.exists()) {
            fileMo34840a.mkdirs();
        }
        return fileMo34840a;
    }

    /* renamed from: e */
    public void m78993e(String str, EnumC26634c enumC26634c) {
        File file = new File(m78992d(), m78989b(str, enumC26634c, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        C33940d.m100964a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        C33940d.m100966c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + TypeaheadConstants.DOT_VALUE);
    }

    /* renamed from: f */
    public File m78994f(String str, InputStream inputStream, EnumC26634c enumC26634c) throws IOException {
        File file = new File(m78992d(), m78989b(str, enumC26634c, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i14 = inputStream.read(bArr);
                    if (i14 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i14);
                }
            } catch (Throwable th4) {
                fileOutputStream.close();
                throw th4;
            }
        } finally {
            inputStream.close();
        }
    }
}
