package p762y2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import java.util.HashMap;
import p561r2.C63575c;
import p725x2.AbstractC81462d;

/* compiled from: KeyPosition.java */
/* renamed from: y2.h */
/* loaded from: classes.dex */
public class C84675h extends AbstractC84676i {

    /* renamed from: h */
    public String f348696h = null;

    /* renamed from: i */
    public int f348697i = AbstractC84671d.f348649f;

    /* renamed from: j */
    public int f348698j = 0;

    /* renamed from: k */
    public float f348699k = Float.NaN;

    /* renamed from: l */
    public float f348700l = Float.NaN;

    /* renamed from: m */
    public float f348701m = Float.NaN;

    /* renamed from: n */
    public float f348702n = Float.NaN;

    /* renamed from: o */
    public float f348703o = Float.NaN;

    /* renamed from: p */
    public float f348704p = Float.NaN;

    /* renamed from: q */
    public int f348705q = 0;

    /* renamed from: r */
    public float f348706r = Float.NaN;

    /* renamed from: s */
    public float f348707s = Float.NaN;

    /* compiled from: KeyPosition.java */
    /* renamed from: y2.h$a */
    public static class a {

        /* renamed from: a */
        public static SparseIntArray f348708a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f348708a = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.KeyPosition_motionTarget, 1);
            f348708a.append(C3711R.styleable.KeyPosition_framePosition, 2);
            f348708a.append(C3711R.styleable.KeyPosition_transitionEasing, 3);
            f348708a.append(C3711R.styleable.KeyPosition_curveFit, 4);
            f348708a.append(C3711R.styleable.KeyPosition_drawPath, 5);
            f348708a.append(C3711R.styleable.KeyPosition_percentX, 6);
            f348708a.append(C3711R.styleable.KeyPosition_percentY, 7);
            f348708a.append(C3711R.styleable.KeyPosition_keyPositionType, 9);
            f348708a.append(C3711R.styleable.KeyPosition_sizePercent, 8);
            f348708a.append(C3711R.styleable.KeyPosition_percentWidth, 11);
            f348708a.append(C3711R.styleable.KeyPosition_percentHeight, 12);
            f348708a.append(C3711R.styleable.KeyPosition_pathMotionArc, 10);
        }

        /* renamed from: b */
        public static void m266555b(C84675h c84675h, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArray.getIndex(i14);
                switch (f348708a.get(index)) {
                    case 1:
                        if (MotionLayout.f20427Q0) {
                            int resourceId = typedArray.getResourceId(index, c84675h.f348651b);
                            c84675h.f348651b = resourceId;
                            if (resourceId == -1) {
                                c84675h.f348652c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c84675h.f348652c = typedArray.getString(index);
                            break;
                        } else {
                            c84675h.f348651b = typedArray.getResourceId(index, c84675h.f348651b);
                            break;
                        }
                    case 2:
                        c84675h.f348650a = typedArray.getInt(index, c84675h.f348650a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            c84675h.f348696h = typedArray.getString(index);
                            break;
                        } else {
                            c84675h.f348696h = C63575c.f253625c[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        c84675h.f348709g = typedArray.getInteger(index, c84675h.f348709g);
                        break;
                    case 5:
                        c84675h.f348698j = typedArray.getInt(index, c84675h.f348698j);
                        break;
                    case 6:
                        c84675h.f348701m = typedArray.getFloat(index, c84675h.f348701m);
                        break;
                    case 7:
                        c84675h.f348702n = typedArray.getFloat(index, c84675h.f348702n);
                        break;
                    case 8:
                        float f14 = typedArray.getFloat(index, c84675h.f348700l);
                        c84675h.f348699k = f14;
                        c84675h.f348700l = f14;
                        break;
                    case 9:
                        c84675h.f348705q = typedArray.getInt(index, c84675h.f348705q);
                        break;
                    case 10:
                        c84675h.f348697i = typedArray.getInt(index, c84675h.f348697i);
                        break;
                    case 11:
                        c84675h.f348699k = typedArray.getFloat(index, c84675h.f348699k);
                        break;
                    case 12:
                        c84675h.f348700l = typedArray.getFloat(index, c84675h.f348700l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f348708a.get(index));
                        break;
                }
            }
            if (c84675h.f348650a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public C84675h() {
        this.f348653d = 2;
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: b */
    public AbstractC84671d clone() {
        return new C84675h().mo266472c(this);
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: c */
    public AbstractC84671d mo266472c(AbstractC84671d abstractC84671d) {
        super.mo266472c(abstractC84671d);
        C84675h c84675h = (C84675h) abstractC84671d;
        this.f348696h = c84675h.f348696h;
        this.f348697i = c84675h.f348697i;
        this.f348698j = c84675h.f348698j;
        this.f348699k = c84675h.f348699k;
        this.f348700l = Float.NaN;
        this.f348701m = c84675h.f348701m;
        this.f348702n = c84675h.f348702n;
        this.f348703o = c84675h.f348703o;
        this.f348704p = c84675h.f348704p;
        this.f348706r = c84675h.f348706r;
        this.f348707s = c84675h.f348707s;
        return this;
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: e */
    public void mo266474e(Context context, AttributeSet attributeSet) {
        a.m266555b(this, context.obtainStyledAttributes(attributeSet, C3711R.styleable.KeyPosition));
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: a */
    public void mo266470a(HashMap<String, AbstractC81462d> map) {
    }
}
