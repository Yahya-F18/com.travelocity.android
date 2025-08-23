package p762y2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.C3712a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p725x2.AbstractC81461c;
import p725x2.AbstractC81462d;

/* compiled from: KeyCycle.java */
/* renamed from: y2.f */
/* loaded from: classes.dex */
public class C84673f extends AbstractC84671d {

    /* renamed from: g */
    public String f348673g = null;

    /* renamed from: h */
    public int f348674h = 0;

    /* renamed from: i */
    public int f348675i = -1;

    /* renamed from: j */
    public String f348676j = null;

    /* renamed from: k */
    public float f348677k = Float.NaN;

    /* renamed from: l */
    public float f348678l = 0.0f;

    /* renamed from: m */
    public float f348679m = 0.0f;

    /* renamed from: n */
    public float f348680n = Float.NaN;

    /* renamed from: o */
    public int f348681o = -1;

    /* renamed from: p */
    public float f348682p = Float.NaN;

    /* renamed from: q */
    public float f348683q = Float.NaN;

    /* renamed from: r */
    public float f348684r = Float.NaN;

    /* renamed from: s */
    public float f348685s = Float.NaN;

    /* renamed from: t */
    public float f348686t = Float.NaN;

    /* renamed from: u */
    public float f348687u = Float.NaN;

    /* renamed from: v */
    public float f348688v = Float.NaN;

    /* renamed from: w */
    public float f348689w = Float.NaN;

    /* renamed from: x */
    public float f348690x = Float.NaN;

    /* renamed from: y */
    public float f348691y = Float.NaN;

    /* renamed from: z */
    public float f348692z = Float.NaN;

    /* compiled from: KeyCycle.java */
    /* renamed from: y2.f$a */
    public static class a {

        /* renamed from: a */
        public static SparseIntArray f348693a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f348693a = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.KeyCycle_motionTarget, 1);
            f348693a.append(C3711R.styleable.KeyCycle_framePosition, 2);
            f348693a.append(C3711R.styleable.KeyCycle_transitionEasing, 3);
            f348693a.append(C3711R.styleable.KeyCycle_curveFit, 4);
            f348693a.append(C3711R.styleable.KeyCycle_waveShape, 5);
            f348693a.append(C3711R.styleable.KeyCycle_wavePeriod, 6);
            f348693a.append(C3711R.styleable.KeyCycle_waveOffset, 7);
            f348693a.append(C3711R.styleable.KeyCycle_waveVariesBy, 8);
            f348693a.append(C3711R.styleable.KeyCycle_android_alpha, 9);
            f348693a.append(C3711R.styleable.KeyCycle_android_elevation, 10);
            f348693a.append(C3711R.styleable.KeyCycle_android_rotation, 11);
            f348693a.append(C3711R.styleable.KeyCycle_android_rotationX, 12);
            f348693a.append(C3711R.styleable.KeyCycle_android_rotationY, 13);
            f348693a.append(C3711R.styleable.KeyCycle_transitionPathRotate, 14);
            f348693a.append(C3711R.styleable.KeyCycle_android_scaleX, 15);
            f348693a.append(C3711R.styleable.KeyCycle_android_scaleY, 16);
            f348693a.append(C3711R.styleable.KeyCycle_android_translationX, 17);
            f348693a.append(C3711R.styleable.KeyCycle_android_translationY, 18);
            f348693a.append(C3711R.styleable.KeyCycle_android_translationZ, 19);
            f348693a.append(C3711R.styleable.KeyCycle_motionProgress, 20);
            f348693a.append(C3711R.styleable.KeyCycle_wavePhase, 21);
        }

        /* renamed from: b */
        public static void m266550b(C84673f c84673f, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArray.getIndex(i14);
                switch (f348693a.get(index)) {
                    case 1:
                        if (MotionLayout.f20427Q0) {
                            int resourceId = typedArray.getResourceId(index, c84673f.f348651b);
                            c84673f.f348651b = resourceId;
                            if (resourceId == -1) {
                                c84673f.f348652c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c84673f.f348652c = typedArray.getString(index);
                            break;
                        } else {
                            c84673f.f348651b = typedArray.getResourceId(index, c84673f.f348651b);
                            break;
                        }
                    case 2:
                        c84673f.f348650a = typedArray.getInt(index, c84673f.f348650a);
                        break;
                    case 3:
                        c84673f.f348673g = typedArray.getString(index);
                        break;
                    case 4:
                        c84673f.f348674h = typedArray.getInteger(index, c84673f.f348674h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            c84673f.f348676j = typedArray.getString(index);
                            c84673f.f348675i = 7;
                            break;
                        } else {
                            c84673f.f348675i = typedArray.getInt(index, c84673f.f348675i);
                            break;
                        }
                    case 6:
                        c84673f.f348677k = typedArray.getFloat(index, c84673f.f348677k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            c84673f.f348678l = typedArray.getDimension(index, c84673f.f348678l);
                            break;
                        } else {
                            c84673f.f348678l = typedArray.getFloat(index, c84673f.f348678l);
                            break;
                        }
                    case 8:
                        c84673f.f348681o = typedArray.getInt(index, c84673f.f348681o);
                        break;
                    case 9:
                        c84673f.f348682p = typedArray.getFloat(index, c84673f.f348682p);
                        break;
                    case 10:
                        c84673f.f348683q = typedArray.getDimension(index, c84673f.f348683q);
                        break;
                    case 11:
                        c84673f.f348684r = typedArray.getFloat(index, c84673f.f348684r);
                        break;
                    case 12:
                        c84673f.f348686t = typedArray.getFloat(index, c84673f.f348686t);
                        break;
                    case 13:
                        c84673f.f348687u = typedArray.getFloat(index, c84673f.f348687u);
                        break;
                    case 14:
                        c84673f.f348685s = typedArray.getFloat(index, c84673f.f348685s);
                        break;
                    case 15:
                        c84673f.f348688v = typedArray.getFloat(index, c84673f.f348688v);
                        break;
                    case 16:
                        c84673f.f348689w = typedArray.getFloat(index, c84673f.f348689w);
                        break;
                    case 17:
                        c84673f.f348690x = typedArray.getDimension(index, c84673f.f348690x);
                        break;
                    case 18:
                        c84673f.f348691y = typedArray.getDimension(index, c84673f.f348691y);
                        break;
                    case 19:
                        c84673f.f348692z = typedArray.getDimension(index, c84673f.f348692z);
                        break;
                    case 20:
                        c84673f.f348680n = typedArray.getFloat(index, c84673f.f348680n);
                        break;
                    case 21:
                        c84673f.f348679m = typedArray.getFloat(index, c84673f.f348679m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f348693a.get(index));
                        break;
                }
            }
        }
    }

    public C84673f() {
        this.f348653d = 4;
        this.f348654e = new HashMap<>();
    }

    /* renamed from: T */
    public void m266547T(HashMap<String, AbstractC81461c> map) {
        AbstractC81461c abstractC81461c;
        AbstractC81461c abstractC81461c2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                C3712a c3712a = this.f348654e.get(str.substring(7));
                if (c3712a != null && c3712a.m16047d() == C3712a.b.FLOAT_TYPE && (abstractC81461c = map.get(str)) != null) {
                    abstractC81461c.m197977d(this.f348650a, this.f348675i, this.f348676j, this.f348681o, this.f348677k, this.f348678l, this.f348679m, c3712a.m16048e(), c3712a);
                }
            } else {
                float fM266548U = m266548U(str);
                if (!Float.isNaN(fM266548U) && (abstractC81461c2 = map.get(str)) != null) {
                    abstractC81461c2.m197976c(this.f348650a, this.f348675i, this.f348676j, this.f348681o, this.f348677k, this.f348678l, this.f348679m, fM266548U);
                }
            }
        }
    }

    /* renamed from: U */
    public float m266548U(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f348686t;
            case "rotationY":
                return this.f348687u;
            case "translationX":
                return this.f348690x;
            case "translationY":
                return this.f348691y;
            case "translationZ":
                return this.f348692z;
            case "progress":
                return this.f348680n;
            case "scaleX":
                return this.f348688v;
            case "scaleY":
                return this.f348689w;
            case "rotation":
                return this.f348684r;
            case "elevation":
                return this.f348683q;
            case "transitionPathRotate":
                return this.f348685s;
            case "alpha":
                return this.f348682p;
            case "waveOffset":
                return this.f348678l;
            case "wavePhase":
                return this.f348679m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: a */
    public void mo266470a(HashMap<String, AbstractC81462d> map) {
        C84668a.m266468f("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            AbstractC81462d abstractC81462d = map.get(str);
            if (abstractC81462d != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        abstractC81462d.mo197999b(this.f348650a, this.f348686t);
                        break;
                    case "rotationY":
                        abstractC81462d.mo197999b(this.f348650a, this.f348687u);
                        break;
                    case "translationX":
                        abstractC81462d.mo197999b(this.f348650a, this.f348690x);
                        break;
                    case "translationY":
                        abstractC81462d.mo197999b(this.f348650a, this.f348691y);
                        break;
                    case "translationZ":
                        abstractC81462d.mo197999b(this.f348650a, this.f348692z);
                        break;
                    case "progress":
                        abstractC81462d.mo197999b(this.f348650a, this.f348680n);
                        break;
                    case "scaleX":
                        abstractC81462d.mo197999b(this.f348650a, this.f348688v);
                        break;
                    case "scaleY":
                        abstractC81462d.mo197999b(this.f348650a, this.f348689w);
                        break;
                    case "rotation":
                        abstractC81462d.mo197999b(this.f348650a, this.f348684r);
                        break;
                    case "elevation":
                        abstractC81462d.mo197999b(this.f348650a, this.f348683q);
                        break;
                    case "transitionPathRotate":
                        abstractC81462d.mo197999b(this.f348650a, this.f348685s);
                        break;
                    case "alpha":
                        abstractC81462d.mo197999b(this.f348650a, this.f348682p);
                        break;
                    case "waveOffset":
                        abstractC81462d.mo197999b(this.f348650a, this.f348678l);
                        break;
                    case "wavePhase":
                        abstractC81462d.mo197999b(this.f348650a, this.f348679m);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        }
                }
            }
        }
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: b */
    public AbstractC84671d clone() {
        return new C84673f().mo266472c(this);
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: c */
    public AbstractC84671d mo266472c(AbstractC84671d abstractC84671d) {
        super.mo266472c(abstractC84671d);
        C84673f c84673f = (C84673f) abstractC84671d;
        this.f348673g = c84673f.f348673g;
        this.f348674h = c84673f.f348674h;
        this.f348675i = c84673f.f348675i;
        this.f348676j = c84673f.f348676j;
        this.f348677k = c84673f.f348677k;
        this.f348678l = c84673f.f348678l;
        this.f348679m = c84673f.f348679m;
        this.f348680n = c84673f.f348680n;
        this.f348681o = c84673f.f348681o;
        this.f348682p = c84673f.f348682p;
        this.f348683q = c84673f.f348683q;
        this.f348684r = c84673f.f348684r;
        this.f348685s = c84673f.f348685s;
        this.f348686t = c84673f.f348686t;
        this.f348687u = c84673f.f348687u;
        this.f348688v = c84673f.f348688v;
        this.f348689w = c84673f.f348689w;
        this.f348690x = c84673f.f348690x;
        this.f348691y = c84673f.f348691y;
        this.f348692z = c84673f.f348692z;
        return this;
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: d */
    public void mo266473d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f348682p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f348683q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f348684r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f348686t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f348687u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f348688v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f348689w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f348685s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f348690x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f348691y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f348692z)) {
            hashSet.add("translationZ");
        }
        if (this.f348654e.size() > 0) {
            Iterator<String> it = this.f348654e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: e */
    public void mo266474e(Context context, AttributeSet attributeSet) {
        a.m266550b(this, context.obtainStyledAttributes(attributeSet, C3711R.styleable.KeyCycle));
    }
}
