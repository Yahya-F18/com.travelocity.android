package nn3;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import kn3.C40948g;
import tn3.C73795g;

/* compiled from: CrashlyticsAppQualitySessionsStore.java */
/* renamed from: nn3.l */
/* loaded from: classes10.dex */
public class C55704l {

    /* renamed from: d */
    public static final FilenameFilter f220801d = new FilenameFilter() { // from class: nn3.j
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* renamed from: e */
    public static final Comparator<File> f220802e = new Comparator() { // from class: nn3.k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* renamed from: a */
    public final C73795g f220803a;

    /* renamed from: b */
    public String f220804b = null;

    /* renamed from: c */
    public String f220805c = null;

    public C55704l(C73795g c73795g) {
        this.f220803a = c73795g;
    }

    /* renamed from: d */
    public static void m173779d(C73795g c73795g, String str, String str2) throws IOException {
        if (str == null || str2 == null) {
            return;
        }
        try {
            c73795g.m232736q(str, "aqs." + str2).createNewFile();
        } catch (IOException e14) {
            C40948g.m122788f().m122799l("Failed to persist App Quality Sessions session id.", e14);
        }
    }

    /* renamed from: e */
    public static String m173780e(C73795g c73795g, @NonNull String str) {
        List<File> listM232737r = c73795g.m232737r(str, f220801d);
        if (!listM232737r.isEmpty()) {
            return ((File) Collections.min(listM232737r, f220802e)).getName().substring(4);
        }
        C40948g.m122788f().m122798k("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* renamed from: c */
    public synchronized String m173781c(@NonNull String str) {
        if (Objects.equals(this.f220804b, str)) {
            return this.f220805c;
        }
        return m173780e(this.f220803a, str);
    }

    /* renamed from: f */
    public synchronized void m173782f(@NonNull String str) {
        if (!Objects.equals(this.f220805c, str)) {
            m173779d(this.f220803a, this.f220804b, str);
            this.f220805c = str;
        }
    }

    /* renamed from: g */
    public synchronized void m173783g(String str) {
        if (!Objects.equals(this.f220804b, str)) {
            m173779d(this.f220803a, str, this.f220805c);
            this.f220804b = str;
        }
    }
}
