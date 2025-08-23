package p660v2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p502p2.C59326c;
import p502p2.C59332i;
import p690w2.C78689i;
import p690w2.C78695o;

/* compiled from: ConstraintAnchor.java */
/* renamed from: v2.d */
/* loaded from: classes.dex */
public class C77130d {

    /* renamed from: b */
    public int f313265b;

    /* renamed from: c */
    public boolean f313266c;

    /* renamed from: d */
    public final C77131e f313267d;

    /* renamed from: e */
    public final b f313268e;

    /* renamed from: f */
    public C77130d f313269f;

    /* renamed from: i */
    public C59332i f313272i;

    /* renamed from: a */
    public HashSet<C77130d> f313264a = null;

    /* renamed from: g */
    public int f313270g = 0;

    /* renamed from: h */
    public int f313271h = Integer.MIN_VALUE;

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: v2.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f313273a;

        static {
            int[] iArr = new int[b.values().length];
            f313273a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f313273a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f313273a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f313273a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f313273a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f313273a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f313273a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f313273a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f313273a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: v2.d$b */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C77130d(C77131e c77131e, b bVar) {
        this.f313267d = c77131e;
        this.f313268e = bVar;
    }

    /* renamed from: a */
    public boolean m241922a(C77130d c77130d, int i14) {
        return m241923b(c77130d, i14, Integer.MIN_VALUE, false);
    }

    /* renamed from: b */
    public boolean m241923b(C77130d c77130d, int i14, int i15, boolean z14) {
        if (c77130d == null) {
            m241938q();
            return true;
        }
        if (!z14 && !m241937p(c77130d)) {
            return false;
        }
        this.f313269f = c77130d;
        if (c77130d.f313264a == null) {
            c77130d.f313264a = new HashSet<>();
        }
        HashSet<C77130d> hashSet = this.f313269f.f313264a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f313270g = i14;
        this.f313271h = i15;
        return true;
    }

    /* renamed from: c */
    public void m241924c(int i14, ArrayList<C78695o> arrayList, C78695o c78695o) {
        HashSet<C77130d> hashSet = this.f313264a;
        if (hashSet != null) {
            Iterator<C77130d> it = hashSet.iterator();
            while (it.hasNext()) {
                C78689i.m247076a(it.next().f313267d, i14, arrayList, c78695o);
            }
        }
    }

    /* renamed from: d */
    public HashSet<C77130d> m241925d() {
        return this.f313264a;
    }

    /* renamed from: e */
    public int m241926e() {
        if (this.f313266c) {
            return this.f313265b;
        }
        return 0;
    }

    /* renamed from: f */
    public int m241927f() {
        C77130d c77130d;
        if (this.f313267d.m241989X() == 8) {
            return 0;
        }
        return (this.f313271h == Integer.MIN_VALUE || (c77130d = this.f313269f) == null || c77130d.f313267d.m241989X() != 8) ? this.f313270g : this.f313271h;
    }

    /* renamed from: g */
    public final C77130d m241928g() {
        switch (a.f313273a[this.f313268e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f313267d.f313311Q;
            case 3:
                return this.f313267d.f313309O;
            case 4:
                return this.f313267d.f313312R;
            case 5:
                return this.f313267d.f313310P;
            default:
                throw new AssertionError(this.f313268e.name());
        }
    }

    /* renamed from: h */
    public C77131e m241929h() {
        return this.f313267d;
    }

    /* renamed from: i */
    public C59332i m241930i() {
        return this.f313272i;
    }

    /* renamed from: j */
    public C77130d m241931j() {
        return this.f313269f;
    }

    /* renamed from: k */
    public b m241932k() {
        return this.f313268e;
    }

    /* renamed from: l */
    public boolean m241933l() {
        HashSet<C77130d> hashSet = this.f313264a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C77130d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m241928g().m241936o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m241934m() {
        HashSet<C77130d> hashSet = this.f313264a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: n */
    public boolean m241935n() {
        return this.f313266c;
    }

    /* renamed from: o */
    public boolean m241936o() {
        return this.f313269f != null;
    }

    /* renamed from: p */
    public boolean m241937p(C77130d c77130d) {
        if (c77130d == null) {
            return false;
        }
        b bVarM241932k = c77130d.m241932k();
        b bVar = this.f313268e;
        if (bVarM241932k == bVar) {
            return bVar != b.BASELINE || (c77130d.m241929h().m241997b0() && m241929h().m241997b0());
        }
        switch (a.f313273a[bVar.ordinal()]) {
            case 1:
                return (bVarM241932k == b.BASELINE || bVarM241932k == b.CENTER_X || bVarM241932k == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z14 = bVarM241932k == b.LEFT || bVarM241932k == b.RIGHT;
                return c77130d.m241929h() instanceof C77134h ? z14 || bVarM241932k == b.CENTER_X : z14;
            case 4:
            case 5:
                boolean z15 = bVarM241932k == b.TOP || bVarM241932k == b.BOTTOM;
                return c77130d.m241929h() instanceof C77134h ? z15 || bVarM241932k == b.CENTER_Y : z15;
            case 6:
                return (bVarM241932k == b.LEFT || bVarM241932k == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f313268e.name());
        }
    }

    /* renamed from: q */
    public void m241938q() {
        HashSet<C77130d> hashSet;
        C77130d c77130d = this.f313269f;
        if (c77130d != null && (hashSet = c77130d.f313264a) != null) {
            hashSet.remove(this);
            if (this.f313269f.f313264a.size() == 0) {
                this.f313269f.f313264a = null;
            }
        }
        this.f313264a = null;
        this.f313269f = null;
        this.f313270g = 0;
        this.f313271h = Integer.MIN_VALUE;
        this.f313266c = false;
        this.f313265b = 0;
    }

    /* renamed from: r */
    public void m241939r() {
        this.f313266c = false;
        this.f313265b = 0;
    }

    /* renamed from: s */
    public void m241940s(C59326c c59326c) {
        C59332i c59332i = this.f313272i;
        if (c59332i == null) {
            this.f313272i = new C59332i(C59332i.a.UNRESTRICTED, null);
        } else {
            c59332i.m185645l();
        }
    }

    /* renamed from: t */
    public void m241941t(int i14) {
        this.f313265b = i14;
        this.f313266c = true;
    }

    public String toString() {
        return this.f313267d.m242045t() + ":" + this.f313268e.toString();
    }

    /* renamed from: u */
    public void m241942u(int i14) {
        if (m241936o()) {
            this.f313271h = i14;
        }
    }
}
