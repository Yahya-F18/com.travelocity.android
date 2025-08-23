package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import p397l3.C42826i;
import p631u4.C74757b;

/* loaded from: classes12.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: j */
    public static final Interpolator f26304j = new LinearInterpolator();

    /* renamed from: k */
    public static final Interpolator f26305k = new C74757b();

    /* renamed from: l */
    public static final int[] f26306l = {DefaultPolylineConfiguration.color};

    /* renamed from: d */
    public final C4775c f26307d;

    /* renamed from: e */
    public float f26308e;

    /* renamed from: f */
    public Resources f26309f;

    /* renamed from: g */
    public Animator f26310g;

    /* renamed from: h */
    public float f26311h;

    /* renamed from: i */
    public boolean f26312i;

    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$a */
    public class C4773a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public final /* synthetic */ C4775c f26313d;

        public C4773a(C4775c c4775c) {
            this.f26313d = c4775c;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressDrawable.this.m22863n(fFloatValue, this.f26313d);
            CircularProgressDrawable.this.m22851b(fFloatValue, this.f26313d, false);
            CircularProgressDrawable.this.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$c */
    public static class C4775c {

        /* renamed from: a */
        public final RectF f26317a = new RectF();

        /* renamed from: b */
        public final Paint f26318b;

        /* renamed from: c */
        public final Paint f26319c;

        /* renamed from: d */
        public final Paint f26320d;

        /* renamed from: e */
        public float f26321e;

        /* renamed from: f */
        public float f26322f;

        /* renamed from: g */
        public float f26323g;

        /* renamed from: h */
        public float f26324h;

        /* renamed from: i */
        public int[] f26325i;

        /* renamed from: j */
        public int f26326j;

        /* renamed from: k */
        public float f26327k;

        /* renamed from: l */
        public float f26328l;

        /* renamed from: m */
        public float f26329m;

        /* renamed from: n */
        public boolean f26330n;

        /* renamed from: o */
        public Path f26331o;

        /* renamed from: p */
        public float f26332p;

        /* renamed from: q */
        public float f26333q;

        /* renamed from: r */
        public int f26334r;

        /* renamed from: s */
        public int f26335s;

        /* renamed from: t */
        public int f26336t;

        /* renamed from: u */
        public int f26337u;

        public C4775c() {
            Paint paint = new Paint();
            this.f26318b = paint;
            Paint paint2 = new Paint();
            this.f26319c = paint2;
            Paint paint3 = new Paint();
            this.f26320d = paint3;
            this.f26321e = 0.0f;
            this.f26322f = 0.0f;
            this.f26323g = 0.0f;
            this.f26324h = 5.0f;
            this.f26332p = 1.0f;
            this.f26336t = SuggestionResultType.REGION;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: A */
        public void m22864A() {
            this.f26327k = this.f26321e;
            this.f26328l = this.f26322f;
            this.f26329m = this.f26323g;
        }

        /* renamed from: a */
        public void m22865a(Canvas canvas, Rect rect) {
            RectF rectF = this.f26317a;
            float f14 = this.f26333q;
            float fMin = (this.f26324h / 2.0f) + f14;
            if (f14 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f26334r * this.f26332p) / 2.0f, this.f26324h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f15 = this.f26321e;
            float f16 = this.f26323g;
            float f17 = (f15 + f16) * 360.0f;
            float f18 = ((this.f26322f + f16) * 360.0f) - f17;
            this.f26318b.setColor(this.f26337u);
            this.f26318b.setAlpha(this.f26336t);
            float f19 = this.f26324h / 2.0f;
            rectF.inset(f19, f19);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f26320d);
            float f24 = -f19;
            rectF.inset(f24, f24);
            canvas.drawArc(rectF, f17, f18, false, this.f26318b);
            m22866b(canvas, f17, f18, rectF);
        }

        /* renamed from: b */
        public void m22866b(Canvas canvas, float f14, float f15, RectF rectF) {
            if (this.f26330n) {
                Path path = this.f26331o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f26331o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f16 = (this.f26334r * this.f26332p) / 2.0f;
                this.f26331o.moveTo(0.0f, 0.0f);
                this.f26331o.lineTo(this.f26334r * this.f26332p, 0.0f);
                Path path3 = this.f26331o;
                float f17 = this.f26334r;
                float f18 = this.f26332p;
                path3.lineTo((f17 * f18) / 2.0f, this.f26335s * f18);
                this.f26331o.offset((fMin + rectF.centerX()) - f16, rectF.centerY() + (this.f26324h / 2.0f));
                this.f26331o.close();
                this.f26319c.setColor(this.f26337u);
                this.f26319c.setAlpha(this.f26336t);
                canvas.save();
                canvas.rotate(f14 + f15, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f26331o, this.f26319c);
                canvas.restore();
            }
        }

        /* renamed from: c */
        public int m22867c() {
            return this.f26336t;
        }

        /* renamed from: d */
        public float m22868d() {
            return this.f26322f;
        }

        /* renamed from: e */
        public int m22869e() {
            return this.f26325i[m22870f()];
        }

        /* renamed from: f */
        public int m22870f() {
            return (this.f26326j + 1) % this.f26325i.length;
        }

        /* renamed from: g */
        public float m22871g() {
            return this.f26321e;
        }

        /* renamed from: h */
        public int m22872h() {
            return this.f26325i[this.f26326j];
        }

        /* renamed from: i */
        public float m22873i() {
            return this.f26328l;
        }

        /* renamed from: j */
        public float m22874j() {
            return this.f26329m;
        }

        /* renamed from: k */
        public float m22875k() {
            return this.f26327k;
        }

        /* renamed from: l */
        public void m22876l() {
            m22884t(m22870f());
        }

        /* renamed from: m */
        public void m22877m() {
            this.f26327k = 0.0f;
            this.f26328l = 0.0f;
            this.f26329m = 0.0f;
            m22889y(0.0f);
            m22886v(0.0f);
            m22887w(0.0f);
        }

        /* renamed from: n */
        public void m22878n(int i14) {
            this.f26336t = i14;
        }

        /* renamed from: o */
        public void m22879o(float f14, float f15) {
            this.f26334r = (int) f14;
            this.f26335s = (int) f15;
        }

        /* renamed from: p */
        public void m22880p(float f14) {
            if (f14 != this.f26332p) {
                this.f26332p = f14;
            }
        }

        /* renamed from: q */
        public void m22881q(float f14) {
            this.f26333q = f14;
        }

        /* renamed from: r */
        public void m22882r(int i14) {
            this.f26337u = i14;
        }

        /* renamed from: s */
        public void m22883s(ColorFilter colorFilter) {
            this.f26318b.setColorFilter(colorFilter);
        }

        /* renamed from: t */
        public void m22884t(int i14) {
            this.f26326j = i14;
            this.f26337u = this.f26325i[i14];
        }

        /* renamed from: u */
        public void m22885u(@NonNull int[] iArr) {
            this.f26325i = iArr;
            m22884t(0);
        }

        /* renamed from: v */
        public void m22886v(float f14) {
            this.f26322f = f14;
        }

        /* renamed from: w */
        public void m22887w(float f14) {
            this.f26323g = f14;
        }

        /* renamed from: x */
        public void m22888x(boolean z14) {
            if (this.f26330n != z14) {
                this.f26330n = z14;
            }
        }

        /* renamed from: y */
        public void m22889y(float f14) {
            this.f26321e = f14;
        }

        /* renamed from: z */
        public void m22890z(float f14) {
            this.f26324h = f14;
            this.f26318b.setStrokeWidth(f14);
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        this.f26309f = ((Context) C42826i.m135060g(context)).getResources();
        C4775c c4775c = new C4775c();
        this.f26307d = c4775c;
        c4775c.m22885u(f26306l);
        m22860k(2.5f);
        m22862m();
    }

    /* renamed from: a */
    public final void m22850a(float f14, C4775c c4775c) {
        m22863n(f14, c4775c);
        float fFloor = (float) (Math.floor(c4775c.m22874j() / 0.8f) + 1.0d);
        c4775c.m22889y(c4775c.m22875k() + (((c4775c.m22873i() - 0.01f) - c4775c.m22875k()) * f14));
        c4775c.m22886v(c4775c.m22873i());
        c4775c.m22887w(c4775c.m22874j() + ((fFloor - c4775c.m22874j()) * f14));
    }

    /* renamed from: b */
    public void m22851b(float f14, C4775c c4775c, boolean z14) {
        float interpolation;
        float interpolation2;
        if (this.f26312i) {
            m22850a(f14, c4775c);
            return;
        }
        if (f14 != 1.0f || z14) {
            float fM22874j = c4775c.m22874j();
            if (f14 < 0.5f) {
                interpolation = c4775c.m22875k();
                interpolation2 = (f26305k.getInterpolation(f14 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fM22875k = c4775c.m22875k() + 0.79f;
                interpolation = fM22875k - (((1.0f - f26305k.getInterpolation((f14 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fM22875k;
            }
            float f15 = fM22874j + (0.20999998f * f14);
            float f16 = (f14 + this.f26311h) * 216.0f;
            c4775c.m22889y(interpolation);
            c4775c.m22886v(interpolation2);
            c4775c.m22887w(f15);
            m22857h(f16);
        }
    }

    /* renamed from: c */
    public final int m22852c(float f14, int i14, int i15) {
        return ((((i14 >> 24) & SuggestionResultType.REGION) + ((int) ((((i15 >> 24) & SuggestionResultType.REGION) - r5) * f14))) << 24) | ((((i14 >> 16) & SuggestionResultType.REGION) + ((int) ((((i15 >> 16) & SuggestionResultType.REGION) - r0) * f14))) << 16) | ((((i14 >> 8) & SuggestionResultType.REGION) + ((int) ((((i15 >> 8) & SuggestionResultType.REGION) - r1) * f14))) << 8) | ((i14 & SuggestionResultType.REGION) + ((int) (f14 * ((i15 & SuggestionResultType.REGION) - r7))));
    }

    /* renamed from: d */
    public void m22853d(boolean z14) {
        this.f26307d.m22888x(z14);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f26308e, bounds.exactCenterX(), bounds.exactCenterY());
        this.f26307d.m22865a(canvas, bounds);
        canvas.restore();
    }

    /* renamed from: e */
    public void m22854e(float f14) {
        this.f26307d.m22880p(f14);
        invalidateSelf();
    }

    /* renamed from: f */
    public void m22855f(@NonNull int... iArr) {
        this.f26307d.m22885u(iArr);
        this.f26307d.m22884t(0);
        invalidateSelf();
    }

    /* renamed from: g */
    public void m22856g(float f14) {
        this.f26307d.m22887w(f14);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f26307d.m22867c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public final void m22857h(float f14) {
        this.f26308e = f14;
    }

    /* renamed from: i */
    public final void m22858i(float f14, float f15, float f16, float f17) {
        C4775c c4775c = this.f26307d;
        float f18 = this.f26309f.getDisplayMetrics().density;
        c4775c.m22890z(f15 * f18);
        c4775c.m22881q(f14 * f18);
        c4775c.m22884t(0);
        c4775c.m22879o(f16 * f18, f17 * f18);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f26310g.isRunning();
    }

    /* renamed from: j */
    public void m22859j(float f14, float f15) {
        this.f26307d.m22889y(f14);
        this.f26307d.m22886v(f15);
        invalidateSelf();
    }

    /* renamed from: k */
    public void m22860k(float f14) {
        this.f26307d.m22890z(f14);
        invalidateSelf();
    }

    /* renamed from: l */
    public void m22861l(int i14) {
        if (i14 == 0) {
            m22858i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m22858i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* renamed from: m */
    public final void m22862m() {
        C4775c c4775c = this.f26307d;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C4773a(c4775c));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f26304j);
        valueAnimatorOfFloat.addListener(new C4774b(c4775c));
        this.f26310g = valueAnimatorOfFloat;
    }

    /* renamed from: n */
    public void m22863n(float f14, C4775c c4775c) {
        if (f14 > 0.75f) {
            c4775c.m22882r(m22852c((f14 - 0.75f) / 0.25f, c4775c.m22872h(), c4775c.m22869e()));
        } else {
            c4775c.m22882r(c4775c.m22872h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f26307d.m22878n(i14);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f26307d.m22883s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f26310g.cancel();
        this.f26307d.m22864A();
        if (this.f26307d.m22868d() != this.f26307d.m22871g()) {
            this.f26312i = true;
            this.f26310g.setDuration(666L);
            this.f26310g.start();
        } else {
            this.f26307d.m22884t(0);
            this.f26307d.m22877m();
            this.f26310g.setDuration(1332L);
            this.f26310g.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f26310g.cancel();
        m22857h(0.0f);
        this.f26307d.m22888x(false);
        this.f26307d.m22884t(0);
        this.f26307d.m22877m();
        invalidateSelf();
    }

    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$b */
    public class C4774b implements Animator.AnimatorListener {

        /* renamed from: d */
        public final /* synthetic */ C4775c f26315d;

        public C4774b(C4775c c4775c) {
            this.f26315d = c4775c;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            CircularProgressDrawable.this.m22851b(1.0f, this.f26315d, true);
            this.f26315d.m22864A();
            this.f26315d.m22876l();
            CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
            if (!circularProgressDrawable.f26312i) {
                circularProgressDrawable.f26311h += 1.0f;
                return;
            }
            circularProgressDrawable.f26312i = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f26315d.m22888x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CircularProgressDrawable.this.f26311h = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
