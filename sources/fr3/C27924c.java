package fr3;

import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import cr3.C20561d;
import cr3.C20573p;
import cr3.C20578u;
import cr3.C20580w;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* compiled from: CacheStrategy.java */
/* renamed from: fr3.c */
/* loaded from: classes11.dex */
public final class C27924c {

    /* renamed from: a */
    public final C20578u f103363a;

    /* renamed from: b */
    public final C20580w f103364b;

    /* compiled from: CacheStrategy.java */
    /* renamed from: fr3.c$b */
    public static class b {

        /* renamed from: a */
        public final long f103365a;

        /* renamed from: b */
        public final C20578u f103366b;

        /* renamed from: c */
        public final C20580w f103367c;

        /* renamed from: d */
        public Date f103368d;

        /* renamed from: e */
        public String f103369e;

        /* renamed from: f */
        public Date f103370f;

        /* renamed from: g */
        public String f103371g;

        /* renamed from: h */
        public Date f103372h;

        /* renamed from: i */
        public long f103373i;

        /* renamed from: j */
        public long f103374j;

        /* renamed from: k */
        public String f103375k;

        /* renamed from: l */
        public int f103376l;

        public b(long j14, C20578u c20578u, C20580w c20580w) {
            this.f103376l = -1;
            this.f103365a = j14;
            this.f103366b = c20578u;
            this.f103367c = c20580w;
            if (c20580w != null) {
                C20573p c20573pM60324s = c20580w.m60324s();
                int iM60164f = c20573pM60324s.m60164f();
                for (int i14 = 0; i14 < iM60164f; i14++) {
                    String strM60162d = c20573pM60324s.m60162d(i14);
                    String strM60165g = c20573pM60324s.m60165g(i14);
                    if ("Date".equalsIgnoreCase(strM60162d)) {
                        this.f103368d = C27928g.m83166b(strM60165g);
                        this.f103369e = strM60165g;
                    } else if ("Expires".equalsIgnoreCase(strM60162d)) {
                        this.f103372h = C27928g.m83166b(strM60165g);
                    } else if ("Last-Modified".equalsIgnoreCase(strM60162d)) {
                        this.f103370f = C27928g.m83166b(strM60165g);
                        this.f103371g = strM60165g;
                    } else if ("ETag".equalsIgnoreCase(strM60162d)) {
                        this.f103375k = strM60165g;
                    } else if ("Age".equalsIgnoreCase(strM60162d)) {
                        this.f103376l = C27925d.m83131a(strM60165g, -1);
                    } else if (C27932k.f103450c.equalsIgnoreCase(strM60162d)) {
                        this.f103373i = Long.parseLong(strM60165g);
                    } else if (C27932k.f103451d.equalsIgnoreCase(strM60162d)) {
                        this.f103374j = Long.parseLong(strM60165g);
                    }
                }
            }
        }

        /* renamed from: e */
        public static boolean m83125e(C20578u c20578u) {
            return (c20578u.m60283h("If-Modified-Since") == null && c20578u.m60283h("If-None-Match") == null) ? false : true;
        }

        /* renamed from: a */
        public final long m83126a() {
            Date date = this.f103368d;
            long jMax = date != null ? Math.max(0L, this.f103374j - date.getTime()) : 0L;
            int i14 = this.f103376l;
            if (i14 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i14));
            }
            long j14 = this.f103374j;
            return jMax + (j14 - this.f103373i) + (this.f103365a - j14);
        }

        /* renamed from: b */
        public final long m83127b() throws NumberFormatException {
            if (this.f103367c.m60317l().m60097d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.m60097d());
            }
            if (this.f103372h != null) {
                Date date = this.f103368d;
                long time = this.f103372h.getTime() - (date != null ? date.getTime() : this.f103374j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f103370f != null && this.f103367c.m60329x().m60286k().m60193B() == null) {
                Date date2 = this.f103368d;
                long time2 = (date2 != null ? date2.getTime() : this.f103373i) - this.f103370f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public C27924c m83128c() {
            C27924c c27924cM83129d = m83129d();
            return (c27924cM83129d.f103363a == null || !this.f103366b.m60282g().m60103j()) ? c27924cM83129d : new C27924c(null, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public final C27924c m83129d() throws NumberFormatException {
            C20580w c20580w = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            if (this.f103367c == null) {
                return new C27924c(this.f103366b, c20580w);
            }
            if (this.f103366b.m60287l() && this.f103367c.m60321p() == null) {
                return new C27924c(this.f103366b, objArr11 == true ? 1 : 0);
            }
            if (!C27924c.m83124a(this.f103367c, this.f103366b)) {
                return new C27924c(this.f103366b, objArr9 == true ? 1 : 0);
            }
            C20561d c20561dM60282g = this.f103366b.m60282g();
            if (c20561dM60282g.m60101h() || m83125e(this.f103366b)) {
                return new C27924c(this.f103366b, objArr2 == true ? 1 : 0);
            }
            long jM83126a = m83126a();
            long jM83127b = m83127b();
            if (c20561dM60282g.m60097d() != -1) {
                jM83127b = Math.min(jM83127b, TimeUnit.SECONDS.toMillis(c20561dM60282g.m60097d()));
            }
            long millis = 0;
            long millis2 = c20561dM60282g.m60099f() != -1 ? TimeUnit.SECONDS.toMillis(c20561dM60282g.m60099f()) : 0L;
            C20561d c20561dM60317l = this.f103367c.m60317l();
            if (!c20561dM60317l.m60100g() && c20561dM60282g.m60098e() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c20561dM60282g.m60098e());
            }
            if (!c20561dM60317l.m60101h()) {
                long j14 = millis2 + jM83126a;
                if (j14 < millis + jM83127b) {
                    C20580w.b bVarM60327v = this.f103367c.m60327v();
                    if (j14 >= jM83127b) {
                        bVarM60327v.m60340k("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jM83126a > NetworkManager.MAX_SERVER_RETRY && m83130f()) {
                        bVarM60327v.m60340k("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new C27924c(objArr7 == true ? 1 : 0, bVarM60327v.m60342m());
                }
            }
            C20578u.b bVarM60289n = this.f103366b.m60289n();
            String str = this.f103375k;
            if (str != null) {
                bVarM60289n.m60300i("If-None-Match", str);
            } else if (this.f103370f != null) {
                bVarM60289n.m60300i("If-Modified-Since", this.f103371g);
            } else if (this.f103368d != null) {
                bVarM60289n.m60300i("If-Modified-Since", this.f103369e);
            }
            C20578u c20578uM60298g = bVarM60289n.m60298g();
            return m83125e(c20578uM60298g) ? new C27924c(c20578uM60298g, this.f103367c) : new C27924c(c20578uM60298g, objArr4 == true ? 1 : 0);
        }

        /* renamed from: f */
        public final boolean m83130f() {
            return this.f103367c.m60317l().m60097d() == -1 && this.f103372h == null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.m60317l().m60095b() == false) goto L33;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m83124a(cr3.C20580w r3, cr3.C20578u r4) {
        /*
            int r0 = r3.m60320o()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.m60322q(r0)
            if (r0 != 0) goto L5a
            cr3.d r0 = r3.m60317l()
            int r0 = r0.m60097d()
            r1 = -1
            if (r0 != r1) goto L5a
            cr3.d r0 = r3.m60317l()
            boolean r0 = r0.m60096c()
            if (r0 != 0) goto L5a
            cr3.d r0 = r3.m60317l()
            boolean r0 = r0.m60095b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            cr3.d r3 = r3.m60317l()
            boolean r3 = r3.m60102i()
            if (r3 != 0) goto L70
            cr3.d r3 = r4.m60282g()
            boolean r3 = r3.m60102i()
            if (r3 != 0) goto L70
            r3 = 1
            return r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: fr3.C27924c.m83124a(cr3.w, cr3.u):boolean");
    }

    public C27924c(C20578u c20578u, C20580w c20580w) {
        this.f103363a = c20578u;
        this.f103364b = c20580w;
    }
}
