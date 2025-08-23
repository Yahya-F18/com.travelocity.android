package p200e5;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import p200e5.C23999c;
import p200e5.C24023t;

/* compiled from: Timeline.java */
/* renamed from: e5.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC23998b0 {

    /* renamed from: a */
    public static final AbstractC23998b0 f84258a = new a();

    /* renamed from: b */
    public static final String f84259b = C4197k0.m19193E0(0);

    /* renamed from: c */
    public static final String f84260c = C4197k0.m19193E0(1);

    /* renamed from: d */
    public static final String f84261d = C4197k0.m19193E0(2);

    /* renamed from: e */
    @Deprecated
    public static final InterfaceC24009h<AbstractC23998b0> f84262e = new C23997b();

    /* compiled from: Timeline.java */
    /* renamed from: e5.b0$a */
    public class a extends AbstractC23998b0 {
        @Override // p200e5.AbstractC23998b0
        /* renamed from: b */
        public int mo19571b(Object obj) {
            return -1;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: g */
        public b mo19574g(int i14, b bVar, boolean z14) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: i */
        public int mo20393i() {
            return 0;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: m */
        public Object mo19577m(int i14) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: o */
        public c mo19578o(int i14, c cVar, long j14) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: p */
        public int mo20394p() {
            return 0;
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: e5.b0$b */
    public static final class b {

        /* renamed from: h */
        public static final String f84263h = C4197k0.m19193E0(0);

        /* renamed from: i */
        public static final String f84264i = C4197k0.m19193E0(1);

        /* renamed from: j */
        public static final String f84265j = C4197k0.m19193E0(2);

        /* renamed from: k */
        public static final String f84266k = C4197k0.m19193E0(3);

        /* renamed from: l */
        public static final String f84267l = C4197k0.m19193E0(4);

        /* renamed from: m */
        @Deprecated
        public static final InterfaceC24009h<b> f84268m = new C23997b();

        /* renamed from: a */
        public Object f84269a;

        /* renamed from: b */
        public Object f84270b;

        /* renamed from: c */
        public int f84271c;

        /* renamed from: d */
        public long f84272d;

        /* renamed from: e */
        public long f84273e;

        /* renamed from: f */
        public boolean f84274f;

        /* renamed from: g */
        public C23999c f84275g = C23999c.f84310g;

        /* renamed from: a */
        public int m70503a(int i14) {
            return this.f84275g.m70530a(i14).f84334b;
        }

        /* renamed from: b */
        public long m70504b(int i14, int i15) {
            C23999c.a aVarM70530a = this.f84275g.m70530a(i14);
            if (aVarM70530a.f84334b != -1) {
                return aVarM70530a.f84339g[i15];
            }
            return -9223372036854775807L;
        }

        /* renamed from: c */
        public int m70505c() {
            return this.f84275g.f84318b;
        }

        /* renamed from: d */
        public int m70506d(long j14) {
            return this.f84275g.m70531b(j14, this.f84272d);
        }

        /* renamed from: e */
        public int m70507e(long j14) {
            return this.f84275g.m70532c(j14, this.f84272d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (C4197k0.m19242c(this.f84269a, bVar.f84269a) && C4197k0.m19242c(this.f84270b, bVar.f84270b) && this.f84271c == bVar.f84271c && this.f84272d == bVar.f84272d && this.f84273e == bVar.f84273e && this.f84274f == bVar.f84274f && C4197k0.m19242c(this.f84275g, bVar.f84275g)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public long m70508f(int i14) {
            return this.f84275g.m70530a(i14).f84333a;
        }

        /* renamed from: g */
        public long m70509g() {
            return this.f84275g.f84319c;
        }

        /* renamed from: h */
        public int m70510h(int i14, int i15) {
            C23999c.a aVarM70530a = this.f84275g.m70530a(i14);
            if (aVarM70530a.f84334b != -1) {
                return aVarM70530a.f84338f[i15];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f84269a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f84270b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f84271c) * 31;
            long j14 = this.f84272d;
            int i14 = (iHashCode2 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
            long j15 = this.f84273e;
            return ((((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + (this.f84274f ? 1 : 0)) * 31) + this.f84275g.hashCode();
        }

        /* renamed from: i */
        public long m70511i(int i14) {
            return this.f84275g.m70530a(i14).f84340h;
        }

        /* renamed from: j */
        public long m70512j() {
            return this.f84272d;
        }

        /* renamed from: k */
        public int m70513k(int i14) {
            return this.f84275g.m70530a(i14).m70538d();
        }

        /* renamed from: l */
        public int m70514l(int i14, int i15) {
            return this.f84275g.m70530a(i14).m70539e(i15);
        }

        /* renamed from: m */
        public long m70515m() {
            return C4197k0.m19307x1(this.f84273e);
        }

        /* renamed from: n */
        public long m70516n() {
            return this.f84273e;
        }

        /* renamed from: o */
        public int m70517o() {
            return this.f84275g.f84321e;
        }

        /* renamed from: p */
        public boolean m70518p(int i14) {
            return !this.f84275g.m70530a(i14).m70540f();
        }

        /* renamed from: q */
        public boolean m70519q(int i14) {
            return i14 == m70505c() - 1 && this.f84275g.m70533d(i14);
        }

        /* renamed from: r */
        public boolean m70520r(int i14) {
            return this.f84275g.m70530a(i14).f84341i;
        }

        /* renamed from: s */
        public b m70521s(Object obj, Object obj2, int i14, long j14, long j15) {
            return m70522t(obj, obj2, i14, j14, j15, C23999c.f84310g, false);
        }

        /* renamed from: t */
        public b m70522t(Object obj, Object obj2, int i14, long j14, long j15, C23999c c23999c, boolean z14) {
            this.f84269a = obj;
            this.f84270b = obj2;
            this.f84271c = i14;
            this.f84272d = j14;
            this.f84273e = j15;
            this.f84275g = c23999c;
            this.f84274f = z14;
            return this;
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: e5.b0$c */
    public static final class c {

        /* renamed from: b */
        @Deprecated
        public Object f84294b;

        /* renamed from: d */
        public Object f84296d;

        /* renamed from: e */
        public long f84297e;

        /* renamed from: f */
        public long f84298f;

        /* renamed from: g */
        public long f84299g;

        /* renamed from: h */
        public boolean f84300h;

        /* renamed from: i */
        public boolean f84301i;

        /* renamed from: j */
        @Deprecated
        public boolean f84302j;

        /* renamed from: k */
        public C24023t.g f84303k;

        /* renamed from: l */
        public boolean f84304l;

        /* renamed from: m */
        public long f84305m;

        /* renamed from: n */
        public long f84306n;

        /* renamed from: o */
        public int f84307o;

        /* renamed from: p */
        public int f84308p;

        /* renamed from: q */
        public long f84309q;

        /* renamed from: r */
        public static final Object f84284r = new Object();

        /* renamed from: s */
        public static final Object f84285s = new Object();

        /* renamed from: t */
        public static final C24023t f84286t = new C24023t.c().m70692d("androidx.media3.common.Timeline").m70695g(Uri.EMPTY).m70689a();

        /* renamed from: u */
        public static final String f84287u = C4197k0.m19193E0(1);

        /* renamed from: v */
        public static final String f84288v = C4197k0.m19193E0(2);

        /* renamed from: w */
        public static final String f84289w = C4197k0.m19193E0(3);

        /* renamed from: x */
        public static final String f84290x = C4197k0.m19193E0(4);

        /* renamed from: y */
        public static final String f84291y = C4197k0.m19193E0(5);

        /* renamed from: z */
        public static final String f84292z = C4197k0.m19193E0(6);

        /* renamed from: A */
        public static final String f84276A = C4197k0.m19193E0(7);

        /* renamed from: B */
        public static final String f84277B = C4197k0.m19193E0(8);

        /* renamed from: C */
        public static final String f84278C = C4197k0.m19193E0(9);

        /* renamed from: D */
        public static final String f84279D = C4197k0.m19193E0(10);

        /* renamed from: E */
        public static final String f84280E = C4197k0.m19193E0(11);

        /* renamed from: F */
        public static final String f84281F = C4197k0.m19193E0(12);

        /* renamed from: G */
        public static final String f84282G = C4197k0.m19193E0(13);

        /* renamed from: H */
        @Deprecated
        public static final InterfaceC24009h<c> f84283H = new C23997b();

        /* renamed from: a */
        public Object f84293a = f84284r;

        /* renamed from: c */
        public C24023t f84295c = f84286t;

        /* renamed from: a */
        public long m70523a() {
            return C4197k0.m19261i0(this.f84299g);
        }

        /* renamed from: b */
        public long m70524b() {
            return C4197k0.m19307x1(this.f84305m);
        }

        /* renamed from: c */
        public long m70525c() {
            return this.f84305m;
        }

        /* renamed from: d */
        public long m70526d() {
            return C4197k0.m19307x1(this.f84306n);
        }

        /* renamed from: e */
        public long m70527e() {
            return this.f84309q;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (C4197k0.m19242c(this.f84293a, cVar.f84293a) && C4197k0.m19242c(this.f84295c, cVar.f84295c) && C4197k0.m19242c(this.f84296d, cVar.f84296d) && C4197k0.m19242c(this.f84303k, cVar.f84303k) && this.f84297e == cVar.f84297e && this.f84298f == cVar.f84298f && this.f84299g == cVar.f84299g && this.f84300h == cVar.f84300h && this.f84301i == cVar.f84301i && this.f84304l == cVar.f84304l && this.f84305m == cVar.f84305m && this.f84306n == cVar.f84306n && this.f84307o == cVar.f84307o && this.f84308p == cVar.f84308p && this.f84309q == cVar.f84309q) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public boolean m70528f() {
            C4176a.m19076g(this.f84302j == (this.f84303k != null));
            return this.f84303k != null;
        }

        /* renamed from: g */
        public c m70529g(Object obj, C24023t c24023t, Object obj2, long j14, long j15, long j16, boolean z14, boolean z15, C24023t.g gVar, long j17, long j18, int i14, int i15, long j19) {
            C24023t.h hVar;
            this.f84293a = obj;
            this.f84295c = c24023t != null ? c24023t : f84286t;
            this.f84294b = (c24023t == null || (hVar = c24023t.f84565b) == null) ? null : hVar.f84668h;
            this.f84296d = obj2;
            this.f84297e = j14;
            this.f84298f = j15;
            this.f84299g = j16;
            this.f84300h = z14;
            this.f84301i = z15;
            this.f84302j = gVar != null;
            this.f84303k = gVar;
            this.f84305m = j17;
            this.f84306n = j18;
            this.f84307o = i14;
            this.f84308p = i15;
            this.f84309q = j19;
            this.f84304l = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f84293a.hashCode()) * 31) + this.f84295c.hashCode()) * 31;
            Object obj = this.f84296d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C24023t.g gVar = this.f84303k;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j14 = this.f84297e;
            int i14 = (iHashCode3 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
            long j15 = this.f84298f;
            int i15 = (i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
            long j16 = this.f84299g;
            int i16 = (((((((i15 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f84300h ? 1 : 0)) * 31) + (this.f84301i ? 1 : 0)) * 31) + (this.f84304l ? 1 : 0)) * 31;
            long j17 = this.f84305m;
            int i17 = (i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
            long j18 = this.f84306n;
            int i18 = (((((i17 + ((int) (j18 ^ (j18 >>> 32)))) * 31) + this.f84307o) * 31) + this.f84308p) * 31;
            long j19 = this.f84309q;
            return i18 + ((int) (j19 ^ (j19 >>> 32)));
        }
    }

    /* renamed from: a */
    public int mo19570a(boolean z14) {
        return m70501q() ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo19571b(Object obj);

    /* renamed from: c */
    public int mo19572c(boolean z14) {
        if (m70501q()) {
            return -1;
        }
        return mo20394p() - 1;
    }

    /* renamed from: d */
    public final int m70496d(int i14, b bVar, c cVar, int i15, boolean z14) {
        int i16 = m70497f(i14, bVar).f84271c;
        if (m70500n(i16, cVar).f84308p != i14) {
            return i14 + 1;
        }
        int iMo19573e = mo19573e(i16, i15, z14);
        if (iMo19573e == -1) {
            return -1;
        }
        return m70500n(iMo19573e, cVar).f84307o;
    }

    /* renamed from: e */
    public int mo19573e(int i14, int i15, boolean z14) {
        if (i15 == 0) {
            if (i14 == mo19572c(z14)) {
                return -1;
            }
            return i14 + 1;
        }
        if (i15 == 1) {
            return i14;
        }
        if (i15 == 2) {
            return i14 == mo19572c(z14) ? mo19570a(z14) : i14 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iMo19572c;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC23998b0)) {
            return false;
        }
        AbstractC23998b0 abstractC23998b0 = (AbstractC23998b0) obj;
        if (abstractC23998b0.mo20394p() != mo20394p() || abstractC23998b0.mo20393i() != mo20393i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i14 = 0; i14 < mo20394p(); i14++) {
            if (!m70500n(i14, cVar).equals(abstractC23998b0.m70500n(i14, cVar2))) {
                return false;
            }
        }
        for (int i15 = 0; i15 < mo20393i(); i15++) {
            if (!mo19574g(i15, bVar, true).equals(abstractC23998b0.mo19574g(i15, bVar2, true))) {
                return false;
            }
        }
        int iMo19570a = mo19570a(true);
        if (iMo19570a != abstractC23998b0.mo19570a(true) || (iMo19572c = mo19572c(true)) != abstractC23998b0.mo19572c(true)) {
            return false;
        }
        while (iMo19570a != iMo19572c) {
            int iMo19573e = mo19573e(iMo19570a, 0, true);
            if (iMo19573e != abstractC23998b0.mo19573e(iMo19570a, 0, true)) {
                return false;
            }
            iMo19570a = iMo19573e;
        }
        return true;
    }

    /* renamed from: f */
    public final b m70497f(int i14, b bVar) {
        return mo19574g(i14, bVar, false);
    }

    /* renamed from: g */
    public abstract b mo19574g(int i14, b bVar, boolean z14);

    /* renamed from: h */
    public b mo19575h(Object obj, b bVar) {
        return mo19574g(mo19571b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iMo20394p = 217 + mo20394p();
        for (int i14 = 0; i14 < mo20394p(); i14++) {
            iMo20394p = (iMo20394p * 31) + m70500n(i14, cVar).hashCode();
        }
        int iMo20393i = (iMo20394p * 31) + mo20393i();
        for (int i15 = 0; i15 < mo20393i(); i15++) {
            iMo20393i = (iMo20393i * 31) + mo19574g(i15, bVar, true).hashCode();
        }
        int iMo19570a = mo19570a(true);
        while (iMo19570a != -1) {
            iMo20393i = (iMo20393i * 31) + iMo19570a;
            iMo19570a = mo19573e(iMo19570a, 0, true);
        }
        return iMo20393i;
    }

    /* renamed from: i */
    public abstract int mo20393i();

    /* renamed from: j */
    public final Pair<Object, Long> m70498j(c cVar, b bVar, int i14, long j14) {
        return (Pair) C4176a.m19074e(m70499k(cVar, bVar, i14, j14, 0L));
    }

    /* renamed from: k */
    public final Pair<Object, Long> m70499k(c cVar, b bVar, int i14, long j14, long j15) {
        C4176a.m19072c(i14, 0, mo20394p());
        mo19578o(i14, cVar, j15);
        if (j14 == -9223372036854775807L) {
            j14 = cVar.m70525c();
            if (j14 == -9223372036854775807L) {
                return null;
            }
        }
        int i15 = cVar.f84307o;
        m70497f(i15, bVar);
        while (i15 < cVar.f84308p && bVar.f84273e != j14) {
            int i16 = i15 + 1;
            if (m70497f(i16, bVar).f84273e > j14) {
                break;
            }
            i15 = i16;
        }
        mo19574g(i15, bVar, true);
        long jMin = j14 - bVar.f84273e;
        long j16 = bVar.f84272d;
        if (j16 != -9223372036854775807L) {
            jMin = Math.min(jMin, j16 - 1);
        }
        return Pair.create(C4176a.m19074e(bVar.f84270b), Long.valueOf(Math.max(0L, jMin)));
    }

    /* renamed from: l */
    public int mo19576l(int i14, int i15, boolean z14) {
        if (i15 == 0) {
            if (i14 == mo19570a(z14)) {
                return -1;
            }
            return i14 - 1;
        }
        if (i15 == 1) {
            return i14;
        }
        if (i15 == 2) {
            return i14 == mo19570a(z14) ? mo19572c(z14) : i14 - 1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: m */
    public abstract Object mo19577m(int i14);

    /* renamed from: n */
    public final c m70500n(int i14, c cVar) {
        return mo19578o(i14, cVar, 0L);
    }

    /* renamed from: o */
    public abstract c mo19578o(int i14, c cVar, long j14);

    /* renamed from: p */
    public abstract int mo20394p();

    /* renamed from: q */
    public final boolean m70501q() {
        return mo20394p() == 0;
    }

    /* renamed from: r */
    public final boolean m70502r(int i14, b bVar, c cVar, int i15, boolean z14) {
        return m70496d(i14, bVar, cVar, i15, z14) == -1;
    }
}
