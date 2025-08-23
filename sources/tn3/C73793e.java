package tn3;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import kn3.C40948g;
import nn3.AbstractC55686c0;
import nn3.C55706m;
import okio.Segment;
import pn3.C60645p;
import qn3.AbstractC62696f0;
import rn3.C65744j;
import vn3.InterfaceC78121j;

/* compiled from: CrashlyticsReportPersistence.java */
/* renamed from: tn3.e */
/* loaded from: classes10.dex */
public class C73793e {

    /* renamed from: e */
    public static final Charset f298123e = Charset.forName("UTF-8");

    /* renamed from: f */
    public static final int f298124f = 15;

    /* renamed from: g */
    public static final C65744j f298125g = new C65744j();

    /* renamed from: h */
    public static final Comparator<? super File> f298126h = new Comparator() { // from class: tn3.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* renamed from: i */
    public static final FilenameFilter f298127i = new FilenameFilter() { // from class: tn3.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* renamed from: a */
    public final AtomicInteger f298128a = new AtomicInteger(0);

    /* renamed from: b */
    public final C73795g f298129b;

    /* renamed from: c */
    public final InterfaceC78121j f298130c;

    /* renamed from: d */
    public final C55706m f298131d;

    public C73793e(C73795g c73795g, InterfaceC78121j interfaceC78121j, C55706m c55706m) {
        this.f298129b = c73795g;
        this.f298130c = interfaceC78121j;
        this.f298131d = c55706m;
    }

    /* renamed from: D */
    public static void m232684D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f298123e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th4) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* renamed from: E */
    public static void m232685E(File file, String str, long j14) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f298123e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(m232691h(j14));
            outputStreamWriter.close();
        } catch (Throwable th4) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* renamed from: f */
    public static int m232690f(List<File> list, int i14) {
        int size = list.size();
        for (File file : list) {
            if (size <= i14) {
                break;
            }
            C73795g.m232718u(file);
            size--;
        }
        return size;
    }

    /* renamed from: h */
    public static long m232691h(long j14) {
        return j14 * 1000;
    }

    @NonNull
    /* renamed from: m */
    public static String m232692m(int i14, boolean z14) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i14)) + (z14 ? "_" : "");
    }

    @NonNull
    /* renamed from: o */
    public static String m232693o(@NonNull String str) {
        return str.substring(0, f298124f);
    }

    /* renamed from: s */
    public static boolean m232694s(@NonNull String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* renamed from: t */
    public static boolean m232695t(@NonNull File file, @NonNull String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* renamed from: v */
    public static int m232696v(@NonNull File file, @NonNull File file2) {
        return m232693o(file.getName()).compareTo(m232693o(file2.getName()));
    }

    @NonNull
    /* renamed from: y */
    public static String m232697y(@NonNull File file) throws IOException {
        byte[] bArr = new byte[Segment.SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i14 = fileInputStream.read(bArr);
                if (i14 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f298123e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i14);
            } catch (Throwable th4) {
                try {
                    fileInputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }
    }

    /* renamed from: A */
    public final void m232698A(String str, long j14) {
        boolean z14;
        List<File> listM232737r = this.f298129b.m232737r(str, f298127i);
        if (listM232737r.isEmpty()) {
            C40948g.m122788f().m122796i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listM232737r);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z14 = false;
            for (File file : listM232737r) {
                try {
                    arrayList.add(f298125g.m206079j(m232697y(file)));
                } catch (IOException e14) {
                    C40948g.m122788f().m122799l("Could not add event to report for " + file, e14);
                }
                if (z14 || m232694s(file.getName())) {
                    z14 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m232699B(this.f298129b.m232736q(str, "report"), arrayList, j14, z14, C60645p.m189406l(str, this.f298129b), this.f298131d.m173786d(str));
        } else {
            C40948g.m122788f().m122798k("Could not parse event files for session " + str);
        }
    }

    /* renamed from: B */
    public final void m232699B(@NonNull File file, @NonNull List<AbstractC62696f0.e.d> list, long j14, boolean z14, String str, String str2) {
        try {
            C65744j c65744j = f298125g;
            AbstractC62696f0 abstractC62696f0M195171r = c65744j.m206077L(m232697y(file)).m195175v(j14, z14, str).m195169p(str2).m195171r(list);
            AbstractC62696f0.e eVarMo195095n = abstractC62696f0M195171r.mo195095n();
            if (eVarMo195095n == null) {
                return;
            }
            C40948g.m122788f().m122790b("appQualitySessionId: " + str2);
            m232684D(z14 ? this.f298129b.m232731l(eVarMo195095n.mo195194i()) : this.f298129b.m232733n(eVarMo195095n.mo195194i()), c65744j.m206078M(abstractC62696f0M195171r));
        } catch (IOException e14) {
            C40948g.m122788f().m122799l("Could not synthesize final report file for " + file, e14);
        }
    }

    /* renamed from: C */
    public final int m232700C(String str, int i14) {
        List<File> listM232737r = this.f298129b.m232737r(str, new FilenameFilter() { // from class: tn3.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return C73793e.m232695t(file, str2);
            }
        });
        Collections.sort(listM232737r, new Comparator() { // from class: tn3.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C73793e.m232696v((File) obj, (File) obj2);
            }
        });
        return m232690f(listM232737r, i14);
    }

    /* renamed from: e */
    public final SortedSet<String> m232701e(String str) {
        this.f298129b.m232723d();
        SortedSet<String> sortedSetM232708p = m232708p();
        if (str != null) {
            sortedSetM232708p.remove(str);
        }
        if (sortedSetM232708p.size() > 8) {
            while (sortedSetM232708p.size() > 8) {
                String strLast = sortedSetM232708p.last();
                C40948g.m122788f().m122790b("Removing session over cap: " + strLast);
                this.f298129b.m232724e(strLast);
                sortedSetM232708p.remove(strLast);
            }
        }
        return sortedSetM232708p;
    }

    /* renamed from: g */
    public final void m232702g() {
        int i14 = this.f298130c.mo245428a().f320005a.f320017b;
        List<File> listM232707n = m232707n();
        int size = listM232707n.size();
        if (size <= i14) {
            return;
        }
        Iterator<File> it = listM232707n.subList(i14, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* renamed from: i */
    public void m232703i() {
        m232704j(this.f298129b.m232734o());
        m232704j(this.f298129b.m232732m());
        m232704j(this.f298129b.m232729j());
    }

    /* renamed from: j */
    public final void m232704j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* renamed from: k */
    public void m232705k(String str, long j14) {
        for (String str2 : m232701e(str)) {
            C40948g.m122788f().m122796i("Finalizing report for session " + str2);
            m232698A(str2, j14);
            this.f298129b.m232724e(str2);
        }
        m232702g();
    }

    /* renamed from: l */
    public void m232706l(String str, AbstractC62696f0.d dVar, AbstractC62696f0.a aVar) {
        File fileM232736q = this.f298129b.m232736q(str, "report");
        C40948g.m122788f().m122790b("Writing native session report for " + str + " to file: " + fileM232736q);
        m232714z(fileM232736q, dVar, str, aVar);
    }

    /* renamed from: n */
    public final List<File> m232707n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f298129b.m232732m());
        arrayList.addAll(this.f298129b.m232729j());
        Comparator<? super File> comparator = f298126h;
        Collections.sort(arrayList, comparator);
        List<File> listM232734o = this.f298129b.m232734o();
        Collections.sort(listM232734o, comparator);
        arrayList.addAll(listM232734o);
        return arrayList;
    }

    /* renamed from: p */
    public SortedSet<String> m232708p() {
        return new TreeSet(this.f298129b.m232725f()).descendingSet();
    }

    /* renamed from: q */
    public long m232709q(String str) {
        return this.f298129b.m232736q(str, "start-time").lastModified();
    }

    /* renamed from: r */
    public boolean m232710r() {
        return (this.f298129b.m232734o().isEmpty() && this.f298129b.m232732m().isEmpty() && this.f298129b.m232729j().isEmpty()) ? false : true;
    }

    @NonNull
    /* renamed from: u */
    public List<AbstractC55686c0> m232711u() {
        List<File> listM232707n = m232707n();
        ArrayList arrayList = new ArrayList();
        for (File file : listM232707n) {
            try {
                arrayList.add(AbstractC55686c0.m173685a(f298125g.m206077L(m232697y(file)), file.getName(), file));
            } catch (IOException e14) {
                C40948g.m122788f().m122799l("Could not load report file " + file + "; deleting", e14);
                file.delete();
            }
        }
        return arrayList;
    }

    /* renamed from: w */
    public void m232712w(@NonNull AbstractC62696f0.e.d dVar, @NonNull String str, boolean z14) {
        int i14 = this.f298130c.mo245428a().f320005a.f320016a;
        try {
            m232684D(this.f298129b.m232736q(str, m232692m(this.f298128a.getAndIncrement(), z14)), f298125g.m206080k(dVar));
        } catch (IOException e14) {
            C40948g.m122788f().m122799l("Could not persist event for session " + str, e14);
        }
        m232700C(str, i14);
    }

    /* renamed from: x */
    public void m232713x(@NonNull AbstractC62696f0 abstractC62696f0) {
        AbstractC62696f0.e eVarMo195095n = abstractC62696f0.mo195095n();
        if (eVarMo195095n == null) {
            C40948g.m122788f().m122790b("Could not get session for report");
            return;
        }
        String strMo195194i = eVarMo195095n.mo195194i();
        try {
            m232684D(this.f298129b.m232736q(strMo195194i, "report"), f298125g.m206078M(abstractC62696f0));
            m232685E(this.f298129b.m232736q(strMo195194i, "start-time"), "", eVarMo195095n.mo195197l());
        } catch (IOException e14) {
            C40948g.m122788f().m122791c("Could not persist report for session " + strMo195194i, e14);
        }
    }

    /* renamed from: z */
    public final void m232714z(@NonNull File file, @NonNull AbstractC62696f0.d dVar, @NonNull String str, AbstractC62696f0.a aVar) {
        String strM173786d = this.f298131d.m173786d(str);
        try {
            C65744j c65744j = f298125g;
            m232684D(this.f298129b.m232728i(str), c65744j.m206078M(c65744j.m206077L(m232697y(file)).m195174u(dVar).m195170q(aVar).m195169p(strM173786d)));
        } catch (IOException e14) {
            C40948g.m122788f().m122799l("Could not synthesize final native report file for " + file, e14);
        }
    }
}
