package p200e5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import java.util.List;
import nm3.AbstractC55507l0;
import qm3.C62651a;

/* compiled from: Tracks.java */
/* renamed from: e5.f0 */
/* loaded from: classes.dex */
public final class C24006f0 {

    /* renamed from: b */
    public static final C24006f0 f84476b = new C24006f0(AbstractC55507l0.m172888A());

    /* renamed from: c */
    public static final String f84477c = C4197k0.m19193E0(0);

    /* renamed from: d */
    @Deprecated
    public static final InterfaceC24009h<C24006f0> f84478d = new C23997b();

    /* renamed from: a */
    public final AbstractC55507l0<a> f84479a;

    /* compiled from: Tracks.java */
    /* renamed from: e5.f0$a */
    public static final class a {

        /* renamed from: f */
        public static final String f84480f = C4197k0.m19193E0(0);

        /* renamed from: g */
        public static final String f84481g = C4197k0.m19193E0(1);

        /* renamed from: h */
        public static final String f84482h = C4197k0.m19193E0(3);

        /* renamed from: i */
        public static final String f84483i = C4197k0.m19193E0(4);

        /* renamed from: j */
        @Deprecated
        public static final InterfaceC24009h<a> f84484j = new C23997b();

        /* renamed from: a */
        public final int f84485a;

        /* renamed from: b */
        public final C24000c0 f84486b;

        /* renamed from: c */
        public final boolean f84487c;

        /* renamed from: d */
        public final int[] f84488d;

        /* renamed from: e */
        public final boolean[] f84489e;

        public a(C24000c0 c24000c0, boolean z14, int[] iArr, boolean[] zArr) {
            int i14 = c24000c0.f84345a;
            this.f84485a = i14;
            boolean z15 = false;
            C4176a.m19070a(i14 == iArr.length && i14 == zArr.length);
            this.f84486b = c24000c0;
            if (z14 && i14 > 1) {
                z15 = true;
            }
            this.f84487c = z15;
            this.f84488d = (int[]) iArr.clone();
            this.f84489e = (boolean[]) zArr.clone();
        }

        /* renamed from: a */
        public C24000c0 m70605a() {
            return this.f84486b;
        }

        /* renamed from: b */
        public C4165a m70606b(int i14) {
            return this.f84486b.m70547a(i14);
        }

        /* renamed from: c */
        public int m70607c() {
            return this.f84486b.f84347c;
        }

        /* renamed from: d */
        public boolean m70608d() {
            return this.f84487c;
        }

        /* renamed from: e */
        public boolean m70609e() {
            return C62651a.m194972a(this.f84489e, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f84487c == aVar.f84487c && this.f84486b.equals(aVar.f84486b) && Arrays.equals(this.f84488d, aVar.f84488d) && Arrays.equals(this.f84489e, aVar.f84489e)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public boolean m70610f(boolean z14) {
            for (int i14 = 0; i14 < this.f84488d.length; i14++) {
                if (m70613i(i14, z14)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        public boolean m70611g(int i14) {
            return this.f84489e[i14];
        }

        /* renamed from: h */
        public boolean m70612h(int i14) {
            return m70613i(i14, false);
        }

        public int hashCode() {
            return (((((this.f84486b.hashCode() * 31) + (this.f84487c ? 1 : 0)) * 31) + Arrays.hashCode(this.f84488d)) * 31) + Arrays.hashCode(this.f84489e);
        }

        /* renamed from: i */
        public boolean m70613i(int i14, boolean z14) {
            int i15 = this.f84488d[i14];
            if (i15 != 4) {
                return z14 && i15 == 3;
            }
            return true;
        }
    }

    public C24006f0(List<a> list) {
        this.f84479a = AbstractC55507l0.m172900u(list);
    }

    /* renamed from: a */
    public AbstractC55507l0<a> m70600a() {
        return this.f84479a;
    }

    /* renamed from: b */
    public boolean m70601b() {
        return this.f84479a.isEmpty();
    }

    /* renamed from: c */
    public boolean m70602c(int i14) {
        for (int i15 = 0; i15 < this.f84479a.size(); i15++) {
            a aVar = this.f84479a.get(i15);
            if (aVar.m70609e() && aVar.m70607c() == i14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m70603d(int i14) {
        return m70604e(i14, false);
    }

    /* renamed from: e */
    public boolean m70604e(int i14, boolean z14) {
        for (int i15 = 0; i15 < this.f84479a.size(); i15++) {
            if (this.f84479a.get(i15).m70607c() == i14 && this.f84479a.get(i15).m70610f(z14)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24006f0.class != obj.getClass()) {
            return false;
        }
        return this.f84479a.equals(((C24006f0) obj).f84479a);
    }

    public int hashCode() {
        return this.f84479a.hashCode();
    }
}
