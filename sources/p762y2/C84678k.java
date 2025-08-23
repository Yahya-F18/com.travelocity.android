package p762y2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.C3712a;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import p725x2.AbstractC81462d;

/* compiled from: KeyTrigger.java */
/* renamed from: y2.k */
/* loaded from: classes.dex */
public class C84678k extends AbstractC84671d {

    /* renamed from: A */
    public HashMap<String, Method> f348729A;

    /* renamed from: g */
    public int f348730g = -1;

    /* renamed from: h */
    public String f348731h = null;

    /* renamed from: i */
    public int f348732i;

    /* renamed from: j */
    public String f348733j;

    /* renamed from: k */
    public String f348734k;

    /* renamed from: l */
    public int f348735l;

    /* renamed from: m */
    public int f348736m;

    /* renamed from: n */
    public View f348737n;

    /* renamed from: o */
    public float f348738o;

    /* renamed from: p */
    public boolean f348739p;

    /* renamed from: q */
    public boolean f348740q;

    /* renamed from: r */
    public boolean f348741r;

    /* renamed from: s */
    public float f348742s;

    /* renamed from: t */
    public float f348743t;

    /* renamed from: u */
    public boolean f348744u;

    /* renamed from: v */
    public int f348745v;

    /* renamed from: w */
    public int f348746w;

    /* renamed from: x */
    public int f348747x;

    /* renamed from: y */
    public RectF f348748y;

    /* renamed from: z */
    public RectF f348749z;

    /* compiled from: KeyTrigger.java */
    /* renamed from: y2.k$a */
    public static class a {

        /* renamed from: a */
        public static SparseIntArray f348750a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f348750a = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.KeyTrigger_framePosition, 8);
            f348750a.append(C3711R.styleable.KeyTrigger_onCross, 4);
            f348750a.append(C3711R.styleable.KeyTrigger_onNegativeCross, 1);
            f348750a.append(C3711R.styleable.KeyTrigger_onPositiveCross, 2);
            f348750a.append(C3711R.styleable.KeyTrigger_motionTarget, 7);
            f348750a.append(C3711R.styleable.KeyTrigger_triggerId, 6);
            f348750a.append(C3711R.styleable.KeyTrigger_triggerSlack, 5);
            f348750a.append(C3711R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
            f348750a.append(C3711R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
            f348750a.append(C3711R.styleable.KeyTrigger_triggerReceiver, 11);
            f348750a.append(C3711R.styleable.KeyTrigger_viewTransitionOnCross, 12);
            f348750a.append(C3711R.styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
            f348750a.append(C3711R.styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        /* renamed from: a */
        public static void m266608a(C84678k c84678k, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArray.getIndex(i14);
                switch (f348750a.get(index)) {
                    case 1:
                        c84678k.f348733j = typedArray.getString(index);
                        break;
                    case 2:
                        c84678k.f348734k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f348750a.get(index));
                        break;
                    case 4:
                        c84678k.f348731h = typedArray.getString(index);
                        break;
                    case 5:
                        c84678k.f348738o = typedArray.getFloat(index, c84678k.f348738o);
                        break;
                    case 6:
                        c84678k.f348735l = typedArray.getResourceId(index, c84678k.f348735l);
                        break;
                    case 7:
                        if (MotionLayout.f20427Q0) {
                            int resourceId = typedArray.getResourceId(index, c84678k.f348651b);
                            c84678k.f348651b = resourceId;
                            if (resourceId == -1) {
                                c84678k.f348652c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c84678k.f348652c = typedArray.getString(index);
                            break;
                        } else {
                            c84678k.f348651b = typedArray.getResourceId(index, c84678k.f348651b);
                            break;
                        }
                    case 8:
                        int integer = typedArray.getInteger(index, c84678k.f348650a);
                        c84678k.f348650a = integer;
                        c84678k.f348742s = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        c84678k.f348736m = typedArray.getResourceId(index, c84678k.f348736m);
                        break;
                    case 10:
                        c84678k.f348744u = typedArray.getBoolean(index, c84678k.f348744u);
                        break;
                    case 11:
                        c84678k.f348732i = typedArray.getResourceId(index, c84678k.f348732i);
                        break;
                    case 12:
                        c84678k.f348747x = typedArray.getResourceId(index, c84678k.f348747x);
                        break;
                    case 13:
                        c84678k.f348745v = typedArray.getResourceId(index, c84678k.f348745v);
                        break;
                    case 14:
                        c84678k.f348746w = typedArray.getResourceId(index, c84678k.f348746w);
                        break;
                }
            }
        }
    }

    public C84678k() {
        int i14 = AbstractC84671d.f348649f;
        this.f348732i = i14;
        this.f348733j = null;
        this.f348734k = null;
        this.f348735l = i14;
        this.f348736m = i14;
        this.f348737n = null;
        this.f348738o = 0.1f;
        this.f348739p = true;
        this.f348740q = true;
        this.f348741r = true;
        this.f348742s = Float.NaN;
        this.f348744u = false;
        this.f348745v = i14;
        this.f348746w = i14;
        this.f348747x = i14;
        this.f348748y = new RectF();
        this.f348749z = new RectF();
        this.f348729A = new HashMap<>();
        this.f348653d = 5;
        this.f348654e = new HashMap<>();
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: b */
    public AbstractC84671d clone() {
        return new C84678k().mo266472c(this);
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: c */
    public AbstractC84671d mo266472c(AbstractC84671d abstractC84671d) {
        super.mo266472c(abstractC84671d);
        C84678k c84678k = (C84678k) abstractC84671d;
        this.f348730g = c84678k.f348730g;
        this.f348731h = c84678k.f348731h;
        this.f348732i = c84678k.f348732i;
        this.f348733j = c84678k.f348733j;
        this.f348734k = c84678k.f348734k;
        this.f348735l = c84678k.f348735l;
        this.f348736m = c84678k.f348736m;
        this.f348737n = c84678k.f348737n;
        this.f348738o = c84678k.f348738o;
        this.f348739p = c84678k.f348739p;
        this.f348740q = c84678k.f348740q;
        this.f348741r = c84678k.f348741r;
        this.f348742s = c84678k.f348742s;
        this.f348743t = c84678k.f348743t;
        this.f348744u = c84678k.f348744u;
        this.f348748y = c84678k.f348748y;
        this.f348749z = c84678k.f348749z;
        this.f348729A = c84678k.f348729A;
        return this;
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: e */
    public void mo266474e(Context context, AttributeSet attributeSet) {
        a.m266608a(this, context.obtainStyledAttributes(attributeSet, C3711R.styleable.KeyTrigger), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m266604t(float r10, android.view.View r11) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p762y2.C84678k.m266604t(float, android.view.View):void");
    }

    /* renamed from: u */
    public final void m266605u(String str, View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(TypeaheadConstants.DOT_VALUE)) {
            m266606v(str, view);
            return;
        }
        if (this.f348729A.containsKey(str)) {
            method = this.f348729A.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f348729A.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f348729A.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + C84668a.m266465c(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f348731h + "\"on class " + view.getClass().getSimpleName() + " " + C84668a.m266465c(view));
        }
    }

    /* renamed from: v */
    public final void m266606v(String str, View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z14 = str.length() == 1;
        if (!z14) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f348654e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z14 || lowerCase.matches(str)) {
                C3712a c3712a = this.f348654e.get(str2);
                if (c3712a != null) {
                    c3712a.m16045a(view);
                }
            }
        }
    }

    /* renamed from: w */
    public final void m266607w(RectF rectF, View view, boolean z14) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z14) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: a */
    public void mo266470a(HashMap<String, AbstractC81462d> map) {
    }

    @Override // p762y2.AbstractC84671d
    /* renamed from: d */
    public void mo266473d(HashSet<String> hashSet) {
    }
}
