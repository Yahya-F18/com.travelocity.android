package p690w2;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p502p2.C59327d;
import p660v2.C77128b;
import p660v2.C77131e;
import p660v2.C77132f;

/* compiled from: WidgetGroup.java */
/* renamed from: w2.o */
/* loaded from: classes.dex */
public class C78695o {

    /* renamed from: g */
    public static int f322671g;

    /* renamed from: b */
    public int f322673b;

    /* renamed from: d */
    public int f322675d;

    /* renamed from: a */
    public ArrayList<C77131e> f322672a = new ArrayList<>();

    /* renamed from: c */
    public boolean f322674c = false;

    /* renamed from: e */
    public ArrayList<a> f322676e = null;

    /* renamed from: f */
    public int f322677f = -1;

    /* compiled from: WidgetGroup.java */
    /* renamed from: w2.o$a */
    public class a {

        /* renamed from: a */
        public WeakReference<C77131e> f322678a;

        /* renamed from: b */
        public int f322679b;

        /* renamed from: c */
        public int f322680c;

        /* renamed from: d */
        public int f322681d;

        /* renamed from: e */
        public int f322682e;

        /* renamed from: f */
        public int f322683f;

        /* renamed from: g */
        public int f322684g;

        public a(C77131e c77131e, C59327d c59327d, int i14) {
            this.f322678a = new WeakReference<>(c77131e);
            this.f322679b = c59327d.m185627y(c77131e.f313309O);
            this.f322680c = c59327d.m185627y(c77131e.f313310P);
            this.f322681d = c59327d.m185627y(c77131e.f313311Q);
            this.f322682e = c59327d.m185627y(c77131e.f313312R);
            this.f322683f = c59327d.m185627y(c77131e.f313313S);
            this.f322684g = i14;
        }
    }

    public C78695o(int i14) {
        int i15 = f322671g;
        f322671g = i15 + 1;
        this.f322673b = i15;
        this.f322675d = i14;
    }

    /* renamed from: a */
    public boolean m247089a(C77131e c77131e) {
        if (this.f322672a.contains(c77131e)) {
            return false;
        }
        this.f322672a.add(c77131e);
        return true;
    }

    /* renamed from: b */
    public void m247090b(ArrayList<C78695o> arrayList) {
        int size = this.f322672a.size();
        if (this.f322677f != -1 && size > 0) {
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                C78695o c78695o = arrayList.get(i14);
                if (this.f322677f == c78695o.f322673b) {
                    m247095g(this.f322675d, c78695o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: c */
    public int m247091c() {
        return this.f322673b;
    }

    /* renamed from: d */
    public int m247092d() {
        return this.f322675d;
    }

    /* renamed from: e */
    public final String m247093e() {
        int i14 = this.f322675d;
        return i14 == 0 ? "Horizontal" : i14 == 1 ? "Vertical" : i14 == 2 ? "Both" : "Unknown";
    }

    /* renamed from: f */
    public int m247094f(C59327d c59327d, int i14) {
        if (this.f322672a.size() == 0) {
            return 0;
        }
        return m247098j(c59327d, this.f322672a, i14);
    }

    /* renamed from: g */
    public void m247095g(int i14, C78695o c78695o) {
        Iterator<C77131e> it = this.f322672a.iterator();
        while (it.hasNext()) {
            C77131e next = it.next();
            c78695o.m247089a(next);
            if (i14 == 0) {
                next.f313302I0 = c78695o.m247091c();
            } else {
                next.f313304J0 = c78695o.m247091c();
            }
        }
        this.f322677f = c78695o.f322673b;
    }

    /* renamed from: h */
    public void m247096h(boolean z14) {
        this.f322674c = z14;
    }

    /* renamed from: i */
    public void m247097i(int i14) {
        this.f322675d = i14;
    }

    /* renamed from: j */
    public final int m247098j(C59327d c59327d, ArrayList<C77131e> arrayList, int i14) {
        int iM185627y;
        int iM185627y2;
        C77132f c77132f = (C77132f) arrayList.get(0).m241965L();
        c59327d.m185604E();
        c77132f.mo241908g(c59327d, false);
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            arrayList.get(i15).mo241908g(c59327d, false);
        }
        if (i14 == 0 && c77132f.f313390W0 > 0) {
            C77128b.m241918b(c77132f, c59327d, arrayList, 0);
        }
        if (i14 == 1 && c77132f.f313391X0 > 0) {
            C77128b.m241918b(c77132f, c59327d, arrayList, 1);
        }
        try {
            c59327d.m185600A();
        } catch (Exception e14) {
            e14.printStackTrace();
        }
        this.f322676e = new ArrayList<>();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            this.f322676e.add(new a(arrayList.get(i16), c59327d, i14));
        }
        if (i14 == 0) {
            iM185627y = c59327d.m185627y(c77132f.f313309O);
            iM185627y2 = c59327d.m185627y(c77132f.f313311Q);
            c59327d.m185604E();
        } else {
            iM185627y = c59327d.m185627y(c77132f.f313310P);
            iM185627y2 = c59327d.m185627y(c77132f.f313312R);
            c59327d.m185604E();
        }
        return iM185627y2 - iM185627y;
    }

    public String toString() {
        String str = m247093e() + " [" + this.f322673b + "] <";
        Iterator<C77131e> it = this.f322672a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().m242045t();
        }
        return str + " >";
    }
}
