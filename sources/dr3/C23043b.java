package dr3;

import gr3.InterfaceC30614a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* compiled from: DiskLruCache.java */
/* renamed from: dr3.b */
/* loaded from: classes11.dex */
public final class C23043b implements Closeable {

    /* renamed from: v */
    public static final Pattern f79843v = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: w */
    public static final Sink f79844w = new c();

    /* renamed from: d */
    public final InterfaceC30614a f79845d;

    /* renamed from: e */
    public final File f79846e;

    /* renamed from: f */
    public final File f79847f;

    /* renamed from: g */
    public final File f79848g;

    /* renamed from: h */
    public final File f79849h;

    /* renamed from: i */
    public final int f79850i;

    /* renamed from: j */
    public long f79851j;

    /* renamed from: k */
    public final int f79852k;

    /* renamed from: m */
    public BufferedSink f79854m;

    /* renamed from: o */
    public int f79856o;

    /* renamed from: p */
    public boolean f79857p;

    /* renamed from: q */
    public boolean f79858q;

    /* renamed from: r */
    public boolean f79859r;

    /* renamed from: t */
    public final Executor f79861t;

    /* renamed from: l */
    public long f79853l = 0;

    /* renamed from: n */
    public final LinkedHashMap<String, e> f79855n = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: s */
    public long f79860s = 0;

    /* renamed from: u */
    public final Runnable f79862u = new a();

    /* compiled from: DiskLruCache.java */
    /* renamed from: dr3.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C23043b.this) {
                if ((!C23043b.this.f79858q) || C23043b.this.f79859r) {
                    return;
                }
                try {
                    C23043b.this.m67496q0();
                    if (C23043b.this.m67488Z()) {
                        C23043b.this.m67493m0();
                        C23043b.this.f79856o = 0;
                    }
                } catch (IOException e14) {
                    throw new RuntimeException(e14);
                }
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: dr3.b$b */
    public class b extends C23044c {
        public b(Sink sink) {
            super(sink);
        }

        @Override // dr3.C23044c
        /* renamed from: a */
        public void mo67500a(IOException iOException) {
            C23043b.this.f79857p = true;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: dr3.b$d */
    public final class d {

        /* renamed from: a */
        public final e f79865a;

        /* renamed from: b */
        public final boolean[] f79866b;

        /* renamed from: c */
        public boolean f79867c;

        /* renamed from: d */
        public boolean f79868d;

        /* compiled from: DiskLruCache.java */
        /* renamed from: dr3.b$d$a */
        public class a extends C23044c {
            public a(Sink sink) {
                super(sink);
            }

            @Override // dr3.C23044c
            /* renamed from: a */
            public void mo67500a(IOException iOException) {
                synchronized (C23043b.this) {
                    d.this.f79867c = true;
                }
            }
        }

        public /* synthetic */ d(C23043b c23043b, e eVar, a aVar) {
            this(eVar);
        }

        /* renamed from: a */
        public void m67504a() throws IOException {
            synchronized (C23043b.this) {
                C23043b.this.m67499z(this, false);
            }
        }

        /* renamed from: e */
        public void m67505e() throws IOException {
            synchronized (C23043b.this) {
                try {
                    if (this.f79867c) {
                        C23043b.this.m67499z(this, false);
                        C23043b.this.m67495o0(this.f79865a);
                    } else {
                        C23043b.this.m67499z(this, true);
                    }
                    this.f79868d = true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: f */
        public Sink m67506f(int i14) throws IOException {
            a aVar;
            synchronized (C23043b.this) {
                try {
                    if (this.f79865a.f79876f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f79865a.f79875e) {
                        this.f79866b[i14] = true;
                    }
                    try {
                        aVar = new a(C23043b.this.f79845d.sink(this.f79865a.f79874d[i14]));
                    } catch (FileNotFoundException unused) {
                        return C23043b.f79844w;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return aVar;
        }

        public d(e eVar) {
            this.f79865a = eVar;
            this.f79866b = eVar.f79875e ? null : new boolean[C23043b.this.f79852k];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: dr3.b$e */
    public final class e {

        /* renamed from: a */
        public final String f79871a;

        /* renamed from: b */
        public final long[] f79872b;

        /* renamed from: c */
        public final File[] f79873c;

        /* renamed from: d */
        public final File[] f79874d;

        /* renamed from: e */
        public boolean f79875e;

        /* renamed from: f */
        public d f79876f;

        /* renamed from: g */
        public long f79877g;

        public /* synthetic */ e(C23043b c23043b, String str, a aVar) {
            this(str);
        }

        /* renamed from: l */
        public final IOException m67518l(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: m */
        public final void m67519m(String[] strArr) throws IOException {
            if (strArr.length != C23043b.this.f79852k) {
                throw m67518l(strArr);
            }
            for (int i14 = 0; i14 < strArr.length; i14++) {
                try {
                    this.f79872b[i14] = Long.parseLong(strArr[i14]);
                } catch (NumberFormatException unused) {
                    throw m67518l(strArr);
                }
            }
        }

        /* renamed from: n */
        public f m67520n() throws IOException {
            Source source;
            if (!Thread.holdsLock(C23043b.this)) {
                throw new AssertionError();
            }
            Source[] sourceArr = new Source[C23043b.this.f79852k];
            long[] jArr = (long[]) this.f79872b.clone();
            for (int i14 = 0; i14 < C23043b.this.f79852k; i14++) {
                try {
                    sourceArr[i14] = C23043b.this.f79845d.source(this.f79873c[i14]);
                } catch (FileNotFoundException unused) {
                    for (int i15 = 0; i15 < C23043b.this.f79852k && (source = sourceArr[i15]) != null; i15++) {
                        C23051j.m67548c(source);
                    }
                    return null;
                }
            }
            return new f(C23043b.this, this.f79871a, this.f79877g, sourceArr, jArr, null);
        }

        /* renamed from: o */
        public void m67521o(BufferedSink bufferedSink) throws IOException {
            for (long j14 : this.f79872b) {
                bufferedSink.writeByte(32).writeDecimalLong(j14);
            }
        }

        public e(String str) {
            this.f79871a = str;
            this.f79872b = new long[C23043b.this.f79852k];
            this.f79873c = new File[C23043b.this.f79852k];
            this.f79874d = new File[C23043b.this.f79852k];
            StringBuilder sb4 = new StringBuilder(str);
            sb4.append('.');
            int length = sb4.length();
            for (int i14 = 0; i14 < C23043b.this.f79852k; i14++) {
                sb4.append(i14);
                this.f79873c[i14] = new File(C23043b.this.f79846e, sb4.toString());
                sb4.append(".tmp");
                this.f79874d[i14] = new File(C23043b.this.f79846e, sb4.toString());
                sb4.setLength(length);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: dr3.b$f */
    public final class f implements Closeable {

        /* renamed from: d */
        public final String f79879d;

        /* renamed from: e */
        public final long f79880e;

        /* renamed from: f */
        public final Source[] f79881f;

        /* renamed from: g */
        public final long[] f79882g;

        public /* synthetic */ f(C23043b c23043b, String str, long j14, Source[] sourceArr, long[] jArr, a aVar) {
            this(str, j14, sourceArr, jArr);
        }

        /* renamed from: a */
        public d m67522a() throws IOException {
            return C23043b.this.m67485O(this.f79879d, this.f79880e);
        }

        /* renamed from: b */
        public Source m67523b(int i14) {
            return this.f79881f[i14];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (Source source : this.f79881f) {
                C23051j.m67548c(source);
            }
        }

        public f(String str, long j14, Source[] sourceArr, long[] jArr) {
            this.f79879d = str;
            this.f79880e = j14;
            this.f79881f = sourceArr;
            this.f79882g = jArr;
        }
    }

    public C23043b(InterfaceC30614a interfaceC30614a, File file, int i14, int i15, long j14, Executor executor) {
        this.f79845d = interfaceC30614a;
        this.f79846e = file;
        this.f79850i = i14;
        this.f79847f = new File(file, "journal");
        this.f79848g = new File(file, "journal.tmp");
        this.f79849h = new File(file, "journal.bkp");
        this.f79852k = i15;
        this.f79851j = j14;
        this.f79861t = executor;
    }

    /* renamed from: A */
    public static C23043b m67468A(InterfaceC30614a interfaceC30614a, File file, int i14, int i15, long j14) {
        if (j14 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i15 > 0) {
            return new C23043b(interfaceC30614a, file, i14, i15, j14, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C23051j.m67564s("OkHttp DiskLruCache", true)));
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    /* renamed from: I */
    public void m67483I() throws IOException {
        close();
        this.f79845d.deleteContents(this.f79846e);
    }

    /* renamed from: J */
    public d m67484J(String str) throws IOException {
        return m67485O(str, -1L);
    }

    /* renamed from: O */
    public final synchronized d m67485O(String str, long j14) throws IOException {
        m67487Y();
        m67498y();
        m67497t0(str);
        e eVar = this.f79855n.get(str);
        a aVar = null;
        if (j14 != -1 && (eVar == null || eVar.f79877g != j14)) {
            return null;
        }
        if (eVar != null && eVar.f79876f != null) {
            return null;
        }
        this.f79854m.writeUtf8("DIRTY").writeByte(32).writeUtf8(str).writeByte(10);
        this.f79854m.flush();
        if (this.f79857p) {
            return null;
        }
        if (eVar == null) {
            eVar = new e(this, str, aVar);
            this.f79855n.put(str, eVar);
        }
        d dVar = new d(this, eVar, aVar);
        eVar.f79876f = dVar;
        return dVar;
    }

    /* renamed from: Q */
    public synchronized f m67486Q(String str) throws IOException {
        m67487Y();
        m67498y();
        m67497t0(str);
        e eVar = this.f79855n.get(str);
        if (eVar != null && eVar.f79875e) {
            f fVarM67520n = eVar.m67520n();
            if (fVarM67520n == null) {
                return null;
            }
            this.f79856o++;
            this.f79854m.writeUtf8("READ").writeByte(32).writeUtf8(str).writeByte(10);
            if (m67488Z()) {
                this.f79861t.execute(this.f79862u);
            }
            return fVarM67520n;
        }
        return null;
    }

    /* renamed from: Y */
    public synchronized void m67487Y() throws IOException {
        try {
            if (this.f79858q) {
                return;
            }
            if (this.f79845d.exists(this.f79849h)) {
                if (this.f79845d.exists(this.f79847f)) {
                    this.f79845d.delete(this.f79849h);
                } else {
                    this.f79845d.rename(this.f79849h, this.f79847f);
                }
            }
            if (this.f79845d.exists(this.f79847f)) {
                try {
                    m67491k0();
                    m67490i0();
                    this.f79858q = true;
                    return;
                } catch (IOException e14) {
                    C23049h.m67534f().m67540i("DiskLruCache " + this.f79846e + " is corrupt: " + e14.getMessage() + ", removing");
                    m67483I();
                    this.f79859r = false;
                }
            }
            m67493m0();
            this.f79858q = true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: Z */
    public final boolean m67488Z() {
        int i14 = this.f79856o;
        return i14 >= 2000 && i14 >= this.f79855n.size();
    }

    /* renamed from: c0 */
    public final BufferedSink m67489c0() throws FileNotFoundException {
        return Okio.buffer(new b(this.f79845d.appendingSink(this.f79847f)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f79858q && !this.f79859r) {
                for (e eVar : (e[]) this.f79855n.values().toArray(new e[this.f79855n.size()])) {
                    if (eVar.f79876f != null) {
                        eVar.f79876f.m67504a();
                    }
                }
                m67496q0();
                this.f79854m.close();
                this.f79854m = null;
                this.f79859r = true;
                return;
            }
            this.f79859r = true;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: i0 */
    public final void m67490i0() throws IOException {
        this.f79845d.delete(this.f79848g);
        Iterator<e> it = this.f79855n.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i14 = 0;
            if (next.f79876f == null) {
                while (i14 < this.f79852k) {
                    this.f79853l += next.f79872b[i14];
                    i14++;
                }
            } else {
                next.f79876f = null;
                while (i14 < this.f79852k) {
                    this.f79845d.delete(next.f79873c[i14]);
                    this.f79845d.delete(next.f79874d[i14]);
                    i14++;
                }
                it.remove();
            }
        }
    }

    public synchronized boolean isClosed() {
        return this.f79859r;
    }

    /* renamed from: k0 */
    public final void m67491k0() throws IOException {
        BufferedSource bufferedSourceBuffer = Okio.buffer(this.f79845d.source(this.f79847f));
        try {
            String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = bufferedSourceBuffer.readUtf8LineStrict();
            if (!"libcore.io.DiskLruCache".equals(utf8LineStrict) || !"1".equals(utf8LineStrict2) || !Integer.toString(this.f79850i).equals(utf8LineStrict3) || !Integer.toString(this.f79852k).equals(utf8LineStrict4) || !"".equals(utf8LineStrict5)) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + "]");
            }
            int i14 = 0;
            while (true) {
                try {
                    m67492l0(bufferedSourceBuffer.readUtf8LineStrict());
                    i14++;
                } catch (EOFException unused) {
                    this.f79856o = i14 - this.f79855n.size();
                    if (bufferedSourceBuffer.exhausted()) {
                        this.f79854m = m67489c0();
                    } else {
                        m67493m0();
                    }
                    C23051j.m67548c(bufferedSourceBuffer);
                    return;
                }
            }
        } catch (Throwable th4) {
            C23051j.m67548c(bufferedSourceBuffer);
            throw th4;
        }
    }

    /* renamed from: l0 */
    public final void m67492l0(String str) throws IOException {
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
                this.f79855n.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i14, iIndexOf2);
        }
        e eVar = this.f79855n.get(strSubstring);
        a aVar = null;
        if (eVar == null) {
            eVar = new e(this, strSubstring, aVar);
            this.f79855n.put(strSubstring, eVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            eVar.f79875e = true;
            eVar.f79876f = null;
            eVar.m67519m(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            eVar.f79876f = new d(this, eVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: m0 */
    public final synchronized void m67493m0() throws IOException {
        try {
            BufferedSink bufferedSink = this.f79854m;
            if (bufferedSink != null) {
                bufferedSink.close();
            }
            BufferedSink bufferedSinkBuffer = Okio.buffer(this.f79845d.sink(this.f79848g));
            try {
                bufferedSinkBuffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
                bufferedSinkBuffer.writeUtf8("1").writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.f79850i).writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.f79852k).writeByte(10);
                bufferedSinkBuffer.writeByte(10);
                for (e eVar : this.f79855n.values()) {
                    if (eVar.f79876f != null) {
                        bufferedSinkBuffer.writeUtf8("DIRTY").writeByte(32);
                        bufferedSinkBuffer.writeUtf8(eVar.f79871a);
                        bufferedSinkBuffer.writeByte(10);
                    } else {
                        bufferedSinkBuffer.writeUtf8("CLEAN").writeByte(32);
                        bufferedSinkBuffer.writeUtf8(eVar.f79871a);
                        eVar.m67521o(bufferedSinkBuffer);
                        bufferedSinkBuffer.writeByte(10);
                    }
                }
                bufferedSinkBuffer.close();
                if (this.f79845d.exists(this.f79847f)) {
                    this.f79845d.rename(this.f79847f, this.f79849h);
                }
                this.f79845d.rename(this.f79848g, this.f79847f);
                this.f79845d.delete(this.f79849h);
                this.f79854m = m67489c0();
                this.f79857p = false;
            } catch (Throwable th4) {
                bufferedSinkBuffer.close();
                throw th4;
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* renamed from: n0 */
    public synchronized boolean m67494n0(String str) throws IOException {
        m67487Y();
        m67498y();
        m67497t0(str);
        e eVar = this.f79855n.get(str);
        if (eVar == null) {
            return false;
        }
        return m67495o0(eVar);
    }

    /* renamed from: o0 */
    public final boolean m67495o0(e eVar) throws IOException {
        if (eVar.f79876f != null) {
            eVar.f79876f.f79867c = true;
        }
        for (int i14 = 0; i14 < this.f79852k; i14++) {
            this.f79845d.delete(eVar.f79873c[i14]);
            this.f79853l -= eVar.f79872b[i14];
            eVar.f79872b[i14] = 0;
        }
        this.f79856o++;
        this.f79854m.writeUtf8("REMOVE").writeByte(32).writeUtf8(eVar.f79871a).writeByte(10);
        this.f79855n.remove(eVar.f79871a);
        if (m67488Z()) {
            this.f79861t.execute(this.f79862u);
        }
        return true;
    }

    /* renamed from: q0 */
    public final void m67496q0() throws IOException {
        while (this.f79853l > this.f79851j) {
            m67495o0(this.f79855n.values().iterator().next());
        }
    }

    /* renamed from: t0 */
    public final void m67497t0(String str) {
        if (f79843v.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* renamed from: y */
    public final synchronized void m67498y() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: z */
    public final synchronized void m67499z(d dVar, boolean z14) throws IOException {
        e eVar = dVar.f79865a;
        if (eVar.f79876f != dVar) {
            throw new IllegalStateException();
        }
        if (z14 && !eVar.f79875e) {
            for (int i14 = 0; i14 < this.f79852k; i14++) {
                if (!dVar.f79866b[i14]) {
                    dVar.m67504a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i14);
                }
                if (!this.f79845d.exists(eVar.f79874d[i14])) {
                    dVar.m67504a();
                    return;
                }
            }
        }
        for (int i15 = 0; i15 < this.f79852k; i15++) {
            File file = eVar.f79874d[i15];
            if (!z14) {
                this.f79845d.delete(file);
            } else if (this.f79845d.exists(file)) {
                File file2 = eVar.f79873c[i15];
                this.f79845d.rename(file, file2);
                long j14 = eVar.f79872b[i15];
                long size = this.f79845d.size(file2);
                eVar.f79872b[i15] = size;
                this.f79853l = (this.f79853l - j14) + size;
            }
        }
        this.f79856o++;
        eVar.f79876f = null;
        if (eVar.f79875e || z14) {
            eVar.f79875e = true;
            this.f79854m.writeUtf8("CLEAN").writeByte(32);
            this.f79854m.writeUtf8(eVar.f79871a);
            eVar.m67521o(this.f79854m);
            this.f79854m.writeByte(10);
            if (z14) {
                long j15 = this.f79860s;
                this.f79860s = 1 + j15;
                eVar.f79877g = j15;
            }
        } else {
            this.f79855n.remove(eVar.f79871a);
            this.f79854m.writeUtf8("REMOVE").writeByte(32);
            this.f79854m.writeUtf8(eVar.f79871a);
            this.f79854m.writeByte(10);
        }
        this.f79854m.flush();
        if (this.f79853l > this.f79851j || m67488Z()) {
            this.f79861t.execute(this.f79862u);
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: dr3.b$c */
    public static class c implements Sink {
        @Override // okio.Sink
        /* renamed from: timeout */
        public Timeout getTimeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j14) throws IOException {
            buffer.skip(j14);
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
        }
    }
}
