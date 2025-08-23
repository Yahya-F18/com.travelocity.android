package p762y2;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C3712a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p725x2.AbstractC81462d;

/* compiled from: MotionConstrainedPoint.java */
/* renamed from: y2.l */
/* loaded from: classes.dex */
public class C84679l implements Comparable<C84679l> {

    /* renamed from: F */
    public static String[] f348751F = {"position", "x", "y", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "pathRotate"};

    /* renamed from: f */
    public int f348759f;

    /* renamed from: t */
    public float f348773t;

    /* renamed from: u */
    public float f348774u;

    /* renamed from: v */
    public float f348775v;

    /* renamed from: w */
    public float f348776w;

    /* renamed from: x */
    public float f348777x;

    /* renamed from: d */
    public float f348757d = 1.0f;

    /* renamed from: e */
    public int f348758e = 0;

    /* renamed from: g */
    public boolean f348760g = false;

    /* renamed from: h */
    public float f348761h = 0.0f;

    /* renamed from: i */
    public float f348762i = 0.0f;

    /* renamed from: j */
    public float f348763j = 0.0f;

    /* renamed from: k */
    public float f348764k = 0.0f;

    /* renamed from: l */
    public float f348765l = 1.0f;

    /* renamed from: m */
    public float f348766m = 1.0f;

    /* renamed from: n */
    public float f348767n = Float.NaN;

    /* renamed from: o */
    public float f348768o = Float.NaN;

    /* renamed from: p */
    public float f348769p = 0.0f;

    /* renamed from: q */
    public float f348770q = 0.0f;

    /* renamed from: r */
    public float f348771r = 0.0f;

    /* renamed from: s */
    public int f348772s = 0;

    /* renamed from: y */
    public float f348778y = Float.NaN;

    /* renamed from: z */
    public float f348779z = Float.NaN;

    /* renamed from: A */
    public int f348752A = -1;

    /* renamed from: B */
    public LinkedHashMap<String, C3712a> f348753B = new LinkedHashMap<>();

    /* renamed from: C */
    public int f348754C = 0;

    /* renamed from: D */
    public double[] f348755D = new double[18];

    /* renamed from: E */
    public double[] f348756E = new double[18];

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public void m266609a(HashMap<String, AbstractC81462d> map, int i14) {
        for (String str : map.keySet()) {
            AbstractC81462d abstractC81462d = map.get(str);
            str.getClass();
            char c14 = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c14 = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c14 = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c14 = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c14 = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c14 = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c14 = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c14 = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c14 = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c14 = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c14 = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c14 = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c14 = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c14 = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c14 = '\r';
                        break;
                    }
                    break;
            }
            switch (c14) {
                case 0:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348763j) ? 0.0f : this.f348763j);
                    break;
                case 1:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348764k) ? 0.0f : this.f348764k);
                    break;
                case 2:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348769p) ? 0.0f : this.f348769p);
                    break;
                case 3:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348770q) ? 0.0f : this.f348770q);
                    break;
                case 4:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348771r) ? 0.0f : this.f348771r);
                    break;
                case 5:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348779z) ? 0.0f : this.f348779z);
                    break;
                case 6:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348765l) ? 1.0f : this.f348765l);
                    break;
                case 7:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348766m) ? 1.0f : this.f348766m);
                    break;
                case '\b':
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348767n) ? 0.0f : this.f348767n);
                    break;
                case '\t':
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348768o) ? 0.0f : this.f348768o);
                    break;
                case '\n':
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348762i) ? 0.0f : this.f348762i);
                    break;
                case 11:
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348761h) ? 0.0f : this.f348761h);
                    break;
                case '\f':
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348778y) ? 0.0f : this.f348778y);
                    break;
                case '\r':
                    abstractC81462d.mo197999b(i14, Float.isNaN(this.f348757d) ? 1.0f : this.f348757d);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f348753B.containsKey(str2)) {
                            C3712a c3712a = this.f348753B.get(str2);
                            if (abstractC81462d instanceof AbstractC81462d.b) {
                                ((AbstractC81462d.b) abstractC81462d).m257934h(i14, c3712a);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i14 + ", value" + c3712a.m16048e() + abstractC81462d);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    /* renamed from: b */
    public void m266610b(View view) {
        this.f348759f = view.getVisibility();
        this.f348757d = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f348760g = false;
        this.f348761h = view.getElevation();
        this.f348762i = view.getRotation();
        this.f348763j = view.getRotationX();
        this.f348764k = view.getRotationY();
        this.f348765l = view.getScaleX();
        this.f348766m = view.getScaleY();
        this.f348767n = view.getPivotX();
        this.f348768o = view.getPivotY();
        this.f348769p = view.getTranslationX();
        this.f348770q = view.getTranslationY();
        this.f348771r = view.getTranslationZ();
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(C84679l c84679l) {
        return Float.compare(this.f348773t, c84679l.f348773t);
    }

    /* renamed from: k */
    public final boolean m266612k(float f14, float f15) {
        return (Float.isNaN(f14) || Float.isNaN(f15)) ? Float.isNaN(f14) != Float.isNaN(f15) : Math.abs(f14 - f15) > 1.0E-6f;
    }

    /* renamed from: l */
    public void m266613l(C84679l c84679l, HashSet<String> hashSet) {
        if (m266612k(this.f348757d, c84679l.f348757d)) {
            hashSet.add("alpha");
        }
        if (m266612k(this.f348761h, c84679l.f348761h)) {
            hashSet.add("elevation");
        }
        int i14 = this.f348759f;
        int i15 = c84679l.f348759f;
        if (i14 != i15 && this.f348758e == 0 && (i14 == 0 || i15 == 0)) {
            hashSet.add("alpha");
        }
        if (m266612k(this.f348762i, c84679l.f348762i)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f348778y) || !Float.isNaN(c84679l.f348778y)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f348779z) || !Float.isNaN(c84679l.f348779z)) {
            hashSet.add("progress");
        }
        if (m266612k(this.f348763j, c84679l.f348763j)) {
            hashSet.add("rotationX");
        }
        if (m266612k(this.f348764k, c84679l.f348764k)) {
            hashSet.add("rotationY");
        }
        if (m266612k(this.f348767n, c84679l.f348767n)) {
            hashSet.add("transformPivotX");
        }
        if (m266612k(this.f348768o, c84679l.f348768o)) {
            hashSet.add("transformPivotY");
        }
        if (m266612k(this.f348765l, c84679l.f348765l)) {
            hashSet.add("scaleX");
        }
        if (m266612k(this.f348766m, c84679l.f348766m)) {
            hashSet.add("scaleY");
        }
        if (m266612k(this.f348769p, c84679l.f348769p)) {
            hashSet.add("translationX");
        }
        if (m266612k(this.f348770q, c84679l.f348770q)) {
            hashSet.add("translationY");
        }
        if (m266612k(this.f348771r, c84679l.f348771r)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: m */
    public void m266614m(float f14, float f15, float f16, float f17) {
        this.f348774u = f14;
        this.f348775v = f15;
        this.f348776w = f16;
        this.f348777x = f17;
    }

    /* renamed from: p */
    public void m266615p(View view) {
        m266614m(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m266610b(view);
    }
}
