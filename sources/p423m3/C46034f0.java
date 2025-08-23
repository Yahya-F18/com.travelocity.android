package p423m3;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;

/* compiled from: NestedScrollingChildHelper.java */
/* renamed from: m3.f0 */
/* loaded from: classes.dex */
public class C46034f0 {

    /* renamed from: a */
    public ViewParent f185003a;

    /* renamed from: b */
    public ViewParent f185004b;

    /* renamed from: c */
    public final View f185005c;

    /* renamed from: d */
    public boolean f185006d;

    /* renamed from: e */
    public int[] f185007e;

    public C46034f0(@NonNull View view) {
        this.f185005c = view;
    }

    /* renamed from: a */
    public boolean m145247a(float f14, float f15, boolean z14) {
        ViewParent viewParentM145255i;
        if (!m145259m() || (viewParentM145255i = m145255i(0)) == null) {
            return false;
        }
        return C46055k1.m145310a(viewParentM145255i, this.f185005c, f14, f15, z14);
    }

    /* renamed from: b */
    public boolean m145248b(float f14, float f15) {
        ViewParent viewParentM145255i;
        if (!m145259m() || (viewParentM145255i = m145255i(0)) == null) {
            return false;
        }
        return C46055k1.m145311b(viewParentM145255i, this.f185005c, f14, f15);
    }

    /* renamed from: c */
    public boolean m145249c(int i14, int i15, int[] iArr, int[] iArr2) {
        return m145250d(i14, i15, iArr, iArr2, 0);
    }

    /* renamed from: d */
    public boolean m145250d(int i14, int i15, int[] iArr, int[] iArr2, int i16) {
        ViewParent viewParentM145255i;
        int i17;
        int i18;
        if (!m145259m() || (viewParentM145255i = m145255i(i16)) == null) {
            return false;
        }
        if (i14 == 0 && i15 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f185005c.getLocationInWindow(iArr2);
            i17 = iArr2[0];
            i18 = iArr2[1];
        } else {
            i17 = 0;
            i18 = 0;
        }
        if (iArr == null) {
            iArr = m145256j();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        C46055k1.m145312c(viewParentM145255i, this.f185005c, i14, i15, iArr3, i16);
        if (iArr2 != null) {
            this.f185005c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i17;
            iArr2[1] = iArr2[1] - i18;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* renamed from: e */
    public void m145251e(int i14, int i15, int i16, int i17, int[] iArr, int i18, int[] iArr2) {
        m145254h(i14, i15, i16, i17, iArr, i18, iArr2);
    }

    /* renamed from: f */
    public boolean m145252f(int i14, int i15, int i16, int i17, int[] iArr) {
        return m145254h(i14, i15, i16, i17, iArr, 0, null);
    }

    /* renamed from: g */
    public boolean m145253g(int i14, int i15, int i16, int i17, int[] iArr, int i18) {
        return m145254h(i14, i15, i16, i17, iArr, i18, null);
    }

    /* renamed from: h */
    public final boolean m145254h(int i14, int i15, int i16, int i17, int[] iArr, int i18, int[] iArr2) {
        ViewParent viewParentM145255i;
        int i19;
        int i24;
        int[] iArr3;
        if (!m145259m() || (viewParentM145255i = m145255i(i18)) == null) {
            return false;
        }
        if (i14 == 0 && i15 == 0 && i16 == 0 && i17 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f185005c.getLocationInWindow(iArr);
            i19 = iArr[0];
            i24 = iArr[1];
        } else {
            i19 = 0;
            i24 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM145256j = m145256j();
            iArrM145256j[0] = 0;
            iArrM145256j[1] = 0;
            iArr3 = iArrM145256j;
        } else {
            iArr3 = iArr2;
        }
        C46055k1.m145313d(viewParentM145255i, this.f185005c, i14, i15, i16, i17, i18, iArr3);
        if (iArr != null) {
            this.f185005c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i19;
            iArr[1] = iArr[1] - i24;
        }
        return true;
    }

    /* renamed from: i */
    public final ViewParent m145255i(int i14) {
        if (i14 == 0) {
            return this.f185003a;
        }
        if (i14 != 1) {
            return null;
        }
        return this.f185004b;
    }

    /* renamed from: j */
    public final int[] m145256j() {
        if (this.f185007e == null) {
            this.f185007e = new int[2];
        }
        return this.f185007e;
    }

    /* renamed from: k */
    public boolean m145257k() {
        return m145258l(0);
    }

    /* renamed from: l */
    public boolean m145258l(int i14) {
        return m145255i(i14) != null;
    }

    /* renamed from: m */
    public boolean m145259m() {
        return this.f185006d;
    }

    /* renamed from: n */
    public void m145260n(boolean z14) {
        if (this.f185006d) {
            C46023c1.m144980M0(this.f185005c);
        }
        this.f185006d = z14;
    }

    /* renamed from: o */
    public final void m145261o(int i14, ViewParent viewParent) {
        if (i14 == 0) {
            this.f185003a = viewParent;
        } else {
            if (i14 != 1) {
                return;
            }
            this.f185004b = viewParent;
        }
    }

    /* renamed from: p */
    public boolean m145262p(int i14) {
        return m145263q(i14, 0);
    }

    /* renamed from: q */
    public boolean m145263q(int i14, int i15) {
        if (m145258l(i15)) {
            return true;
        }
        if (!m145259m()) {
            return false;
        }
        View view = this.f185005c;
        for (ViewParent parent = this.f185005c.getParent(); parent != null; parent = parent.getParent()) {
            if (C46055k1.m145315f(parent, view, this.f185005c, i14, i15)) {
                m145261o(i15, parent);
                C46055k1.m145314e(parent, view, this.f185005c, i14, i15);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: r */
    public void m145264r() {
        m145265s(0);
    }

    /* renamed from: s */
    public void m145265s(int i14) {
        ViewParent viewParentM145255i = m145255i(i14);
        if (viewParentM145255i != null) {
            C46055k1.m145316g(viewParentM145255i, this.f185005c, i14);
            m145261o(i14, null);
        }
    }
}
