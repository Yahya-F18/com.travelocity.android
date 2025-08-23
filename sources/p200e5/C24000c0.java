package p200e5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* compiled from: TrackGroup.java */
/* renamed from: e5.c0 */
/* loaded from: classes.dex */
public final class C24000c0 {

    /* renamed from: f */
    public static final String f84342f = C4197k0.m19193E0(0);

    /* renamed from: g */
    public static final String f84343g = C4197k0.m19193E0(1);

    /* renamed from: h */
    @Deprecated
    public static final InterfaceC24009h<C24000c0> f84344h = new C23997b();

    /* renamed from: a */
    public final int f84345a;

    /* renamed from: b */
    public final String f84346b;

    /* renamed from: c */
    public final int f84347c;

    /* renamed from: d */
    public final C4165a[] f84348d;

    /* renamed from: e */
    public int f84349e;

    public C24000c0(C4165a... c4165aArr) {
        this("", c4165aArr);
    }

    /* renamed from: c */
    public static void m70544c(String str, String str2, String str3, int i14) {
        C4203p.m19338d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i14 + ")"));
    }

    /* renamed from: d */
    public static String m70545d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* renamed from: e */
    public static int m70546e(int i14) {
        return i14 | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    /* renamed from: a */
    public C4165a m70547a(int i14) {
        return this.f84348d[i14];
    }

    /* renamed from: b */
    public int m70548b(C4165a c4165a) {
        int i14 = 0;
        while (true) {
            C4165a[] c4165aArr = this.f84348d;
            if (i14 >= c4165aArr.length) {
                return -1;
            }
            if (c4165a == c4165aArr[i14]) {
                return i14;
            }
            i14++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24000c0.class == obj.getClass()) {
            C24000c0 c24000c0 = (C24000c0) obj;
            if (this.f84346b.equals(c24000c0.f84346b) && Arrays.equals(this.f84348d, c24000c0.f84348d)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m70549f() {
        String strM70545d = m70545d(this.f84348d[0].f22767c);
        int iM70546e = m70546e(this.f84348d[0].f22769e);
        int i14 = 1;
        while (true) {
            C4165a[] c4165aArr = this.f84348d;
            if (i14 >= c4165aArr.length) {
                return;
            }
            if (!strM70545d.equals(m70545d(c4165aArr[i14].f22767c))) {
                C4165a[] c4165aArr2 = this.f84348d;
                m70544c("languages", c4165aArr2[0].f22767c, c4165aArr2[i14].f22767c, i14);
                return;
            } else {
                if (iM70546e != m70546e(this.f84348d[i14].f22769e)) {
                    m70544c("role flags", Integer.toBinaryString(this.f84348d[0].f22769e), Integer.toBinaryString(this.f84348d[i14].f22769e), i14);
                    return;
                }
                i14++;
            }
        }
    }

    public int hashCode() {
        if (this.f84349e == 0) {
            this.f84349e = ((527 + this.f84346b.hashCode()) * 31) + Arrays.hashCode(this.f84348d);
        }
        return this.f84349e;
    }

    public C24000c0(String str, C4165a... c4165aArr) {
        C4176a.m19070a(c4165aArr.length > 0);
        this.f84346b = str;
        this.f84348d = c4165aArr;
        this.f84345a = c4165aArr.length;
        int iM70759k = C24025v.m70759k(c4165aArr[0].f22776l);
        this.f84347c = iM70759k == -1 ? C24025v.m70759k(c4165aArr[0].f22775k) : iM70759k;
        m70549f();
    }
}
