package p423m3;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import p052c3.C7442c;
import p397l3.C42821d;
import p397l3.C42826i;

/* compiled from: WindowInsetsCompat.java */
/* renamed from: m3.e2 */
/* loaded from: classes.dex */
public class C46032e2 {

    /* renamed from: b */
    @NonNull
    public static final C46032e2 f184976b;

    /* renamed from: a */
    public final k f184977a;

    /* compiled from: WindowInsetsCompat.java */
    @SuppressLint({"SoonBlockedPrivateApi"})
    /* renamed from: m3.e2$a */
    public static class a {

        /* renamed from: a */
        public static Field f184978a;

        /* renamed from: b */
        public static Field f184979b;

        /* renamed from: c */
        public static Field f184980c;

        /* renamed from: d */
        public static boolean f184981d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f184978a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f184979b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f184980c = declaredField3;
                declaredField3.setAccessible(true);
                f184981d = true;
            } catch (ReflectiveOperationException e14) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e14.getMessage(), e14);
            }
        }

        /* renamed from: a */
        public static C46032e2 m145195a(@NonNull View view) throws IllegalAccessException, IllegalArgumentException {
            if (f184981d && view.isAttachedToWindow()) {
                try {
                    Object obj = f184978a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f184979b.get(obj);
                        Rect rect2 = (Rect) f184980c.get(obj);
                        if (rect != null && rect2 != null) {
                            C46032e2 c46032e2M145196a = new b().m145198c(C7442c.m31282c(rect)).m145199d(C7442c.m31282c(rect2)).m145196a();
                            c46032e2M145196a.m145193v(c46032e2M145196a);
                            c46032e2M145196a.m145176d(view.getRootView());
                            return c46032e2M145196a;
                        }
                    }
                } catch (IllegalAccessException e14) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e14.getMessage(), e14);
                }
            }
            return null;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$d */
    public static class d extends c {
        public d() {
        }

        @Override // p423m3.C46032e2.e
        /* renamed from: c */
        public void mo145206c(int i14, @NonNull C7442c c7442c) {
            this.f184983c.setInsets(m.m145245a(i14), c7442c.m31284e());
        }

        public d(@NonNull C46032e2 c46032e2) {
            super(c46032e2);
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$e */
    public static class e {

        /* renamed from: a */
        public final C46032e2 f184984a;

        /* renamed from: b */
        public C7442c[] f184985b;

        public e() {
            this(new C46032e2((C46032e2) null));
        }

        /* renamed from: a */
        public final void m145207a() {
            C7442c[] c7442cArr = this.f184985b;
            if (c7442cArr != null) {
                C7442c c7442cM145178f = c7442cArr[l.m145238e(1)];
                C7442c c7442cM145178f2 = this.f184985b[l.m145238e(2)];
                if (c7442cM145178f2 == null) {
                    c7442cM145178f2 = this.f184984a.m145178f(2);
                }
                if (c7442cM145178f == null) {
                    c7442cM145178f = this.f184984a.m145178f(1);
                }
                mo145204g(C7442c.m31280a(c7442cM145178f, c7442cM145178f2));
                C7442c c7442c = this.f184985b[l.m145238e(16)];
                if (c7442c != null) {
                    mo145203f(c7442c);
                }
                C7442c c7442c2 = this.f184985b[l.m145238e(32)];
                if (c7442c2 != null) {
                    mo145201d(c7442c2);
                }
                C7442c c7442c3 = this.f184985b[l.m145238e(64)];
                if (c7442c3 != null) {
                    mo145205h(c7442c3);
                }
            }
        }

        @NonNull
        /* renamed from: b */
        public C46032e2 mo145200b() {
            throw null;
        }

        /* renamed from: c */
        public void mo145206c(int i14, @NonNull C7442c c7442c) {
            if (this.f184985b == null) {
                this.f184985b = new C7442c[9];
            }
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if ((i14 & i15) != 0) {
                    this.f184985b[l.m145238e(i15)] = c7442c;
                }
            }
        }

        /* renamed from: d */
        public void mo145201d(@NonNull C7442c c7442c) {
            throw null;
        }

        /* renamed from: e */
        public void mo145202e(@NonNull C7442c c7442c) {
            throw null;
        }

        /* renamed from: f */
        public void mo145203f(@NonNull C7442c c7442c) {
            throw null;
        }

        /* renamed from: g */
        public void mo145204g(@NonNull C7442c c7442c) {
            throw null;
        }

        /* renamed from: h */
        public void mo145205h(@NonNull C7442c c7442c) {
            throw null;
        }

        public e(@NonNull C46032e2 c46032e2) {
            this.f184984a = c46032e2;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$h */
    public static class h extends g {
        public h(@NonNull C46032e2 c46032e2, @NonNull WindowInsets windowInsets) {
            super(c46032e2, windowInsets);
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: a */
        public C46032e2 mo145229a() {
            return C46032e2.m145171x(this.f184991c.consumeDisplayCutout());
        }

        @Override // p423m3.C46032e2.f, p423m3.C46032e2.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f184991c, hVar.f184991c) && Objects.equals(this.f184995g, hVar.f184995g);
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: f */
        public C46077q mo145230f() {
            return C46077q.m145359f(this.f184991c.getDisplayCutout());
        }

        @Override // p423m3.C46032e2.k
        public int hashCode() {
            return this.f184991c.hashCode();
        }

        public h(@NonNull C46032e2 c46032e2, @NonNull h hVar) {
            super(c46032e2, hVar);
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$j */
    public static class j extends i {

        /* renamed from: q */
        @NonNull
        public static final C46032e2 f185000q = C46032e2.m145171x(WindowInsets.CONSUMED);

        public j(@NonNull C46032e2 c46032e2, @NonNull WindowInsets windowInsets) {
            super(c46032e2, windowInsets);
        }

        @Override // p423m3.C46032e2.f, p423m3.C46032e2.k
        @NonNull
        /* renamed from: g */
        public C7442c mo145214g(int i14) {
            return C7442c.m31283d(this.f184991c.getInsets(m.m145245a(i14)));
        }

        @Override // p423m3.C46032e2.f, p423m3.C46032e2.k
        @NonNull
        /* renamed from: h */
        public C7442c mo145215h(int i14) {
            return C7442c.m31283d(this.f184991c.getInsetsIgnoringVisibility(m.m145245a(i14)));
        }

        @Override // p423m3.C46032e2.f, p423m3.C46032e2.k
        /* renamed from: q */
        public boolean mo145219q(int i14) {
            return this.f184991c.isVisible(m.m145245a(i14));
        }

        public j(@NonNull C46032e2 c46032e2, @NonNull j jVar) {
            super(c46032e2, jVar);
        }

        @Override // p423m3.C46032e2.f, p423m3.C46032e2.k
        /* renamed from: d */
        public final void mo145212d(@NonNull View view) {
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$l */
    public static final class l {
        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        public static int m145234a() {
            return -1;
        }

        /* renamed from: b */
        public static int m145235b() {
            return 4;
        }

        /* renamed from: c */
        public static int m145236c() {
            return 128;
        }

        /* renamed from: d */
        public static int m145237d() {
            return 8;
        }

        /* renamed from: e */
        public static int m145238e(int i14) {
            if (i14 == 1) {
                return 0;
            }
            if (i14 == 2) {
                return 1;
            }
            if (i14 == 4) {
                return 2;
            }
            if (i14 == 8) {
                return 3;
            }
            if (i14 == 16) {
                return 4;
            }
            if (i14 == 32) {
                return 5;
            }
            if (i14 == 64) {
                return 6;
            }
            if (i14 == 128) {
                return 7;
            }
            if (i14 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i14);
        }

        /* renamed from: f */
        public static int m145239f() {
            return 32;
        }

        /* renamed from: g */
        public static int m145240g() {
            return 2;
        }

        /* renamed from: h */
        public static int m145241h() {
            return 1;
        }

        /* renamed from: i */
        public static int m145242i() {
            return 7;
        }

        /* renamed from: j */
        public static int m145243j() {
            return 16;
        }

        /* renamed from: k */
        public static int m145244k() {
            return 64;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$m */
    public static final class m {
        /* renamed from: a */
        public static int m145245a(int i14) {
            int iStatusBars;
            int i15 = 0;
            for (int i16 = 1; i16 <= 256; i16 <<= 1) {
                if ((i14 & i16) != 0) {
                    if (i16 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i16 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i16 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i16 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i16 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i16 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i16 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i16 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i15 |= iStatusBars;
                }
            }
            return i15;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f184976b = j.f185000q;
        } else {
            f184976b = k.f185001b;
        }
    }

    public C46032e2(@NonNull WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f184977a = new j(this, windowInsets);
        } else {
            this.f184977a = new i(this, windowInsets);
        }
    }

    /* renamed from: p */
    public static C7442c m145170p(@NonNull C7442c c7442c, int i14, int i15, int i16, int i17) {
        int iMax = Math.max(0, c7442c.f38452a - i14);
        int iMax2 = Math.max(0, c7442c.f38453b - i15);
        int iMax3 = Math.max(0, c7442c.f38454c - i16);
        int iMax4 = Math.max(0, c7442c.f38455d - i17);
        return (iMax == i14 && iMax2 == i15 && iMax3 == i16 && iMax4 == i17) ? c7442c : C7442c.m31281b(iMax, iMax2, iMax3, iMax4);
    }

    @NonNull
    /* renamed from: x */
    public static C46032e2 m145171x(@NonNull WindowInsets windowInsets) {
        return m145172y(windowInsets, null);
    }

    @NonNull
    /* renamed from: y */
    public static C46032e2 m145172y(@NonNull WindowInsets windowInsets, View view) {
        C46032e2 c46032e2 = new C46032e2((WindowInsets) C42826i.m135060g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c46032e2.m145193v(C46023c1.m144965F(view));
            c46032e2.m145176d(view.getRootView());
        }
        return c46032e2;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public C46032e2 m145173a() {
        return this.f184977a.mo145229a();
    }

    @NonNull
    @Deprecated
    /* renamed from: b */
    public C46032e2 m145174b() {
        return this.f184977a.mo145225b();
    }

    @NonNull
    @Deprecated
    /* renamed from: c */
    public C46032e2 m145175c() {
        return this.f184977a.mo145226c();
    }

    /* renamed from: d */
    public void m145176d(@NonNull View view) {
        this.f184977a.mo145212d(view);
    }

    /* renamed from: e */
    public C46077q m145177e() {
        return this.f184977a.mo145230f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C46032e2) {
            return C42821d.m135045a(this.f184977a, ((C46032e2) obj).f184977a);
        }
        return false;
    }

    @NonNull
    /* renamed from: f */
    public C7442c m145178f(int i14) {
        return this.f184977a.mo145214g(i14);
    }

    @NonNull
    /* renamed from: g */
    public C7442c m145179g(int i14) {
        return this.f184977a.mo145215h(i14);
    }

    @NonNull
    @Deprecated
    /* renamed from: h */
    public C7442c m145180h() {
        return this.f184977a.mo145227j();
    }

    public int hashCode() {
        k kVar = this.f184977a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    @NonNull
    @Deprecated
    /* renamed from: i */
    public C7442c m145181i() {
        return this.f184977a.mo145232k();
    }

    @Deprecated
    /* renamed from: j */
    public int m145182j() {
        return this.f184977a.mo145216l().f38455d;
    }

    @Deprecated
    /* renamed from: k */
    public int m145183k() {
        return this.f184977a.mo145216l().f38452a;
    }

    @Deprecated
    /* renamed from: l */
    public int m145184l() {
        return this.f184977a.mo145216l().f38454c;
    }

    @Deprecated
    /* renamed from: m */
    public int m145185m() {
        return this.f184977a.mo145216l().f38453b;
    }

    /* renamed from: n */
    public boolean m145186n() {
        C7442c c7442cM145178f = m145178f(l.m145234a());
        C7442c c7442c = C7442c.f38451e;
        return (c7442cM145178f.equals(c7442c) && m145179g(l.m145234a() ^ l.m145237d()).equals(c7442c) && m145177e() == null) ? false : true;
    }

    @NonNull
    /* renamed from: o */
    public C46032e2 m145187o(int i14, int i15, int i16, int i17) {
        return this.f184977a.mo145217n(i14, i15, i16, i17);
    }

    /* renamed from: q */
    public boolean m145188q() {
        return this.f184977a.mo145228o();
    }

    /* renamed from: r */
    public boolean m145189r(int i14) {
        return this.f184977a.mo145219q(i14);
    }

    @NonNull
    @Deprecated
    /* renamed from: s */
    public C46032e2 m145190s(int i14, int i15, int i16, int i17) {
        return new b(this).m145199d(C7442c.m31281b(i14, i15, i16, i17)).m145196a();
    }

    /* renamed from: t */
    public void m145191t(C7442c[] c7442cArr) {
        this.f184977a.mo145220r(c7442cArr);
    }

    /* renamed from: u */
    public void m145192u(@NonNull C7442c c7442c) {
        this.f184977a.mo145221s(c7442c);
    }

    /* renamed from: v */
    public void m145193v(C46032e2 c46032e2) {
        this.f184977a.mo145222t(c46032e2);
    }

    /* renamed from: w */
    public WindowInsets m145194w() {
        k kVar = this.f184977a;
        if (kVar instanceof f) {
            return ((f) kVar).f184991c;
        }
        return null;
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$c */
    public static class c extends e {

        /* renamed from: c */
        public final WindowInsets.Builder f184983c;

        public c() {
            this.f184983c = new WindowInsets.Builder();
        }

        @Override // p423m3.C46032e2.e
        @NonNull
        /* renamed from: b */
        public C46032e2 mo145200b() {
            m145207a();
            C46032e2 c46032e2M145171x = C46032e2.m145171x(this.f184983c.build());
            c46032e2M145171x.m145191t(this.f184985b);
            return c46032e2M145171x;
        }

        @Override // p423m3.C46032e2.e
        /* renamed from: d */
        public void mo145201d(@NonNull C7442c c7442c) {
            this.f184983c.setMandatorySystemGestureInsets(c7442c.m31284e());
        }

        @Override // p423m3.C46032e2.e
        /* renamed from: e */
        public void mo145202e(@NonNull C7442c c7442c) {
            this.f184983c.setStableInsets(c7442c.m31284e());
        }

        @Override // p423m3.C46032e2.e
        /* renamed from: f */
        public void mo145203f(@NonNull C7442c c7442c) {
            this.f184983c.setSystemGestureInsets(c7442c.m31284e());
        }

        @Override // p423m3.C46032e2.e
        /* renamed from: g */
        public void mo145204g(@NonNull C7442c c7442c) {
            this.f184983c.setSystemWindowInsets(c7442c.m31284e());
        }

        @Override // p423m3.C46032e2.e
        /* renamed from: h */
        public void mo145205h(@NonNull C7442c c7442c) {
            this.f184983c.setTappableElementInsets(c7442c.m31284e());
        }

        public c(@NonNull C46032e2 c46032e2) {
            WindowInsets.Builder builder;
            super(c46032e2);
            WindowInsets windowInsetsM145194w = c46032e2.m145194w();
            if (windowInsetsM145194w != null) {
                builder = new WindowInsets.Builder(windowInsetsM145194w);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f184983c = builder;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$g */
    public static class g extends f {

        /* renamed from: m */
        public C7442c f184996m;

        public g(@NonNull C46032e2 c46032e2, @NonNull WindowInsets windowInsets) {
            super(c46032e2, windowInsets);
            this.f184996m = null;
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: b */
        public C46032e2 mo145225b() {
            return C46032e2.m145171x(this.f184991c.consumeStableInsets());
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: c */
        public C46032e2 mo145226c() {
            return C46032e2.m145171x(this.f184991c.consumeSystemWindowInsets());
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: j */
        public final C7442c mo145227j() {
            if (this.f184996m == null) {
                this.f184996m = C7442c.m31281b(this.f184991c.getStableInsetLeft(), this.f184991c.getStableInsetTop(), this.f184991c.getStableInsetRight(), this.f184991c.getStableInsetBottom());
            }
            return this.f184996m;
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: o */
        public boolean mo145228o() {
            return this.f184991c.isConsumed();
        }

        public g(@NonNull C46032e2 c46032e2, @NonNull g gVar) {
            super(c46032e2, gVar);
            this.f184996m = null;
            this.f184996m = gVar.f184996m;
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$f */
    public static class f extends k {

        /* renamed from: h */
        public static boolean f184986h = false;

        /* renamed from: i */
        public static Method f184987i;

        /* renamed from: j */
        public static Class<?> f184988j;

        /* renamed from: k */
        public static Field f184989k;

        /* renamed from: l */
        public static Field f184990l;

        /* renamed from: c */
        @NonNull
        public final WindowInsets f184991c;

        /* renamed from: d */
        public C7442c[] f184992d;

        /* renamed from: e */
        public C7442c f184993e;

        /* renamed from: f */
        public C46032e2 f184994f;

        /* renamed from: g */
        public C7442c f184995g;

        public f(@NonNull C46032e2 c46032e2, @NonNull WindowInsets windowInsets) {
            super(c46032e2);
            this.f184993e = null;
            this.f184991c = windowInsets;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        /* renamed from: u */
        private C7442c m145208u(int i14, boolean z14) {
            C7442c c7442cM31280a = C7442c.f38451e;
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if ((i14 & i15) != 0) {
                    c7442cM31280a = C7442c.m31280a(c7442cM31280a, m145223v(i15, z14));
                }
            }
            return c7442cM31280a;
        }

        /* renamed from: w */
        private C7442c m145209w() {
            C46032e2 c46032e2 = this.f184994f;
            return c46032e2 != null ? c46032e2.m145180h() : C7442c.f38451e;
        }

        /* renamed from: x */
        private C7442c m145210x(@NonNull View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f184986h) {
                m145211z();
            }
            Method method = f184987i;
            if (method != null && f184988j != null && f184989k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f184989k.get(f184990l.get(objInvoke));
                    if (rect != null) {
                        return C7442c.m31282c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e14) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e14.getMessage(), e14);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        /* renamed from: z */
        private static void m145211z() throws ClassNotFoundException, SecurityException {
            try {
                f184987i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f184988j = cls;
                f184989k = cls.getDeclaredField("mVisibleInsets");
                f184990l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f184989k.setAccessible(true);
                f184990l.setAccessible(true);
            } catch (ReflectiveOperationException e14) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e14.getMessage(), e14);
            }
            f184986h = true;
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: d */
        public void mo145212d(@NonNull View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            C7442c c7442cM145210x = m145210x(view);
            if (c7442cM145210x == null) {
                c7442cM145210x = C7442c.f38451e;
            }
            mo145221s(c7442cM145210x);
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: e */
        public void mo145213e(@NonNull C46032e2 c46032e2) {
            c46032e2.m145193v(this.f184994f);
            c46032e2.m145192u(this.f184995g);
        }

        @Override // p423m3.C46032e2.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f184995g, ((f) obj).f184995g);
            }
            return false;
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: g */
        public C7442c mo145214g(int i14) {
            return m145208u(i14, false);
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: h */
        public C7442c mo145215h(int i14) {
            return m145208u(i14, true);
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: l */
        public final C7442c mo145216l() {
            if (this.f184993e == null) {
                this.f184993e = C7442c.m31281b(this.f184991c.getSystemWindowInsetLeft(), this.f184991c.getSystemWindowInsetTop(), this.f184991c.getSystemWindowInsetRight(), this.f184991c.getSystemWindowInsetBottom());
            }
            return this.f184993e;
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: n */
        public C46032e2 mo145217n(int i14, int i15, int i16, int i17) {
            b bVar = new b(C46032e2.m145171x(this.f184991c));
            bVar.m145199d(C46032e2.m145170p(mo145216l(), i14, i15, i16, i17));
            bVar.m145198c(C46032e2.m145170p(mo145227j(), i14, i15, i16, i17));
            return bVar.m145196a();
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: p */
        public boolean mo145218p() {
            return this.f184991c.isRound();
        }

        @Override // p423m3.C46032e2.k
        @SuppressLint({"WrongConstant"})
        /* renamed from: q */
        public boolean mo145219q(int i14) {
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if ((i14 & i15) != 0 && !m145224y(i15)) {
                    return false;
                }
            }
            return true;
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: r */
        public void mo145220r(C7442c[] c7442cArr) {
            this.f184992d = c7442cArr;
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: s */
        public void mo145221s(@NonNull C7442c c7442c) {
            this.f184995g = c7442c;
        }

        @Override // p423m3.C46032e2.k
        /* renamed from: t */
        public void mo145222t(C46032e2 c46032e2) {
            this.f184994f = c46032e2;
        }

        @NonNull
        /* renamed from: v */
        public C7442c m145223v(int i14, boolean z14) {
            C7442c c7442cM145180h;
            int i15;
            if (i14 == 1) {
                return z14 ? C7442c.m31281b(0, Math.max(m145209w().f38453b, mo145216l().f38453b), 0, 0) : C7442c.m31281b(0, mo145216l().f38453b, 0, 0);
            }
            if (i14 == 2) {
                if (z14) {
                    C7442c c7442cM145209w = m145209w();
                    C7442c c7442cMo145227j = mo145227j();
                    return C7442c.m31281b(Math.max(c7442cM145209w.f38452a, c7442cMo145227j.f38452a), 0, Math.max(c7442cM145209w.f38454c, c7442cMo145227j.f38454c), Math.max(c7442cM145209w.f38455d, c7442cMo145227j.f38455d));
                }
                C7442c c7442cMo145216l = mo145216l();
                C46032e2 c46032e2 = this.f184994f;
                c7442cM145180h = c46032e2 != null ? c46032e2.m145180h() : null;
                int iMin = c7442cMo145216l.f38455d;
                if (c7442cM145180h != null) {
                    iMin = Math.min(iMin, c7442cM145180h.f38455d);
                }
                return C7442c.m31281b(c7442cMo145216l.f38452a, 0, c7442cMo145216l.f38454c, iMin);
            }
            if (i14 != 8) {
                if (i14 == 16) {
                    return mo145232k();
                }
                if (i14 == 32) {
                    return mo145231i();
                }
                if (i14 == 64) {
                    return mo145233m();
                }
                if (i14 != 128) {
                    return C7442c.f38451e;
                }
                C46032e2 c46032e22 = this.f184994f;
                C46077q c46077qM145177e = c46032e22 != null ? c46032e22.m145177e() : mo145230f();
                return c46077qM145177e != null ? C7442c.m31281b(c46077qM145177e.m145361b(), c46077qM145177e.m145363d(), c46077qM145177e.m145362c(), c46077qM145177e.m145360a()) : C7442c.f38451e;
            }
            C7442c[] c7442cArr = this.f184992d;
            c7442cM145180h = c7442cArr != null ? c7442cArr[l.m145238e(8)] : null;
            if (c7442cM145180h != null) {
                return c7442cM145180h;
            }
            C7442c c7442cMo145216l2 = mo145216l();
            C7442c c7442cM145209w2 = m145209w();
            int i16 = c7442cMo145216l2.f38455d;
            if (i16 > c7442cM145209w2.f38455d) {
                return C7442c.m31281b(0, 0, 0, i16);
            }
            C7442c c7442c = this.f184995g;
            return (c7442c == null || c7442c.equals(C7442c.f38451e) || (i15 = this.f184995g.f38455d) <= c7442cM145209w2.f38455d) ? C7442c.f38451e : C7442c.m31281b(0, 0, 0, i15);
        }

        /* renamed from: y */
        public boolean m145224y(int i14) {
            if (i14 != 1 && i14 != 2) {
                if (i14 == 4) {
                    return false;
                }
                if (i14 != 8 && i14 != 128) {
                    return true;
                }
            }
            return !m145223v(i14, false).equals(C7442c.f38451e);
        }

        public f(@NonNull C46032e2 c46032e2, @NonNull f fVar) {
            this(c46032e2, new WindowInsets(fVar.f184991c));
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$b */
    public static final class b {

        /* renamed from: a */
        public final e f184982a;

        public b() {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f184982a = new d();
            } else {
                this.f184982a = new c();
            }
        }

        @NonNull
        /* renamed from: a */
        public C46032e2 m145196a() {
            return this.f184982a.mo145200b();
        }

        @NonNull
        /* renamed from: b */
        public b m145197b(int i14, @NonNull C7442c c7442c) {
            this.f184982a.mo145206c(i14, c7442c);
            return this;
        }

        @NonNull
        @Deprecated
        /* renamed from: c */
        public b m145198c(@NonNull C7442c c7442c) {
            this.f184982a.mo145202e(c7442c);
            return this;
        }

        @NonNull
        @Deprecated
        /* renamed from: d */
        public b m145199d(@NonNull C7442c c7442c) {
            this.f184982a.mo145204g(c7442c);
            return this;
        }

        public b(@NonNull C46032e2 c46032e2) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f184982a = new d(c46032e2);
            } else {
                this.f184982a = new c(c46032e2);
            }
        }
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$i */
    public static class i extends h {

        /* renamed from: n */
        public C7442c f184997n;

        /* renamed from: o */
        public C7442c f184998o;

        /* renamed from: p */
        public C7442c f184999p;

        public i(@NonNull C46032e2 c46032e2, @NonNull WindowInsets windowInsets) {
            super(c46032e2, windowInsets);
            this.f184997n = null;
            this.f184998o = null;
            this.f184999p = null;
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: i */
        public C7442c mo145231i() {
            if (this.f184998o == null) {
                this.f184998o = C7442c.m31283d(this.f184991c.getMandatorySystemGestureInsets());
            }
            return this.f184998o;
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: k */
        public C7442c mo145232k() {
            if (this.f184997n == null) {
                this.f184997n = C7442c.m31283d(this.f184991c.getSystemGestureInsets());
            }
            return this.f184997n;
        }

        @Override // p423m3.C46032e2.k
        @NonNull
        /* renamed from: m */
        public C7442c mo145233m() {
            if (this.f184999p == null) {
                this.f184999p = C7442c.m31283d(this.f184991c.getTappableElementInsets());
            }
            return this.f184999p;
        }

        @Override // p423m3.C46032e2.f, p423m3.C46032e2.k
        @NonNull
        /* renamed from: n */
        public C46032e2 mo145217n(int i14, int i15, int i16, int i17) {
            return C46032e2.m145171x(this.f184991c.inset(i14, i15, i16, i17));
        }

        public i(@NonNull C46032e2 c46032e2, @NonNull i iVar) {
            super(c46032e2, iVar);
            this.f184997n = null;
            this.f184998o = null;
            this.f184999p = null;
        }
    }

    public C46032e2(C46032e2 c46032e2) {
        if (c46032e2 != null) {
            k kVar = c46032e2.f184977a;
            if (Build.VERSION.SDK_INT >= 30 && (kVar instanceof j)) {
                this.f184977a = new j(this, (j) kVar);
            } else if (kVar instanceof i) {
                this.f184977a = new i(this, (i) kVar);
            } else if (kVar instanceof h) {
                this.f184977a = new h(this, (h) kVar);
            } else if (kVar instanceof g) {
                this.f184977a = new g(this, (g) kVar);
            } else if (kVar instanceof f) {
                this.f184977a = new f(this, (f) kVar);
            } else {
                this.f184977a = new k(this);
            }
            kVar.mo145213e(this);
            return;
        }
        this.f184977a = new k(this);
    }

    /* compiled from: WindowInsetsCompat.java */
    /* renamed from: m3.e2$k */
    public static class k {

        /* renamed from: b */
        @NonNull
        public static final C46032e2 f185001b = new b().m145196a().m145173a().m145174b().m145175c();

        /* renamed from: a */
        public final C46032e2 f185002a;

        public k(@NonNull C46032e2 c46032e2) {
            this.f185002a = c46032e2;
        }

        @NonNull
        /* renamed from: a */
        public C46032e2 mo145229a() {
            return this.f185002a;
        }

        @NonNull
        /* renamed from: b */
        public C46032e2 mo145225b() {
            return this.f185002a;
        }

        @NonNull
        /* renamed from: c */
        public C46032e2 mo145226c() {
            return this.f185002a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return mo145218p() == kVar.mo145218p() && mo145228o() == kVar.mo145228o() && C42821d.m135045a(mo145216l(), kVar.mo145216l()) && C42821d.m135045a(mo145227j(), kVar.mo145227j()) && C42821d.m135045a(mo145230f(), kVar.mo145230f());
        }

        /* renamed from: f */
        public C46077q mo145230f() {
            return null;
        }

        @NonNull
        /* renamed from: g */
        public C7442c mo145214g(int i14) {
            return C7442c.f38451e;
        }

        @NonNull
        /* renamed from: h */
        public C7442c mo145215h(int i14) {
            if ((i14 & 8) == 0) {
                return C7442c.f38451e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return C42821d.m135046b(Boolean.valueOf(mo145218p()), Boolean.valueOf(mo145228o()), mo145216l(), mo145227j(), mo145230f());
        }

        @NonNull
        /* renamed from: i */
        public C7442c mo145231i() {
            return mo145216l();
        }

        @NonNull
        /* renamed from: j */
        public C7442c mo145227j() {
            return C7442c.f38451e;
        }

        @NonNull
        /* renamed from: k */
        public C7442c mo145232k() {
            return mo145216l();
        }

        @NonNull
        /* renamed from: l */
        public C7442c mo145216l() {
            return C7442c.f38451e;
        }

        @NonNull
        /* renamed from: m */
        public C7442c mo145233m() {
            return mo145216l();
        }

        @NonNull
        /* renamed from: n */
        public C46032e2 mo145217n(int i14, int i15, int i16, int i17) {
            return f185001b;
        }

        /* renamed from: o */
        public boolean mo145228o() {
            return false;
        }

        /* renamed from: p */
        public boolean mo145218p() {
            return false;
        }

        /* renamed from: q */
        public boolean mo145219q(int i14) {
            return true;
        }

        /* renamed from: d */
        public void mo145212d(@NonNull View view) {
        }

        /* renamed from: e */
        public void mo145213e(@NonNull C46032e2 c46032e2) {
        }

        /* renamed from: r */
        public void mo145220r(C7442c[] c7442cArr) {
        }

        /* renamed from: s */
        public void mo145221s(@NonNull C7442c c7442c) {
        }

        /* renamed from: t */
        public void mo145222t(C46032e2 c46032e2) {
        }
    }
}
