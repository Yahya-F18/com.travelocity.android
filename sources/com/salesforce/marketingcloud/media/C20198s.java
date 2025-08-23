package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.net.Uri;
import com.salesforce.marketingcloud.media.C20194o;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.s */
/* loaded from: classes11.dex */
public class C20198s {

    /* renamed from: m */
    static final char f68986m = '\n';

    /* renamed from: a */
    public final Uri f68987a;

    /* renamed from: b */
    public final String f68988b = m58309a();

    /* renamed from: c */
    public final C20194o.c f68989c;

    /* renamed from: d */
    public final int f68990d;

    /* renamed from: e */
    public final int f68991e;

    /* renamed from: f */
    public final int f68992f;

    /* renamed from: g */
    public final boolean f68993g;

    /* renamed from: h */
    public final boolean f68994h;

    /* renamed from: i */
    public final float f68995i;

    /* renamed from: j */
    public final float f68996j;

    /* renamed from: k */
    public final int f68997k;

    /* renamed from: l */
    public long f68998l;

    /* renamed from: com.salesforce.marketingcloud.media.s$a */
    public static class a {

        /* renamed from: a */
        Uri f68999a;

        /* renamed from: b */
        C20194o.c f69000b;

        /* renamed from: c */
        int f69001c;

        /* renamed from: d */
        int f69002d;

        /* renamed from: e */
        int f69003e;

        /* renamed from: f */
        boolean f69004f;

        /* renamed from: g */
        boolean f69005g;

        /* renamed from: h */
        float f69006h;

        /* renamed from: i */
        float f69007i;

        /* renamed from: j */
        int f69008j;

        public a(Uri uri) {
            this.f68999a = uri;
        }

        /* renamed from: a */
        public C20198s m58318a() {
            if (this.f69000b == null) {
                this.f69000b = C20194o.c.NORMAL;
            }
            return new C20198s(this);
        }

        /* renamed from: b */
        public a m58319b() {
            this.f69004f = true;
            return this;
        }

        /* renamed from: c */
        public a m58320c() {
            this.f69005g = true;
            return this;
        }

        /* renamed from: d */
        public boolean m58321d() {
            return this.f69000b != null;
        }

        /* renamed from: a */
        public a m58314a(float f14, float f15, int i14) {
            this.f69006h = f14;
            this.f69007i = f15;
            this.f69008j = i14;
            return this;
        }

        /* renamed from: a */
        public a m58315a(int i14, int i15) {
            this.f69002d = i14;
            this.f69003e = i15;
            return this;
        }

        /* renamed from: a */
        public a m58316a(C20194o.c cVar) {
            this.f69000b = cVar;
            return this;
        }

        /* renamed from: a */
        public a m58317a(b bVar, b... bVarArr) {
            if (bVar != null) {
                this.f69001c = bVar.f69013a | this.f69001c;
                if (bVarArr != null) {
                    for (b bVar2 : bVarArr) {
                        this.f69001c = bVar2.f69013a | this.f69001c;
                    }
                }
            }
            return this;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.s$b */
    public enum b {
        NO_MEMORY_CACHE(1),
        NO_MEMORY_STORE(2),
        NO_DISK_STORE(4);


        /* renamed from: a */
        int f69013a;

        b(int i14) {
            this.f69013a = i14;
        }

        /* renamed from: b */
        public static boolean m58324b(int i14) {
            return (i14 & NO_MEMORY_STORE.f69013a) == 0;
        }

        /* renamed from: c */
        public static boolean m58325c(int i14) {
            return (i14 & NO_DISK_STORE.f69013a) == 0;
        }

        /* renamed from: a */
        public static boolean m58322a(int i14) {
            return (i14 & NO_MEMORY_CACHE.f69013a) == 0;
        }

        /* renamed from: b */
        public int m58326b() {
            return this.f69013a;
        }
    }

    public C20198s(a aVar) {
        this.f68987a = aVar.f68999a;
        this.f68989c = aVar.f69000b;
        this.f68990d = aVar.f69001c;
        this.f68991e = aVar.f69002d;
        this.f68992f = aVar.f69003e;
        this.f68993g = aVar.f69004f;
        this.f68994h = aVar.f69005g;
        this.f68995i = aVar.f69006h;
        this.f68996j = aVar.f69007i;
        this.f68997k = aVar.f69008j;
    }

    /* renamed from: a */
    private String m58309a() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f68987a.toString());
        sb4.append(f68986m);
        if (m58312d()) {
            sb4.append("resize:");
            sb4.append(this.f68991e);
            sb4.append('x');
            sb4.append(this.f68992f);
            sb4.append(f68986m);
        }
        if (this.f68993g) {
            sb4.append("centerCrop");
            sb4.append(f68986m);
        }
        if (this.f68994h) {
            sb4.append("centerInside");
            sb4.append(f68986m);
        }
        if (m58311c()) {
            sb4.append("radius:");
            sb4.append(this.f68995i);
            sb4.append(",border:");
            sb4.append(this.f68996j);
            sb4.append(",color:");
            sb4.append(this.f68997k);
        }
        return sb4.toString();
    }

    /* renamed from: b */
    public String m58310b() {
        return String.valueOf(this.f68987a.getPath());
    }

    /* renamed from: c */
    public boolean m58311c() {
        return (this.f68995i == 0.0f && this.f68996j == 0.0f) ? false : true;
    }

    /* renamed from: d */
    public boolean m58312d() {
        return (this.f68991e == 0 && this.f68992f == 0) ? false : true;
    }

    /* renamed from: e */
    public boolean m58313e() {
        return m58312d() || m58311c();
    }
}
