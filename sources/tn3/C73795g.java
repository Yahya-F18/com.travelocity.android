package tn3;

import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kn3.C40948g;
import kn3.C40951j;
import nn3.C55698i;

/* compiled from: FileStore.java */
/* renamed from: tn3.g */
/* loaded from: classes10.dex */
public class C73795g {

    /* renamed from: a */
    public final String f298133a;

    /* renamed from: b */
    public final File f298134b;

    /* renamed from: c */
    public final File f298135c;

    /* renamed from: d */
    public final File f298136d;

    /* renamed from: e */
    public final File f298137e;

    /* renamed from: f */
    public final File f298138f;

    /* renamed from: g */
    public final File f298139g;

    public C73795g(Context context) {
        String str;
        String strMo195346d = C40951j.f159476a.m122805e(context).mo195346d();
        this.f298133a = strMo195346d;
        File filesDir = context.getFilesDir();
        this.f298134b = filesDir;
        if (m232738x()) {
            str = ".crashlytics.v3" + File.separator + m232720w(strMo195346d);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileM232716s = m232716s(new File(filesDir, str));
        this.f298135c = fileM232716s;
        this.f298136d = m232716s(new File(fileM232716s, "open-sessions"));
        this.f298137e = m232716s(new File(fileM232716s, "reports"));
        this.f298138f = m232716s(new File(fileM232716s, "priority-reports"));
        this.f298139g = m232716s(new File(fileM232716s, "native-reports"));
    }

    /* renamed from: s */
    public static synchronized File m232716s(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                C40948g.m122788f().m122790b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                C40948g.m122788f().m122792d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: t */
    public static File m232717t(File file) {
        file.mkdirs();
        return file;
    }

    /* renamed from: u */
    public static boolean m232718u(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m232718u(file2);
            }
        }
        return file.delete();
    }

    /* renamed from: v */
    public static <T> List<T> m232719v(T[] tArr) {
        return tArr == null ? Collections.EMPTY_LIST : Arrays.asList(tArr);
    }

    /* renamed from: w */
    public static String m232720w(String str) {
        return str.length() > 40 ? C55698i.m173757z(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    /* renamed from: b */
    public final void m232721b(String str) {
        File file = new File(this.f298134b, str);
        if (file.exists() && m232718u(file)) {
            C40948g.m122788f().m122790b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    /* renamed from: c */
    public final void m232722c(final String str) {
        String[] list;
        if (!this.f298134b.exists() || (list = this.f298134b.list(new FilenameFilter() { // from class: tn3.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            m232721b(str2);
        }
    }

    /* renamed from: d */
    public void m232723d() {
        m232721b(".com.google.firebase.crashlytics");
        m232721b(".com.google.firebase.crashlytics-ndk");
        if (m232738x()) {
            m232721b(".com.google.firebase.crashlytics.files.v1");
            m232722c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    /* renamed from: e */
    public boolean m232724e(String str) {
        return m232718u(new File(this.f298136d, str));
    }

    /* renamed from: f */
    public List<String> m232725f() {
        return m232719v(this.f298136d.list());
    }

    /* renamed from: g */
    public File m232726g(String str) {
        return new File(this.f298135c, str);
    }

    /* renamed from: h */
    public List<File> m232727h(FilenameFilter filenameFilter) {
        return m232719v(this.f298135c.listFiles(filenameFilter));
    }

    /* renamed from: i */
    public File m232728i(String str) {
        return new File(this.f298139g, str);
    }

    /* renamed from: j */
    public List<File> m232729j() {
        return m232719v(this.f298139g.listFiles());
    }

    /* renamed from: k */
    public File m232730k(String str) {
        return m232717t(new File(m232735p(str), "native"));
    }

    /* renamed from: l */
    public File m232731l(String str) {
        return new File(this.f298138f, str);
    }

    /* renamed from: m */
    public List<File> m232732m() {
        return m232719v(this.f298138f.listFiles());
    }

    /* renamed from: n */
    public File m232733n(String str) {
        return new File(this.f298137e, str);
    }

    /* renamed from: o */
    public List<File> m232734o() {
        return m232719v(this.f298137e.listFiles());
    }

    /* renamed from: p */
    public final File m232735p(String str) {
        return m232717t(new File(this.f298136d, str));
    }

    /* renamed from: q */
    public File m232736q(String str, String str2) {
        return new File(m232735p(str), str2);
    }

    /* renamed from: r */
    public List<File> m232737r(String str, FilenameFilter filenameFilter) {
        return m232719v(m232735p(str).listFiles(filenameFilter));
    }

    /* renamed from: x */
    public final boolean m232738x() {
        return !this.f298133a.isEmpty();
    }
}
