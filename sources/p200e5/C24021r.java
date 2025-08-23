package p200e5;

import android.util.SparseBooleanArray;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: FlagSet.java */
/* renamed from: e5.r */
/* loaded from: classes.dex */
public final class C24021r {

    /* renamed from: a */
    public final SparseBooleanArray f84543a;

    /* compiled from: FlagSet.java */
    /* renamed from: e5.r$b */
    public static final class b {

        /* renamed from: a */
        public final SparseBooleanArray f84544a = new SparseBooleanArray();

        /* renamed from: b */
        public boolean f84545b;

        /* renamed from: a */
        public b m70680a(int i14) {
            C4176a.m19076g(!this.f84545b);
            this.f84544a.append(i14, true);
            return this;
        }

        /* renamed from: b */
        public b m70681b(C24021r c24021r) {
            for (int i14 = 0; i14 < c24021r.m70679d(); i14++) {
                m70680a(c24021r.m70678c(i14));
            }
            return this;
        }

        /* renamed from: c */
        public b m70682c(int... iArr) {
            for (int i14 : iArr) {
                m70680a(i14);
            }
            return this;
        }

        /* renamed from: d */
        public b m70683d(int i14, boolean z14) {
            return z14 ? m70680a(i14) : this;
        }

        /* renamed from: e */
        public C24021r m70684e() {
            C4176a.m19076g(!this.f84545b);
            this.f84545b = true;
            return new C24021r(this.f84544a);
        }
    }

    /* renamed from: a */
    public boolean m70676a(int i14) {
        return this.f84543a.get(i14);
    }

    /* renamed from: b */
    public boolean m70677b(int... iArr) {
        for (int i14 : iArr) {
            if (m70676a(i14)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public int m70678c(int i14) {
        C4176a.m19072c(i14, 0, m70679d());
        return this.f84543a.keyAt(i14);
    }

    /* renamed from: d */
    public int m70679d() {
        return this.f84543a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24021r)) {
            return false;
        }
        C24021r c24021r = (C24021r) obj;
        if (C4197k0.f23020a >= 24) {
            return this.f84543a.equals(c24021r.f84543a);
        }
        if (m70679d() != c24021r.m70679d()) {
            return false;
        }
        for (int i14 = 0; i14 < m70679d(); i14++) {
            if (m70678c(i14) != c24021r.m70678c(i14)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (C4197k0.f23020a >= 24) {
            return this.f84543a.hashCode();
        }
        int iM70679d = m70679d();
        for (int i14 = 0; i14 < m70679d(); i14++) {
            iM70679d = (iM70679d * 31) + m70678c(i14);
        }
        return iM70679d;
    }

    public C24021r(SparseBooleanArray sparseBooleanArray) {
        this.f84543a = sparseBooleanArray;
    }
}
