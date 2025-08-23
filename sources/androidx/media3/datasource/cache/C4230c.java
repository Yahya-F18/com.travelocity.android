package androidx.media3.datasource.cache;

import android.database.SQLException;
import android.os.ConditionVariable;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.datasource.cache.Cache;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import p310i5.InterfaceC33654a;
import p371k5.C38692a;
import p371k5.C38693b;
import p371k5.C38696e;
import p371k5.C38697f;
import p371k5.C38698g;
import p371k5.C38700i;
import p371k5.C38705n;
import p371k5.InterfaceC38699h;

/* compiled from: SimpleCache.java */
/* renamed from: androidx.media3.datasource.cache.c */
/* loaded from: classes.dex */
public final class C4230c implements Cache {

    /* renamed from: l */
    public static final HashSet<File> f23207l = new HashSet<>();

    /* renamed from: a */
    public final File f23208a;

    /* renamed from: b */
    public final InterfaceC4229b f23209b;

    /* renamed from: c */
    public final C38698g f23210c;

    /* renamed from: d */
    public final C38693b f23211d;

    /* renamed from: e */
    public final HashMap<String, ArrayList<Cache.InterfaceC4226a>> f23212e;

    /* renamed from: f */
    public final Random f23213f;

    /* renamed from: g */
    public final boolean f23214g;

    /* renamed from: h */
    public long f23215h;

    /* renamed from: i */
    public long f23216i;

    /* renamed from: j */
    public boolean f23217j;

    /* renamed from: k */
    public Cache.CacheException f23218k;

    /* compiled from: SimpleCache.java */
    /* renamed from: androidx.media3.datasource.cache.c$a */
    public class a extends Thread {

        /* renamed from: d */
        public final /* synthetic */ ConditionVariable f23219d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f23219d = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (C4230c.this) {
                this.f23219d.open();
                C4230c.this.m19526p();
                C4230c.this.f23209b.mo19515d();
            }
        }
    }

    public C4230c(File file, InterfaceC4229b interfaceC4229b, InterfaceC33654a interfaceC33654a) {
        this(file, interfaceC4229b, interfaceC33654a, null, false, false);
    }

    /* renamed from: m */
    public static void m19518m(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        C4203p.m19337c("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    /* renamed from: n */
    public static long m19519n(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* renamed from: r */
    public static long m19520r(File[] fileArr) {
        int length = fileArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            File file = fileArr[i14];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m19522w(name);
                } catch (NumberFormatException unused) {
                    C4203p.m19337c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* renamed from: s */
    public static synchronized boolean m19521s(File file) {
        return f23207l.add(file.getAbsoluteFile());
    }

    /* renamed from: w */
    public static long m19522w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: a */
    public synchronized InterfaceC38699h mo19480a(String str) {
        C4176a.m19076g(!this.f23217j);
        return this.f23210c.m115711j(str);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: b */
    public synchronized void mo19481b(C38696e c38696e) {
        C4176a.m19076g(!this.f23217j);
        C38697f c38697f = (C38697f) C4176a.m19074e(this.f23210c.m115709g(c38696e.f149631d));
        c38697f.m115695l(c38696e.f149632e);
        this.f23210c.m115715p(c38697f.f149638b);
        notifyAll();
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: c */
    public synchronized void mo19482c(C38696e c38696e) {
        C4176a.m19076g(!this.f23217j);
        m19531x(c38696e);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: d */
    public synchronized C38696e mo19483d(String str, long j14, long j15) throws InterruptedException, Cache.CacheException {
        C38696e c38696eMo19486g;
        C4176a.m19076g(!this.f23217j);
        m19524l();
        while (true) {
            c38696eMo19486g = mo19486g(str, j14, j15);
            if (c38696eMo19486g == null) {
                wait();
            }
        }
        return c38696eMo19486g;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: e */
    public synchronized File mo19484e(String str, long j14, long j15) throws Throwable {
        Throwable th4;
        C4230c c4230c;
        C38697f c38697fM115709g;
        File file;
        try {
            try {
                C4176a.m19076g(!this.f23217j);
                m19524l();
                c38697fM115709g = this.f23210c.m115709g(str);
                C4176a.m19074e(c38697fM115709g);
                C4176a.m19076g(c38697fM115709g.m115690g(j14, j15));
                if (!this.f23208a.exists()) {
                    try {
                        m19518m(this.f23208a);
                        m19532y();
                    } catch (Throwable th5) {
                        th4 = th5;
                        c4230c = this;
                        throw th4;
                    }
                }
                this.f23209b.mo19514b(this, str, j14, j15);
                file = new File(this.f23208a, Integer.toString(this.f23213f.nextInt(10)));
                if (!file.exists()) {
                    m19518m(file);
                }
            } catch (Throwable th6) {
                th = th6;
                c4230c = this;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        return C38705n.m115764r(file, c38697fM115709g.f149637a, j14, System.currentTimeMillis());
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: f */
    public synchronized void mo19485f(String str, C38700i c38700i) throws Cache.CacheException {
        C4176a.m19076g(!this.f23217j);
        m19524l();
        this.f23210c.m115707e(str, c38700i);
        try {
            this.f23210c.m115717s();
        } catch (IOException e14) {
            throw new Cache.CacheException(e14);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: g */
    public synchronized C38696e mo19486g(String str, long j14, long j15) throws Cache.CacheException {
        C4176a.m19076g(!this.f23217j);
        m19524l();
        C38705n c38705nM19525o = m19525o(str, j14, j15);
        if (c38705nM19525o.f149634g) {
            return m19533z(str, c38705nM19525o);
        }
        if (this.f23210c.m115713m(str).m115692i(j14, c38705nM19525o.f149633f)) {
            return c38705nM19525o;
        }
        return null;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* renamed from: h */
    public synchronized void mo19487h(File file, long j14) throws Cache.CacheException {
        boolean z14 = true;
        C4176a.m19076g(!this.f23217j);
        if (file.exists()) {
            if (j14 == 0) {
                file.delete();
                return;
            }
            C38705n c38705n = (C38705n) C4176a.m19074e(C38705n.m115761m(file, j14, this.f23210c));
            C38697f c38697f = (C38697f) C4176a.m19074e(this.f23210c.m115709g(c38705n.f149631d));
            C4176a.m19076g(c38697f.m115690g(c38705n.f149632e, c38705n.f149633f));
            long jM115739c = InterfaceC38699h.m115739c(c38697f.m115686c());
            if (jM115739c != -1) {
                if (c38705n.f149632e + c38705n.f149633f > jM115739c) {
                    z14 = false;
                }
                C4176a.m19076g(z14);
            }
            if (this.f23211d == null) {
                m19523k(c38705n);
                this.f23210c.m115717s();
                notifyAll();
                return;
            }
            try {
                this.f23211d.m115678h(file.getName(), c38705n.f149633f, c38705n.f149636i);
                m19523k(c38705n);
                try {
                    this.f23210c.m115717s();
                    notifyAll();
                    return;
                } catch (IOException e14) {
                    throw new Cache.CacheException(e14);
                }
            } catch (IOException e15) {
                throw new Cache.CacheException(e15);
            }
        }
    }

    /* renamed from: k */
    public final void m19523k(C38705n c38705n) {
        this.f23210c.m115713m(c38705n.f149631d).m115684a(c38705n);
        this.f23216i += c38705n.f149633f;
        m19528t(c38705n);
    }

    /* renamed from: l */
    public synchronized void m19524l() throws Cache.CacheException {
        Cache.CacheException cacheException = this.f23218k;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    /* renamed from: o */
    public final C38705n m19525o(String str, long j14, long j15) {
        C38705n c38705nM115687d;
        C38697f c38697fM115709g = this.f23210c.m115709g(str);
        if (c38697fM115709g == null) {
            return C38705n.m115762p(str, j14, j15);
        }
        while (true) {
            c38705nM115687d = c38697fM115709g.m115687d(j14, j15);
            if (!c38705nM115687d.f149634g || ((File) C4176a.m19074e(c38705nM115687d.f149635h)).length() == c38705nM115687d.f149633f) {
                break;
            }
            m19532y();
        }
        return c38705nM115687d;
    }

    /* renamed from: p */
    public final void m19526p() {
        if (!this.f23208a.exists()) {
            try {
                m19518m(this.f23208a);
            } catch (Cache.CacheException e14) {
                this.f23218k = e14;
                return;
            }
        }
        File[] fileArrListFiles = this.f23208a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f23208a;
            C4203p.m19337c("SimpleCache", str);
            this.f23218k = new Cache.CacheException(str);
            return;
        }
        long jM19520r = m19520r(fileArrListFiles);
        this.f23215h = jM19520r;
        if (jM19520r == -1) {
            try {
                this.f23215h = m19519n(this.f23208a);
            } catch (IOException e15) {
                String str2 = "Failed to create cache UID: " + this.f23208a;
                C4203p.m19338d("SimpleCache", str2, e15);
                this.f23218k = new Cache.CacheException(str2, e15);
                return;
            }
        }
        try {
            this.f23210c.m115714n(this.f23215h);
            C38693b c38693b = this.f23211d;
            if (c38693b != null) {
                c38693b.m115675e(this.f23215h);
                Map<String, C38692a> mapM115673b = this.f23211d.m115673b();
                m19527q(this.f23208a, true, fileArrListFiles, mapM115673b);
                this.f23211d.m115677g(mapM115673b.keySet());
            } else {
                m19527q(this.f23208a, true, fileArrListFiles, null);
            }
            this.f23210c.m115716r();
            try {
                this.f23210c.m115717s();
            } catch (IOException e16) {
                C4203p.m19338d("SimpleCache", "Storing index file failed", e16);
            }
        } catch (IOException e17) {
            String str3 = "Failed to initialize cache indices: " + this.f23208a;
            C4203p.m19338d("SimpleCache", str3, e17);
            this.f23218k = new Cache.CacheException(str3, e17);
        }
    }

    /* renamed from: q */
    public final void m19527q(File file, boolean z14, File[] fileArr, Map<String, C38692a> map) {
        long j14;
        long j15;
        if (fileArr == null || fileArr.length == 0) {
            if (z14) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z14 && name.indexOf(46) == -1) {
                m19527q(file2, false, file2.listFiles(), map);
            } else if (!z14 || (!C38698g.m115703o(name) && !name.endsWith(".uid"))) {
                C38692a c38692aRemove = map != null ? map.remove(name) : null;
                if (c38692aRemove != null) {
                    j14 = c38692aRemove.f149625a;
                    j15 = c38692aRemove.f149626b;
                } else {
                    j14 = -1;
                    j15 = -9223372036854775807L;
                }
                C38705n c38705nM115760l = C38705n.m115760l(file2, j14, j15, this.f23210c);
                if (c38705nM115760l != null) {
                    m19523k(c38705nM115760l);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: t */
    public final void m19528t(C38705n c38705n) {
        ArrayList<Cache.InterfaceC4226a> arrayList = this.f23212e.get(c38705n.f149631d);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo19489e(this, c38705n);
            }
        }
        this.f23209b.mo19489e(this, c38705n);
    }

    /* renamed from: u */
    public final void m19529u(C38696e c38696e) {
        ArrayList<Cache.InterfaceC4226a> arrayList = this.f23212e.get(c38696e.f149631d);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo19490f(this, c38696e);
            }
        }
        this.f23209b.mo19490f(this, c38696e);
    }

    /* renamed from: v */
    public final void m19530v(C38705n c38705n, C38696e c38696e) {
        ArrayList<Cache.InterfaceC4226a> arrayList = this.f23212e.get(c38705n.f149631d);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo19488c(this, c38705n, c38696e);
            }
        }
        this.f23209b.mo19488c(this, c38705n, c38696e);
    }

    /* renamed from: x */
    public final void m19531x(C38696e c38696e) {
        C38697f c38697fM115709g = this.f23210c.m115709g(c38696e.f149631d);
        if (c38697fM115709g == null || !c38697fM115709g.m115693j(c38696e)) {
            return;
        }
        this.f23216i -= c38696e.f149633f;
        if (this.f23211d != null) {
            String name = ((File) C4176a.m19074e(c38696e.f149635h)).getName();
            try {
                this.f23211d.m115676f(name);
            } catch (IOException unused) {
                C4203p.m19342h("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f23210c.m115715p(c38697fM115709g.f149638b);
        m19529u(c38696e);
    }

    /* renamed from: y */
    public final void m19532y() {
        ArrayList arrayList = new ArrayList();
        Iterator<C38697f> it = this.f23210c.m115710h().iterator();
        while (it.hasNext()) {
            Iterator<C38705n> it4 = it.next().m115688e().iterator();
            while (it4.hasNext()) {
                C38705n next = it4.next();
                if (((File) C4176a.m19074e(next.f149635h)).length() != next.f149633f) {
                    arrayList.add(next);
                }
            }
        }
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            m19531x((C38696e) arrayList.get(i14));
        }
    }

    /* renamed from: z */
    public final C38705n m19533z(String str, C38705n c38705n) throws SQLException {
        boolean z14;
        if (!this.f23214g) {
            return c38705n;
        }
        String name = ((File) C4176a.m19074e(c38705n.f149635h)).getName();
        long j14 = c38705n.f149633f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C38693b c38693b = this.f23211d;
        if (c38693b != null) {
            try {
                c38693b.m115678h(name, j14, jCurrentTimeMillis);
            } catch (IOException unused) {
                C4203p.m19342h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z14 = false;
        } else {
            z14 = true;
        }
        C38705n c38705nM115694k = ((C38697f) C4176a.m19074e(this.f23210c.m115709g(str))).m115694k(c38705n, jCurrentTimeMillis, z14);
        m19530v(c38705n, c38705nM115694k);
        return c38705nM115694k;
    }

    public C4230c(File file, InterfaceC4229b interfaceC4229b, InterfaceC33654a interfaceC33654a, byte[] bArr, boolean z14, boolean z15) {
        this(file, interfaceC4229b, new C38698g(interfaceC33654a, file, bArr, z14, z15), (interfaceC33654a == null || z15) ? null : new C38693b(interfaceC33654a));
    }

    public C4230c(File file, InterfaceC4229b interfaceC4229b, C38698g c38698g, C38693b c38693b) {
        if (m19521s(file)) {
            this.f23208a = file;
            this.f23209b = interfaceC4229b;
            this.f23210c = c38698g;
            this.f23211d = c38693b;
            this.f23212e = new HashMap<>();
            this.f23213f = new Random();
            this.f23214g = interfaceC4229b.mo19513a();
            this.f23215h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
