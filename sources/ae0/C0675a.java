package ae0;

import android.annotation.TargetApi;
import android.os.StrictMode;
import com.google.android.gms.maps.model.PinConfig;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DiskLruCache.java */
/* renamed from: ae0.a */
/* loaded from: classes17.dex */
public final class C0675a implements Closeable {

    /* renamed from: d */
    public final File f3234d;

    /* renamed from: e */
    public final File f3235e;

    /* renamed from: f */
    public final File f3236f;

    /* renamed from: g */
    public final File f3237g;

    /* renamed from: h */
    public final int f3238h;

    /* renamed from: i */
    public long f3239i;

    /* renamed from: j */
    public final int f3240j;

    /* renamed from: l */
    public Writer f3242l;

    /* renamed from: n */
    public int f3244n;

    /* renamed from: k */
    public long f3241k = 0;

    /* renamed from: m */
    public final LinkedHashMap<String, d> f3243m = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: o */
    public long f3245o = 0;

    /* renamed from: p */
    public final ThreadPoolExecutor f3246p = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: q */
    public final Callable<Void> f3247q = new a();

    /* compiled from: DiskLruCache.java */
    /* renamed from: ae0.a$a */
    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (C0675a.this) {
                try {
                    if (C0675a.this.f3242l == null) {
                        return null;
                    }
                    C0675a.this.m2130k0();
                    if (C0675a.this.m2124I()) {
                        C0675a.this.m2128Z();
                        C0675a.this.f3244n = 0;
                    }
                    return null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: ae0.a$b */
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: ae0.a$c */
    public final class c {

        /* renamed from: a */
        public final d f3249a;

        /* renamed from: b */
        public final boolean[] f3250b;

        /* renamed from: c */
        public boolean f3251c;

        public /* synthetic */ c(C0675a c0675a, d dVar, a aVar) {
            this(dVar);
        }

        /* renamed from: a */
        public void m2139a() throws IOException {
            C0675a.this.m2132r(this, false);
        }

        /* renamed from: b */
        public void m2140b() {
            if (this.f3251c) {
                return;
            }
            try {
                m2139a();
            } catch (IOException unused) {
            }
        }

        /* renamed from: e */
        public void m2141e() throws IOException {
            C0675a.this.m2132r(this, true);
            this.f3251c = true;
        }

        /* renamed from: f */
        public File m2142f(int i14) throws IOException {
            File fileM2153k;
            synchronized (C0675a.this) {
                try {
                    if (this.f3249a.f3258f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f3249a.f3257e) {
                        this.f3250b[i14] = true;
                    }
                    fileM2153k = this.f3249a.m2153k(i14);
                    C0675a.this.f3234d.mkdirs();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return fileM2153k;
        }

        public c(d dVar) {
            this.f3249a = dVar;
            this.f3250b = dVar.f3257e ? null : new boolean[C0675a.this.f3240j];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: ae0.a$d */
    public final class d {

        /* renamed from: a */
        public final String f3253a;

        /* renamed from: b */
        public final long[] f3254b;

        /* renamed from: c */
        public File[] f3255c;

        /* renamed from: d */
        public File[] f3256d;

        /* renamed from: e */
        public boolean f3257e;

        /* renamed from: f */
        public c f3258f;

        /* renamed from: g */
        public long f3259g;

        public /* synthetic */ d(C0675a c0675a, String str, a aVar) {
            this(str);
        }

        /* renamed from: j */
        public File m2152j(int i14) {
            return this.f3255c[i14];
        }

        /* renamed from: k */
        public File m2153k(int i14) {
            return this.f3256d[i14];
        }

        /* renamed from: l */
        public String m2154l() throws IOException {
            StringBuilder sb4 = new StringBuilder();
            for (long j14 : this.f3254b) {
                sb4.append(' ');
                sb4.append(j14);
            }
            return sb4.toString();
        }

        /* renamed from: m */
        public final IOException m2155m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: n */
        public final void m2156n(String[] strArr) throws IOException {
            if (strArr.length != C0675a.this.f3240j) {
                throw m2155m(strArr);
            }
            for (int i14 = 0; i14 < strArr.length; i14++) {
                try {
                    this.f3254b[i14] = Long.parseLong(strArr[i14]);
                } catch (NumberFormatException unused) {
                    throw m2155m(strArr);
                }
            }
        }

        public d(String str) {
            this.f3253a = str;
            this.f3254b = new long[C0675a.this.f3240j];
            this.f3255c = new File[C0675a.this.f3240j];
            this.f3256d = new File[C0675a.this.f3240j];
            StringBuilder sb4 = new StringBuilder(str);
            sb4.append('.');
            int length = sb4.length();
            for (int i14 = 0; i14 < C0675a.this.f3240j; i14++) {
                sb4.append(i14);
                this.f3255c[i14] = new File(C0675a.this.f3234d, sb4.toString());
                sb4.append(".tmp");
                this.f3256d[i14] = new File(C0675a.this.f3234d, sb4.toString());
                sb4.setLength(length);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: ae0.a$e */
    public final class e {

        /* renamed from: a */
        public final String f3261a;

        /* renamed from: b */
        public final long f3262b;

        /* renamed from: c */
        public final long[] f3263c;

        /* renamed from: d */
        public final File[] f3264d;

        public /* synthetic */ e(C0675a c0675a, String str, long j14, File[] fileArr, long[] jArr, a aVar) {
            this(str, j14, fileArr, jArr);
        }

        /* renamed from: a */
        public File m2157a(int i14) {
            return this.f3264d[i14];
        }

        public e(String str, long j14, File[] fileArr, long[] jArr) {
            this.f3261a = str;
            this.f3262b = j14;
            this.f3264d = fileArr;
            this.f3263c = jArr;
        }
    }

    public C0675a(File file, int i14, int i15, long j14) {
        this.f3234d = file;
        this.f3238h = i14;
        this.f3235e = new File(file, "journal");
        this.f3236f = new File(file, "journal.tmp");
        this.f3237g = new File(file, "journal.bkp");
        this.f3240j = i15;
        this.f3239i = j14;
    }

    /* renamed from: J */
    public static C0675a m2110J(File file, int i14, int i15, long j14) throws IOException {
        if (j14 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i15 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m2119i0(file2, file3, false);
            }
        }
        C0675a c0675a = new C0675a(file, i14, i15, j14);
        if (c0675a.f3235e.exists()) {
            try {
                c0675a.m2126Q();
                c0675a.m2125O();
                return c0675a;
            } catch (IOException e14) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e14.getMessage() + ", removing");
                c0675a.m2133s();
            }
        }
        file.mkdirs();
        C0675a c0675a2 = new C0675a(file, i14, i15, j14);
        c0675a2.m2128Z();
        return c0675a2;
    }

    /* renamed from: i0 */
    public static void m2119i0(File file, File file2, boolean z14) throws IOException {
        if (z14) {
            m2121v(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: m */
    public static void m2120m(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: v */
    public static void m2121v(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: z */
    public static void m2122z(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: A */
    public synchronized e m2123A(String str) throws Throwable {
        C0675a c0675a;
        Throwable th4;
        try {
            try {
                m2131l();
                d dVar = this.f3243m.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f3257e) {
                    return null;
                }
                for (File file : dVar.f3255c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th5) {
                        th4 = th5;
                        c0675a = this;
                        throw th4;
                    }
                }
                this.f3244n++;
                this.f3242l.append((CharSequence) "READ");
                this.f3242l.append(' ');
                this.f3242l.append((CharSequence) str);
                this.f3242l.append('\n');
                if (m2124I()) {
                    this.f3246p.submit(this.f3247q);
                }
                return new e(this, str, dVar.f3259g, dVar.f3255c, dVar.f3254b, null);
            } catch (Throwable th6) {
                th = th6;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
            c0675a = this;
            th4 = th;
            throw th4;
        }
    }

    /* renamed from: I */
    public final boolean m2124I() {
        int i14 = this.f3244n;
        return i14 >= 2000 && i14 >= this.f3243m.size();
    }

    /* renamed from: O */
    public final void m2125O() throws IOException {
        m2121v(this.f3236f);
        Iterator<d> it = this.f3243m.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i14 = 0;
            if (next.f3258f == null) {
                while (i14 < this.f3240j) {
                    this.f3241k += next.f3254b[i14];
                    i14++;
                }
            } else {
                next.f3258f = null;
                while (i14 < this.f3240j) {
                    m2121v(next.m2152j(i14));
                    m2121v(next.m2153k(i14));
                    i14++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: Q */
    public final void m2126Q() throws IOException {
        C0676b c0676b = new C0676b(new FileInputStream(this.f3235e), C0677c.f3272a);
        try {
            String strM2161d = c0676b.m2161d();
            String strM2161d2 = c0676b.m2161d();
            String strM2161d3 = c0676b.m2161d();
            String strM2161d4 = c0676b.m2161d();
            String strM2161d5 = c0676b.m2161d();
            if (!"libcore.io.DiskLruCache".equals(strM2161d) || !"1".equals(strM2161d2) || !Integer.toString(this.f3238h).equals(strM2161d3) || !Integer.toString(this.f3240j).equals(strM2161d4) || !"".equals(strM2161d5)) {
                throw new IOException("unexpected journal header: [" + strM2161d + ", " + strM2161d2 + ", " + strM2161d4 + ", " + strM2161d5 + "]");
            }
            int i14 = 0;
            while (true) {
                try {
                    m2127Y(c0676b.m2161d());
                    i14++;
                } catch (EOFException unused) {
                    this.f3244n = i14 - this.f3243m.size();
                    if (c0676b.m2160c()) {
                        m2128Z();
                    } else {
                        this.f3242l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3235e, true), C0677c.f3272a));
                    }
                    C0677c.m2162a(c0676b);
                    return;
                }
            }
        } catch (Throwable th4) {
            C0677c.m2162a(c0676b);
            throw th4;
        }
    }

    /* renamed from: Y */
    public final void m2127Y(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i14 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i14);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i14);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f3243m.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i14, iIndexOf2);
        }
        d dVar = this.f3243m.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f3243m.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f3257e = true;
            dVar.f3258f = null;
            dVar.m2156n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f3258f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: Z */
    public final synchronized void m2128Z() throws IOException {
        try {
            Writer writer = this.f3242l;
            if (writer != null) {
                m2120m(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3236f), C0677c.f3272a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f3238h));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f3240j));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f3243m.values()) {
                    if (dVar.f3258f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f3253a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f3253a + dVar.m2154l() + '\n');
                    }
                }
                m2120m(bufferedWriter);
                if (this.f3235e.exists()) {
                    m2119i0(this.f3235e, this.f3237g, true);
                }
                m2119i0(this.f3236f, this.f3235e, false);
                this.f3237g.delete();
                this.f3242l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3235e, true), C0677c.f3272a));
            } catch (Throwable th4) {
                m2120m(bufferedWriter);
                throw th4;
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* renamed from: c0 */
    public synchronized boolean m2129c0(String str) throws IOException {
        try {
            m2131l();
            d dVar = this.f3243m.get(str);
            if (dVar != null && dVar.f3258f == null) {
                for (int i14 = 0; i14 < this.f3240j; i14++) {
                    File fileM2152j = dVar.m2152j(i14);
                    if (fileM2152j.exists() && !fileM2152j.delete()) {
                        throw new IOException("failed to delete " + fileM2152j);
                    }
                    this.f3241k -= dVar.f3254b[i14];
                    dVar.f3254b[i14] = 0;
                }
                this.f3244n++;
                this.f3242l.append((CharSequence) "REMOVE");
                this.f3242l.append(' ');
                this.f3242l.append((CharSequence) str);
                this.f3242l.append('\n');
                this.f3243m.remove(str);
                if (m2124I()) {
                    this.f3246p.submit(this.f3247q);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f3242l == null) {
                return;
            }
            Iterator it = new ArrayList(this.f3243m.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f3258f != null) {
                    dVar.f3258f.m2139a();
                }
            }
            m2130k0();
            m2120m(this.f3242l);
            this.f3242l = null;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: k0 */
    public final void m2130k0() throws IOException {
        while (this.f3241k > this.f3239i) {
            m2129c0(this.f3243m.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: l */
    public final void m2131l() {
        if (this.f3242l == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: r */
    public final synchronized void m2132r(c cVar, boolean z14) throws IOException {
        d dVar = cVar.f3249a;
        if (dVar.f3258f != cVar) {
            throw new IllegalStateException();
        }
        if (z14 && !dVar.f3257e) {
            for (int i14 = 0; i14 < this.f3240j; i14++) {
                if (!cVar.f3250b[i14]) {
                    cVar.m2139a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i14);
                }
                if (!dVar.m2153k(i14).exists()) {
                    cVar.m2139a();
                    return;
                }
            }
        }
        for (int i15 = 0; i15 < this.f3240j; i15++) {
            File fileM2153k = dVar.m2153k(i15);
            if (!z14) {
                m2121v(fileM2153k);
            } else if (fileM2153k.exists()) {
                File fileM2152j = dVar.m2152j(i15);
                fileM2153k.renameTo(fileM2152j);
                long j14 = dVar.f3254b[i15];
                long length = fileM2152j.length();
                dVar.f3254b[i15] = length;
                this.f3241k = (this.f3241k - j14) + length;
            }
        }
        this.f3244n++;
        dVar.f3258f = null;
        if (dVar.f3257e || z14) {
            dVar.f3257e = true;
            this.f3242l.append((CharSequence) "CLEAN");
            this.f3242l.append(' ');
            this.f3242l.append((CharSequence) dVar.f3253a);
            this.f3242l.append((CharSequence) dVar.m2154l());
            this.f3242l.append('\n');
            if (z14) {
                long j15 = this.f3245o;
                this.f3245o = 1 + j15;
                dVar.f3259g = j15;
            }
        } else {
            this.f3243m.remove(dVar.f3253a);
            this.f3242l.append((CharSequence) "REMOVE");
            this.f3242l.append(' ');
            this.f3242l.append((CharSequence) dVar.f3253a);
            this.f3242l.append('\n');
        }
        m2122z(this.f3242l);
        if (this.f3241k > this.f3239i || m2124I()) {
            this.f3246p.submit(this.f3247q);
        }
    }

    /* renamed from: s */
    public void m2133s() throws IOException {
        close();
        C0677c.m2163b(this.f3234d);
    }

    /* renamed from: x */
    public c m2134x(String str) throws IOException {
        return m2135y(str, -1L);
    }

    /* renamed from: y */
    public final synchronized c m2135y(String str, long j14) throws IOException {
        m2131l();
        d dVar = this.f3243m.get(str);
        a aVar = null;
        if (j14 != -1 && (dVar == null || dVar.f3259g != j14)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f3243m.put(str, dVar);
        } else if (dVar.f3258f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f3258f = cVar;
        this.f3242l.append((CharSequence) "DIRTY");
        this.f3242l.append(' ');
        this.f3242l.append((CharSequence) str);
        this.f3242l.append('\n');
        m2122z(this.f3242l);
        return cVar;
    }
}
