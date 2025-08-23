package p200e5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import p200e5.C24023t;

/* compiled from: AdPlaybackState.java */
/* renamed from: e5.c */
/* loaded from: classes.dex */
public final class C23999c {

    /* renamed from: g */
    public static final C23999c f84310g = new C23999c(null, new a[0], 0, -9223372036854775807L, 0);

    /* renamed from: h */
    public static final a f84311h = new a(0).m70543i(0);

    /* renamed from: i */
    public static final String f84312i = C4197k0.m19193E0(1);

    /* renamed from: j */
    public static final String f84313j = C4197k0.m19193E0(2);

    /* renamed from: k */
    public static final String f84314k = C4197k0.m19193E0(3);

    /* renamed from: l */
    public static final String f84315l = C4197k0.m19193E0(4);

    /* renamed from: m */
    @Deprecated
    public static final InterfaceC24009h<C23999c> f84316m = new C23997b();

    /* renamed from: a */
    public final Object f84317a;

    /* renamed from: b */
    public final int f84318b;

    /* renamed from: c */
    public final long f84319c;

    /* renamed from: d */
    public final long f84320d;

    /* renamed from: e */
    public final int f84321e;

    /* renamed from: f */
    public final a[] f84322f;

    /* compiled from: AdPlaybackState.java */
    /* renamed from: e5.c$a */
    public static final class a {

        /* renamed from: j */
        public static final String f84323j = C4197k0.m19193E0(0);

        /* renamed from: k */
        public static final String f84324k = C4197k0.m19193E0(1);

        /* renamed from: l */
        public static final String f84325l = C4197k0.m19193E0(2);

        /* renamed from: m */
        public static final String f84326m = C4197k0.m19193E0(3);

        /* renamed from: n */
        public static final String f84327n = C4197k0.m19193E0(4);

        /* renamed from: o */
        public static final String f84328o = C4197k0.m19193E0(5);

        /* renamed from: p */
        public static final String f84329p = C4197k0.m19193E0(6);

        /* renamed from: q */
        public static final String f84330q = C4197k0.m19193E0(7);

        /* renamed from: r */
        public static final String f84331r = C4197k0.m19193E0(8);

        /* renamed from: s */
        @Deprecated
        public static final InterfaceC24009h<a> f84332s = new C23997b();

        /* renamed from: a */
        public final long f84333a;

        /* renamed from: b */
        public final int f84334b;

        /* renamed from: c */
        public final int f84335c;

        /* renamed from: d */
        @Deprecated
        public final Uri[] f84336d;

        /* renamed from: e */
        public final C24023t[] f84337e;

        /* renamed from: f */
        public final int[] f84338f;

        /* renamed from: g */
        public final long[] f84339g;

        /* renamed from: h */
        public final long f84340h;

        /* renamed from: i */
        public final boolean f84341i;

        public a(long j14) {
            this(j14, -1, -1, new int[0], new C24023t[0], new long[0], 0L, false);
        }

        /* renamed from: b */
        public static long[] m70536b(long[] jArr, int i14) {
            int length = jArr.length;
            int iMax = Math.max(i14, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        /* renamed from: c */
        public static int[] m70537c(int[] iArr, int i14) {
            int length = iArr.length;
            int iMax = Math.max(i14, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* renamed from: d */
        public int m70538d() {
            return m70539e(-1);
        }

        /* renamed from: e */
        public int m70539e(int i14) {
            int i15;
            int i16 = i14 + 1;
            while (true) {
                int[] iArr = this.f84338f;
                if (i16 >= iArr.length || this.f84341i || (i15 = iArr[i16]) == 0 || i15 == 1) {
                    break;
                }
                i16++;
            }
            return i16;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f84333a == aVar.f84333a && this.f84334b == aVar.f84334b && this.f84335c == aVar.f84335c && Arrays.equals(this.f84337e, aVar.f84337e) && Arrays.equals(this.f84338f, aVar.f84338f) && Arrays.equals(this.f84339g, aVar.f84339g) && this.f84340h == aVar.f84340h && this.f84341i == aVar.f84341i) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public boolean m70540f() {
            if (this.f84334b == -1) {
                return true;
            }
            for (int i14 = 0; i14 < this.f84334b; i14++) {
                int i15 = this.f84338f[i14];
                if (i15 == 0 || i15 == 1) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        public final boolean m70541g() {
            return this.f84341i && this.f84333a == Long.MIN_VALUE && this.f84334b == -1;
        }

        /* renamed from: h */
        public boolean m70542h() {
            return this.f84334b == -1 || m70538d() < this.f84334b;
        }

        public int hashCode() {
            int i14 = ((this.f84334b * 31) + this.f84335c) * 31;
            long j14 = this.f84333a;
            int iHashCode = (((((((i14 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + Arrays.hashCode(this.f84337e)) * 31) + Arrays.hashCode(this.f84338f)) * 31) + Arrays.hashCode(this.f84339g)) * 31;
            long j15 = this.f84340h;
            return ((iHashCode + ((int) (j15 ^ (j15 >>> 32)))) * 31) + (this.f84341i ? 1 : 0);
        }

        /* renamed from: i */
        public a m70543i(int i14) {
            int[] iArrM70537c = m70537c(this.f84338f, i14);
            long[] jArrM70536b = m70536b(this.f84339g, i14);
            return new a(this.f84333a, i14, this.f84335c, iArrM70537c, (C24023t[]) Arrays.copyOf(this.f84337e, i14), jArrM70536b, this.f84340h, this.f84341i);
        }

        public a(long j14, int i14, int i15, int[] iArr, C24023t[] c24023tArr, long[] jArr, long j15, boolean z14) {
            int i16 = 0;
            C4176a.m19070a(iArr.length == c24023tArr.length);
            this.f84333a = j14;
            this.f84334b = i14;
            this.f84335c = i15;
            this.f84338f = iArr;
            this.f84337e = c24023tArr;
            this.f84339g = jArr;
            this.f84340h = j15;
            this.f84341i = z14;
            this.f84336d = new Uri[c24023tArr.length];
            while (true) {
                Uri[] uriArr = this.f84336d;
                if (i16 >= uriArr.length) {
                    return;
                }
                C24023t c24023t = c24023tArr[i16];
                uriArr[i16] = c24023t == null ? null : ((C24023t.h) C4176a.m19074e(c24023t.f84565b)).f84661a;
                i16++;
            }
        }
    }

    public C23999c(Object obj, a[] aVarArr, long j14, long j15, int i14) {
        this.f84317a = obj;
        this.f84319c = j14;
        this.f84320d = j15;
        this.f84318b = aVarArr.length + i14;
        this.f84322f = aVarArr;
        this.f84321e = i14;
    }

    /* renamed from: a */
    public a m70530a(int i14) {
        int i15 = this.f84321e;
        return i14 < i15 ? f84311h : this.f84322f[i14 - i15];
    }

    /* renamed from: b */
    public int m70531b(long j14, long j15) {
        if (j14 != Long.MIN_VALUE && (j15 == -9223372036854775807L || j14 < j15)) {
            int i14 = this.f84321e;
            while (i14 < this.f84318b && ((m70530a(i14).f84333a != Long.MIN_VALUE && m70530a(i14).f84333a <= j14) || !m70530a(i14).m70542h())) {
                i14++;
            }
            if (i14 < this.f84318b) {
                return i14;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public int m70532c(long j14, long j15) {
        C23999c c23999c;
        int i14 = this.f84318b - 1;
        int i15 = i14 - (m70533d(i14) ? 1 : 0);
        while (true) {
            c23999c = this;
            if (i15 < 0) {
                break;
            }
            long j16 = j14;
            long j17 = j15;
            if (!c23999c.m70534e(j16, j17, i15)) {
                break;
            }
            i15--;
            this = c23999c;
            j14 = j16;
            j15 = j17;
        }
        if (i15 < 0 || !c23999c.m70530a(i15).m70540f()) {
            return -1;
        }
        return i15;
    }

    /* renamed from: d */
    public boolean m70533d(int i14) {
        return i14 == this.f84318b - 1 && m70530a(i14).m70541g();
    }

    /* renamed from: e */
    public final boolean m70534e(long j14, long j15, int i14) {
        if (j14 == Long.MIN_VALUE) {
            return false;
        }
        a aVarM70530a = m70530a(i14);
        long j16 = aVarM70530a.f84333a;
        return j16 == Long.MIN_VALUE ? j15 == -9223372036854775807L || (aVarM70530a.f84341i && aVarM70530a.f84334b == -1) || j14 < j15 : j14 < j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C23999c.class == obj.getClass()) {
            C23999c c23999c = (C23999c) obj;
            if (C4197k0.m19242c(this.f84317a, c23999c.f84317a) && this.f84318b == c23999c.f84318b && this.f84319c == c23999c.f84319c && this.f84320d == c23999c.f84320d && this.f84321e == c23999c.f84321e && Arrays.equals(this.f84322f, c23999c.f84322f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i14 = this.f84318b * 31;
        Object obj = this.f84317a;
        return ((((((((i14 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f84319c)) * 31) + ((int) this.f84320d)) * 31) + this.f84321e) * 31) + Arrays.hashCode(this.f84322f);
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("AdPlaybackState(adsId=");
        sb4.append(this.f84317a);
        sb4.append(", adResumePositionUs=");
        sb4.append(this.f84319c);
        sb4.append(", adGroups=[");
        for (int i14 = 0; i14 < this.f84322f.length; i14++) {
            sb4.append("adGroup(timeUs=");
            sb4.append(this.f84322f[i14].f84333a);
            sb4.append(", ads=[");
            for (int i15 = 0; i15 < this.f84322f[i14].f84338f.length; i15++) {
                sb4.append("ad(state=");
                int i16 = this.f84322f[i14].f84338f[i15];
                if (i16 == 0) {
                    sb4.append('_');
                } else if (i16 == 1) {
                    sb4.append('R');
                } else if (i16 == 2) {
                    sb4.append('S');
                } else if (i16 == 3) {
                    sb4.append('P');
                } else if (i16 != 4) {
                    sb4.append('?');
                } else {
                    sb4.append('!');
                }
                sb4.append(", durationUs=");
                sb4.append(this.f84322f[i14].f84339g[i15]);
                sb4.append(')');
                if (i15 < this.f84322f[i14].f84338f.length - 1) {
                    sb4.append(", ");
                }
            }
            sb4.append("])");
            if (i14 < this.f84322f.length - 1) {
                sb4.append(", ");
            }
        }
        sb4.append("])");
        return sb4.toString();
    }
}
