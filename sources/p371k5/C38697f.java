package p371k5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* compiled from: CachedContent.java */
/* renamed from: k5.f */
/* loaded from: classes.dex */
public final class C38697f {

    /* renamed from: a */
    public final int f149637a;

    /* renamed from: b */
    public final String f149638b;

    /* renamed from: c */
    public final TreeSet<C38705n> f149639c;

    /* renamed from: d */
    public final ArrayList<a> f149640d;

    /* renamed from: e */
    public C38701j f149641e;

    /* compiled from: CachedContent.java */
    /* renamed from: k5.f$a */
    public static final class a {

        /* renamed from: a */
        public final long f149642a;

        /* renamed from: b */
        public final long f149643b;

        public a(long j14, long j15) {
            this.f149642a = j14;
            this.f149643b = j15;
        }

        /* renamed from: a */
        public boolean m115696a(long j14, long j15) {
            long j16 = this.f149643b;
            if (j16 == -1) {
                return j14 >= this.f149642a;
            }
            if (j15 == -1) {
                return false;
            }
            long j17 = this.f149642a;
            return j17 <= j14 && j14 + j15 <= j17 + j16;
        }

        /* renamed from: b */
        public boolean m115697b(long j14, long j15) {
            long j16 = this.f149642a;
            if (j16 > j14) {
                return j15 == -1 || j14 + j15 > j16;
            }
            long j17 = this.f149643b;
            return j17 == -1 || j16 + j17 > j14;
        }
    }

    public C38697f(int i14, String str) {
        this(i14, str, C38701j.f149664c);
    }

    /* renamed from: a */
    public void m115684a(C38705n c38705n) {
        this.f149639c.add(c38705n);
    }

    /* renamed from: b */
    public boolean m115685b(C38700i c38700i) {
        this.f149641e = this.f149641e.m115754f(c38700i);
        return !r2.equals(r0);
    }

    /* renamed from: c */
    public C38701j m115686c() {
        return this.f149641e;
    }

    /* renamed from: d */
    public C38705n m115687d(long j14, long j15) {
        C38705n c38705nM115763q = C38705n.m115763q(this.f149638b, j14);
        C38705n c38705nFloor = this.f149639c.floor(c38705nM115763q);
        if (c38705nFloor != null && c38705nFloor.f149632e + c38705nFloor.f149633f > j14) {
            return c38705nFloor;
        }
        C38705n c38705nCeiling = this.f149639c.ceiling(c38705nM115763q);
        if (c38705nCeiling != null) {
            long j16 = c38705nCeiling.f149632e - j14;
            j15 = j15 == -1 ? j16 : Math.min(j16, j15);
        }
        return C38705n.m115762p(this.f149638b, j14, j15);
    }

    /* renamed from: e */
    public TreeSet<C38705n> m115688e() {
        return this.f149639c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C38697f.class == obj.getClass()) {
            C38697f c38697f = (C38697f) obj;
            if (this.f149637a == c38697f.f149637a && this.f149638b.equals(c38697f.f149638b) && this.f149639c.equals(c38697f.f149639c) && this.f149641e.equals(c38697f.f149641e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m115689f() {
        return this.f149639c.isEmpty();
    }

    /* renamed from: g */
    public boolean m115690g(long j14, long j15) {
        for (int i14 = 0; i14 < this.f149640d.size(); i14++) {
            if (this.f149640d.get(i14).m115696a(j14, j15)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public boolean m115691h() {
        return this.f149640d.isEmpty();
    }

    public int hashCode() {
        return (((this.f149637a * 31) + this.f149638b.hashCode()) * 31) + this.f149641e.hashCode();
    }

    /* renamed from: i */
    public boolean m115692i(long j14, long j15) {
        for (int i14 = 0; i14 < this.f149640d.size(); i14++) {
            if (this.f149640d.get(i14).m115697b(j14, j15)) {
                return false;
            }
        }
        this.f149640d.add(new a(j14, j15));
        return true;
    }

    /* renamed from: j */
    public boolean m115693j(C38696e c38696e) {
        if (!this.f149639c.remove(c38696e)) {
            return false;
        }
        File file = c38696e.f149635h;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* renamed from: k */
    public C38705n m115694k(C38705n c38705n, long j14, boolean z14) {
        long j15;
        C4176a.m19076g(this.f149639c.remove(c38705n));
        File file = (File) C4176a.m19074e(c38705n.f149635h);
        if (z14) {
            j15 = j14;
            File fileM115764r = C38705n.m115764r((File) C4176a.m19074e(file.getParentFile()), this.f149637a, c38705n.f149632e, j15);
            if (file.renameTo(fileM115764r)) {
                file = fileM115764r;
            } else {
                C4203p.m19342h("CachedContent", "Failed to rename " + file + " to " + fileM115764r);
            }
        } else {
            j15 = j14;
        }
        C38705n c38705nM115766k = c38705n.m115766k(file, j15);
        this.f149639c.add(c38705nM115766k);
        return c38705nM115766k;
    }

    /* renamed from: l */
    public void m115695l(long j14) {
        for (int i14 = 0; i14 < this.f149640d.size(); i14++) {
            if (this.f149640d.get(i14).f149642a == j14) {
                this.f149640d.remove(i14);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public C38697f(int i14, String str, C38701j c38701j) {
        this.f149637a = i14;
        this.f149638b = str;
        this.f149641e = c38701j;
        this.f149639c = new TreeSet<>();
        this.f149640d = new ArrayList<>();
    }
}
