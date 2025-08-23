package eq3;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import yp3.C85884b;

/* compiled from: SymbolInfo.java */
/* renamed from: eq3.k */
/* loaded from: classes11.dex */
public class C25477k {

    /* renamed from: i */
    public static final C25477k[] f91867i;

    /* renamed from: j */
    public static C25477k[] f91868j;

    /* renamed from: a */
    public final boolean f91869a;

    /* renamed from: b */
    public final int f91870b;

    /* renamed from: c */
    public final int f91871c;

    /* renamed from: d */
    public final int f91872d;

    /* renamed from: e */
    public final int f91873e;

    /* renamed from: f */
    public final int f91874f;

    /* renamed from: g */
    public final int f91875g;

    /* renamed from: h */
    public final int f91876h;

    static {
        C25477k[] c25477kArr = {new C25477k(false, 3, 5, 8, 8, 1), new C25477k(false, 5, 7, 10, 10, 1), new C25477k(true, 5, 7, 16, 6, 1), new C25477k(false, 8, 10, 12, 12, 1), new C25477k(true, 10, 11, 14, 6, 2), new C25477k(false, 12, 12, 14, 14, 1), new C25477k(true, 16, 14, 24, 10, 1), new C25477k(false, 18, 14, 16, 16, 1), new C25477k(false, 22, 18, 18, 18, 1), new C25477k(true, 22, 18, 16, 10, 2), new C25477k(false, 30, 20, 20, 20, 1), new C25477k(true, 32, 24, 16, 14, 2), new C25477k(false, 36, 24, 22, 22, 1), new C25477k(false, 44, 28, 24, 24, 1), new C25477k(true, 49, 28, 22, 14, 2), new C25477k(false, 62, 36, 14, 14, 4), new C25477k(false, 86, 42, 16, 16, 4), new C25477k(false, 114, 48, 18, 18, 4), new C25477k(false, 144, 56, 20, 20, 4), new C25477k(false, 174, 68, 22, 22, 4), new C25477k(false, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, 84, 24, 24, 4, 102, 42), new C25477k(false, 280, 112, 14, 14, 16, 140, 56), new C25477k(false, 368, 144, 16, 16, 16, 92, 36), new C25477k(false, 456, 192, 18, 18, 16, 114, 48), new C25477k(false, 576, 224, 20, 20, 16, 144, 56), new C25477k(false, 696, 272, 22, 22, 16, 174, 68), new C25477k(false, 816, 336, 24, 24, 16, ModuleDescriptor.MODULE_VERSION, 56), new C25477k(false, 1050, 408, 18, 18, 36, 175, 68), new C25477k(false, 1304, 496, 20, 20, 36, 163, 62), new C25470d()};
        f91867i = c25477kArr;
        f91868j = c25477kArr;
    }

    public C25477k(boolean z14, int i14, int i15, int i16, int i17, int i18) {
        this(z14, i14, i15, i16, i17, i18, i14, i15);
    }

    /* renamed from: l */
    public static C25477k m75564l(int i14, EnumC25478l enumC25478l, C85884b c85884b, C85884b c85884b2, boolean z14) {
        for (C25477k c25477k : f91868j) {
            if (!(enumC25478l == EnumC25478l.FORCE_SQUARE && c25477k.f91869a) && ((enumC25478l != EnumC25478l.FORCE_RECTANGLE || c25477k.f91869a) && ((c85884b == null || (c25477k.m75572j() >= c85884b.m269691b() && c25477k.m75571i() >= c85884b.m269690a())) && ((c85884b2 == null || (c25477k.m75572j() <= c85884b2.m269691b() && c25477k.m75571i() <= c85884b2.m269690a())) && i14 <= c25477k.f91870b)))) {
                return c25477k;
            }
        }
        if (z14) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i14)));
        }
        return null;
    }

    /* renamed from: a */
    public final int m75565a() {
        return this.f91870b;
    }

    /* renamed from: b */
    public int mo75511b(int i14) {
        return this.f91875g;
    }

    /* renamed from: c */
    public final int m75566c() {
        return this.f91871c;
    }

    /* renamed from: d */
    public final int m75567d(int i14) {
        return this.f91876h;
    }

    /* renamed from: e */
    public final int m75568e() {
        int i14 = this.f91874f;
        int i15 = 1;
        if (i14 != 1) {
            i15 = 2;
            if (i14 != 2 && i14 != 4) {
                if (i14 == 16) {
                    return 4;
                }
                if (i14 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i15;
    }

    /* renamed from: f */
    public int mo75512f() {
        return this.f91870b / this.f91875g;
    }

    /* renamed from: g */
    public final int m75569g() {
        return m75573k() * this.f91873e;
    }

    /* renamed from: h */
    public final int m75570h() {
        return m75568e() * this.f91872d;
    }

    /* renamed from: i */
    public final int m75571i() {
        return m75569g() + (m75573k() << 1);
    }

    /* renamed from: j */
    public final int m75572j() {
        return m75570h() + (m75568e() << 1);
    }

    /* renamed from: k */
    public final int m75573k() {
        int i14 = this.f91874f;
        if (i14 == 1 || i14 == 2) {
            return 1;
        }
        if (i14 == 4) {
            return 2;
        }
        if (i14 == 16) {
            return 4;
        }
        if (i14 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f91869a ? "Rectangular Symbol:" : "Square Symbol:");
        sb4.append(" data region ");
        sb4.append(this.f91872d);
        sb4.append('x');
        sb4.append(this.f91873e);
        sb4.append(", symbol size ");
        sb4.append(m75572j());
        sb4.append('x');
        sb4.append(m75571i());
        sb4.append(", symbol data size ");
        sb4.append(m75570h());
        sb4.append('x');
        sb4.append(m75569g());
        sb4.append(", codewords ");
        sb4.append(this.f91870b);
        sb4.append('+');
        sb4.append(this.f91871c);
        return sb4.toString();
    }

    public C25477k(boolean z14, int i14, int i15, int i16, int i17, int i18, int i19, int i24) {
        this.f91869a = z14;
        this.f91870b = i14;
        this.f91871c = i15;
        this.f91872d = i16;
        this.f91873e = i17;
        this.f91874f = i18;
        this.f91875g = i19;
        this.f91876h = i24;
    }
}
