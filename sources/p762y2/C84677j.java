package p762y2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p725x2.AbstractC81462d;

/* compiled from: KeyTimeCycle.java */
/* renamed from: y2.j */
/* loaded from: classes.dex */
public class C84677j extends AbstractC84671d {

    /* renamed from: g */
    public String f348710g;

    /* renamed from: h */
    public int f348711h = -1;

    /* renamed from: i */
    public float f348712i = Float.NaN;

    /* renamed from: j */
    public float f348713j = Float.NaN;

    /* renamed from: k */
    public float f348714k = Float.NaN;

    /* renamed from: l */
    public float f348715l = Float.NaN;

    /* renamed from: m */
    public float f348716m = Float.NaN;

    /* renamed from: n */
    public float f348717n = Float.NaN;

    /* renamed from: o */
    public float f348718o = Float.NaN;

    /* renamed from: p */
    public float f348719p = Float.NaN;

    /* renamed from: q */
    public float f348720q = Float.NaN;

    /* renamed from: r */
    public float f348721r = Float.NaN;

    /* renamed from: s */
    public float f348722s = Float.NaN;

    /* renamed from: t */
    public float f348723t = Float.NaN;

    /* renamed from: u */
    public int f348724u = 0;

    /* renamed from: v */
    public String f348725v = null;

    /* renamed from: w */
    public float f348726w = Float.NaN;

    /* renamed from: x */
    public float f348727x = 0.0f;

    /* compiled from: KeyTimeCycle.java */
    /* renamed from: y2.j$a */
    public static class a {

        /* renamed from: a */
        public static SparseIntArray f348728a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f348728a = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.KeyTimeCycle_android_alpha, 1);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_elevation, 2);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_rotation, 4);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_rotationX, 5);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_rotationY, 6);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_scaleX, 7);
            f348728a.append(C3711R.styleable.KeyTimeCycle_transitionPathRotate, 8);
            f348728a.append(C3711R.styleable.KeyTimeCycle_transitionEasing, 9);
            f348728a.append(C3711R.styleable.KeyTimeCycle_motionTarget, 10);
            f348728a.append(C3711R.styleable.KeyTimeCycle_framePosition, 12);
            f348728a.append(C3711R.styleable.KeyTimeCycle_curveFit, 13);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_scaleY, 14);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_translationX, 15);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_translationY, 16);
            f348728a.append(C3711R.styleable.KeyTimeCycle_android_translationZ, 17);
            f348728a.append(C3711R.styleable.KeyTimeCycle_motionProgress, 18);
            f348728a.append(C3711R.styleable.KeyTimeCycle_wavePeriod, 20);
            f348728a.append(C3711R.styleable.KeyTimeCycle_waveOffset, 21);
            f348728a.append(C3711R.styleable.KeyTimeCycle_waveShape, 19);
        }

        /* renamed from: a */
        public static void m266591a(C84677j c84677j, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArray.getIndex(i14);
                switch (f348728a.get(index)) {
                    case 1:
                        c84677j.f348712i = typedArray.getFloat(index, c84677j.f348712i);
                        break;
                    case 2:
                        c84677j.f348713j = typedArray.getDimension(index, c84677j.f348713j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f348728a.get(index));
                        break;
                    case 4:
                        c84677j.f348714k = typedArray.getFloat(index, c84677j.f348714k);
                        break;
                    case 5:
                        c84677j.f348715l = typedArray.getFloat(index, c84677j.f348715l);
                        break;
                    case 6:
                        c84677j.f348716m = typedArray.getFloat(index, c84677j.f348716m);
                        break;
                    case 7:
                        c84677j.f348718o = typedArray.getFloat(index, c84677j.f348718o);
                        break;
                    case 8:
                        c84677j.f348717n = typedArray.getFloat(index, c84677j.f348717n);
                        break;
                    case 9:
                        c84677j.f348710g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f20427Q0) {
                            int resourceId = typedArray.getResourceId(index, c84677j.f348651b);
                            c84677j.f348651b = resourceId;
                            if (resourceId == -1) {
                                c84677j.f348652c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c84677j.f348652c = typedArray.getString(index);
                            break;
                        } else {
                            c84677j.f348651b = typedArray.getResourceId(index, c84677j.f348651b);
                            break;
                        }
                    case 12:
                        c84677j.f348650a = typedArray.getInt(index, c84677j.f348650a);
                        break;
                    case 13:
                        c84677j.f348711h = typedArray.getInteger(index, c84677j.f348711h);
                        break;
                    case 14:
                        c84677j.f348719p = typedArray.getFloat(index, c84677j.f348719p);
                        break;
                    case 15:
                        c84677j.f348720q = typedArray.getDimension(index, c84677j.f348720q);
                        break;
                    case 16:
                        c84677j.f348721r = typedArray.getDimension(index, c84677j.f348721r);
                        break;
                    case 17:
                        c84677j.f348722s = typedArray.getDimension(index, c84677j.f348722s);
                        break;
                    case 18:
                        c84677j.f348723t = typedArray.getFloat(index, c84677j.f348723t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            c84677j.f348725v = typedArray.getString(index);
                            c84677j.f348724u = 7;
                            break;
                        } else {
                            c84677j.f348724u = typedArray.getInt(index, c84677j.f348724u);
                            break;
                        }
                    case 20:
                        c84677j.f348726w = typedArray.getFloat(index, c84677j.f348726w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            c84677j.f348727x = typedArray.getDimension(index, c84677j.f348727x);
                            break;
                        } else {
                            c84677j.f348727x = typedArray.getFloat(index, c84677j.f348727x);
                            break;
                        }
                }
            }
        }
    }

    public C84677j() {
        this.f348653d = 3;
        this.f348654e = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m266590P(java.util.HashMap<java.lang.String, p725x2.AbstractC81463e> r11) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p762y2.C84677j.m266590P(java.util.HashMap):void");
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: a */
    public void mo266470a(HashMap<String, AbstractC81462d> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: b */
    public AbstractC84671d clone() {
        return new C84677j().mo266472c(this);
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: c */
    public AbstractC84671d mo266472c(AbstractC84671d abstractC84671d) {
        super.mo266472c(abstractC84671d);
        C84677j c84677j = (C84677j) abstractC84671d;
        this.f348710g = c84677j.f348710g;
        this.f348711h = c84677j.f348711h;
        this.f348724u = c84677j.f348724u;
        this.f348726w = c84677j.f348726w;
        this.f348727x = c84677j.f348727x;
        this.f348723t = c84677j.f348723t;
        this.f348712i = c84677j.f348712i;
        this.f348713j = c84677j.f348713j;
        this.f348714k = c84677j.f348714k;
        this.f348717n = c84677j.f348717n;
        this.f348715l = c84677j.f348715l;
        this.f348716m = c84677j.f348716m;
        this.f348718o = c84677j.f348718o;
        this.f348719p = c84677j.f348719p;
        this.f348720q = c84677j.f348720q;
        this.f348721r = c84677j.f348721r;
        this.f348722s = c84677j.f348722s;
        return this;
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: d */
    public void mo266473d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f348712i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f348713j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f348714k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f348715l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f348716m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f348720q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f348721r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f348722s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f348717n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f348718o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f348719p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f348723t)) {
            hashSet.add("progress");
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
        a.m266591a(this, context.obtainStyledAttributes(attributeSet, C3711R.styleable.KeyTimeCycle));
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: f */
    public void mo266475f(HashMap<String, Integer> map) {
        if (this.f348711h == -1) {
            return;
        }
        if (!Float.isNaN(this.f348712i)) {
            map.put("alpha", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348713j)) {
            map.put("elevation", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348714k)) {
            map.put("rotation", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348715l)) {
            map.put("rotationX", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348716m)) {
            map.put("rotationY", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348720q)) {
            map.put("translationX", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348721r)) {
            map.put("translationY", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348722s)) {
            map.put("translationZ", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348717n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348718o)) {
            map.put("scaleX", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348718o)) {
            map.put("scaleY", Integer.valueOf(this.f348711h));
        }
        if (!Float.isNaN(this.f348723t)) {
            map.put("progress", Integer.valueOf(this.f348711h));
        }
        if (this.f348654e.size() > 0) {
            Iterator<String> it = this.f348654e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f348711h));
            }
        }
    }
}
