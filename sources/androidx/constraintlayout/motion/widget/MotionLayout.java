package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.widget.C3703a;
import androidx.constraintlayout.widget.C3713b;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.C3717f;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p423m3.InterfaceC46042h0;
import p561r2.C63576d;
import p725x2.C81460b;
import p762y2.AbstractInterpolatorC84681n;
import p762y2.C84668a;
import p762y2.C84669b;
import p762y2.C84680m;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements InterfaceC46042h0 {

    /* renamed from: Q0 */
    public static boolean f20427Q0;

    /* renamed from: A */
    public C3697e f20428A;

    /* renamed from: A0 */
    public int f20429A0;

    /* renamed from: B */
    public boolean f20430B;

    /* renamed from: B0 */
    public float f20431B0;

    /* renamed from: C */
    public C84669b f20432C;

    /* renamed from: C0 */
    public C63576d f20433C0;

    /* renamed from: D */
    public int f20434D;

    /* renamed from: D0 */
    public boolean f20435D0;

    /* renamed from: E */
    public int f20436E;

    /* renamed from: E0 */
    public C3700h f20437E0;

    /* renamed from: F */
    public int f20438F;

    /* renamed from: F0 */
    public Runnable f20439F0;

    /* renamed from: G */
    public int f20440G;

    /* renamed from: G0 */
    public int[] f20441G0;

    /* renamed from: H */
    public boolean f20442H;

    /* renamed from: H0 */
    public int f20443H0;

    /* renamed from: I */
    public float f20444I;

    /* renamed from: I0 */
    public int f20445I0;

    /* renamed from: J */
    public float f20446J;

    /* renamed from: J0 */
    public boolean f20447J0;

    /* renamed from: K */
    public long f20448K;

    /* renamed from: K0 */
    public EnumC3702j f20449K0;

    /* renamed from: L */
    public float f20450L;

    /* renamed from: L0 */
    public boolean f20451L0;

    /* renamed from: M */
    public boolean f20452M;

    /* renamed from: M0 */
    public RectF f20453M0;

    /* renamed from: N */
    public ArrayList<MotionHelper> f20454N;

    /* renamed from: N0 */
    public View f20455N0;

    /* renamed from: O */
    public ArrayList<MotionHelper> f20456O;

    /* renamed from: O0 */
    public Matrix f20457O0;

    /* renamed from: P */
    public ArrayList<MotionHelper> f20458P;

    /* renamed from: P0 */
    public ArrayList<Integer> f20459P0;

    /* renamed from: Q */
    public CopyOnWriteArrayList<InterfaceC3701i> f20460Q;

    /* renamed from: R */
    public int f20461R;

    /* renamed from: S */
    public long f20462S;

    /* renamed from: T */
    public float f20463T;

    /* renamed from: U */
    public int f20464U;

    /* renamed from: V */
    public float f20465V;

    /* renamed from: W */
    public boolean f20466W;

    /* renamed from: d */
    public C3703a f20467d;

    /* renamed from: e */
    public Interpolator f20468e;

    /* renamed from: f */
    public Interpolator f20469f;

    /* renamed from: g */
    public float f20470g;

    /* renamed from: h */
    public int f20471h;

    /* renamed from: i */
    public int f20472i;

    /* renamed from: j */
    public int f20473j;

    /* renamed from: k */
    public int f20474k;

    /* renamed from: l */
    public int f20475l;

    /* renamed from: m */
    public boolean f20476m;

    /* renamed from: n */
    public HashMap<View, C84680m> f20477n;

    /* renamed from: o */
    public long f20478o;

    /* renamed from: p */
    public float f20479p;

    /* renamed from: q */
    public float f20480q;

    /* renamed from: r */
    public float f20481r;

    /* renamed from: s */
    public long f20482s;

    /* renamed from: t */
    public float f20483t;

    /* renamed from: u */
    public boolean f20484u;

    /* renamed from: u0 */
    public boolean f20485u0;

    /* renamed from: v */
    public boolean f20486v;

    /* renamed from: v0 */
    public int f20487v0;

    /* renamed from: w */
    public InterfaceC3701i f20488w;

    /* renamed from: w0 */
    public int f20489w0;

    /* renamed from: x */
    public float f20490x;

    /* renamed from: x0 */
    public int f20491x0;

    /* renamed from: y */
    public float f20492y;

    /* renamed from: y0 */
    public int f20493y0;

    /* renamed from: z */
    public int f20494z;

    /* renamed from: z0 */
    public int f20495z0;

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    public class RunnableC3693a implements Runnable {
        public RunnableC3693a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f20437E0.m15871a();
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    public class RunnableC3694b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f20497d;

        public RunnableC3694b(MotionLayout motionLayout, View view) {
            this.f20497d = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20497d.setNestedScrollingEnabled(true);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    public class RunnableC3695c implements Runnable {
        public RunnableC3695c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f20437E0.m15871a();
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    public static /* synthetic */ class C3696d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20499a;

        static {
            int[] iArr = new int[EnumC3702j.values().length];
            f20499a = iArr;
            try {
                iArr[EnumC3702j.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20499a[EnumC3702j.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20499a[EnumC3702j.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20499a[EnumC3702j.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    public class C3697e {

        /* renamed from: a */
        public float[] f20500a;

        /* renamed from: b */
        public int[] f20501b;

        /* renamed from: c */
        public float[] f20502c;

        /* renamed from: d */
        public Path f20503d;

        /* renamed from: e */
        public Paint f20504e;

        /* renamed from: f */
        public Paint f20505f;

        /* renamed from: g */
        public Paint f20506g;

        /* renamed from: h */
        public Paint f20507h;

        /* renamed from: i */
        public Paint f20508i;

        /* renamed from: j */
        public float[] f20509j;

        /* renamed from: p */
        public DashPathEffect f20515p;

        /* renamed from: q */
        public int f20516q;

        /* renamed from: t */
        public int f20519t;

        /* renamed from: k */
        public final int f20510k = -21965;

        /* renamed from: l */
        public final int f20511l = -2067046;

        /* renamed from: m */
        public final int f20512m = -13391360;

        /* renamed from: n */
        public final int f20513n = 1996488704;

        /* renamed from: o */
        public final int f20514o = 10;

        /* renamed from: r */
        public Rect f20517r = new Rect();

        /* renamed from: s */
        public boolean f20518s = false;

        public C3697e() {
            this.f20519t = 1;
            Paint paint = new Paint();
            this.f20504e = paint;
            paint.setAntiAlias(true);
            this.f20504e.setColor(-21965);
            this.f20504e.setStrokeWidth(2.0f);
            Paint paint2 = this.f20504e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f20505f = paint3;
            paint3.setAntiAlias(true);
            this.f20505f.setColor(-2067046);
            this.f20505f.setStrokeWidth(2.0f);
            this.f20505f.setStyle(style);
            Paint paint4 = new Paint();
            this.f20506g = paint4;
            paint4.setAntiAlias(true);
            this.f20506g.setColor(-13391360);
            this.f20506g.setStrokeWidth(2.0f);
            this.f20506g.setStyle(style);
            Paint paint5 = new Paint();
            this.f20507h = paint5;
            paint5.setAntiAlias(true);
            this.f20507h.setColor(-13391360);
            this.f20507h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f20509j = new float[8];
            Paint paint6 = new Paint();
            this.f20508i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f20515p = dashPathEffect;
            this.f20506g.setPathEffect(dashPathEffect);
            this.f20502c = new float[100];
            this.f20501b = new int[50];
            if (this.f20518s) {
                this.f20504e.setStrokeWidth(8.0f);
                this.f20508i.setStrokeWidth(8.0f);
                this.f20505f.setStrokeWidth(8.0f);
                this.f20519t = 4;
            }
        }

        /* renamed from: a */
        public void m15853a(Canvas canvas, HashMap<View, C84680m> map, int i14, int i15) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i15 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f20473j) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f20507h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f20504e);
            }
            for (C84680m c84680m : map.values()) {
                int iM266627l = c84680m.m266627l();
                if (i15 > 0 && iM266627l == 0) {
                    iM266627l = 1;
                }
                if (iM266627l != 0) {
                    this.f20516q = c84680m.m266617b(this.f20502c, this.f20501b);
                    if (iM266627l >= 1) {
                        int i16 = i14 / 16;
                        float[] fArr = this.f20500a;
                        if (fArr == null || fArr.length != i16 * 2) {
                            this.f20500a = new float[i16 * 2];
                            this.f20503d = new Path();
                        }
                        int i17 = this.f20519t;
                        canvas.translate(i17, i17);
                        this.f20504e.setColor(1996488704);
                        this.f20508i.setColor(1996488704);
                        this.f20505f.setColor(1996488704);
                        this.f20506g.setColor(1996488704);
                        c84680m.m266618c(this.f20500a, i16);
                        m15854b(canvas, iM266627l, this.f20516q, c84680m);
                        this.f20504e.setColor(-21965);
                        this.f20505f.setColor(-2067046);
                        this.f20508i.setColor(-2067046);
                        this.f20506g.setColor(-13391360);
                        int i18 = this.f20519t;
                        canvas.translate(-i18, -i18);
                        m15854b(canvas, iM266627l, this.f20516q, c84680m);
                        if (iM266627l == 5) {
                            m15862j(canvas, c84680m);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* renamed from: b */
        public void m15854b(Canvas canvas, int i14, int i15, C84680m c84680m) {
            if (i14 == 4) {
                m15856d(canvas);
            }
            if (i14 == 2) {
                m15859g(canvas);
            }
            if (i14 == 3) {
                m15857e(canvas);
            }
            m15855c(canvas);
            m15863k(canvas, i14, i15, c84680m);
        }

        /* renamed from: c */
        public final void m15855c(Canvas canvas) {
            canvas.drawLines(this.f20500a, this.f20504e);
        }

        /* renamed from: d */
        public final void m15856d(Canvas canvas) {
            boolean z14 = false;
            boolean z15 = false;
            for (int i14 = 0; i14 < this.f20516q; i14++) {
                int i15 = this.f20501b[i14];
                if (i15 == 1) {
                    z14 = true;
                }
                if (i15 == 0) {
                    z15 = true;
                }
            }
            if (z14) {
                m15859g(canvas);
            }
            if (z15) {
                m15857e(canvas);
            }
        }

        /* renamed from: e */
        public final void m15857e(Canvas canvas) {
            float[] fArr = this.f20500a;
            float f14 = fArr[0];
            float f15 = fArr[1];
            float f16 = fArr[fArr.length - 2];
            float f17 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f14, f16), Math.max(f15, f17), Math.max(f14, f16), Math.max(f15, f17), this.f20506g);
            canvas.drawLine(Math.min(f14, f16), Math.min(f15, f17), Math.min(f14, f16), Math.max(f15, f17), this.f20506g);
        }

        /* renamed from: f */
        public final void m15858f(Canvas canvas, float f14, float f15) {
            float[] fArr = this.f20500a;
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr[fArr.length - 2];
            float f19 = fArr[fArr.length - 1];
            float fMin = Math.min(f16, f18);
            float fMax = Math.max(f17, f19);
            float fMin2 = f14 - Math.min(f16, f18);
            float fMax2 = Math.max(f17, f19) - f15;
            String str = "" + (((int) (((fMin2 * 100.0f) / Math.abs(f18 - f16)) + 0.5d)) / 100.0f);
            m15864l(str, this.f20507h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f20517r.width() / 2)) + fMin, f15 - 20.0f, this.f20507h);
            canvas.drawLine(f14, f15, Math.min(f16, f18), f15, this.f20506g);
            String str2 = "" + (((int) (((fMax2 * 100.0f) / Math.abs(f19 - f17)) + 0.5d)) / 100.0f);
            m15864l(str2, this.f20507h);
            canvas.drawText(str2, f14 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f20517r.height() / 2)), this.f20507h);
            canvas.drawLine(f14, f15, f14, Math.max(f17, f19), this.f20506g);
        }

        /* renamed from: g */
        public final void m15859g(Canvas canvas) {
            float[] fArr = this.f20500a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f20506g);
        }

        /* renamed from: h */
        public final void m15860h(Canvas canvas, float f14, float f15) {
            float[] fArr = this.f20500a;
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr[fArr.length - 2];
            float f19 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f16 - f18, f17 - f19);
            float f24 = f18 - f16;
            float f25 = f19 - f17;
            float f26 = (((f14 - f16) * f24) + ((f15 - f17) * f25)) / (fHypot * fHypot);
            float f27 = f16 + (f24 * f26);
            float f28 = f17 + (f26 * f25);
            Path path = new Path();
            path.moveTo(f14, f15);
            path.lineTo(f27, f28);
            float fHypot2 = (float) Math.hypot(f27 - f14, f28 - f15);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            m15864l(str, this.f20507h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f20517r.width() / 2), -20.0f, this.f20507h);
            canvas.drawLine(f14, f15, f27, f28, this.f20506g);
        }

        /* renamed from: i */
        public final void m15861i(Canvas canvas, float f14, float f15, int i14, int i15) {
            String str = "" + (((int) ((((f14 - (i14 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i14)) + 0.5d)) / 100.0f);
            m15864l(str, this.f20507h);
            canvas.drawText(str, ((f14 / 2.0f) - (this.f20517r.width() / 2)) + 0.0f, f15 - 20.0f, this.f20507h);
            canvas.drawLine(f14, f15, Math.min(0.0f, 1.0f), f15, this.f20506g);
            String str2 = "" + (((int) ((((f15 - (i15 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i15)) + 0.5d)) / 100.0f);
            m15864l(str2, this.f20507h);
            canvas.drawText(str2, f14 + 5.0f, 0.0f - ((f15 / 2.0f) - (this.f20517r.height() / 2)), this.f20507h);
            canvas.drawLine(f14, f15, f14, Math.max(0.0f, 1.0f), this.f20506g);
        }

        /* renamed from: j */
        public final void m15862j(Canvas canvas, C84680m c84680m) {
            this.f20503d.reset();
            for (int i14 = 0; i14 <= 50; i14++) {
                c84680m.m266619d(i14 / 50, this.f20509j, 0);
                Path path = this.f20503d;
                float[] fArr = this.f20509j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f20503d;
                float[] fArr2 = this.f20509j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f20503d;
                float[] fArr3 = this.f20509j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f20503d;
                float[] fArr4 = this.f20509j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f20503d.close();
            }
            this.f20504e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f20503d, this.f20504e);
            canvas.translate(-2.0f, -2.0f);
            this.f20504e.setColor(-65536);
            canvas.drawPath(this.f20503d, this.f20504e);
        }

        /* renamed from: k */
        public final void m15863k(Canvas canvas, int i14, int i15, C84680m c84680m) {
            int width;
            int height;
            View view = c84680m.f348793b;
            if (view != null) {
                width = view.getWidth();
                height = c84680m.f348793b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i16 = 1; i16 < i15 - 1; i16++) {
                if (i14 != 4 || this.f20501b[i16 - 1] != 0) {
                    float[] fArr = this.f20502c;
                    int i17 = i16 * 2;
                    float f14 = fArr[i17];
                    float f15 = fArr[i17 + 1];
                    this.f20503d.reset();
                    this.f20503d.moveTo(f14, f15 + 10.0f);
                    this.f20503d.lineTo(f14 + 10.0f, f15);
                    this.f20503d.lineTo(f14, f15 - 10.0f);
                    this.f20503d.lineTo(f14 - 10.0f, f15);
                    this.f20503d.close();
                    int i18 = i16 - 1;
                    c84680m.m266628m(i18);
                    if (i14 == 4) {
                        int i19 = this.f20501b[i18];
                        if (i19 == 1) {
                            m15860h(canvas, f14 - 0.0f, f15 - 0.0f);
                        } else if (i19 == 0) {
                            m15858f(canvas, f14 - 0.0f, f15 - 0.0f);
                        } else if (i19 == 2) {
                            m15861i(canvas, f14 - 0.0f, f15 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f20503d, this.f20508i);
                    }
                    if (i14 == 2) {
                        m15860h(canvas, f14 - 0.0f, f15 - 0.0f);
                    }
                    if (i14 == 3) {
                        m15858f(canvas, f14 - 0.0f, f15 - 0.0f);
                    }
                    if (i14 == 6) {
                        m15861i(canvas, f14 - 0.0f, f15 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f20503d, this.f20508i);
                }
            }
            float[] fArr2 = this.f20500a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f20505f);
                float[] fArr3 = this.f20500a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f20505f);
            }
        }

        /* renamed from: l */
        public void m15864l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f20517r);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    public interface InterfaceC3698f {
        /* renamed from: a */
        void mo15865a();

        /* renamed from: b */
        void mo15866b(MotionEvent motionEvent);

        /* renamed from: c */
        float mo15867c();

        /* renamed from: d */
        void mo15868d(int i14);

        /* renamed from: e */
        float mo15869e();
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    public static class C3699g implements InterfaceC3698f {

        /* renamed from: b */
        public static C3699g f20521b = new C3699g();

        /* renamed from: a */
        public VelocityTracker f20522a;

        /* renamed from: f */
        public static C3699g m15870f() {
            f20521b.f20522a = VelocityTracker.obtain();
            return f20521b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3698f
        /* renamed from: a */
        public void mo15865a() {
            VelocityTracker velocityTracker = this.f20522a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f20522a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3698f
        /* renamed from: b */
        public void mo15866b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f20522a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3698f
        /* renamed from: c */
        public float mo15867c() {
            VelocityTracker velocityTracker = this.f20522a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3698f
        /* renamed from: d */
        public void mo15868d(int i14) {
            VelocityTracker velocityTracker = this.f20522a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i14);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3698f
        /* renamed from: e */
        public float mo15869e() {
            VelocityTracker velocityTracker = this.f20522a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    public class C3700h {

        /* renamed from: a */
        public float f20523a = Float.NaN;

        /* renamed from: b */
        public float f20524b = Float.NaN;

        /* renamed from: c */
        public int f20525c = -1;

        /* renamed from: d */
        public int f20526d = -1;

        /* renamed from: e */
        public final String f20527e = "motion.progress";

        /* renamed from: f */
        public final String f20528f = "motion.velocity";

        /* renamed from: g */
        public final String f20529g = "motion.StartState";

        /* renamed from: h */
        public final String f20530h = "motion.EndState";

        public C3700h() {
        }

        /* renamed from: a */
        public void m15871a() {
            int i14 = this.f20525c;
            if (i14 != -1 || this.f20526d != -1) {
                if (i14 == -1) {
                    MotionLayout.this.m15825C(this.f20526d);
                } else {
                    int i15 = this.f20526d;
                    if (i15 == -1) {
                        MotionLayout.this.setState(i14, -1, -1);
                    } else {
                        MotionLayout.this.m15850x(i14, i15);
                    }
                }
                MotionLayout.this.setState(EnumC3702j.SETUP);
            }
            if (Float.isNaN(this.f20524b)) {
                if (Float.isNaN(this.f20523a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f20523a);
            } else {
                MotionLayout.this.m15849w(this.f20523a, this.f20524b);
                this.f20523a = Float.NaN;
                this.f20524b = Float.NaN;
                this.f20525c = -1;
                this.f20526d = -1;
            }
        }

        /* renamed from: b */
        public Bundle m15872b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f20523a);
            bundle.putFloat("motion.velocity", this.f20524b);
            bundle.putInt("motion.StartState", this.f20525c);
            bundle.putInt("motion.EndState", this.f20526d);
            return bundle;
        }

        /* renamed from: c */
        public void m15873c() {
            this.f20526d = MotionLayout.this.f20473j;
            this.f20525c = MotionLayout.this.f20471h;
            this.f20524b = MotionLayout.this.getVelocity();
            this.f20523a = MotionLayout.this.getProgress();
        }

        /* renamed from: d */
        public void m15874d(int i14) {
            this.f20526d = i14;
        }

        /* renamed from: e */
        public void m15875e(float f14) {
            this.f20523a = f14;
        }

        /* renamed from: f */
        public void m15876f(int i14) {
            this.f20525c = i14;
        }

        /* renamed from: g */
        public void m15877g(Bundle bundle) {
            this.f20523a = bundle.getFloat("motion.progress");
            this.f20524b = bundle.getFloat("motion.velocity");
            this.f20525c = bundle.getInt("motion.StartState");
            this.f20526d = bundle.getInt("motion.EndState");
        }

        /* renamed from: h */
        public void m15878h(float f14) {
            this.f20524b = f14;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$i */
    public interface InterfaceC3701i {
        /* renamed from: a */
        void mo15809a(MotionLayout motionLayout, int i14, int i15, float f14);

        /* renamed from: b */
        void mo15810b(MotionLayout motionLayout, int i14);

        /* renamed from: c */
        void mo15811c(MotionLayout motionLayout, int i14, int i15);

        /* renamed from: d */
        void mo15812d(MotionLayout motionLayout, int i14, boolean z14, float f14);
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$j */
    public enum EnumC3702j {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* renamed from: I */
    public static boolean m15819I(float f14, float f15, float f16) {
        if (f14 > 0.0f) {
            float f17 = f14 / f16;
            return f15 + ((f14 * f17) - (((f16 * f17) * f17) / 2.0f)) > 1.0f;
        }
        float f18 = (-f14) / f16;
        return f15 + ((f14 * f18) + (((f16 * f18) * f18) / 2.0f)) < 0.0f;
    }

    /* renamed from: A */
    public void m15823A(Runnable runnable) {
        m15831e(1.0f);
        this.f20439F0 = runnable;
    }

    /* renamed from: B */
    public void m15824B() {
        m15831e(0.0f);
    }

    /* renamed from: C */
    public void m15825C(int i14) {
        if (isAttachedToWindow()) {
            m15826D(i14, -1, -1);
            return;
        }
        if (this.f20437E0 == null) {
            this.f20437E0 = new C3700h();
        }
        this.f20437E0.m15874d(i14);
    }

    /* renamed from: D */
    public void m15826D(int i14, int i15, int i16) {
        m15827E(i14, i15, i16, -1);
    }

    /* renamed from: E */
    public void m15827E(int i14, int i15, int i16, int i17) {
        C3717f c3717f;
        int iM16126a;
        C3703a c3703a = this.f20467d;
        if (c3703a != null && (c3717f = c3703a.f20538b) != null && (iM16126a = c3717f.m16126a(this.f20472i, i14, i15, i16)) != -1) {
            i14 = iM16126a;
        }
        int i18 = this.f20472i;
        if (i18 == i14) {
            return;
        }
        if (this.f20471h == i14) {
            m15831e(0.0f);
            if (i17 > 0) {
                this.f20479p = i17 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f20473j == i14) {
            m15831e(1.0f);
            if (i17 > 0) {
                this.f20479p = i17 / 1000.0f;
                return;
            }
            return;
        }
        this.f20473j = i14;
        if (i18 != -1) {
            m15850x(i18, i14);
            m15831e(1.0f);
            this.f20481r = 0.0f;
            m15852z();
            if (i17 > 0) {
                this.f20479p = i17 / 1000.0f;
                return;
            }
            return;
        }
        this.f20430B = false;
        this.f20483t = 1.0f;
        this.f20480q = 0.0f;
        this.f20481r = 0.0f;
        this.f20482s = getNanoTime();
        this.f20478o = getNanoTime();
        this.f20484u = false;
        this.f20468e = null;
        if (i17 == -1) {
            this.f20479p = this.f20467d.m15918n() / 1000.0f;
        }
        this.f20471h = -1;
        this.f20467d.m15905T(-1, this.f20473j);
        SparseArray sparseArray = new SparseArray();
        if (i17 == 0) {
            this.f20479p = this.f20467d.m15918n() / 1000.0f;
        } else if (i17 > 0) {
            this.f20479p = i17 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f20477n.clear();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            this.f20477n.put(childAt, new C84680m(childAt));
            sparseArray.put(childAt.getId(), this.f20477n.get(childAt));
        }
        this.f20486v = true;
        this.f20467d.m15914j(i14);
        throw null;
    }

    /* renamed from: F */
    public void m15828F() {
        this.f20467d.m15914j(this.f20471h);
        this.f20467d.m15914j(this.f20473j);
        throw null;
    }

    /* renamed from: G */
    public void m15829G(int i14, C3714c c3714c) {
        C3703a c3703a = this.f20467d;
        if (c3703a != null) {
            c3703a.m15902Q(i14, c3714c);
        }
        m15828F();
        if (this.f20472i == i14) {
            c3714c.m16086i(this);
        }
    }

    /* renamed from: H */
    public void m15830H(int i14, View... viewArr) {
        C3703a c3703a = this.f20467d;
        if (c3703a != null) {
            c3703a.m15909Y(i14, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C3706d c3706d;
        ArrayList<MotionHelper> arrayList = this.f20458P;
        if (arrayList != null) {
            Iterator<MotionHelper> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m15818z(canvas);
            }
        }
        m15834h(false);
        C3703a c3703a = this.f20467d;
        if (c3703a != null && (c3706d = c3703a.f20555s) != null) {
            c3706d.m16012c();
        }
        super.dispatchDraw(canvas);
        if (this.f20467d == null) {
            return;
        }
        if ((this.f20494z & 1) == 1 && !isInEditMode()) {
            this.f20461R++;
            long nanoTime = getNanoTime();
            long j14 = this.f20462S;
            if (j14 != -1) {
                if (nanoTime - j14 > 200000000) {
                    this.f20463T = ((int) ((this.f20461R / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f20461R = 0;
                    this.f20462S = nanoTime;
                }
            } else {
                this.f20462S = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.f20463T + " fps " + C84668a.m266466d(this, this.f20471h) + " -> ";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append(C84668a.m266466d(this, this.f20473j));
            sb4.append(" (progress: ");
            sb4.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb4.append(" ) state=");
            int i14 = this.f20472i;
            sb4.append(i14 == -1 ? "undefined" : C84668a.m266466d(this, i14));
            String string = sb4.toString();
            paint.setColor(DefaultPolylineConfiguration.color);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f20494z > 1) {
            if (this.f20428A == null) {
                this.f20428A = new C3697e();
            }
            this.f20428A.m15853a(canvas, this.f20477n, this.f20467d.m15918n(), this.f20494z);
        }
        ArrayList<MotionHelper> arrayList2 = this.f20458P;
        if (arrayList2 != null) {
            Iterator<MotionHelper> it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                it4.next().m15817y(canvas);
            }
        }
    }

    /* renamed from: e */
    public void m15831e(float f14) {
        if (this.f20467d == null) {
            return;
        }
        float f15 = this.f20481r;
        float f16 = this.f20480q;
        if (f15 != f16 && this.f20484u) {
            this.f20481r = f16;
        }
        float f17 = this.f20481r;
        if (f17 == f14) {
            return;
        }
        this.f20430B = false;
        this.f20483t = f14;
        this.f20479p = r0.m15918n() / 1000.0f;
        setProgress(this.f20483t);
        this.f20468e = null;
        this.f20469f = this.f20467d.m15921q();
        this.f20484u = false;
        this.f20478o = getNanoTime();
        this.f20486v = true;
        this.f20480q = f17;
        this.f20481r = f17;
        invalidate();
    }

    /* renamed from: f */
    public final boolean m15832f(View view, MotionEvent motionEvent, float f14, float f15) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f14, f15);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f14, -f15);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f14, f15);
        if (this.f20457O0 == null) {
            this.f20457O0 = new Matrix();
        }
        matrix.invert(this.f20457O0);
        motionEventObtain.transform(this.f20457O0);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    /* renamed from: g */
    public void m15833g(boolean z14) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            C84680m c84680m = this.f20477n.get(getChildAt(i14));
            if (c84680m != null) {
                c84680m.m266620e(z14);
            }
        }
    }

    public int[] getConstraintSetIds() {
        C3703a c3703a = this.f20467d;
        if (c3703a == null) {
            return null;
        }
        return c3703a.m15916l();
    }

    public int getCurrentState() {
        return this.f20472i;
    }

    public ArrayList<C3703a.b> getDefinedTransitions() {
        C3703a c3703a = this.f20467d;
        if (c3703a == null) {
            return null;
        }
        return c3703a.m15917m();
    }

    public C84669b getDesignTool() {
        if (this.f20432C == null) {
            this.f20432C = new C84669b(this);
        }
        return this.f20432C;
    }

    public int getEndState() {
        return this.f20473j;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f20481r;
    }

    public C3703a getScene() {
        return this.f20467d;
    }

    public int getStartState() {
        return this.f20471h;
    }

    public float getTargetPosition() {
        return this.f20483t;
    }

    public Bundle getTransitionState() {
        if (this.f20437E0 == null) {
            this.f20437E0 = new C3700h();
        }
        this.f20437E0.m15873c();
        return this.f20437E0.m15872b();
    }

    public long getTransitionTimeMs() {
        if (this.f20467d != null) {
            this.f20479p = r0.m15918n() / 1000.0f;
        }
        return (long) (this.f20479p * 1000.0f);
    }

    public float getVelocity() {
        return this.f20470g;
    }

    /* renamed from: h */
    public void m15834h(boolean z14) {
        boolean z15;
        int i14;
        float interpolation;
        boolean z16;
        if (this.f20482s == -1) {
            this.f20482s = getNanoTime();
        }
        float f14 = this.f20481r;
        if (f14 > 0.0f && f14 < 1.0f) {
            this.f20472i = -1;
        }
        boolean z17 = false;
        if (this.f20452M || (this.f20486v && (z14 || this.f20483t != f14))) {
            float fSignum = Math.signum(this.f20483t - f14);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f20468e;
            float f15 = !(interpolator instanceof AbstractInterpolatorC84681n) ? (((nanoTime - this.f20482s) * fSignum) * 1.0E-9f) / this.f20479p : 0.0f;
            float f16 = this.f20481r + f15;
            if (this.f20484u) {
                f16 = this.f20483t;
            }
            if ((fSignum <= 0.0f || f16 < this.f20483t) && (fSignum > 0.0f || f16 > this.f20483t)) {
                z15 = false;
            } else {
                f16 = this.f20483t;
                this.f20486v = false;
                z15 = true;
            }
            this.f20481r = f16;
            this.f20480q = f16;
            this.f20482s = nanoTime;
            if (interpolator == null || z15) {
                this.f20470g = f15;
            } else {
                if (this.f20430B) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f20478o) * 1.0E-9f);
                    Interpolator interpolator2 = this.f20468e;
                    if (interpolator2 == null) {
                        throw null;
                    }
                    this.f20481r = interpolation;
                    this.f20482s = nanoTime;
                    if (interpolator2 instanceof AbstractInterpolatorC84681n) {
                        float fM266637a = ((AbstractInterpolatorC84681n) interpolator2).m266637a();
                        this.f20470g = fM266637a;
                        Math.abs(fM266637a);
                        if (fM266637a > 0.0f && interpolation >= 1.0f) {
                            this.f20481r = 1.0f;
                            this.f20486v = false;
                            interpolation = 1.0f;
                        }
                        if (fM266637a < 0.0f && interpolation <= 0.0f) {
                            this.f20481r = 0.0f;
                            this.f20486v = false;
                            f16 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f16);
                    Interpolator interpolator3 = this.f20468e;
                    if (interpolator3 instanceof AbstractInterpolatorC84681n) {
                        this.f20470g = ((AbstractInterpolatorC84681n) interpolator3).m266637a();
                    } else {
                        this.f20470g = ((interpolator3.getInterpolation(f16 + f15) - interpolation) * fSignum) / f15;
                    }
                }
                f16 = interpolation;
            }
            if (Math.abs(this.f20470g) > 1.0E-5f) {
                setState(EnumC3702j.MOVING);
            }
            if ((fSignum > 0.0f && f16 >= this.f20483t) || (fSignum <= 0.0f && f16 <= this.f20483t)) {
                f16 = this.f20483t;
                this.f20486v = false;
            }
            if (f16 >= 1.0f || f16 <= 0.0f) {
                this.f20486v = false;
                setState(EnumC3702j.FINISHED);
            }
            int childCount = getChildCount();
            this.f20452M = false;
            long nanoTime2 = getNanoTime();
            this.f20431B0 = f16;
            Interpolator interpolator4 = this.f20469f;
            float interpolation2 = interpolator4 == null ? f16 : interpolator4.getInterpolation(f16);
            Interpolator interpolator5 = this.f20469f;
            if (interpolator5 != null) {
                float interpolation3 = interpolator5.getInterpolation((fSignum / this.f20479p) + f16);
                this.f20470g = interpolation3;
                this.f20470g = interpolation3 - this.f20469f.getInterpolation(f16);
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                C84680m c84680m = this.f20477n.get(childAt);
                if (c84680m != null) {
                    this.f20452M |= c84680m.m266632q(childAt, interpolation2, nanoTime2, this.f20433C0);
                }
            }
            boolean z18 = (fSignum > 0.0f && f16 >= this.f20483t) || (fSignum <= 0.0f && f16 <= this.f20483t);
            if (!this.f20452M && !this.f20486v && z18) {
                setState(EnumC3702j.FINISHED);
            }
            if (this.f20485u0) {
                requestLayout();
            }
            this.f20452M = (!z18) | this.f20452M;
            if (f16 <= 0.0f && (i14 = this.f20471h) != -1 && this.f20472i != i14) {
                this.f20472i = i14;
                this.f20467d.m15914j(i14).m16084g(this);
                setState(EnumC3702j.FINISHED);
                z17 = true;
            }
            if (f16 >= 1.0d) {
                int i16 = this.f20472i;
                int i17 = this.f20473j;
                if (i16 != i17) {
                    this.f20472i = i17;
                    this.f20467d.m15914j(i17).m16084g(this);
                    setState(EnumC3702j.FINISHED);
                    z17 = true;
                }
            }
            if (this.f20452M || this.f20486v) {
                invalidate();
            } else if ((fSignum > 0.0f && f16 == 1.0f) || (fSignum < 0.0f && f16 == 0.0f)) {
                setState(EnumC3702j.FINISHED);
            }
            if (!this.f20452M && !this.f20486v && ((fSignum > 0.0f && f16 == 1.0f) || (fSignum < 0.0f && f16 == 0.0f))) {
                m15846t();
            }
        }
        float f17 = this.f20481r;
        if (f17 < 1.0f) {
            if (f17 <= 0.0f) {
                int i18 = this.f20472i;
                int i19 = this.f20471h;
                z16 = i18 == i19 ? z17 : true;
                this.f20472i = i19;
            }
            this.f20451L0 |= z17;
            if (z17 && !this.f20435D0) {
                requestLayout();
            }
            this.f20480q = this.f20481r;
        }
        int i24 = this.f20472i;
        int i25 = this.f20473j;
        z16 = i24 == i25 ? z17 : true;
        this.f20472i = i25;
        z17 = z16;
        this.f20451L0 |= z17;
        if (z17) {
            requestLayout();
        }
        this.f20480q = this.f20481r;
    }

    /* renamed from: i */
    public final void m15835i() {
        boolean z14;
        float fSignum = Math.signum(this.f20483t - this.f20481r);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f20468e;
        float interpolation = this.f20481r + (!(interpolator instanceof C81460b) ? (((nanoTime - this.f20482s) * fSignum) * 1.0E-9f) / this.f20479p : 0.0f);
        if (this.f20484u) {
            interpolation = this.f20483t;
        }
        if ((fSignum <= 0.0f || interpolation < this.f20483t) && (fSignum > 0.0f || interpolation > this.f20483t)) {
            z14 = false;
        } else {
            interpolation = this.f20483t;
            z14 = true;
        }
        if (interpolator != null && !z14) {
            interpolation = this.f20430B ? interpolator.getInterpolation((nanoTime - this.f20478o) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f20483t) || (fSignum <= 0.0f && interpolation <= this.f20483t)) {
            interpolation = this.f20483t;
        }
        this.f20431B0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f20469f;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f14 = interpolation;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C84680m c84680m = this.f20477n.get(childAt);
            if (c84680m != null) {
                c84680m.m266632q(childAt, f14, nanoTime2, this.f20433C0);
            }
        }
        if (this.f20485u0) {
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    /* renamed from: j */
    public final void m15836j() {
        CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList;
        if ((this.f20488w == null && ((copyOnWriteArrayList = this.f20460Q) == null || copyOnWriteArrayList.isEmpty())) || this.f20465V == this.f20480q) {
            return;
        }
        if (this.f20464U != -1) {
            InterfaceC3701i interfaceC3701i = this.f20488w;
            if (interfaceC3701i != null) {
                interfaceC3701i.mo15811c(this, this.f20471h, this.f20473j);
            }
            CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList2 = this.f20460Q;
            if (copyOnWriteArrayList2 != null) {
                Iterator<InterfaceC3701i> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().mo15811c(this, this.f20471h, this.f20473j);
                }
            }
            this.f20466W = true;
        }
        this.f20464U = -1;
        float f14 = this.f20480q;
        this.f20465V = f14;
        InterfaceC3701i interfaceC3701i2 = this.f20488w;
        if (interfaceC3701i2 != null) {
            interfaceC3701i2.mo15809a(this, this.f20471h, this.f20473j, f14);
        }
        CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList3 = this.f20460Q;
        if (copyOnWriteArrayList3 != null) {
            Iterator<InterfaceC3701i> it4 = copyOnWriteArrayList3.iterator();
            while (it4.hasNext()) {
                it4.next().mo15809a(this, this.f20471h, this.f20473j, this.f20480q);
            }
        }
        this.f20466W = true;
    }

    /* renamed from: k */
    public void m15837k() {
        int iIntValue;
        CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList;
        if ((this.f20488w != null || ((copyOnWriteArrayList = this.f20460Q) != null && !copyOnWriteArrayList.isEmpty())) && this.f20464U == -1) {
            this.f20464U = this.f20472i;
            if (this.f20459P0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.f20459P0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i14 = this.f20472i;
            if (iIntValue != i14 && i14 != -1) {
                this.f20459P0.add(Integer.valueOf(i14));
            }
        }
        m15847u();
        Runnable runnable = this.f20439F0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f20441G0;
        if (iArr == null || this.f20443H0 <= 0) {
            return;
        }
        m15825C(iArr[0]);
        int[] iArr2 = this.f20441G0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f20443H0--;
    }

    /* renamed from: l */
    public void m15838l(int i14, boolean z14, float f14) {
        InterfaceC3701i interfaceC3701i = this.f20488w;
        if (interfaceC3701i != null) {
            interfaceC3701i.mo15812d(this, i14, z14, f14);
        }
        CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList = this.f20460Q;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC3701i> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().mo15812d(this, i14, z14, f14);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i14) {
        C3703a.b bVar;
        if (i14 == 0) {
            this.f20467d = null;
            return;
        }
        try {
            C3703a c3703a = new C3703a(getContext(), this, i14);
            this.f20467d = c3703a;
            if (this.f20472i == -1) {
                this.f20472i = c3703a.m15887B();
                this.f20471h = this.f20467d.m15887B();
                this.f20473j = this.f20467d.m15919o();
            }
            if (!isAttachedToWindow()) {
                this.f20467d = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.f20445I0 = display == null ? 0 : display.getRotation();
                C3703a c3703a2 = this.f20467d;
                if (c3703a2 != null) {
                    C3714c c3714cM15914j = c3703a2.m15914j(this.f20472i);
                    this.f20467d.m15901P(this);
                    ArrayList<MotionHelper> arrayList = this.f20458P;
                    if (arrayList != null) {
                        Iterator<MotionHelper> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().m15816x(this);
                        }
                    }
                    if (c3714cM15914j != null) {
                        c3714cM15914j.m16086i(this);
                    }
                    this.f20471h = this.f20472i;
                }
                m15846t();
                C3700h c3700h = this.f20437E0;
                if (c3700h != null) {
                    if (this.f20447J0) {
                        post(new RunnableC3693a());
                        return;
                    } else {
                        c3700h.m15871a();
                        return;
                    }
                }
                C3703a c3703a3 = this.f20467d;
                if (c3703a3 == null || (bVar = c3703a3.f20539c) == null || bVar.m15957v() != 4) {
                    return;
                }
                m15852z();
                setState(EnumC3702j.SETUP);
                setState(EnumC3702j.MOVING);
            } catch (Exception e14) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e14);
            }
        } catch (Exception e15) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e15);
        }
    }

    /* renamed from: m */
    public void m15839m(int i14, float f14, float f15, float f16, float[] fArr) throws Resources.NotFoundException {
        String resourceName;
        HashMap<View, C84680m> map = this.f20477n;
        View viewById = getViewById(i14);
        C84680m c84680m = map.get(viewById);
        if (c84680m != null) {
            c84680m.m266626k(f14, f15, f16, fArr);
            float y14 = viewById.getY();
            this.f20490x = f14;
            this.f20492y = y14;
            return;
        }
        if (viewById == null) {
            resourceName = "" + i14;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(i14);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    /* renamed from: n */
    public C3714c m15840n(int i14) {
        C3703a c3703a = this.f20467d;
        if (c3703a == null) {
            return null;
        }
        return c3703a.m15914j(i14);
    }

    /* renamed from: o */
    public C84680m m15841o(int i14) {
        return this.f20477n.get(findViewById(i14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C3703a.b bVar;
        int i14;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f20445I0 = display.getRotation();
        }
        C3703a c3703a = this.f20467d;
        if (c3703a != null && (i14 = this.f20472i) != -1) {
            C3714c c3714cM15914j = c3703a.m15914j(i14);
            this.f20467d.m15901P(this);
            ArrayList<MotionHelper> arrayList = this.f20458P;
            if (arrayList != null) {
                Iterator<MotionHelper> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().m15816x(this);
                }
            }
            if (c3714cM15914j != null) {
                c3714cM15914j.m16086i(this);
            }
            this.f20471h = this.f20472i;
        }
        m15846t();
        C3700h c3700h = this.f20437E0;
        if (c3700h != null) {
            if (this.f20447J0) {
                post(new RunnableC3695c());
                return;
            } else {
                c3700h.m15871a();
                return;
            }
        }
        C3703a c3703a2 = this.f20467d;
        if (c3703a2 == null || (bVar = c3703a2.f20539c) == null || bVar.m15957v() != 4) {
            return;
        }
        m15852z();
        setState(EnumC3702j.SETUP);
        setState(EnumC3702j.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C3704b c3704bM15961z;
        int iM15981q;
        RectF rectFM15980p;
        C3703a c3703a = this.f20467d;
        if (c3703a != null && this.f20476m) {
            C3706d c3706d = c3703a.f20555s;
            if (c3706d != null) {
                c3706d.m16016g(motionEvent);
            }
            C3703a.b bVar = this.f20467d.f20539c;
            if (bVar != null && bVar.m15948A() && (c3704bM15961z = bVar.m15961z()) != null && ((motionEvent.getAction() != 0 || (rectFM15980p = c3704bM15961z.m15980p(this, new RectF())) == null || rectFM15980p.contains(motionEvent.getX(), motionEvent.getY())) && (iM15981q = c3704bM15961z.m15981q()) != -1)) {
                View view = this.f20455N0;
                if (view == null || view.getId() != iM15981q) {
                    this.f20455N0 = findViewById(iM15981q);
                }
                if (this.f20455N0 != null) {
                    this.f20453M0.set(r0.getLeft(), this.f20455N0.getTop(), this.f20455N0.getRight(), this.f20455N0.getBottom());
                    if (this.f20453M0.contains(motionEvent.getX(), motionEvent.getY()) && !m15843q(this.f20455N0.getLeft(), this.f20455N0.getTop(), this.f20455N0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        this.f20435D0 = true;
        try {
            if (this.f20467d == null) {
                super.onLayout(z14, i14, i15, i16, i17);
                this.f20435D0 = false;
                return;
            }
            int i18 = i16 - i14;
            int i19 = i17 - i15;
            if (this.f20438F != i18 || this.f20440G != i19) {
                m15848v();
                m15834h(true);
            }
            this.f20438F = i18;
            this.f20440G = i19;
            this.f20434D = i18;
            this.f20436E = i19;
            this.f20435D0 = false;
        } catch (Throwable th4) {
            this.f20435D0 = false;
            throw th4;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        if (this.f20467d == null) {
            super.onMeasure(i14, i15);
            return;
        }
        boolean z14 = (this.f20474k == i14 && this.f20475l == i15) ? false : true;
        if (this.f20451L0) {
            this.f20451L0 = false;
            m15846t();
            m15847u();
            z14 = true;
        }
        boolean z15 = this.mDirtyHierarchy ? true : z14;
        this.f20474k = i14;
        this.f20475l = i15;
        int iM15887B = this.f20467d.m15887B();
        int iM15919o = this.f20467d.m15919o();
        if (!z15) {
            throw null;
        }
        if (this.f20471h != -1) {
            super.onMeasure(i14, i15);
            this.f20467d.m15914j(iM15887B);
            this.f20467d.m15914j(iM15919o);
            throw null;
        }
        if (z15) {
            super.onMeasure(i14, i15);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iM241991Y = this.mLayoutWidget.m241991Y() + getPaddingLeft() + getPaddingRight();
        int iM242053x = this.mLayoutWidget.m242053x() + paddingTop;
        int i16 = this.f20495z0;
        if (i16 == Integer.MIN_VALUE || i16 == 0) {
            iM241991Y = (int) (this.f20487v0 + (this.f20431B0 * (this.f20491x0 - r7)));
            requestLayout();
        }
        int i17 = this.f20429A0;
        if (i17 == Integer.MIN_VALUE || i17 == 0) {
            iM242053x = (int) (this.f20489w0 + (this.f20431B0 * (this.f20493y0 - r7)));
            requestLayout();
        }
        setMeasuredDimension(iM241991Y, iM242053x);
        m15835i();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f14, float f15, boolean z14) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f14, float f15) {
        return false;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedPreScroll(@NonNull View view, int i14, int i15, @NonNull int[] iArr, int i16) {
        C3703a.b bVar;
        C3704b c3704bM15961z;
        int iM15981q;
        C3703a c3703a = this.f20467d;
        if (c3703a == null || (bVar = c3703a.f20539c) == null || !bVar.m15948A()) {
            return;
        }
        int i17 = -1;
        if (!bVar.m15948A() || (c3704bM15961z = bVar.m15961z()) == null || (iM15981q = c3704bM15961z.m15981q()) == -1 || view.getId() == iM15981q) {
            if (c3703a.m15924t()) {
                C3704b c3704bM15961z2 = bVar.m15961z();
                if (c3704bM15961z2 != null && (c3704bM15961z2.m15969e() & 4) != 0) {
                    i17 = i15;
                }
                float f14 = this.f20480q;
                if ((f14 == 1.0f || f14 == 0.0f) && view.canScrollVertically(i17)) {
                    return;
                }
            }
            if (bVar.m15961z() != null && (bVar.m15961z().m15969e() & 1) != 0) {
                float fM15925u = c3703a.m15925u(i14, i15);
                float f15 = this.f20481r;
                if ((f15 <= 0.0f && fM15925u < 0.0f) || (f15 >= 1.0f && fM15925u > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new RunnableC3694b(this, view));
                    return;
                }
            }
            float f16 = this.f20480q;
            long nanoTime = getNanoTime();
            float f17 = i14;
            this.f20444I = f17;
            float f18 = i15;
            this.f20446J = f18;
            this.f20450L = (float) ((nanoTime - this.f20448K) * 1.0E-9d);
            this.f20448K = nanoTime;
            c3703a.m15897L(f17, f18);
            if (f16 != this.f20480q) {
                iArr[0] = i14;
                iArr[1] = i15;
            }
            m15834h(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f20442H = true;
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScroll(@NonNull View view, int i14, int i15, int i16, int i17, int i18) {
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i14, int i15) {
        this.f20448K = getNanoTime();
        this.f20450L = 0.0f;
        this.f20444I = 0.0f;
        this.f20446J = 0.0f;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i14) {
        C3703a c3703a = this.f20467d;
        if (c3703a != null) {
            c3703a.m15904S(isRtl());
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i14, int i15) {
        C3703a.b bVar;
        C3703a c3703a = this.f20467d;
        return (c3703a == null || (bVar = c3703a.f20539c) == null || bVar.m15961z() == null || (this.f20467d.f20539c.m15961z().m15969e() & 2) != 0) ? false : true;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onStopNestedScroll(@NonNull View view, int i14) {
        C3703a c3703a = this.f20467d;
        if (c3703a != null) {
            float f14 = this.f20450L;
            if (f14 == 0.0f) {
                return;
            }
            c3703a.m15898M(this.f20444I / f14, this.f20446J / f14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C3703a c3703a = this.f20467d;
        if (c3703a == null || !this.f20476m || !c3703a.m15908X()) {
            return super.onTouchEvent(motionEvent);
        }
        C3703a.b bVar = this.f20467d.f20539c;
        if (bVar != null && !bVar.m15948A()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f20467d.m15899N(motionEvent, getCurrentState(), this);
        if (this.f20467d.f20539c.m15949B(4)) {
            return this.f20467d.f20539c.m15961z().m15982r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f20460Q == null) {
                this.f20460Q = new CopyOnWriteArrayList<>();
            }
            this.f20460Q.add(motionHelper);
            if (motionHelper.m15815w()) {
                if (this.f20454N == null) {
                    this.f20454N = new ArrayList<>();
                }
                this.f20454N.add(motionHelper);
            }
            if (motionHelper.m15814v()) {
                if (this.f20456O == null) {
                    this.f20456O = new ArrayList<>();
                }
                this.f20456O.add(motionHelper);
            }
            if (motionHelper.m15813u()) {
                if (this.f20458P == null) {
                    this.f20458P = new ArrayList<>();
                }
                this.f20458P.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f20454N;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f20456O;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* renamed from: p */
    public C3703a.b m15842p(int i14) {
        return this.f20467d.m15888C(i14);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i14) {
        this.mConstraintLayoutSpec = null;
    }

    /* renamed from: q */
    public final boolean m15843q(float f14, float f15, View view, MotionEvent motionEvent) {
        boolean z14;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (m15843q((r3.getLeft() + f14) - view.getScrollX(), (r3.getTop() + f15) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
        } else {
            z14 = false;
        }
        if (!z14) {
            this.f20453M0.set(f14, f15, (view.getRight() + f14) - view.getLeft(), (view.getBottom() + f15) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f20453M0.contains(motionEvent.getX(), motionEvent.getY())) && m15832f(view, motionEvent, -f14, -f15)) {
                return true;
            }
        }
        return z14;
    }

    /* renamed from: r */
    public boolean m15844r() {
        return this.f20476m;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        C3703a c3703a;
        C3703a.b bVar;
        if (!this.f20485u0 && this.f20472i == -1 && (c3703a = this.f20467d) != null && (bVar = c3703a.f20539c) != null) {
            int iM15959x = bVar.m15959x();
            if (iM15959x == 0) {
                return;
            }
            if (iM15959x == 2) {
                int childCount = getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    this.f20477n.get(getChildAt(i14)).m266633r();
                }
                return;
            }
        }
        super.requestLayout();
    }

    /* renamed from: s */
    public InterfaceC3698f m15845s() {
        return C3699g.m15870f();
    }

    public void setDebugMode(int i14) {
        this.f20494z = i14;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z14) {
        this.f20447J0 = z14;
    }

    public void setInteractionEnabled(boolean z14) {
        this.f20476m = z14;
    }

    public void setInterpolatedProgress(float f14) {
        if (this.f20467d != null) {
            setState(EnumC3702j.MOVING);
            Interpolator interpolatorM15921q = this.f20467d.m15921q();
            if (interpolatorM15921q != null) {
                setProgress(interpolatorM15921q.getInterpolation(f14));
                return;
            }
        }
        setProgress(f14);
    }

    public void setOnHide(float f14) {
        ArrayList<MotionHelper> arrayList = this.f20456O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f20456O.get(i14).setProgress(f14);
            }
        }
    }

    public void setOnShow(float f14) {
        ArrayList<MotionHelper> arrayList = this.f20454N;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f20454N.get(i14).setProgress(f14);
            }
        }
    }

    public void setProgress(float f14) {
        if (f14 < 0.0f || f14 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f20437E0 == null) {
                this.f20437E0 = new C3700h();
            }
            this.f20437E0.m15875e(f14);
            return;
        }
        if (f14 <= 0.0f) {
            if (this.f20481r == 1.0f && this.f20472i == this.f20473j) {
                setState(EnumC3702j.MOVING);
            }
            this.f20472i = this.f20471h;
            if (this.f20481r == 0.0f) {
                setState(EnumC3702j.FINISHED);
            }
        } else if (f14 >= 1.0f) {
            if (this.f20481r == 0.0f && this.f20472i == this.f20471h) {
                setState(EnumC3702j.MOVING);
            }
            this.f20472i = this.f20473j;
            if (this.f20481r == 1.0f) {
                setState(EnumC3702j.FINISHED);
            }
        } else {
            this.f20472i = -1;
            setState(EnumC3702j.MOVING);
        }
        if (this.f20467d == null) {
            return;
        }
        this.f20484u = true;
        this.f20483t = f14;
        this.f20480q = f14;
        this.f20482s = -1L;
        this.f20478o = -1L;
        this.f20468e = null;
        this.f20486v = true;
        invalidate();
    }

    public void setScene(C3703a c3703a) {
        this.f20467d = c3703a;
        c3703a.m15904S(isRtl());
        m15848v();
    }

    public void setStartState(int i14) {
        if (isAttachedToWindow()) {
            this.f20472i = i14;
            return;
        }
        if (this.f20437E0 == null) {
            this.f20437E0 = new C3700h();
        }
        this.f20437E0.m15876f(i14);
        this.f20437E0.m15874d(i14);
    }

    public void setState(EnumC3702j enumC3702j) {
        EnumC3702j enumC3702j2 = EnumC3702j.FINISHED;
        if (enumC3702j == enumC3702j2 && this.f20472i == -1) {
            return;
        }
        EnumC3702j enumC3702j3 = this.f20449K0;
        this.f20449K0 = enumC3702j;
        EnumC3702j enumC3702j4 = EnumC3702j.MOVING;
        if (enumC3702j3 == enumC3702j4 && enumC3702j == enumC3702j4) {
            m15836j();
        }
        int i14 = C3696d.f20499a[enumC3702j3.ordinal()];
        if (i14 != 1 && i14 != 2) {
            if (i14 == 3 && enumC3702j == enumC3702j2) {
                m15837k();
                return;
            }
            return;
        }
        if (enumC3702j == enumC3702j4) {
            m15836j();
        }
        if (enumC3702j == enumC3702j2) {
            m15837k();
        }
    }

    public void setTransition(int i14) {
        if (this.f20467d != null) {
            C3703a.b bVarM15842p = m15842p(i14);
            this.f20471h = bVarM15842p.m15960y();
            this.f20473j = bVarM15842p.m15958w();
            if (isAttachedToWindow()) {
                this.f20467d.m15906U(bVarM15842p);
                this.f20467d.m15914j(this.f20471h);
                this.f20467d.m15914j(this.f20473j);
                throw null;
            }
            if (this.f20437E0 == null) {
                this.f20437E0 = new C3700h();
            }
            this.f20437E0.m15876f(this.f20471h);
            this.f20437E0.m15874d(this.f20473j);
        }
    }

    public void setTransitionDuration(int i14) {
        C3703a c3703a = this.f20467d;
        if (c3703a == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            c3703a.m15903R(i14);
        }
    }

    public void setTransitionListener(InterfaceC3701i interfaceC3701i) {
        this.f20488w = interfaceC3701i;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f20437E0 == null) {
            this.f20437E0 = new C3700h();
        }
        this.f20437E0.m15877g(bundle);
        if (isAttachedToWindow()) {
            this.f20437E0.m15871a();
        }
    }

    /* renamed from: t */
    public void m15846t() {
        C3703a c3703a = this.f20467d;
        if (c3703a == null) {
            return;
        }
        if (c3703a.m15911g(this, this.f20472i)) {
            requestLayout();
            return;
        }
        int i14 = this.f20472i;
        if (i14 != -1) {
            this.f20467d.m15910f(this, i14);
        }
        if (this.f20467d.m15908X()) {
            this.f20467d.m15907V();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C84668a.m266464b(context, this.f20471h) + "->" + C84668a.m266464b(context, this.f20473j) + " (pos:" + this.f20481r + " Dpos/Dt:" + this.f20470g;
    }

    /* renamed from: u */
    public final void m15847u() {
        CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList;
        if (this.f20488w == null && ((copyOnWriteArrayList = this.f20460Q) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f20466W = false;
        Iterator<Integer> it = this.f20459P0.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            InterfaceC3701i interfaceC3701i = this.f20488w;
            if (interfaceC3701i != null) {
                interfaceC3701i.mo15810b(this, next.intValue());
            }
            CopyOnWriteArrayList<InterfaceC3701i> copyOnWriteArrayList2 = this.f20460Q;
            if (copyOnWriteArrayList2 != null) {
                Iterator<InterfaceC3701i> it4 = copyOnWriteArrayList2.iterator();
                while (it4.hasNext()) {
                    it4.next().mo15810b(this, next.intValue());
                }
            }
        }
        this.f20459P0.clear();
    }

    /* renamed from: v */
    public void m15848v() {
        throw null;
    }

    /* renamed from: w */
    public void m15849w(float f14, float f15) {
        if (!isAttachedToWindow()) {
            if (this.f20437E0 == null) {
                this.f20437E0 = new C3700h();
            }
            this.f20437E0.m15875e(f14);
            this.f20437E0.m15878h(f15);
            return;
        }
        setProgress(f14);
        setState(EnumC3702j.MOVING);
        this.f20470g = f15;
        if (f15 != 0.0f) {
            m15831e(f15 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f14 == 0.0f || f14 == 1.0f) {
                return;
            }
            m15831e(f14 > 0.5f ? 1.0f : 0.0f);
        }
    }

    /* renamed from: x */
    public void m15850x(int i14, int i15) {
        if (!isAttachedToWindow()) {
            if (this.f20437E0 == null) {
                this.f20437E0 = new C3700h();
            }
            this.f20437E0.m15876f(i14);
            this.f20437E0.m15874d(i15);
            return;
        }
        C3703a c3703a = this.f20467d;
        if (c3703a == null) {
            return;
        }
        this.f20471h = i14;
        this.f20473j = i15;
        c3703a.m15905T(i14, i15);
        this.f20467d.m15914j(i14);
        this.f20467d.m15914j(i15);
        throw null;
    }

    /* renamed from: y */
    public void m15851y(int i14, float f14, float f15) {
        if (this.f20467d == null || this.f20481r == f14) {
            return;
        }
        this.f20430B = true;
        this.f20478o = getNanoTime();
        this.f20479p = this.f20467d.m15918n() / 1000.0f;
        this.f20483t = f14;
        this.f20486v = true;
        if (i14 != 0 && i14 != 1 && i14 != 2) {
            if (i14 == 4) {
                this.f20467d.m15922r();
                throw null;
            }
            if (i14 == 5) {
                if (m15819I(f15, this.f20481r, this.f20467d.m15922r())) {
                    this.f20467d.m15922r();
                    throw null;
                }
                this.f20467d.m15922r();
                this.f20467d.m15923s();
                throw null;
            }
            if (i14 != 6 && i14 != 7) {
                this.f20484u = false;
                this.f20478o = getNanoTime();
                invalidate();
                return;
            }
        }
        if (this.f20467d.m15913i() == 0) {
            this.f20467d.m15922r();
            this.f20467d.m15923s();
            throw null;
        }
        this.f20467d.m15929y();
        this.f20467d.m15930z();
        this.f20467d.m15928x();
        this.f20467d.m15886A();
        this.f20467d.m15927w();
        throw null;
    }

    /* renamed from: z */
    public void m15852z() {
        m15831e(1.0f);
        this.f20439F0 = null;
    }

    @Override // p423m3.InterfaceC46042h0
    public void onNestedScroll(@NonNull View view, int i14, int i15, int i16, int i17, int i18, int[] iArr) {
        if (this.f20442H || i14 != 0 || i15 != 0) {
            iArr[0] = iArr[0] + i16;
            iArr[1] = iArr[1] + i17;
        }
        this.f20442H = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i14, int i15, int i16) {
        setState(EnumC3702j.SETUP);
        this.f20472i = i14;
        this.f20471h = -1;
        this.f20473j = -1;
        C3713b c3713b = this.mConstraintLayoutSpec;
        if (c3713b != null) {
            c3713b.m16056d(i14, i15, i16);
            return;
        }
        C3703a c3703a = this.f20467d;
        if (c3703a != null) {
            c3703a.m15914j(i14).m16086i(this);
        }
    }

    public void setTransition(C3703a.b bVar) {
        this.f20467d.m15906U(bVar);
        setState(EnumC3702j.SETUP);
        if (this.f20472i == this.f20467d.m15919o()) {
            this.f20481r = 1.0f;
            this.f20480q = 1.0f;
            this.f20483t = 1.0f;
        } else {
            this.f20481r = 0.0f;
            this.f20480q = 0.0f;
            this.f20483t = 0.0f;
        }
        this.f20482s = bVar.m15949B(1) ? -1L : getNanoTime();
        int iM15887B = this.f20467d.m15887B();
        int iM15919o = this.f20467d.m15919o();
        if (iM15887B == this.f20471h && iM15919o == this.f20473j) {
            return;
        }
        this.f20471h = iM15887B;
        this.f20473j = iM15919o;
        this.f20467d.m15905T(iM15887B, iM15919o);
        this.f20467d.m15914j(this.f20471h);
        this.f20467d.m15914j(this.f20473j);
        throw null;
    }
}
