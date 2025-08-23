package p608t2;

import java.util.HashMap;
import p525q2.C61846a;
import p660v2.C77130d;
import p660v2.C77131e;

/* compiled from: WidgetFrame.java */
/* renamed from: t2.f */
/* loaded from: classes.dex */
public class C71367f {

    /* renamed from: u */
    public static float f286002u = Float.NaN;

    /* renamed from: a */
    public C77131e f286003a;

    /* renamed from: b */
    public int f286004b;

    /* renamed from: c */
    public int f286005c;

    /* renamed from: d */
    public int f286006d;

    /* renamed from: e */
    public int f286007e;

    /* renamed from: f */
    public float f286008f;

    /* renamed from: g */
    public float f286009g;

    /* renamed from: h */
    public float f286010h;

    /* renamed from: i */
    public float f286011i;

    /* renamed from: j */
    public float f286012j;

    /* renamed from: k */
    public float f286013k;

    /* renamed from: l */
    public float f286014l;

    /* renamed from: m */
    public float f286015m;

    /* renamed from: n */
    public float f286016n;

    /* renamed from: o */
    public float f286017o;

    /* renamed from: p */
    public float f286018p;

    /* renamed from: q */
    public float f286019q;

    /* renamed from: r */
    public int f286020r;

    /* renamed from: s */
    public final HashMap<String, C61846a> f286021s;

    /* renamed from: t */
    public String f286022t;

    public C71367f() {
        this.f286003a = null;
        this.f286004b = 0;
        this.f286005c = 0;
        this.f286006d = 0;
        this.f286007e = 0;
        this.f286008f = Float.NaN;
        this.f286009g = Float.NaN;
        this.f286010h = Float.NaN;
        this.f286011i = Float.NaN;
        this.f286012j = Float.NaN;
        this.f286013k = Float.NaN;
        this.f286014l = Float.NaN;
        this.f286015m = Float.NaN;
        this.f286016n = Float.NaN;
        this.f286017o = Float.NaN;
        this.f286018p = Float.NaN;
        this.f286019q = Float.NaN;
        this.f286020r = 0;
        this.f286021s = new HashMap<>();
        this.f286022t = null;
    }

    /* renamed from: a */
    public static void m223250a(StringBuilder sb4, String str, float f14) {
        if (Float.isNaN(f14)) {
            return;
        }
        sb4.append(str);
        sb4.append(": ");
        sb4.append(f14);
        sb4.append(",\n");
    }

    /* renamed from: b */
    public static void m223251b(StringBuilder sb4, String str, int i14) {
        sb4.append(str);
        sb4.append(": ");
        sb4.append(i14);
        sb4.append(",\n");
    }

    /* renamed from: c */
    public boolean m223252c() {
        return Float.isNaN(this.f286010h) && Float.isNaN(this.f286011i) && Float.isNaN(this.f286012j) && Float.isNaN(this.f286013k) && Float.isNaN(this.f286014l) && Float.isNaN(this.f286015m) && Float.isNaN(this.f286016n) && Float.isNaN(this.f286017o) && Float.isNaN(this.f286018p);
    }

    /* renamed from: d */
    public StringBuilder m223253d(StringBuilder sb4, boolean z14) {
        sb4.append("{\n");
        m223251b(sb4, "left", this.f286004b);
        m223251b(sb4, "top", this.f286005c);
        m223251b(sb4, "right", this.f286006d);
        m223251b(sb4, "bottom", this.f286007e);
        m223250a(sb4, "pivotX", this.f286008f);
        m223250a(sb4, "pivotY", this.f286009g);
        m223250a(sb4, "rotationX", this.f286010h);
        m223250a(sb4, "rotationY", this.f286011i);
        m223250a(sb4, "rotationZ", this.f286012j);
        m223250a(sb4, "translationX", this.f286013k);
        m223250a(sb4, "translationY", this.f286014l);
        m223250a(sb4, "translationZ", this.f286015m);
        m223250a(sb4, "scaleX", this.f286016n);
        m223250a(sb4, "scaleY", this.f286017o);
        m223250a(sb4, "alpha", this.f286018p);
        m223251b(sb4, "visibility", this.f286020r);
        m223250a(sb4, "interpolatedPos", this.f286019q);
        if (this.f286003a != null) {
            for (C77130d.b bVar : C77130d.b.values()) {
                m223254e(sb4, bVar);
            }
        }
        if (z14) {
            m223250a(sb4, "phone_orientation", f286002u);
        }
        if (z14) {
            m223250a(sb4, "phone_orientation", f286002u);
        }
        if (this.f286021s.size() != 0) {
            sb4.append("custom : {\n");
            for (String str : this.f286021s.keySet()) {
                C61846a c61846a = this.f286021s.get(str);
                sb4.append(str);
                sb4.append(": ");
                switch (c61846a.m192982h()) {
                    case 900:
                        sb4.append(c61846a.m192979e());
                        sb4.append(",\n");
                        break;
                    case 901:
                    case 905:
                        sb4.append(c61846a.m192978d());
                        sb4.append(",\n");
                        break;
                    case 902:
                        sb4.append("'");
                        sb4.append(C61846a.m192975a(c61846a.m192979e()));
                        sb4.append("',\n");
                        break;
                    case 903:
                        sb4.append("'");
                        sb4.append(c61846a.m192981g());
                        sb4.append("',\n");
                        break;
                    case 904:
                        sb4.append("'");
                        sb4.append(c61846a.m192977c());
                        sb4.append("',\n");
                        break;
                }
            }
            sb4.append("}\n");
        }
        sb4.append("}\n");
        return sb4;
    }

    /* renamed from: e */
    public final void m223254e(StringBuilder sb4, C77130d.b bVar) {
        C77130d c77130dMo242032o = this.f286003a.mo242032o(bVar);
        if (c77130dMo242032o == null || c77130dMo242032o.f313269f == null) {
            return;
        }
        sb4.append("Anchor");
        sb4.append(bVar.name());
        sb4.append(": ['");
        String str = c77130dMo242032o.f313269f.m241929h().f313349o;
        if (str == null) {
            str = "#PARENT";
        }
        sb4.append(str);
        sb4.append("', '");
        sb4.append(c77130dMo242032o.f313269f.m241932k().name());
        sb4.append("', '");
        sb4.append(c77130dMo242032o.f313270g);
        sb4.append("'],\n");
    }

    /* renamed from: f */
    public void m223255f(String str, int i14, float f14) {
        if (this.f286021s.containsKey(str)) {
            this.f286021s.get(str).m192983i(f14);
        } else {
            this.f286021s.put(str, new C61846a(str, i14, f14));
        }
    }

    /* renamed from: g */
    public void m223256g(String str, int i14, int i15) {
        if (this.f286021s.containsKey(str)) {
            this.f286021s.get(str).m192984j(i15);
        } else {
            this.f286021s.put(str, new C61846a(str, i14, i15));
        }
    }

    /* renamed from: h */
    public C71367f m223257h() {
        C77131e c77131e = this.f286003a;
        if (c77131e != null) {
            this.f286004b = c77131e.m241951E();
            this.f286005c = this.f286003a.m241979S();
            this.f286006d = this.f286003a.m241969N();
            this.f286007e = this.f286003a.m242039r();
            m223258i(this.f286003a.f313347n);
        }
        return this;
    }

    /* renamed from: i */
    public void m223258i(C71367f c71367f) {
        this.f286008f = c71367f.f286008f;
        this.f286009g = c71367f.f286009g;
        this.f286010h = c71367f.f286010h;
        this.f286011i = c71367f.f286011i;
        this.f286012j = c71367f.f286012j;
        this.f286013k = c71367f.f286013k;
        this.f286014l = c71367f.f286014l;
        this.f286015m = c71367f.f286015m;
        this.f286016n = c71367f.f286016n;
        this.f286017o = c71367f.f286017o;
        this.f286018p = c71367f.f286018p;
        this.f286020r = c71367f.f286020r;
        this.f286021s.clear();
        for (C61846a c61846a : c71367f.f286021s.values()) {
            this.f286021s.put(c61846a.m192980f(), c61846a.m192976b());
        }
    }

    public C71367f(C77131e c77131e) {
        this.f286003a = null;
        this.f286004b = 0;
        this.f286005c = 0;
        this.f286006d = 0;
        this.f286007e = 0;
        this.f286008f = Float.NaN;
        this.f286009g = Float.NaN;
        this.f286010h = Float.NaN;
        this.f286011i = Float.NaN;
        this.f286012j = Float.NaN;
        this.f286013k = Float.NaN;
        this.f286014l = Float.NaN;
        this.f286015m = Float.NaN;
        this.f286016n = Float.NaN;
        this.f286017o = Float.NaN;
        this.f286018p = Float.NaN;
        this.f286019q = Float.NaN;
        this.f286020r = 0;
        this.f286021s = new HashMap<>();
        this.f286022t = null;
        this.f286003a = c77131e;
    }

    public C71367f(C71367f c71367f) {
        this.f286003a = null;
        this.f286004b = 0;
        this.f286005c = 0;
        this.f286006d = 0;
        this.f286007e = 0;
        this.f286008f = Float.NaN;
        this.f286009g = Float.NaN;
        this.f286010h = Float.NaN;
        this.f286011i = Float.NaN;
        this.f286012j = Float.NaN;
        this.f286013k = Float.NaN;
        this.f286014l = Float.NaN;
        this.f286015m = Float.NaN;
        this.f286016n = Float.NaN;
        this.f286017o = Float.NaN;
        this.f286018p = Float.NaN;
        this.f286019q = Float.NaN;
        this.f286020r = 0;
        this.f286021s = new HashMap<>();
        this.f286022t = null;
        this.f286003a = c71367f.f286003a;
        this.f286004b = c71367f.f286004b;
        this.f286005c = c71367f.f286005c;
        this.f286006d = c71367f.f286006d;
        this.f286007e = c71367f.f286007e;
        m223258i(c71367f);
    }
}
