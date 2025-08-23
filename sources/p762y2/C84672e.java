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

/* compiled from: KeyAttributes.java */
/* renamed from: y2.e */
/* loaded from: classes.dex */
public class C84672e extends AbstractC84671d {

    /* renamed from: g */
    public String f348655g;

    /* renamed from: h */
    public int f348656h = -1;

    /* renamed from: i */
    public boolean f348657i = false;

    /* renamed from: j */
    public float f348658j = Float.NaN;

    /* renamed from: k */
    public float f348659k = Float.NaN;

    /* renamed from: l */
    public float f348660l = Float.NaN;

    /* renamed from: m */
    public float f348661m = Float.NaN;

    /* renamed from: n */
    public float f348662n = Float.NaN;

    /* renamed from: o */
    public float f348663o = Float.NaN;

    /* renamed from: p */
    public float f348664p = Float.NaN;

    /* renamed from: q */
    public float f348665q = Float.NaN;

    /* renamed from: r */
    public float f348666r = Float.NaN;

    /* renamed from: s */
    public float f348667s = Float.NaN;

    /* renamed from: t */
    public float f348668t = Float.NaN;

    /* renamed from: u */
    public float f348669u = Float.NaN;

    /* renamed from: v */
    public float f348670v = Float.NaN;

    /* renamed from: w */
    public float f348671w = Float.NaN;

    /* compiled from: KeyAttributes.java */
    /* renamed from: y2.e$a */
    public static class a {

        /* renamed from: a */
        public static SparseIntArray f348672a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f348672a = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.KeyAttribute_android_alpha, 1);
            f348672a.append(C3711R.styleable.KeyAttribute_android_elevation, 2);
            f348672a.append(C3711R.styleable.KeyAttribute_android_rotation, 4);
            f348672a.append(C3711R.styleable.KeyAttribute_android_rotationX, 5);
            f348672a.append(C3711R.styleable.KeyAttribute_android_rotationY, 6);
            f348672a.append(C3711R.styleable.KeyAttribute_android_transformPivotX, 19);
            f348672a.append(C3711R.styleable.KeyAttribute_android_transformPivotY, 20);
            f348672a.append(C3711R.styleable.KeyAttribute_android_scaleX, 7);
            f348672a.append(C3711R.styleable.KeyAttribute_transitionPathRotate, 8);
            f348672a.append(C3711R.styleable.KeyAttribute_transitionEasing, 9);
            f348672a.append(C3711R.styleable.KeyAttribute_motionTarget, 10);
            f348672a.append(C3711R.styleable.KeyAttribute_framePosition, 12);
            f348672a.append(C3711R.styleable.KeyAttribute_curveFit, 13);
            f348672a.append(C3711R.styleable.KeyAttribute_android_scaleY, 14);
            f348672a.append(C3711R.styleable.KeyAttribute_android_translationX, 15);
            f348672a.append(C3711R.styleable.KeyAttribute_android_translationY, 16);
            f348672a.append(C3711R.styleable.KeyAttribute_android_translationZ, 17);
            f348672a.append(C3711R.styleable.KeyAttribute_motionProgress, 18);
        }

        /* renamed from: a */
        public static void m266508a(C84672e c84672e, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArray.getIndex(i14);
                switch (f348672a.get(index)) {
                    case 1:
                        c84672e.f348658j = typedArray.getFloat(index, c84672e.f348658j);
                        break;
                    case 2:
                        c84672e.f348659k = typedArray.getDimension(index, c84672e.f348659k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f348672a.get(index));
                        break;
                    case 4:
                        c84672e.f348660l = typedArray.getFloat(index, c84672e.f348660l);
                        break;
                    case 5:
                        c84672e.f348661m = typedArray.getFloat(index, c84672e.f348661m);
                        break;
                    case 6:
                        c84672e.f348662n = typedArray.getFloat(index, c84672e.f348662n);
                        break;
                    case 7:
                        c84672e.f348666r = typedArray.getFloat(index, c84672e.f348666r);
                        break;
                    case 8:
                        c84672e.f348665q = typedArray.getFloat(index, c84672e.f348665q);
                        break;
                    case 9:
                        c84672e.f348655g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f20427Q0) {
                            int resourceId = typedArray.getResourceId(index, c84672e.f348651b);
                            c84672e.f348651b = resourceId;
                            if (resourceId == -1) {
                                c84672e.f348652c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c84672e.f348652c = typedArray.getString(index);
                            break;
                        } else {
                            c84672e.f348651b = typedArray.getResourceId(index, c84672e.f348651b);
                            break;
                        }
                    case 12:
                        c84672e.f348650a = typedArray.getInt(index, c84672e.f348650a);
                        break;
                    case 13:
                        c84672e.f348656h = typedArray.getInteger(index, c84672e.f348656h);
                        break;
                    case 14:
                        c84672e.f348667s = typedArray.getFloat(index, c84672e.f348667s);
                        break;
                    case 15:
                        c84672e.f348668t = typedArray.getDimension(index, c84672e.f348668t);
                        break;
                    case 16:
                        c84672e.f348669u = typedArray.getDimension(index, c84672e.f348669u);
                        break;
                    case 17:
                        c84672e.f348670v = typedArray.getDimension(index, c84672e.f348670v);
                        break;
                    case 18:
                        c84672e.f348671w = typedArray.getFloat(index, c84672e.f348671w);
                        break;
                    case 19:
                        c84672e.f348663o = typedArray.getDimension(index, c84672e.f348663o);
                        break;
                    case 20:
                        c84672e.f348664p = typedArray.getDimension(index, c84672e.f348664p);
                        break;
                }
            }
        }
    }

    public C84672e() {
        this.f348653d = 1;
        this.f348654e = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @Override // p762y2.AbstractC84671d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo266470a(java.util.HashMap<java.lang.String, p725x2.AbstractC81462d> r7) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p762y2.C84672e.mo266470a(java.util.HashMap):void");
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: b */
    public AbstractC84671d clone() {
        return new C84672e().mo266472c(this);
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: c */
    public AbstractC84671d mo266472c(AbstractC84671d abstractC84671d) {
        super.mo266472c(abstractC84671d);
        C84672e c84672e = (C84672e) abstractC84671d;
        this.f348656h = c84672e.f348656h;
        this.f348657i = c84672e.f348657i;
        this.f348658j = c84672e.f348658j;
        this.f348659k = c84672e.f348659k;
        this.f348660l = c84672e.f348660l;
        this.f348661m = c84672e.f348661m;
        this.f348662n = c84672e.f348662n;
        this.f348663o = c84672e.f348663o;
        this.f348664p = c84672e.f348664p;
        this.f348665q = c84672e.f348665q;
        this.f348666r = c84672e.f348666r;
        this.f348667s = c84672e.f348667s;
        this.f348668t = c84672e.f348668t;
        this.f348669u = c84672e.f348669u;
        this.f348670v = c84672e.f348670v;
        this.f348671w = c84672e.f348671w;
        return this;
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: d */
    public void mo266473d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f348658j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f348659k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f348660l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f348661m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f348662n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f348663o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f348664p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f348668t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f348669u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f348670v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f348665q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f348666r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f348667s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f348671w)) {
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
        a.m266508a(this, context.obtainStyledAttributes(attributeSet, C3711R.styleable.KeyAttribute));
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: f */
    public void mo266475f(HashMap<String, Integer> map) {
        if (this.f348656h == -1) {
            return;
        }
        if (!Float.isNaN(this.f348658j)) {
            map.put("alpha", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348659k)) {
            map.put("elevation", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348660l)) {
            map.put("rotation", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348661m)) {
            map.put("rotationX", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348662n)) {
            map.put("rotationY", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348663o)) {
            map.put("transformPivotX", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348664p)) {
            map.put("transformPivotY", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348668t)) {
            map.put("translationX", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348669u)) {
            map.put("translationY", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348670v)) {
            map.put("translationZ", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348665q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348666r)) {
            map.put("scaleX", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348667s)) {
            map.put("scaleY", Integer.valueOf(this.f348656h));
        }
        if (!Float.isNaN(this.f348671w)) {
            map.put("progress", Integer.valueOf(this.f348656h));
        }
        if (this.f348654e.size() > 0) {
            Iterator<String> it = this.f348654e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f348656h));
            }
        }
    }
}
