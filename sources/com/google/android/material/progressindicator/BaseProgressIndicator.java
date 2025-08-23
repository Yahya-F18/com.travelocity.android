package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import java.util.Arrays;
import nl3.C55414a;
import p203e8.AbstractC24302b;
import p423m3.C46023c1;
import ul3.AbstractC75962b;
import ul3.C75961a;

/* loaded from: classes10.dex */
public abstract class BaseProgressIndicator<S extends AbstractC75962b> extends ProgressBar {

    /* renamed from: r */
    public static final int f62454r = C18818R.style.Widget_MaterialComponents_ProgressIndicator;

    /* renamed from: d */
    public S f62455d;

    /* renamed from: e */
    public int f62456e;

    /* renamed from: f */
    public boolean f62457f;

    /* renamed from: g */
    public boolean f62458g;

    /* renamed from: h */
    public final int f62459h;

    /* renamed from: i */
    public final int f62460i;

    /* renamed from: j */
    public long f62461j;

    /* renamed from: k */
    public C75961a f62462k;

    /* renamed from: l */
    public boolean f62463l;

    /* renamed from: m */
    public int f62464m;

    /* renamed from: n */
    public final Runnable f62465n;

    /* renamed from: o */
    public final Runnable f62466o;

    /* renamed from: p */
    public final AbstractC24302b f62467p;

    /* renamed from: q */
    public final AbstractC24302b f62468q;

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    public class RunnableC18987a implements Runnable {
        public RunnableC18987a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m51176k();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    public class RunnableC18988b implements Runnable {
        public RunnableC18988b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m51175j();
            BaseProgressIndicator.this.f62461j = -1L;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    public class C18989c extends AbstractC24302b {
        public C18989c() {
        }

        @Override // p203e8.AbstractC24302b
        /* renamed from: b */
        public void mo50424b(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.mo51180o(baseProgressIndicator.f62456e, BaseProgressIndicator.this.f62457f);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    public class C18990d extends AbstractC24302b {
        public C18990d() {
        }

        @Override // p203e8.AbstractC24302b
        /* renamed from: b */
        public void mo50424b(Drawable drawable) {
            super.mo50424b(drawable);
            if (BaseProgressIndicator.this.f62463l) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.f62464m);
        }
    }

    public BaseProgressIndicator(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        super(C8393a.m34298c(context, attributeSet, i14, f62454r), attributeSet, i14);
        this.f62461j = -1L;
        this.f62463l = false;
        this.f62464m = 4;
        this.f62465n = new RunnableC18987a();
        this.f62466o = new RunnableC18988b();
        this.f62467p = new C18989c();
        this.f62468q = new C18990d();
        Context context2 = getContext();
        this.f62455d = (S) mo51174i(context2, attributeSet);
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.BaseProgressIndicator, i14, i15, new int[0]);
        this.f62459h = typedArrayM51108i.getInt(C18818R.styleable.BaseProgressIndicator_showDelay, -1);
        this.f62460i = Math.min(typedArrayM51108i.getInt(C18818R.styleable.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayM51108i.recycle();
        this.f62462k = new C75961a();
        this.f62458g = true;
    }

    private AbstractC18995a<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().m51218v();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().m51194w();
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f62455d.f307829f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f62455d.f307826c;
    }

    public int getShowAnimationBehavior() {
        return this.f62455d.f307828e;
    }

    public int getTrackColor() {
        return this.f62455d.f307827d;
    }

    public int getTrackCornerRadius() {
        return this.f62455d.f307825b;
    }

    public int getTrackThickness() {
        return this.f62455d.f307824a;
    }

    /* renamed from: h */
    public void m51173h(boolean z14) {
        if (this.f62458g) {
            ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).mo51191q(m51182q(), false, z14);
        }
    }

    /* renamed from: i */
    public abstract S mo51174i(@NonNull Context context, @NonNull AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* renamed from: j */
    public final void m51175j() {
        ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).mo51191q(false, false, true);
        if (m51178m()) {
            setVisibility(4);
        }
    }

    /* renamed from: k */
    public final void m51176k() {
        if (this.f62460i > 0) {
            this.f62461j = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: l */
    public boolean m51177l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m51178m() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    /* renamed from: n */
    public final void m51179n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m51217u().mo238009d(this.f62467p);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo51190m(this.f62468q);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo51190m(this.f62468q);
        }
    }

    /* renamed from: o */
    public void mo51180o(int i14, boolean z14) {
        if (!isIndeterminate()) {
            super.setProgress(i14);
            if (getProgressDrawable() == null || z14) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f62456e = i14;
            this.f62457f = z14;
            this.f62463l = true;
            if (!getIndeterminateDrawable().isVisible() || this.f62462k.m238000a(getContext().getContentResolver()) == 0.0f) {
                this.f62467p.mo50424b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m51217u().mo238011f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m51179n();
        if (m51182q()) {
            m51176k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f62466o);
        removeCallbacks(this.f62465n);
        ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).mo51187i();
        m51181p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(@NonNull Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i14, int i15) {
        try {
            AbstractC18995a<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.mo51227e() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i14) : currentDrawingDelegate.mo51227e() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo51226d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i15) : currentDrawingDelegate.mo51226d() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i14) {
        super.onVisibilityChanged(view, i14);
        m51173h(i14 == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i14) {
        super.onWindowVisibilityChanged(i14);
        m51173h(false);
    }

    /* renamed from: p */
    public final void m51181p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo51193s(this.f62468q);
            getIndeterminateDrawable().m51217u().mo238013h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo51193s(this.f62468q);
        }
    }

    /* renamed from: q */
    public boolean m51182q() {
        return C46023c1.m144985R(this) && getWindowVisibility() == 0 && m51177l();
    }

    public void setAnimatorDurationScaleProvider(@NonNull C75961a c75961a) {
        this.f62462k = c75961a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f62482f = c75961a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f62482f = c75961a;
        }
    }

    public void setHideAnimationBehavior(int i14) {
        this.f62455d.f307829f = i14;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z14) {
        try {
            if (z14 == isIndeterminate()) {
                return;
            }
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = (DrawableWithAnimatedVisibilityChange) getCurrentDrawable();
            if (drawableWithAnimatedVisibilityChange != null) {
                drawableWithAnimatedVisibilityChange.mo51187i();
            }
            super.setIndeterminate(z14);
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange2 = (DrawableWithAnimatedVisibilityChange) getCurrentDrawable();
            if (drawableWithAnimatedVisibilityChange2 != null) {
                drawableWithAnimatedVisibilityChange2.mo51191q(m51182q(), false, false);
            }
            if ((drawableWithAnimatedVisibilityChange2 instanceof IndeterminateDrawable) && m51182q()) {
                ((IndeterminateDrawable) drawableWithAnimatedVisibilityChange2).m51217u().mo238012g();
            }
            this.f62463l = false;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof IndeterminateDrawable)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((DrawableWithAnimatedVisibilityChange) drawable).mo51187i();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C55414a.m172599b(getContext(), C18818R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f62455d.f307826c = iArr;
        getIndeterminateDrawable().m51217u().mo238008c();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i14) {
        if (isIndeterminate()) {
            return;
        }
        mo51180o(i14, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof DeterminateDrawable)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            DeterminateDrawable determinateDrawable = (DeterminateDrawable) drawable;
            determinateDrawable.mo51187i();
            super.setProgressDrawable(determinateDrawable);
            determinateDrawable.m51186A(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i14) {
        this.f62455d.f307828e = i14;
        invalidate();
    }

    public void setTrackColor(int i14) {
        S s14 = this.f62455d;
        if (s14.f307827d != i14) {
            s14.f307827d = i14;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i14) {
        S s14 = this.f62455d;
        if (s14.f307825b != i14) {
            s14.f307825b = Math.min(i14, s14.f307824a / 2);
        }
    }

    public void setTrackThickness(int i14) {
        S s14 = this.f62455d;
        if (s14.f307824a != i14) {
            s14.f307824a = i14;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i14) {
        if (i14 != 0 && i14 != 4 && i14 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f62464m = i14;
    }

    @Override // android.widget.ProgressBar
    public IndeterminateDrawable<S> getIndeterminateDrawable() {
        return (IndeterminateDrawable) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public DeterminateDrawable<S> getProgressDrawable() {
        return (DeterminateDrawable) super.getProgressDrawable();
    }
}
