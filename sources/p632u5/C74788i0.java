package p632u5;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import mm3.InterfaceC52600h;
import nm3.AbstractC55507l0;
import nm3.C55537v0;
import p200e5.C23997b;
import p200e5.C24000c0;
import p200e5.InterfaceC24009h;

/* compiled from: TrackGroupArray.java */
/* renamed from: u5.i0 */
/* loaded from: classes.dex */
public final class C74788i0 {

    /* renamed from: d */
    public static final C74788i0 f302371d = new C74788i0(new C24000c0[0]);

    /* renamed from: e */
    public static final String f302372e = C4197k0.m19193E0(0);

    /* renamed from: f */
    @Deprecated
    public static final InterfaceC24009h<C74788i0> f302373f = new C23997b();

    /* renamed from: a */
    public final int f302374a;

    /* renamed from: b */
    public final AbstractC55507l0<C24000c0> f302375b;

    /* renamed from: c */
    public int f302376c;

    public C74788i0(C24000c0... c24000c0Arr) {
        this.f302375b = AbstractC55507l0.m172901v(c24000c0Arr);
        this.f302374a = c24000c0Arr.length;
        m235079e();
    }

    /* renamed from: b */
    public C24000c0 m235076b(int i14) {
        return this.f302375b.get(i14);
    }

    /* renamed from: c */
    public AbstractC55507l0<Integer> m235077c() {
        return AbstractC55507l0.m172900u(C55537v0.m173082l(this.f302375b, new InterfaceC52600h() { // from class: u5.h0
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return Integer.valueOf(((C24000c0) obj).f84347c);
            }
        }));
    }

    /* renamed from: d */
    public int m235078d(C24000c0 c24000c0) {
        int iIndexOf = this.f302375b.indexOf(c24000c0);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* renamed from: e */
    public final void m235079e() {
        int i14 = 0;
        while (i14 < this.f302375b.size()) {
            int i15 = i14 + 1;
            for (int i16 = i15; i16 < this.f302375b.size(); i16++) {
                if (this.f302375b.get(i14).equals(this.f302375b.get(i16))) {
                    C4203p.m19338d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i14 = i15;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C74788i0.class == obj.getClass()) {
            C74788i0 c74788i0 = (C74788i0) obj;
            if (this.f302374a == c74788i0.f302374a && this.f302375b.equals(c74788i0.f302375b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f302376c == 0) {
            this.f302376c = this.f302375b.hashCode();
        }
        return this.f302376c;
    }
}
