package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;
import p762y2.C84668a;

/* compiled from: TouchResponse.java */
/* renamed from: androidx.constraintlayout.motion.widget.b */
/* loaded from: classes.dex */
public class C3704b {

    /* renamed from: G */
    public static final float[][] f20580G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: H */
    public static final float[][] f20581H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: r */
    public float f20605r;

    /* renamed from: s */
    public float f20606s;

    /* renamed from: t */
    public final MotionLayout f20607t;

    /* renamed from: a */
    public int f20588a = 0;

    /* renamed from: b */
    public int f20589b = 0;

    /* renamed from: c */
    public int f20590c = 0;

    /* renamed from: d */
    public int f20591d = -1;

    /* renamed from: e */
    public int f20592e = -1;

    /* renamed from: f */
    public int f20593f = -1;

    /* renamed from: g */
    public float f20594g = 0.5f;

    /* renamed from: h */
    public float f20595h = 0.5f;

    /* renamed from: i */
    public float f20596i = 0.5f;

    /* renamed from: j */
    public float f20597j = 0.5f;

    /* renamed from: k */
    public int f20598k = -1;

    /* renamed from: l */
    public boolean f20599l = false;

    /* renamed from: m */
    public float f20600m = 0.0f;

    /* renamed from: n */
    public float f20601n = 1.0f;

    /* renamed from: o */
    public boolean f20602o = false;

    /* renamed from: p */
    public float[] f20603p = new float[2];

    /* renamed from: q */
    public int[] f20604q = new int[2];

    /* renamed from: u */
    public float f20608u = 4.0f;

    /* renamed from: v */
    public float f20609v = 1.2f;

    /* renamed from: w */
    public boolean f20610w = true;

    /* renamed from: x */
    public float f20611x = 1.0f;

    /* renamed from: y */
    public int f20612y = 0;

    /* renamed from: z */
    public float f20613z = 10.0f;

    /* renamed from: A */
    public float f20582A = 10.0f;

    /* renamed from: B */
    public float f20583B = 1.0f;

    /* renamed from: C */
    public float f20584C = Float.NaN;

    /* renamed from: D */
    public float f20585D = Float.NaN;

    /* renamed from: E */
    public int f20586E = 0;

    /* renamed from: F */
    public int f20587F = 0;

    /* compiled from: TouchResponse.java */
    /* renamed from: androidx.constraintlayout.motion.widget.b$a */
    public class a implements View.OnTouchListener {
        public a(C3704b c3704b) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    public C3704b(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f20607t = motionLayout;
        m15967c(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* renamed from: a */
    public float m15965a(float f14, float f15) {
        return (f14 * this.f20600m) + (f15 * this.f20601n);
    }

    /* renamed from: b */
    public final void m15966b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArray.getIndex(i14);
            if (index == C3711R.styleable.OnSwipe_touchAnchorId) {
                this.f20591d = typedArray.getResourceId(index, this.f20591d);
            } else if (index == C3711R.styleable.OnSwipe_touchAnchorSide) {
                int i15 = typedArray.getInt(index, this.f20588a);
                this.f20588a = i15;
                float[] fArr = f20580G[i15];
                this.f20595h = fArr[0];
                this.f20594g = fArr[1];
            } else if (index == C3711R.styleable.OnSwipe_dragDirection) {
                int i16 = typedArray.getInt(index, this.f20589b);
                this.f20589b = i16;
                float[][] fArr2 = f20581H;
                if (i16 < fArr2.length) {
                    float[] fArr3 = fArr2[i16];
                    this.f20600m = fArr3[0];
                    this.f20601n = fArr3[1];
                } else {
                    this.f20601n = Float.NaN;
                    this.f20600m = Float.NaN;
                    this.f20599l = true;
                }
            } else if (index == C3711R.styleable.OnSwipe_maxVelocity) {
                this.f20608u = typedArray.getFloat(index, this.f20608u);
            } else if (index == C3711R.styleable.OnSwipe_maxAcceleration) {
                this.f20609v = typedArray.getFloat(index, this.f20609v);
            } else if (index == C3711R.styleable.OnSwipe_moveWhenScrollAtTop) {
                this.f20610w = typedArray.getBoolean(index, this.f20610w);
            } else if (index == C3711R.styleable.OnSwipe_dragScale) {
                this.f20611x = typedArray.getFloat(index, this.f20611x);
            } else if (index == C3711R.styleable.OnSwipe_dragThreshold) {
                this.f20613z = typedArray.getFloat(index, this.f20613z);
            } else if (index == C3711R.styleable.OnSwipe_touchRegionId) {
                this.f20592e = typedArray.getResourceId(index, this.f20592e);
            } else if (index == C3711R.styleable.OnSwipe_onTouchUp) {
                this.f20590c = typedArray.getInt(index, this.f20590c);
            } else if (index == C3711R.styleable.OnSwipe_nestedScrollFlags) {
                this.f20612y = typedArray.getInteger(index, 0);
            } else if (index == C3711R.styleable.OnSwipe_limitBoundsTo) {
                this.f20593f = typedArray.getResourceId(index, 0);
            } else if (index == C3711R.styleable.OnSwipe_rotationCenterId) {
                this.f20598k = typedArray.getResourceId(index, this.f20598k);
            } else if (index == C3711R.styleable.OnSwipe_springDamping) {
                this.f20582A = typedArray.getFloat(index, this.f20582A);
            } else if (index == C3711R.styleable.OnSwipe_springMass) {
                this.f20583B = typedArray.getFloat(index, this.f20583B);
            } else if (index == C3711R.styleable.OnSwipe_springStiffness) {
                this.f20584C = typedArray.getFloat(index, this.f20584C);
            } else if (index == C3711R.styleable.OnSwipe_springStopThreshold) {
                this.f20585D = typedArray.getFloat(index, this.f20585D);
            } else if (index == C3711R.styleable.OnSwipe_springBoundary) {
                this.f20586E = typedArray.getInt(index, this.f20586E);
            } else if (index == C3711R.styleable.OnSwipe_autoCompleteMode) {
                this.f20587F = typedArray.getInt(index, this.f20587F);
            }
        }
    }

    /* renamed from: c */
    public final void m15967c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.OnSwipe);
        m15966b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public int m15968d() {
        return this.f20587F;
    }

    /* renamed from: e */
    public int m15969e() {
        return this.f20612y;
    }

    /* renamed from: f */
    public RectF m15970f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i14 = this.f20593f;
        if (i14 == -1 || (viewFindViewById = viewGroup.findViewById(i14)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* renamed from: g */
    public float m15971g() {
        return this.f20609v;
    }

    /* renamed from: h */
    public float m15972h() {
        return this.f20608u;
    }

    /* renamed from: i */
    public boolean m15973i() {
        return this.f20610w;
    }

    /* renamed from: j */
    public float m15974j(float f14, float f15) throws Resources.NotFoundException {
        this.f20607t.m15839m(this.f20591d, this.f20607t.getProgress(), this.f20595h, this.f20594g, this.f20603p);
        float f16 = this.f20600m;
        if (f16 != 0.0f) {
            float[] fArr = this.f20603p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f14 * f16) / fArr[0];
        }
        float[] fArr2 = this.f20603p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f15 * this.f20601n) / fArr2[1];
    }

    /* renamed from: k */
    public int m15975k() {
        return this.f20586E;
    }

    /* renamed from: l */
    public float m15976l() {
        return this.f20582A;
    }

    /* renamed from: m */
    public float m15977m() {
        return this.f20583B;
    }

    /* renamed from: n */
    public float m15978n() {
        return this.f20584C;
    }

    /* renamed from: o */
    public float m15979o() {
        return this.f20585D;
    }

    /* renamed from: p */
    public RectF m15980p(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i14 = this.f20592e;
        if (i14 == -1 || (viewFindViewById = viewGroup.findViewById(i14)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* renamed from: q */
    public int m15981q() {
        return this.f20592e;
    }

    /* renamed from: r */
    public boolean m15982r() {
        return this.f20602o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* renamed from: s */
    public void m15983s(MotionEvent motionEvent, MotionLayout.InterfaceC3698f interfaceC3698f, int i14, C3703a c3703a) throws Resources.NotFoundException {
        char c14;
        int i15;
        ?? r232;
        float f14;
        ?? r24;
        if (this.f20599l) {
            m15984t(motionEvent, interfaceC3698f, i14, c3703a);
            return;
        }
        interfaceC3698f.mo15866b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f20605r = motionEvent.getRawX();
            this.f20606s = motionEvent.getRawY();
            this.f20602o = false;
            return;
        }
        if (action == 1) {
            this.f20602o = false;
            interfaceC3698f.mo15868d(1000);
            float fMo15869e = interfaceC3698f.mo15869e();
            float fMo15867c = interfaceC3698f.mo15867c();
            float progress = this.f20607t.getProgress();
            int i16 = this.f20591d;
            if (i16 != -1) {
                this.f20607t.m15839m(i16, progress, this.f20595h, this.f20594g, this.f20603p);
                c14 = 0;
            } else {
                float fMin = Math.min(this.f20607t.getWidth(), this.f20607t.getHeight());
                float[] fArr = this.f20603p;
                fArr[1] = this.f20601n * fMin;
                c14 = 0;
                fArr[0] = fMin * this.f20600m;
            }
            float f15 = this.f20600m;
            float[] fArr2 = this.f20603p;
            float fAbs = f15 != 0.0f ? fMo15869e / fArr2[c14] : fMo15867c / fArr2[1];
            float f16 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f16 == 0.0f || f16 == 1.0f || (i15 = this.f20590c) == 3) {
                if (0.0f >= f16 || 1.0f <= f16) {
                    this.f20607t.setState(MotionLayout.EnumC3702j.FINISHED);
                    return;
                }
                return;
            }
            float f17 = ((double) f16) < 0.5d ? 0.0f : 1.0f;
            if (i15 == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f17 = 1.0f;
            }
            if (this.f20590c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f17 = 0.0f;
            }
            this.f20607t.m15851y(this.f20590c, f17, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.f20607t.setState(MotionLayout.EnumC3702j.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f20606s;
        float rawX = motionEvent.getRawX() - this.f20605r;
        if (Math.abs((this.f20600m * rawX) + (this.f20601n * rawY)) > this.f20613z || this.f20602o) {
            float progress2 = this.f20607t.getProgress();
            if (!this.f20602o) {
                this.f20602o = true;
                this.f20607t.setProgress(progress2);
            }
            int i17 = this.f20591d;
            if (i17 != -1) {
                r232 = 1;
                r24 = 0;
                f14 = progress2;
                this.f20607t.m15839m(i17, f14, this.f20595h, this.f20594g, this.f20603p);
            } else {
                r232 = 1;
                f14 = progress2;
                r24 = 0;
                float fMin2 = Math.min(this.f20607t.getWidth(), this.f20607t.getHeight());
                float[] fArr3 = this.f20603p;
                fArr3[1] = this.f20601n * fMin2;
                fArr3[0] = fMin2 * this.f20600m;
            }
            float f18 = this.f20600m;
            float[] fArr4 = this.f20603p;
            if (Math.abs(((f18 * fArr4[r24]) + (this.f20601n * fArr4[r232])) * this.f20611x) < 0.01d) {
                float[] fArr5 = this.f20603p;
                fArr5[r24] = 0.01f;
                fArr5[r232] = 0.01f;
            }
            float fMax = Math.max(Math.min(f14 + (this.f20600m != 0.0f ? rawX / this.f20603p[r24] : rawY / this.f20603p[r232]), 1.0f), 0.0f);
            if (this.f20590c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f20590c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f20607t.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f20607t.m15833g(progress3 == 0.0f ? r232 : r24);
                }
                this.f20607t.setProgress(fMax);
                interfaceC3698f.mo15868d(1000);
                this.f20607t.f20470g = this.f20600m != 0.0f ? interfaceC3698f.mo15869e() / this.f20603p[r24] : interfaceC3698f.mo15867c() / this.f20603p[r232];
            } else {
                this.f20607t.f20470g = 0.0f;
            }
            this.f20605r = motionEvent.getRawX();
            this.f20606s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02bb  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m15984t(android.view.MotionEvent r24, androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3698f r25, int r26, androidx.constraintlayout.motion.widget.C3703a r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C3704b.m15984t(android.view.MotionEvent, androidx.constraintlayout.motion.widget.MotionLayout$f, int, androidx.constraintlayout.motion.widget.a):void");
    }

    public String toString() {
        if (Float.isNaN(this.f20600m)) {
            return "rotation";
        }
        return this.f20600m + " , " + this.f20601n;
    }

    /* renamed from: u */
    public void m15985u(float f14, float f15) throws Resources.NotFoundException {
        float progress = this.f20607t.getProgress();
        if (!this.f20602o) {
            this.f20602o = true;
            this.f20607t.setProgress(progress);
        }
        this.f20607t.m15839m(this.f20591d, progress, this.f20595h, this.f20594g, this.f20603p);
        float f16 = this.f20600m;
        float[] fArr = this.f20603p;
        if (Math.abs((f16 * fArr[0]) + (this.f20601n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f20603p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f17 = this.f20600m;
        float fMax = Math.max(Math.min(progress + (f17 != 0.0f ? (f14 * f17) / this.f20603p[0] : (f15 * this.f20601n) / this.f20603p[1]), 1.0f), 0.0f);
        if (fMax != this.f20607t.getProgress()) {
            this.f20607t.setProgress(fMax);
        }
    }

    /* renamed from: v */
    public void m15986v(float f14, float f15) throws Resources.NotFoundException {
        this.f20602o = false;
        float progress = this.f20607t.getProgress();
        this.f20607t.m15839m(this.f20591d, progress, this.f20595h, this.f20594g, this.f20603p);
        float f16 = this.f20600m;
        float[] fArr = this.f20603p;
        float f17 = f16 != 0.0f ? (f14 * f16) / fArr[0] : (f15 * this.f20601n) / fArr[1];
        if (!Float.isNaN(f17)) {
            progress += f17 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z14 = progress != 1.0f;
            int i14 = this.f20590c;
            if ((i14 != 3) && z14) {
                this.f20607t.m15851y(i14, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f17);
            }
        }
    }

    /* renamed from: w */
    public void m15987w(float f14, float f15) {
        this.f20605r = f14;
        this.f20606s = f15;
    }

    /* renamed from: x */
    public void m15988x(boolean z14) {
        if (z14) {
            float[][] fArr = f20581H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f20580G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f20581H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f20580G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = f20580G[this.f20588a];
        this.f20595h = fArr5[0];
        this.f20594g = fArr5[1];
        int i14 = this.f20589b;
        float[][] fArr6 = f20581H;
        if (i14 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i14];
        this.f20600m = fArr7[0];
        this.f20601n = fArr7[1];
    }

    /* renamed from: y */
    public void m15989y(float f14, float f15) {
        this.f20605r = f14;
        this.f20606s = f15;
        this.f20602o = false;
    }

    /* renamed from: z */
    public void m15990z() {
        View viewFindViewById;
        int i14 = this.f20591d;
        if (i14 != -1) {
            viewFindViewById = this.f20607t.findViewById(i14);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + C84668a.m266464b(this.f20607t.getContext(), this.f20591d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a(this));
            nestedScrollView.setOnScrollChangeListener(new b(this));
        }
    }

    /* compiled from: TouchResponse.java */
    /* renamed from: androidx.constraintlayout.motion.widget.b$b */
    public class b implements NestedScrollView.InterfaceC3769d {
        public b(C3704b c3704b) {
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC3769d
        /* renamed from: a */
        public void mo15991a(NestedScrollView nestedScrollView, int i14, int i15, int i16, int i17) {
        }
    }
}
