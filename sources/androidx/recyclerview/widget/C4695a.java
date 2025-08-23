package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C4710p;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import p397l3.C42824g;
import p397l3.InterfaceC42823f;

/* compiled from: AdapterHelper.java */
/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes12.dex */
public final class C4695a implements C4710p.a {

    /* renamed from: a */
    public InterfaceC42823f<b> f25843a;

    /* renamed from: b */
    public final ArrayList<b> f25844b;

    /* renamed from: c */
    public final ArrayList<b> f25845c;

    /* renamed from: d */
    public final a f25846d;

    /* renamed from: e */
    public Runnable f25847e;

    /* renamed from: f */
    public final boolean f25848f;

    /* renamed from: g */
    public final C4710p f25849g;

    /* renamed from: h */
    public int f25850h;

    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$a */
    public interface a {
        /* renamed from: a */
        void mo22227a(int i14, int i15);

        /* renamed from: b */
        void mo22228b(b bVar);

        /* renamed from: c */
        void mo22229c(b bVar);

        /* renamed from: d */
        RecyclerView.AbstractC4667e0 mo22230d(int i14);

        /* renamed from: e */
        void mo22231e(int i14, int i15);

        /* renamed from: f */
        void mo22232f(int i14, int i15);

        /* renamed from: g */
        void mo22233g(int i14, int i15);

        /* renamed from: h */
        void mo22234h(int i14, int i15, Object obj);
    }

    /* compiled from: AdapterHelper.java */
    /* renamed from: androidx.recyclerview.widget.a$b */
    public static final class b {

        /* renamed from: a */
        public int f25851a;

        /* renamed from: b */
        public int f25852b;

        /* renamed from: c */
        public Object f25853c;

        /* renamed from: d */
        public int f25854d;

        public b(int i14, int i15, int i16, Object obj) {
            this.f25851a = i14;
            this.f25852b = i15;
            this.f25854d = i16;
            this.f25853c = obj;
        }

        /* renamed from: a */
        public String m22456a() {
            int i14 = this.f25851a;
            return i14 != 1 ? i14 != 2 ? i14 != 4 ? i14 != 8 ? "??" : "mv" : "up" : PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i14 = this.f25851a;
            if (i14 != bVar.f25851a) {
                return false;
            }
            if (i14 == 8 && Math.abs(this.f25854d - this.f25852b) == 1 && this.f25854d == bVar.f25852b && this.f25852b == bVar.f25854d) {
                return true;
            }
            if (this.f25854d != bVar.f25854d || this.f25852b != bVar.f25852b) {
                return false;
            }
            Object obj2 = this.f25853c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f25853c)) {
                    return false;
                }
            } else if (bVar.f25853c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f25851a * 31) + this.f25852b) * 31) + this.f25854d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m22456a() + ",s:" + this.f25852b + "c:" + this.f25854d + ",p:" + this.f25853c + "]";
        }
    }

    public C4695a(a aVar) {
        this(aVar, false);
    }

    @Override // androidx.recyclerview.widget.C4710p.a
    /* renamed from: a */
    public b mo22430a(int i14, int i15, int i16, Object obj) {
        b bVarMo135051a = this.f25843a.mo135051a();
        if (bVarMo135051a == null) {
            return new b(i14, i15, i16, obj);
        }
        bVarMo135051a.f25851a = i14;
        bVarMo135051a.f25852b = i15;
        bVarMo135051a.f25854d = i16;
        bVarMo135051a.f25853c = obj;
        return bVarMo135051a;
    }

    @Override // androidx.recyclerview.widget.C4710p.a
    /* renamed from: b */
    public void mo22431b(b bVar) {
        if (this.f25848f) {
            return;
        }
        bVar.f25853c = null;
        this.f25843a.mo135052b(bVar);
    }

    /* renamed from: c */
    public final void m22432c(b bVar) {
        m22451v(bVar);
    }

    /* renamed from: d */
    public final void m22433d(b bVar) {
        m22451v(bVar);
    }

    /* renamed from: e */
    public int m22434e(int i14) {
        int size = this.f25844b.size();
        for (int i15 = 0; i15 < size; i15++) {
            b bVar = this.f25844b.get(i15);
            int i16 = bVar.f25851a;
            if (i16 != 1) {
                if (i16 == 2) {
                    int i17 = bVar.f25852b;
                    if (i17 <= i14) {
                        int i18 = bVar.f25854d;
                        if (i17 + i18 > i14) {
                            return -1;
                        }
                        i14 -= i18;
                    } else {
                        continue;
                    }
                } else if (i16 == 8) {
                    int i19 = bVar.f25852b;
                    if (i19 == i14) {
                        i14 = bVar.f25854d;
                    } else {
                        if (i19 < i14) {
                            i14--;
                        }
                        if (bVar.f25854d <= i14) {
                            i14++;
                        }
                    }
                }
            } else if (bVar.f25852b <= i14) {
                i14 += bVar.f25854d;
            }
        }
        return i14;
    }

    /* renamed from: f */
    public final void m22435f(b bVar) {
        boolean z14;
        char c14;
        int i14 = bVar.f25852b;
        int i15 = bVar.f25854d + i14;
        char c15 = 65535;
        int i16 = i14;
        int i17 = 0;
        while (i16 < i15) {
            if (this.f25846d.mo22230d(i16) != null || m22437h(i16)) {
                if (c15 == 0) {
                    m22440k(mo22430a(2, i14, i17, null));
                    z14 = true;
                } else {
                    z14 = false;
                }
                c14 = 1;
            } else {
                if (c15 == 1) {
                    m22451v(mo22430a(2, i14, i17, null));
                    z14 = true;
                } else {
                    z14 = false;
                }
                c14 = 0;
            }
            if (z14) {
                i16 -= i17;
                i15 -= i17;
                i17 = 1;
            } else {
                i17++;
            }
            i16++;
            c15 = c14;
        }
        if (i17 != bVar.f25854d) {
            mo22431b(bVar);
            bVar = mo22430a(2, i14, i17, null);
        }
        if (c15 == 0) {
            m22440k(bVar);
        } else {
            m22451v(bVar);
        }
    }

    /* renamed from: g */
    public final void m22436g(b bVar) {
        int i14 = bVar.f25852b;
        int i15 = bVar.f25854d + i14;
        int i16 = 0;
        boolean z14 = -1;
        int i17 = i14;
        while (i14 < i15) {
            if (this.f25846d.mo22230d(i14) != null || m22437h(i14)) {
                if (!z14) {
                    m22440k(mo22430a(4, i17, i16, bVar.f25853c));
                    i17 = i14;
                    i16 = 0;
                }
                z14 = true;
            } else {
                if (z14) {
                    m22451v(mo22430a(4, i17, i16, bVar.f25853c));
                    i17 = i14;
                    i16 = 0;
                }
                z14 = false;
            }
            i16++;
            i14++;
        }
        if (i16 != bVar.f25854d) {
            Object obj = bVar.f25853c;
            mo22431b(bVar);
            bVar = mo22430a(4, i17, i16, obj);
        }
        if (z14) {
            m22451v(bVar);
        } else {
            m22440k(bVar);
        }
    }

    /* renamed from: h */
    public final boolean m22437h(int i14) {
        int size = this.f25845c.size();
        for (int i15 = 0; i15 < size; i15++) {
            b bVar = this.f25845c.get(i15);
            int i16 = bVar.f25851a;
            if (i16 == 8) {
                if (m22443n(bVar.f25854d, i15 + 1) == i14) {
                    return true;
                }
            } else if (i16 == 1) {
                int i17 = bVar.f25852b;
                int i18 = bVar.f25854d + i17;
                while (i17 < i18) {
                    if (m22443n(i17, i15 + 1) == i14) {
                        return true;
                    }
                    i17++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m22438i() {
        int size = this.f25845c.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f25846d.mo22229c(this.f25845c.get(i14));
        }
        m22453x(this.f25845c);
        this.f25850h = 0;
    }

    /* renamed from: j */
    public void m22439j() {
        m22438i();
        int size = this.f25844b.size();
        for (int i14 = 0; i14 < size; i14++) {
            b bVar = this.f25844b.get(i14);
            int i15 = bVar.f25851a;
            if (i15 == 1) {
                this.f25846d.mo22229c(bVar);
                this.f25846d.mo22231e(bVar.f25852b, bVar.f25854d);
            } else if (i15 == 2) {
                this.f25846d.mo22229c(bVar);
                this.f25846d.mo22232f(bVar.f25852b, bVar.f25854d);
            } else if (i15 == 4) {
                this.f25846d.mo22229c(bVar);
                this.f25846d.mo22234h(bVar.f25852b, bVar.f25854d, bVar.f25853c);
            } else if (i15 == 8) {
                this.f25846d.mo22229c(bVar);
                this.f25846d.mo22227a(bVar.f25852b, bVar.f25854d);
            }
            Runnable runnable = this.f25847e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m22453x(this.f25844b);
        this.f25850h = 0;
    }

    /* renamed from: k */
    public final void m22440k(b bVar) {
        int i14;
        int i15 = bVar.f25851a;
        if (i15 == 1 || i15 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM22455z = m22455z(bVar.f25852b, i15);
        int i16 = bVar.f25852b;
        int i17 = bVar.f25851a;
        if (i17 == 2) {
            i14 = 0;
        } else {
            if (i17 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i14 = 1;
        }
        int i18 = 1;
        for (int i19 = 1; i19 < bVar.f25854d; i19++) {
            int iM22455z2 = m22455z(bVar.f25852b + (i14 * i19), bVar.f25851a);
            int i24 = bVar.f25851a;
            if (i24 == 2 ? iM22455z2 != iM22455z : !(i24 == 4 && iM22455z2 == iM22455z + 1)) {
                b bVarMo22430a = mo22430a(i24, iM22455z, i18, bVar.f25853c);
                m22441l(bVarMo22430a, i16);
                mo22431b(bVarMo22430a);
                if (bVar.f25851a == 4) {
                    i16 += i18;
                }
                i18 = 1;
                iM22455z = iM22455z2;
            } else {
                i18++;
            }
        }
        Object obj = bVar.f25853c;
        mo22431b(bVar);
        if (i18 > 0) {
            b bVarMo22430a2 = mo22430a(bVar.f25851a, iM22455z, i18, obj);
            m22441l(bVarMo22430a2, i16);
            mo22431b(bVarMo22430a2);
        }
    }

    /* renamed from: l */
    public void m22441l(b bVar, int i14) {
        this.f25846d.mo22228b(bVar);
        int i15 = bVar.f25851a;
        if (i15 == 2) {
            this.f25846d.mo22232f(i14, bVar.f25854d);
        } else {
            if (i15 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f25846d.mo22234h(i14, bVar.f25854d, bVar.f25853c);
        }
    }

    /* renamed from: m */
    public int m22442m(int i14) {
        return m22443n(i14, 0);
    }

    /* renamed from: n */
    public int m22443n(int i14, int i15) {
        int size = this.f25845c.size();
        while (i15 < size) {
            b bVar = this.f25845c.get(i15);
            int i16 = bVar.f25851a;
            if (i16 == 8) {
                int i17 = bVar.f25852b;
                if (i17 == i14) {
                    i14 = bVar.f25854d;
                } else {
                    if (i17 < i14) {
                        i14--;
                    }
                    if (bVar.f25854d <= i14) {
                        i14++;
                    }
                }
            } else {
                int i18 = bVar.f25852b;
                if (i18 > i14) {
                    continue;
                } else if (i16 == 2) {
                    int i19 = bVar.f25854d;
                    if (i14 < i18 + i19) {
                        return -1;
                    }
                    i14 -= i19;
                } else if (i16 == 1) {
                    i14 += bVar.f25854d;
                }
            }
            i15++;
        }
        return i14;
    }

    /* renamed from: o */
    public boolean m22444o(int i14) {
        return (this.f25850h & i14) != 0;
    }

    /* renamed from: p */
    public boolean m22445p() {
        return this.f25844b.size() > 0;
    }

    /* renamed from: q */
    public boolean m22446q() {
        return (this.f25845c.isEmpty() || this.f25844b.isEmpty()) ? false : true;
    }

    /* renamed from: r */
    public boolean m22447r(int i14, int i15, Object obj) {
        if (i15 < 1) {
            return false;
        }
        this.f25844b.add(mo22430a(4, i14, i15, obj));
        this.f25850h |= 4;
        return this.f25844b.size() == 1;
    }

    /* renamed from: s */
    public boolean m22448s(int i14, int i15) {
        if (i15 < 1) {
            return false;
        }
        this.f25844b.add(mo22430a(1, i14, i15, null));
        this.f25850h |= 1;
        return this.f25844b.size() == 1;
    }

    /* renamed from: t */
    public boolean m22449t(int i14, int i15, int i16) {
        if (i14 == i15) {
            return false;
        }
        if (i16 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f25844b.add(mo22430a(8, i14, i15, null));
        this.f25850h |= 8;
        return this.f25844b.size() == 1;
    }

    /* renamed from: u */
    public boolean m22450u(int i14, int i15) {
        if (i15 < 1) {
            return false;
        }
        this.f25844b.add(mo22430a(2, i14, i15, null));
        this.f25850h |= 2;
        return this.f25844b.size() == 1;
    }

    /* renamed from: v */
    public final void m22451v(b bVar) {
        this.f25845c.add(bVar);
        int i14 = bVar.f25851a;
        if (i14 == 1) {
            this.f25846d.mo22231e(bVar.f25852b, bVar.f25854d);
            return;
        }
        if (i14 == 2) {
            this.f25846d.mo22233g(bVar.f25852b, bVar.f25854d);
            return;
        }
        if (i14 == 4) {
            this.f25846d.mo22234h(bVar.f25852b, bVar.f25854d, bVar.f25853c);
        } else {
            if (i14 == 8) {
                this.f25846d.mo22227a(bVar.f25852b, bVar.f25854d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* renamed from: w */
    public void m22452w() {
        this.f25849g.m22565b(this.f25844b);
        int size = this.f25844b.size();
        for (int i14 = 0; i14 < size; i14++) {
            b bVar = this.f25844b.get(i14);
            int i15 = bVar.f25851a;
            if (i15 == 1) {
                m22432c(bVar);
            } else if (i15 == 2) {
                m22435f(bVar);
            } else if (i15 == 4) {
                m22436g(bVar);
            } else if (i15 == 8) {
                m22433d(bVar);
            }
            Runnable runnable = this.f25847e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f25844b.clear();
    }

    /* renamed from: x */
    public void m22453x(List<b> list) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            mo22431b(list.get(i14));
        }
        list.clear();
    }

    /* renamed from: y */
    public void m22454y() {
        m22453x(this.f25844b);
        m22453x(this.f25845c);
        this.f25850h = 0;
    }

    /* renamed from: z */
    public final int m22455z(int i14, int i15) {
        int i16;
        int i17;
        for (int size = this.f25845c.size() - 1; size >= 0; size--) {
            b bVar = this.f25845c.get(size);
            int i18 = bVar.f25851a;
            if (i18 == 8) {
                int i19 = bVar.f25852b;
                int i24 = bVar.f25854d;
                if (i19 < i24) {
                    i17 = i19;
                    i16 = i24;
                } else {
                    i16 = i19;
                    i17 = i24;
                }
                if (i14 < i17 || i14 > i16) {
                    if (i14 < i19) {
                        if (i15 == 1) {
                            bVar.f25852b = i19 + 1;
                            bVar.f25854d = i24 + 1;
                        } else if (i15 == 2) {
                            bVar.f25852b = i19 - 1;
                            bVar.f25854d = i24 - 1;
                        }
                    }
                } else if (i17 == i19) {
                    if (i15 == 1) {
                        bVar.f25854d = i24 + 1;
                    } else if (i15 == 2) {
                        bVar.f25854d = i24 - 1;
                    }
                    i14++;
                } else {
                    if (i15 == 1) {
                        bVar.f25852b = i19 + 1;
                    } else if (i15 == 2) {
                        bVar.f25852b = i19 - 1;
                    }
                    i14--;
                }
            } else {
                int i25 = bVar.f25852b;
                if (i25 <= i14) {
                    if (i18 == 1) {
                        i14 -= bVar.f25854d;
                    } else if (i18 == 2) {
                        i14 += bVar.f25854d;
                    }
                } else if (i15 == 1) {
                    bVar.f25852b = i25 + 1;
                } else if (i15 == 2) {
                    bVar.f25852b = i25 - 1;
                }
            }
        }
        for (int size2 = this.f25845c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f25845c.get(size2);
            if (bVar2.f25851a == 8) {
                int i26 = bVar2.f25854d;
                if (i26 == bVar2.f25852b || i26 < 0) {
                    this.f25845c.remove(size2);
                    mo22431b(bVar2);
                }
            } else if (bVar2.f25854d <= 0) {
                this.f25845c.remove(size2);
                mo22431b(bVar2);
            }
        }
        return i14;
    }

    public C4695a(a aVar, boolean z14) {
        this.f25843a = new C42824g(30);
        this.f25844b = new ArrayList<>();
        this.f25845c = new ArrayList<>();
        this.f25850h = 0;
        this.f25846d = aVar;
        this.f25848f = z14;
        this.f25849g = new C4710p(this);
    }
}
