package com.salesforce.marketingcloud.util;

import android.annotation.SuppressLint;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.util.d */
/* loaded from: classes11.dex */
public final class C20348d implements Closeable {

    /* renamed from: A */
    private static final String f69637A = "READ";

    /* renamed from: o */
    static final String f69638o = "journal";

    /* renamed from: p */
    static final String f69639p = "journal.tmp";

    /* renamed from: q */
    static final String f69640q = "journal.bkp";

    /* renamed from: r */
    static final String f69641r = "libcore.io.DiskLruCache";

    /* renamed from: s */
    static final String f69642s = "1";

    /* renamed from: t */
    static final long f69643t = -1;

    /* renamed from: u */
    static final String f69644u = "[a-z0-9_-]{1,120}";

    /* renamed from: v */
    static final Pattern f69645v = Pattern.compile(f69644u);

    /* renamed from: w */
    static final OutputStream f69646w = new a();

    /* renamed from: x */
    private static final String f69647x = "CLEAN";

    /* renamed from: y */
    private static final String f69648y = "DIRTY";

    /* renamed from: z */
    private static final String f69649z = "REMOVE";

    /* renamed from: b */
    final File f69651b;

    /* renamed from: c */
    final int f69652c;

    /* renamed from: d */
    private final File f69653d;

    /* renamed from: e */
    private final File f69654e;

    /* renamed from: f */
    private final File f69655f;

    /* renamed from: g */
    private final int f69656g;

    /* renamed from: i */
    Writer f69658i;

    /* renamed from: j */
    int f69659j;

    /* renamed from: k */
    private long f69660k;

    /* renamed from: l */
    private long f69661l;

    /* renamed from: m */
    private long f69662m;

    /* renamed from: a */
    final ThreadPoolExecutor f69650a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: h */
    private final LinkedHashMap<String, d> f69657h = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: n */
    private final Callable<Void> f69663n = new b();

    /* renamed from: com.salesforce.marketingcloud.util.d$b */
    public class b implements Callable<Void> {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (C20348d.this) {
                try {
                    C20348d c20348d = C20348d.this;
                    if (c20348d.f69658i == null) {
                        return null;
                    }
                    c20348d.m59028l();
                    if (C20348d.this.m59025g()) {
                        C20348d.this.m59026j();
                        C20348d.this.f69659j = 0;
                    }
                    return null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.util.d$c */
    public final class c {

        /* renamed from: a */
        final d f69665a;

        /* renamed from: b */
        final boolean[] f69666b;

        /* renamed from: c */
        boolean f69667c;

        /* renamed from: d */
        private boolean f69668d;

        /* renamed from: com.salesforce.marketingcloud.util.d$c$a */
        public class a extends FilterOutputStream {
            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f69667c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f69667c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i14) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i14);
                } catch (IOException unused) {
                    c.this.f69667c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i14, int i15) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i14, i15);
                } catch (IOException unused) {
                    c.this.f69667c = true;
                }
            }
        }

        public c(d dVar) {
            this.f69665a = dVar;
            this.f69666b = dVar.f69673c ? null : new boolean[C20348d.this.f69652c];
        }

        /* renamed from: a */
        public void m59031a() throws IOException {
            C20348d.this.m59017a(this, false);
        }

        /* renamed from: b */
        public void m59034b() {
            if (this.f69668d) {
                return;
            }
            try {
                m59031a();
            } catch (IOException unused) {
            }
        }

        /* renamed from: c */
        public void m59036c() throws IOException {
            if (this.f69667c) {
                C20348d.this.m59017a(this, false);
                C20348d.this.m59022d(this.f69665a.f69671a);
            } else {
                C20348d.this.m59017a(this, true);
            }
            this.f69668d = true;
        }

        /* renamed from: a */
        public String m59030a(int i14) throws IOException {
            InputStream inputStreamM59033b = m59033b(i14);
            if (inputStreamM59033b != null) {
                return C20348d.m59006a(inputStreamM59033b);
            }
            return null;
        }

        /* renamed from: b */
        public InputStream m59033b(int i14) throws IOException {
            synchronized (C20348d.this) {
                d dVar = this.f69665a;
                if (dVar.f69674d != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.f69673c) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f69665a.m59038a(i14));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        /* renamed from: c */
        public OutputStream m59035c(int i14) throws IOException {
            FileOutputStream fileOutputStream;
            a aVar;
            if (i14 >= 0) {
                C20348d c20348d = C20348d.this;
                if (i14 < c20348d.f69652c) {
                    synchronized (c20348d) {
                        try {
                            d dVar = this.f69665a;
                            if (dVar.f69674d != this) {
                                throw new IllegalStateException();
                            }
                            if (!dVar.f69673c) {
                                this.f69666b[i14] = true;
                            }
                            File fileM59040b = dVar.m59040b(i14);
                            try {
                                fileOutputStream = new FileOutputStream(fileM59040b);
                            } catch (FileNotFoundException unused) {
                                C20348d.this.f69651b.mkdirs();
                                try {
                                    fileOutputStream = new FileOutputStream(fileM59040b);
                                } catch (FileNotFoundException unused2) {
                                    return C20348d.f69646w;
                                }
                            }
                            aVar = new a(fileOutputStream);
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    return aVar;
                }
            }
            throw new IllegalArgumentException("Expected index " + i14 + " to be greater than 0 and less than the maximum value count of " + C20348d.this.f69652c);
        }

        /* renamed from: a */
        public void m59032a(int i14, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(m59035c(i14), C20349e.f69684c);
                try {
                    outputStreamWriter2.write(str);
                    C20349e.m59047a(outputStreamWriter2);
                } catch (Throwable th4) {
                    th = th4;
                    outputStreamWriter = outputStreamWriter2;
                    C20349e.m59047a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.util.d$d */
    public final class d {

        /* renamed from: a */
        final String f69671a;

        /* renamed from: b */
        final long[] f69672b;

        /* renamed from: c */
        boolean f69673c;

        /* renamed from: d */
        c f69674d;

        /* renamed from: e */
        long f69675e;

        public d(String str) {
            this.f69671a = str;
            this.f69672b = new long[C20348d.this.f69652c];
        }

        /* renamed from: a */
        public File m59038a(int i14) {
            return new File(C20348d.this.f69651b, this.f69671a + TypeaheadConstants.DOT_VALUE + i14);
        }

        /* renamed from: b */
        public File m59040b(int i14) {
            return new File(C20348d.this.f69651b, this.f69671a + TypeaheadConstants.DOT_VALUE + i14 + ".tmp");
        }

        /* renamed from: a */
        public String m59039a() throws IOException {
            StringBuilder sb4 = new StringBuilder();
            for (long j14 : this.f69672b) {
                sb4.append(' ');
                sb4.append(j14);
            }
            return sb4.toString();
        }

        /* renamed from: b */
        public void m59041b(String[] strArr) throws IOException {
            if (strArr.length != C20348d.this.f69652c) {
                throw m59037a(strArr);
            }
            for (int i14 = 0; i14 < strArr.length; i14++) {
                try {
                    this.f69672b[i14] = Long.parseLong(strArr[i14]);
                } catch (NumberFormatException unused) {
                    throw m59037a(strArr);
                }
            }
        }

        /* renamed from: a */
        private IOException m59037a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.util.d$e */
    public final class e implements Closeable {

        /* renamed from: a */
        private final String f69677a;

        /* renamed from: b */
        private final long f69678b;

        /* renamed from: c */
        private final InputStream[] f69679c;

        /* renamed from: d */
        private final long[] f69680d;

        public e(String str, long j14, InputStream[] inputStreamArr, long[] jArr) {
            this.f69677a = str;
            this.f69678b = j14;
            this.f69679c = inputStreamArr;
            this.f69680d = jArr;
        }

        /* renamed from: a */
        public c m59042a() throws IOException {
            return C20348d.this.m59015a(this.f69677a, this.f69678b);
        }

        /* renamed from: b */
        public long m59044b(int i14) {
            return this.f69680d[i14];
        }

        /* renamed from: c */
        public String m59045c(int i14) throws IOException {
            return C20348d.m59006a(m59043a(i14));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.f69679c) {
                C20349e.m59047a((Closeable) inputStream);
            }
        }

        /* renamed from: a */
        public InputStream m59043a(int i14) {
            return this.f69679c[i14];
        }
    }

    private C20348d(File file, int i14, int i15, long j14) {
        this.f69651b = file;
        this.f69656g = i14;
        this.f69653d = new File(file, f69638o);
        this.f69654e = new File(file, f69639p);
        this.f69655f = new File(file, f69640q);
        this.f69652c = i15;
        this.f69660k = j14;
    }

    /* renamed from: a */
    private void m59007a() {
        if (this.f69658i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: h */
    private void m59012h() throws IOException {
        m59008a(this.f69654e);
        Iterator<d> it = this.f69657h.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i14 = 0;
            if (next.f69674d == null) {
                while (i14 < this.f69652c) {
                    this.f69661l += next.f69672b[i14];
                    i14++;
                }
            } else {
                next.f69674d = null;
                while (i14 < this.f69652c) {
                    m59008a(next.m59038a(i14));
                    m59008a(next.m59040b(i14));
                    i14++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: i */
    private void m59013i() throws IOException {
        C20353i c20353i = new C20353i(new FileInputStream(this.f69653d), C20349e.f69682a);
        try {
            String strM59067d = c20353i.m59067d();
            String strM59067d2 = c20353i.m59067d();
            String strM59067d3 = c20353i.m59067d();
            String strM59067d4 = c20353i.m59067d();
            String strM59067d5 = c20353i.m59067d();
            if (!f69641r.equals(strM59067d) || !f69642s.equals(strM59067d2) || !Integer.toString(this.f69656g).equals(strM59067d3) || !Integer.toString(this.f69652c).equals(strM59067d4) || !"".equals(strM59067d5)) {
                throw new IOException("unexpected journal header: [" + strM59067d + ", " + strM59067d2 + ", " + strM59067d4 + ", " + strM59067d5 + "]");
            }
            int i14 = 0;
            while (true) {
                try {
                    m59010c(c20353i.m59067d());
                    i14++;
                } catch (EOFException unused) {
                    this.f69659j = i14 - this.f69657h.size();
                    if (c20353i.m59065b()) {
                        m59026j();
                    } else {
                        this.f69658i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f69653d, true), C20349e.f69682a));
                    }
                    C20349e.m59047a(c20353i);
                    return;
                }
            }
        } catch (Throwable th4) {
            C20349e.m59047a(c20353i);
            throw th4;
        }
    }

    /* renamed from: b */
    public void m59019b() throws IOException {
        close();
        C20349e.m59048a(this.f69651b);
    }

    /* renamed from: c */
    public synchronized void m59020c() throws IOException {
        m59007a();
        m59028l();
        this.f69658i.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f69658i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f69657h.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f69674d;
                if (cVar != null) {
                    cVar.m59031a();
                }
            }
            m59028l();
            this.f69658i.close();
            this.f69658i = null;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: d */
    public File m59021d() {
        return this.f69651b;
    }

    /* renamed from: e */
    public synchronized long m59023e() {
        return this.f69660k;
    }

    /* renamed from: f */
    public synchronized boolean m59024f() {
        return this.f69658i == null;
    }

    /* renamed from: g */
    public boolean m59025g() {
        int i14 = this.f69659j;
        return i14 >= 2000 && i14 >= this.f69657h.size();
    }

    /* renamed from: j */
    public synchronized void m59026j() throws IOException {
        StringBuilder sb4;
        try {
            Writer writer = this.f69658i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f69654e), C20349e.f69682a));
            try {
                bufferedWriter.write(f69641r);
                bufferedWriter.write("\n");
                bufferedWriter.write(f69642s);
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f69656g));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f69652c));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f69657h.values()) {
                    if (dVar.f69674d != null) {
                        sb4 = new StringBuilder();
                        sb4.append("DIRTY ");
                        sb4.append(dVar.f69671a);
                        sb4.append('\n');
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append("CLEAN ");
                        sb4.append(dVar.f69671a);
                        sb4.append(dVar.m59039a());
                        sb4.append('\n');
                    }
                    bufferedWriter.write(sb4.toString());
                }
                bufferedWriter.close();
                if (this.f69653d.exists()) {
                    m59009a(this.f69653d, this.f69655f, true);
                }
                m59009a(this.f69654e, this.f69653d, false);
                this.f69655f.delete();
                this.f69658i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f69653d, true), C20349e.f69682a));
            } catch (Throwable th4) {
                bufferedWriter.close();
                throw th4;
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* renamed from: k */
    public synchronized long m59027k() {
        return this.f69661l;
    }

    /* renamed from: l */
    public void m59028l() throws IOException {
        while (this.f69661l > this.f69660k) {
            m59022d(this.f69657h.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: c */
    private void m59010c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i14 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i14);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i14);
            if (iIndexOf == 6 && str.startsWith(f69649z)) {
                this.f69657h.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i14, iIndexOf2);
        }
        d dVar = this.f69657h.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring);
            this.f69657h.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(f69647x)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f69673c = true;
            dVar.f69674d = null;
            dVar.m59041b(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(f69648y)) {
            dVar.f69674d = new c(dVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(f69637A)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: e */
    private void m59011e(String str) {
        if (f69645v.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* renamed from: a */
    public synchronized void m59017a(c cVar, boolean z14) throws IOException {
        d dVar = cVar.f69665a;
        if (dVar.f69674d != cVar) {
            throw new IllegalStateException();
        }
        if (z14 && !dVar.f69673c) {
            for (int i14 = 0; i14 < this.f69652c; i14++) {
                if (!cVar.f69666b[i14]) {
                    cVar.m59031a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i14);
                }
                if (!dVar.m59040b(i14).exists()) {
                    cVar.m59031a();
                    return;
                }
            }
        }
        for (int i15 = 0; i15 < this.f69652c; i15++) {
            File fileM59040b = dVar.m59040b(i15);
            if (!z14) {
                m59008a(fileM59040b);
            } else if (fileM59040b.exists()) {
                File fileM59038a = dVar.m59038a(i15);
                fileM59040b.renameTo(fileM59038a);
                long j14 = dVar.f69672b[i15];
                long length = fileM59038a.length();
                dVar.f69672b[i15] = length;
                this.f69661l = (this.f69661l - j14) + length;
            }
        }
        this.f69659j++;
        dVar.f69674d = null;
        if (dVar.f69673c || z14) {
            dVar.f69673c = true;
            this.f69658i.write("CLEAN " + dVar.f69671a + dVar.m59039a() + '\n');
            if (z14) {
                long j15 = this.f69662m;
                this.f69662m = 1 + j15;
                dVar.f69675e = j15;
            }
        } else {
            this.f69657h.remove(dVar.f69671a);
            this.f69658i.write("REMOVE " + dVar.f69671a + '\n');
        }
        this.f69658i.flush();
        if (this.f69661l > this.f69660k || m59025g()) {
            this.f69650a.submit(this.f69663n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.InputStream[]] */
    /* renamed from: b */
    public synchronized e m59018b(String str) throws Throwable {
        ?? fileInputStream;
        Throwable th4;
        C20348d c20348d;
        d dVar;
        ?? r102;
        try {
            m59007a();
            m59011e(str);
            dVar = this.f69657h.get(str);
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = this;
        }
        if (dVar == null) {
            return null;
        }
        if (!dVar.f69673c) {
            return null;
        }
        ?? r84 = new InputStream[this.f69652c];
        int i14 = 0;
        while (true) {
            try {
                try {
                    fileInputStream = this.f69652c;
                    if (i14 >= fileInputStream) {
                        break;
                    }
                    try {
                        fileInputStream = new FileInputStream(dVar.m59038a(i14));
                        r84[i14] = fileInputStream;
                        i14++;
                    } catch (Throwable th6) {
                        th4 = th6;
                        c20348d = this;
                    }
                    th4 = th6;
                    c20348d = this;
                } catch (Throwable th7) {
                    th = th7;
                    th4 = th;
                    c20348d = fileInputStream;
                    throw th4;
                }
            } catch (FileNotFoundException unused) {
                for (int i15 = 0; i15 < this.f69652c && (r102 = r84[i15]) != 0; i15++) {
                    C20349e.m59047a((Closeable) r102);
                }
                return null;
            }
            throw th4;
        }
        this.f69659j++;
        this.f69658i.append((CharSequence) ("READ " + str + '\n'));
        if (m59025g()) {
            this.f69650a.submit(this.f69663n);
        }
        return new e(str, dVar.f69675e, r84, dVar.f69672b);
    }

    /* renamed from: d */
    public synchronized boolean m59022d(String str) throws IOException {
        try {
            m59007a();
            m59011e(str);
            d dVar = this.f69657h.get(str);
            if (dVar != null && dVar.f69674d == null) {
                for (int i14 = 0; i14 < this.f69652c; i14++) {
                    File fileM59038a = dVar.m59038a(i14);
                    if (fileM59038a.exists() && !fileM59038a.delete()) {
                        throw new IOException("failed to delete " + fileM59038a);
                    }
                    long j14 = this.f69661l;
                    long[] jArr = dVar.f69672b;
                    this.f69661l = j14 - jArr[i14];
                    jArr[i14] = 0;
                }
                this.f69659j++;
                this.f69658i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f69657h.remove(str);
                if (m59025g()) {
                    this.f69650a.submit(this.f69663n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: a */
    private static void m59008a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public c m59014a(String str) throws IOException {
        return m59015a(str, -1L);
    }

    /* renamed from: a */
    public synchronized c m59015a(String str, long j14) throws IOException {
        m59007a();
        m59011e(str);
        d dVar = this.f69657h.get(str);
        if (j14 != -1 && (dVar == null || dVar.f69675e != j14)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(str);
            this.f69657h.put(str, dVar);
        } else if (dVar.f69674d != null) {
            return null;
        }
        c cVar = new c(dVar);
        dVar.f69674d = cVar;
        this.f69658i.write("DIRTY " + str + '\n');
        this.f69658i.flush();
        return cVar;
    }

    /* renamed from: a */
    public static String m59006a(InputStream inputStream) throws IOException {
        return C20349e.m59046a((Reader) new InputStreamReader(inputStream, C20349e.f69684c));
    }

    /* renamed from: a */
    public static C20348d m59005a(File file, int i14, int i15, long j14) throws IOException {
        if (j14 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i15 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, f69640q);
        if (file2.exists()) {
            File file3 = new File(file, f69638o);
            if (file3.exists()) {
                file2.delete();
            } else {
                m59009a(file2, file3, false);
            }
        }
        C20348d c20348d = new C20348d(file, i14, i15, j14);
        if (c20348d.f69653d.exists()) {
            try {
                c20348d.m59013i();
                c20348d.m59012h();
                return c20348d;
            } catch (IOException e14) {
                C20144g.m57928b("DiskLruCache", e14, "DiskLruCache %s is corrupt, removing.", file);
                c20348d.m59019b();
            }
        }
        file.mkdirs();
        C20348d c20348d2 = new C20348d(file, i14, i15, j14);
        c20348d2.m59026j();
        return c20348d2;
    }

    /* renamed from: a */
    private static void m59009a(File file, File file2, boolean z14) throws IOException {
        if (z14) {
            m59008a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized void m59016a(long j14) {
        this.f69660k = j14;
        this.f69650a.submit(this.f69663n);
    }

    /* renamed from: com.salesforce.marketingcloud.util.d$a */
    public class a extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i14) throws IOException {
        }
    }
}
