package pn3;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import kn3.C40948g;
import kotlin.C76896e1;
import nn3.C55698i;
import okio.Segment;
import on3.C57977f;
import pn3.C60645p;
import qn3.AbstractC62696f0;
import tn3.C73795g;

/* compiled from: UserMetadata.java */
/* renamed from: pn3.p */
/* loaded from: classes10.dex */
public class C60645p {

    /* renamed from: a */
    public final C60636g f241086a;

    /* renamed from: b */
    public final C57977f f241087b;

    /* renamed from: c */
    public String f241088c;

    /* renamed from: d */
    public final a f241089d = new a(false);

    /* renamed from: e */
    public final a f241090e = new a(true);

    /* renamed from: f */
    public final C60640k f241091f = new C60640k(128);

    /* renamed from: g */
    public final AtomicMarkableReference<String> f241092g = new AtomicMarkableReference<>(null, false);

    /* compiled from: UserMetadata.java */
    /* renamed from: pn3.p$a */
    public class a {

        /* renamed from: a */
        public final AtomicMarkableReference<C60634e> f241093a;

        /* renamed from: b */
        public final AtomicReference<Runnable> f241094b = new AtomicReference<>(null);

        /* renamed from: c */
        public final boolean f241095c;

        public a(boolean z14) {
            this.f241095c = z14;
            this.f241093a = new AtomicMarkableReference<>(new C60634e(64, z14 ? Segment.SIZE : 1024), false);
        }

        /* renamed from: a */
        public static /* synthetic */ void m189417a(a aVar) throws Throwable {
            aVar.f241094b.set(null);
            aVar.m189420d();
        }

        /* renamed from: b */
        public Map<String, String> m189418b() {
            return this.f241093a.getReference().m189332a();
        }

        /* renamed from: c */
        public final void m189419c() {
            Runnable runnable = new Runnable() { // from class: pn3.o
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C60645p.a.m189417a(this.f241085d);
                }
            };
            if (C76896e1.m240924a(this.f241094b, null, runnable)) {
                C60645p.this.f241087b.diskWrite.m181325d(runnable);
            }
        }

        /* renamed from: d */
        public final void m189420d() throws Throwable {
            Map<String, String> mapM189332a;
            synchronized (this) {
                try {
                    if (this.f241093a.isMarked()) {
                        mapM189332a = this.f241093a.getReference().m189332a();
                        AtomicMarkableReference<C60634e> atomicMarkableReference = this.f241093a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    } else {
                        mapM189332a = null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (mapM189332a != null) {
                C60645p.this.f241086a.m189360r(C60645p.this.f241088c, mapM189332a, this.f241095c);
            }
        }

        /* renamed from: e */
        public boolean m189421e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.f241093a.getReference().m189334d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<C60634e> atomicMarkableReference = this.f241093a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    m189419c();
                    return true;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public C60645p(String str, C73795g c73795g, C57977f c57977f) {
        this.f241088c = str;
        this.f241086a = new C60636g(c73795g);
        this.f241087b = c57977f;
    }

    /* renamed from: c */
    public static /* synthetic */ void m189401c(C60645p c60645p, String str, Map map, List list) throws Throwable {
        if (c60645p.m189410j() != null) {
            c60645p.f241086a.m189362t(str, c60645p.m189410j());
        }
        if (!map.isEmpty()) {
            c60645p.f241086a.m189359q(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        c60645p.f241086a.m189361s(str, list);
    }

    /* renamed from: k */
    public static C60645p m189405k(String str, C73795g c73795g, C57977f c57977f) {
        C60636g c60636g = new C60636g(c73795g);
        C60645p c60645p = new C60645p(str, c73795g, c57977f);
        c60645p.f241089d.f241093a.getReference().m189335e(c60636g.m189356i(str, false));
        c60645p.f241090e.f241093a.getReference().m189335e(c60636g.m189356i(str, true));
        c60645p.f241092g.set(c60636g.m189358k(str), false);
        c60645p.f241091f.m189398c(c60636g.m189357j(str));
        return c60645p;
    }

    /* renamed from: l */
    public static String m189406l(String str, C73795g c73795g) {
        return new C60636g(c73795g).m189358k(str);
    }

    /* renamed from: g */
    public Map<String, String> m189407g(Map<String, String> map) {
        if (map.isEmpty()) {
            return this.f241089d.m189418b();
        }
        HashMap map2 = new HashMap(this.f241089d.m189418b());
        int i14 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strM189331c = C60634e.m189331c(entry.getKey(), 1024);
            if (map2.size() < 64 || map2.containsKey(strM189331c)) {
                map2.put(strM189331c, C60634e.m189331c(entry.getValue(), 1024));
            } else {
                i14++;
            }
        }
        if (i14 > 0) {
            C40948g.m122788f().m122798k("Ignored " + i14 + " keys when adding event specific keys. Maximum allowable: 1024");
        }
        return Collections.unmodifiableMap(map2);
    }

    /* renamed from: h */
    public Map<String, String> m189408h() {
        return this.f241090e.m189418b();
    }

    /* renamed from: i */
    public List<AbstractC62696f0.e.d.AbstractC90083e> m189409i() {
        return this.f241091f.m189396a();
    }

    /* renamed from: j */
    public String m189410j() {
        return this.f241092g.getReference();
    }

    /* renamed from: m */
    public final void m189411m() throws Throwable {
        boolean z14;
        String strM189410j;
        synchronized (this.f241092g) {
            try {
                z14 = false;
                if (this.f241092g.isMarked()) {
                    strM189410j = m189410j();
                    this.f241092g.set(strM189410j, false);
                    z14 = true;
                } else {
                    strM189410j = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z14) {
            this.f241086a.m189362t(this.f241088c, strM189410j);
        }
    }

    /* renamed from: n */
    public boolean m189412n(String str, String str2) {
        return this.f241089d.m189421e(str, str2);
    }

    /* renamed from: o */
    public boolean m189413o(String str, String str2) {
        return this.f241090e.m189421e(str, str2);
    }

    /* renamed from: p */
    public void m189414p(final String str) {
        synchronized (this.f241088c) {
            this.f241088c = str;
            final Map<String, String> mapM189418b = this.f241089d.m189418b();
            final List<AbstractC60639j> listM189397b = this.f241091f.m189397b();
            this.f241087b.diskWrite.m181325d(new Runnable() { // from class: pn3.l
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C60645p.m189401c(this.f241078d, str, mapM189418b, listM189397b);
                }
            });
        }
    }

    /* renamed from: q */
    public void m189415q(String str) {
        String strM189331c = C60634e.m189331c(str, 1024);
        synchronized (this.f241092g) {
            try {
                if (C55698i.m173756y(strM189331c, this.f241092g.getReference())) {
                    return;
                }
                this.f241092g.set(strM189331c, true);
                this.f241087b.diskWrite.m181325d(new Runnable() { // from class: pn3.n
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f241084d.m189411m();
                    }
                });
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: r */
    public boolean m189416r(List<AbstractC60639j> list) {
        synchronized (this.f241091f) {
            try {
                if (!this.f241091f.m189398c(list)) {
                    return false;
                }
                final List<AbstractC60639j> listM189397b = this.f241091f.m189397b();
                this.f241087b.diskWrite.m181325d(new Runnable() { // from class: pn3.m
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        C60645p c60645p = this.f241082d;
                        c60645p.f241086a.m189361s(c60645p.f241088c, listM189397b);
                    }
                });
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
