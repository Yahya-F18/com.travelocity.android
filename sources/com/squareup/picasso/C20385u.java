package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import com.squareup.picasso.C20383s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: Request.java */
/* renamed from: com.squareup.picasso.u */
/* loaded from: classes11.dex */
public final class C20385u {

    /* renamed from: s */
    public static final long f69865s = TimeUnit.SECONDS.toNanos(5);

    /* renamed from: a */
    public int f69866a;

    /* renamed from: b */
    public long f69867b;

    /* renamed from: c */
    public int f69868c;

    /* renamed from: d */
    public final Uri f69869d;

    /* renamed from: e */
    public final int f69870e;

    /* renamed from: f */
    public final String f69871f;

    /* renamed from: g */
    public final List<InterfaceC20365c0> f69872g;

    /* renamed from: h */
    public final int f69873h;

    /* renamed from: i */
    public final int f69874i;

    /* renamed from: j */
    public final boolean f69875j;

    /* renamed from: k */
    public final boolean f69876k;

    /* renamed from: l */
    public final boolean f69877l;

    /* renamed from: m */
    public final float f69878m;

    /* renamed from: n */
    public final float f69879n;

    /* renamed from: o */
    public final float f69880o;

    /* renamed from: p */
    public final boolean f69881p;

    /* renamed from: q */
    public final Bitmap.Config f69882q;

    /* renamed from: r */
    public final C20383s.f f69883r;

    /* compiled from: Request.java */
    /* renamed from: com.squareup.picasso.u$b */
    public static final class b {

        /* renamed from: a */
        public Uri f69884a;

        /* renamed from: b */
        public int f69885b;

        /* renamed from: c */
        public String f69886c;

        /* renamed from: d */
        public int f69887d;

        /* renamed from: e */
        public int f69888e;

        /* renamed from: f */
        public boolean f69889f;

        /* renamed from: g */
        public boolean f69890g;

        /* renamed from: h */
        public boolean f69891h;

        /* renamed from: i */
        public float f69892i;

        /* renamed from: j */
        public float f69893j;

        /* renamed from: k */
        public float f69894k;

        /* renamed from: l */
        public boolean f69895l;

        /* renamed from: m */
        public List<InterfaceC20365c0> f69896m;

        /* renamed from: n */
        public Bitmap.Config f69897n;

        /* renamed from: o */
        public C20383s.f f69898o;

        public b(Uri uri, int i14, Bitmap.Config config) {
            this.f69884a = uri;
            this.f69885b = i14;
            this.f69897n = config;
        }

        /* renamed from: a */
        public C20385u m59264a() {
            boolean z14 = this.f69890g;
            if (z14 && this.f69889f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            }
            if (this.f69889f && this.f69887d == 0 && this.f69888e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            }
            if (z14 && this.f69887d == 0 && this.f69888e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            }
            if (this.f69898o == null) {
                this.f69898o = C20383s.f.NORMAL;
            }
            return new C20385u(this.f69884a, this.f69885b, this.f69886c, this.f69896m, this.f69887d, this.f69888e, this.f69889f, this.f69890g, this.f69891h, this.f69892i, this.f69893j, this.f69894k, this.f69895l, this.f69897n, this.f69898o);
        }

        /* renamed from: b */
        public b m59265b() {
            if (this.f69890g) {
                throw new IllegalStateException("Center crop can not be used after calling centerInside");
            }
            this.f69889f = true;
            return this;
        }

        /* renamed from: c */
        public b m59266c() {
            if (this.f69889f) {
                throw new IllegalStateException("Center inside can not be used after calling centerCrop");
            }
            this.f69890g = true;
            return this;
        }

        /* renamed from: d */
        public boolean m59267d() {
            return (this.f69884a == null && this.f69885b == 0) ? false : true;
        }

        /* renamed from: e */
        public boolean m59268e() {
            return (this.f69887d == 0 && this.f69888e == 0) ? false : true;
        }

        /* renamed from: f */
        public b m59269f(int i14, int i15) {
            if (i14 < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (i15 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (i15 == 0 && i14 == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.f69887d = i14;
            this.f69888e = i15;
            return this;
        }

        /* renamed from: g */
        public b m59270g(InterfaceC20365c0 interfaceC20365c0) {
            if (interfaceC20365c0 == null) {
                throw new IllegalArgumentException("Transformation must not be null.");
            }
            if (interfaceC20365c0.key() == null) {
                throw new IllegalArgumentException("Transformation key must not be null.");
            }
            if (this.f69896m == null) {
                this.f69896m = new ArrayList(2);
            }
            this.f69896m.add(interfaceC20365c0);
            return this;
        }
    }

    /* renamed from: a */
    public String m59257a() {
        Uri uri = this.f69869d;
        return uri != null ? String.valueOf(uri.getPath()) : Integer.toHexString(this.f69870e);
    }

    /* renamed from: b */
    public boolean m59258b() {
        return this.f69872g != null;
    }

    /* renamed from: c */
    public boolean m59259c() {
        return (this.f69873h == 0 && this.f69874i == 0) ? false : true;
    }

    /* renamed from: d */
    public String m59260d() {
        long jNanoTime = System.nanoTime() - this.f69867b;
        if (jNanoTime > f69865s) {
            return m59263g() + '+' + TimeUnit.NANOSECONDS.toSeconds(jNanoTime) + 's';
        }
        return m59263g() + '+' + TimeUnit.NANOSECONDS.toMillis(jNanoTime) + "ms";
    }

    /* renamed from: e */
    public boolean m59261e() {
        return m59259c() || this.f69878m != 0.0f;
    }

    /* renamed from: f */
    public boolean m59262f() {
        return m59261e() || m59258b();
    }

    /* renamed from: g */
    public String m59263g() {
        return "[R" + this.f69866a + ']';
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("Request{");
        int i14 = this.f69870e;
        if (i14 > 0) {
            sb4.append(i14);
        } else {
            sb4.append(this.f69869d);
        }
        List<InterfaceC20365c0> list = this.f69872g;
        if (list != null && !list.isEmpty()) {
            for (InterfaceC20365c0 interfaceC20365c0 : this.f69872g) {
                sb4.append(' ');
                sb4.append(interfaceC20365c0.key());
            }
        }
        if (this.f69871f != null) {
            sb4.append(" stableKey(");
            sb4.append(this.f69871f);
            sb4.append(')');
        }
        if (this.f69873h > 0) {
            sb4.append(" resize(");
            sb4.append(this.f69873h);
            sb4.append(',');
            sb4.append(this.f69874i);
            sb4.append(')');
        }
        if (this.f69875j) {
            sb4.append(" centerCrop");
        }
        if (this.f69876k) {
            sb4.append(" centerInside");
        }
        if (this.f69878m != 0.0f) {
            sb4.append(" rotation(");
            sb4.append(this.f69878m);
            if (this.f69881p) {
                sb4.append(" @ ");
                sb4.append(this.f69879n);
                sb4.append(',');
                sb4.append(this.f69880o);
            }
            sb4.append(')');
        }
        if (this.f69882q != null) {
            sb4.append(' ');
            sb4.append(this.f69882q);
        }
        sb4.append('}');
        return sb4.toString();
    }

    public C20385u(Uri uri, int i14, String str, List<InterfaceC20365c0> list, int i15, int i16, boolean z14, boolean z15, boolean z16, float f14, float f15, float f16, boolean z17, Bitmap.Config config, C20383s.f fVar) {
        this.f69869d = uri;
        this.f69870e = i14;
        this.f69871f = str;
        if (list == null) {
            this.f69872g = null;
        } else {
            this.f69872g = Collections.unmodifiableList(list);
        }
        this.f69873h = i15;
        this.f69874i = i16;
        this.f69875j = z14;
        this.f69876k = z15;
        this.f69877l = z16;
        this.f69878m = f14;
        this.f69879n = f15;
        this.f69880o = f16;
        this.f69881p = z17;
        this.f69882q = config;
        this.f69883r = fVar;
    }
}
