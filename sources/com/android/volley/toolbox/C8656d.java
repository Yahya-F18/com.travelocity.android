package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p376ka.C38984e;
import p376ka.C38993n;
import p376ka.InterfaceC38980a;

/* compiled from: DiskBasedCache.java */
/* renamed from: com.android.volley.toolbox.d */
/* loaded from: classes12.dex */
public class C8656d implements InterfaceC38980a {

    /* renamed from: a */
    public final Map<String, a> f43774a;

    /* renamed from: b */
    public long f43775b;

    /* renamed from: c */
    public final c f43776c;

    /* renamed from: d */
    public final int f43777d;

    /* compiled from: DiskBasedCache.java */
    /* renamed from: com.android.volley.toolbox.d$c */
    public interface c {
        File get();
    }

    public C8656d(c cVar, int i14) {
        this.f43774a = new LinkedHashMap(16, 0.75f, true);
        this.f43775b = 0L;
        this.f43776c = cVar;
        this.f43777d = i14;
    }

    /* renamed from: j */
    public static int m34938j(InputStream inputStream) throws IOException {
        int i14 = inputStream.read();
        if (i14 != -1) {
            return i14;
        }
        throw new EOFException();
    }

    /* renamed from: k */
    public static List<C38984e> m34939k(b bVar) throws IOException {
        int iM34940l = m34940l(bVar);
        if (iM34940l < 0) {
            throw new IOException("readHeaderList size=" + iM34940l);
        }
        List<C38984e> arrayList = iM34940l == 0 ? Collections.EMPTY_LIST : new ArrayList<>();
        for (int i14 = 0; i14 < iM34940l; i14++) {
            arrayList.add(new C38984e(m34942n(bVar).intern(), m34942n(bVar).intern()));
        }
        return arrayList;
    }

    /* renamed from: l */
    public static int m34940l(InputStream inputStream) throws IOException {
        return (m34938j(inputStream) << 24) | m34938j(inputStream) | (m34938j(inputStream) << 8) | (m34938j(inputStream) << 16);
    }

    /* renamed from: m */
    public static long m34941m(InputStream inputStream) throws IOException {
        return (m34938j(inputStream) & 255) | ((m34938j(inputStream) & 255) << 8) | ((m34938j(inputStream) & 255) << 16) | ((m34938j(inputStream) & 255) << 24) | ((m34938j(inputStream) & 255) << 32) | ((m34938j(inputStream) & 255) << 40) | ((m34938j(inputStream) & 255) << 48) | ((255 & m34938j(inputStream)) << 56);
    }

    /* renamed from: n */
    public static String m34942n(b bVar) throws IOException {
        return new String(m34943q(bVar, m34941m(bVar)), "UTF-8");
    }

    /* renamed from: q */
    public static byte[] m34943q(b bVar, long j14) throws IOException {
        long jM34963a = bVar.m34963a();
        if (j14 >= 0 && j14 <= jM34963a) {
            int i14 = (int) j14;
            if (i14 == j14) {
                byte[] bArr = new byte[i14];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j14 + ", maxLength=" + jM34963a);
    }

    /* renamed from: r */
    public static void m34944r(List<C38984e> list, OutputStream outputStream) throws IOException {
        if (list == null) {
            m34945s(outputStream, 0);
            return;
        }
        m34945s(outputStream, list.size());
        for (C38984e c38984e : list) {
            m34947u(outputStream, c38984e.m116466a());
            m34947u(outputStream, c38984e.m116467b());
        }
    }

    /* renamed from: s */
    public static void m34945s(OutputStream outputStream, int i14) throws IOException {
        outputStream.write(i14 & SuggestionResultType.REGION);
        outputStream.write((i14 >> 8) & SuggestionResultType.REGION);
        outputStream.write((i14 >> 16) & SuggestionResultType.REGION);
        outputStream.write((i14 >> 24) & SuggestionResultType.REGION);
    }

    /* renamed from: t */
    public static void m34946t(OutputStream outputStream, long j14) throws IOException {
        outputStream.write((byte) j14);
        outputStream.write((byte) (j14 >>> 8));
        outputStream.write((byte) (j14 >>> 16));
        outputStream.write((byte) (j14 >>> 24));
        outputStream.write((byte) (j14 >>> 32));
        outputStream.write((byte) (j14 >>> 40));
        outputStream.write((byte) (j14 >>> 48));
        outputStream.write((byte) (j14 >>> 56));
    }

    /* renamed from: u */
    public static void m34947u(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m34946t(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // p376ka.InterfaceC38980a
    /* renamed from: a */
    public synchronized void mo34948a(String str, boolean z14) {
        try {
            InterfaceC38980a.a aVar = get(str);
            if (aVar != null) {
                aVar.f151054f = 0L;
                if (z14) {
                    aVar.f151053e = 0L;
                }
                mo34949b(str, aVar);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p376ka.InterfaceC38980a
    /* renamed from: b */
    public synchronized void mo34949b(String str, InterfaceC38980a.a aVar) {
        BufferedOutputStream bufferedOutputStream;
        a aVar2;
        long j14 = this.f43775b;
        byte[] bArr = aVar.f151049a;
        long length = j14 + bArr.length;
        int i14 = this.f43777d;
        if (length <= i14 || bArr.length <= i14 * 0.9f) {
            File fileM34952e = m34952e(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(m34951d(fileM34952e));
                aVar2 = new a(str, aVar);
            } catch (IOException unused) {
                if (!fileM34952e.delete()) {
                    C38993n.m116491b("Could not clean up file %s", fileM34952e.getAbsolutePath());
                }
                m34954g();
            }
            if (!aVar2.m34962d(bufferedOutputStream)) {
                bufferedOutputStream.close();
                C38993n.m116491b("Failed to write header for %s", fileM34952e.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.f151049a);
            bufferedOutputStream.close();
            aVar2.f43778a = fileM34952e.length();
            m34956i(str, aVar2);
            m34955h();
        }
    }

    /* renamed from: c */
    public InputStream m34950c(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    /* renamed from: d */
    public OutputStream m34951d(File file) throws FileNotFoundException {
        return new FileOutputStream(file);
    }

    /* renamed from: e */
    public File m34952e(String str) {
        return new File(this.f43776c.get(), m34953f(str));
    }

    /* renamed from: f */
    public final String m34953f(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    /* renamed from: g */
    public final void m34954g() {
        if (this.f43776c.get().exists()) {
            return;
        }
        C38993n.m116491b("Re-initializing cache after external clearing.", new Object[0]);
        this.f43774a.clear();
        this.f43775b = 0L;
        initialize();
    }

    @Override // p376ka.InterfaceC38980a
    public synchronized InterfaceC38980a.a get(String str) {
        a aVar = this.f43774a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileM34952e = m34952e(str);
        try {
            b bVar = new b(new BufferedInputStream(m34950c(fileM34952e)), fileM34952e.length());
            try {
                a aVarM34960b = a.m34960b(bVar);
                if (TextUtils.equals(str, aVarM34960b.f43779b)) {
                    return aVar.m34961c(m34943q(bVar, bVar.m34963a()));
                }
                C38993n.m116491b("%s: key=%s, found=%s", fileM34952e.getAbsolutePath(), str, aVarM34960b.f43779b);
                m34958p(str);
                return null;
            } finally {
                bVar.close();
            }
        } catch (IOException e14) {
            C38993n.m116491b("%s: %s", fileM34952e.getAbsolutePath(), e14.toString());
            m34957o(str);
            return null;
        }
    }

    /* renamed from: h */
    public final void m34955h() {
        if (this.f43775b < this.f43777d) {
            return;
        }
        int i14 = 0;
        if (C38993n.f151113b) {
            C38993n.m116494e("Pruning old cache entries.", new Object[0]);
        }
        long j14 = this.f43775b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it = this.f43774a.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (m34952e(value.f43779b).delete()) {
                this.f43775b -= value.f43778a;
            } else {
                String str = value.f43779b;
                C38993n.m116491b("Could not delete cache entry for key=%s, filename=%s", str, m34953f(str));
            }
            it.remove();
            i14++;
            if (this.f43775b < this.f43777d * 0.9f) {
                break;
            }
        }
        if (C38993n.f151113b) {
            C38993n.m116494e("pruned %d files, %d bytes, %d ms", Integer.valueOf(i14), Long.valueOf(this.f43775b - j14), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    /* renamed from: i */
    public final void m34956i(String str, a aVar) {
        if (this.f43774a.containsKey(str)) {
            this.f43775b += aVar.f43778a - this.f43774a.get(str).f43778a;
        } else {
            this.f43775b += aVar.f43778a;
        }
        this.f43774a.put(str, aVar);
    }

    @Override // p376ka.InterfaceC38980a
    public synchronized void initialize() {
        long length;
        b bVar;
        File file = this.f43776c.get();
        if (!file.exists()) {
            if (!file.mkdirs()) {
                C38993n.m116492c("Unable to create cache dir %s", file.getAbsolutePath());
            }
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            try {
                length = file2.length();
                bVar = new b(new BufferedInputStream(m34950c(file2)), length);
            } catch (IOException unused) {
                file2.delete();
            }
            try {
                a aVarM34960b = a.m34960b(bVar);
                aVarM34960b.f43778a = length;
                m34956i(aVarM34960b.f43779b, aVarM34960b);
                bVar.close();
            } catch (Throwable th4) {
                bVar.close();
                throw th4;
            }
        }
    }

    /* renamed from: o */
    public synchronized void m34957o(String str) {
        boolean zDelete = m34952e(str).delete();
        m34958p(str);
        if (!zDelete) {
            C38993n.m116491b("Could not delete cache entry for key=%s, filename=%s", str, m34953f(str));
        }
    }

    /* renamed from: p */
    public final void m34958p(String str) {
        a aVarRemove = this.f43774a.remove(str);
        if (aVarRemove != null) {
            this.f43775b -= aVarRemove.f43778a;
        }
    }

    /* compiled from: DiskBasedCache.java */
    /* renamed from: com.android.volley.toolbox.d$b */
    public static class b extends FilterInputStream {

        /* renamed from: d */
        public final long f43786d;

        /* renamed from: e */
        public long f43787e;

        public b(InputStream inputStream, long j14) {
            super(inputStream);
            this.f43786d = j14;
        }

        /* renamed from: a */
        public long m34963a() {
            return this.f43786d - this.f43787e;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i14 = super.read();
            if (i14 != -1) {
                this.f43787e++;
            }
            return i14;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i14, int i15) throws IOException {
            int i16 = super.read(bArr, i14, i15);
            if (i16 != -1) {
                this.f43787e += i16;
            }
            return i16;
        }
    }

    public C8656d(c cVar) {
        this(cVar, 5242880);
    }

    /* compiled from: DiskBasedCache.java */
    /* renamed from: com.android.volley.toolbox.d$a */
    public static class a {

        /* renamed from: a */
        public long f43778a;

        /* renamed from: b */
        public final String f43779b;

        /* renamed from: c */
        public final String f43780c;

        /* renamed from: d */
        public final long f43781d;

        /* renamed from: e */
        public final long f43782e;

        /* renamed from: f */
        public final long f43783f;

        /* renamed from: g */
        public final long f43784g;

        /* renamed from: h */
        public final List<C38984e> f43785h;

        public a(String str, String str2, long j14, long j15, long j16, long j17, List<C38984e> list) {
            this.f43779b = str;
            this.f43780c = "".equals(str2) ? null : str2;
            this.f43781d = j14;
            this.f43782e = j15;
            this.f43783f = j16;
            this.f43784g = j17;
            this.f43785h = list;
        }

        /* renamed from: a */
        public static List<C38984e> m34959a(InterfaceC38980a.a aVar) {
            List<C38984e> list = aVar.f151056h;
            return list != null ? list : C8657e.m34971h(aVar.f151055g);
        }

        /* renamed from: b */
        public static a m34960b(b bVar) throws IOException {
            if (C8656d.m34940l(bVar) == 538247942) {
                return new a(C8656d.m34942n(bVar), C8656d.m34942n(bVar), C8656d.m34941m(bVar), C8656d.m34941m(bVar), C8656d.m34941m(bVar), C8656d.m34941m(bVar), C8656d.m34939k(bVar));
            }
            throw new IOException();
        }

        /* renamed from: c */
        public InterfaceC38980a.a m34961c(byte[] bArr) {
            InterfaceC38980a.a aVar = new InterfaceC38980a.a();
            aVar.f151049a = bArr;
            aVar.f151050b = this.f43780c;
            aVar.f151051c = this.f43781d;
            aVar.f151052d = this.f43782e;
            aVar.f151053e = this.f43783f;
            aVar.f151054f = this.f43784g;
            aVar.f151055g = C8657e.m34972i(this.f43785h);
            aVar.f151056h = Collections.unmodifiableList(this.f43785h);
            return aVar;
        }

        /* renamed from: d */
        public boolean m34962d(OutputStream outputStream) throws IOException {
            try {
                C8656d.m34945s(outputStream, 538247942);
                C8656d.m34947u(outputStream, this.f43779b);
                String str = this.f43780c;
                if (str == null) {
                    str = "";
                }
                C8656d.m34947u(outputStream, str);
                C8656d.m34946t(outputStream, this.f43781d);
                C8656d.m34946t(outputStream, this.f43782e);
                C8656d.m34946t(outputStream, this.f43783f);
                C8656d.m34946t(outputStream, this.f43784g);
                C8656d.m34944r(this.f43785h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e14) {
                C38993n.m116491b("%s", e14.toString());
                return false;
            }
        }

        public a(String str, InterfaceC38980a.a aVar) {
            this(str, aVar.f151050b, aVar.f151051c, aVar.f151052d, aVar.f151053e, aVar.f151054f, m34959a(aVar));
        }
    }
}
