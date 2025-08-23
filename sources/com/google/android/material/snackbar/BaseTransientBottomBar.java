package com.google.android.material.snackbar;

import am3.InterfaceC1372a;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import cm3.C8393a;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.C18818R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.C18978p;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C19036a;
import hl3.C32369a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import nl3.C55414a;
import p167d3.C21209a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;
import p438n3.C53645j;
import tl3.C73236a;
import vl3.C78028c;

/* loaded from: classes10.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    public final int f62720a;

    /* renamed from: b */
    public final int f62721b;

    /* renamed from: c */
    public final int f62722c;

    /* renamed from: d */
    public final TimeInterpolator f62723d;

    /* renamed from: e */
    public final TimeInterpolator f62724e;

    /* renamed from: f */
    public final TimeInterpolator f62725f;

    /* renamed from: g */
    @NonNull
    public final ViewGroup f62726g;

    /* renamed from: h */
    public final Context f62727h;

    /* renamed from: i */
    @NonNull
    public final SnackbarBaseLayout f62728i;

    /* renamed from: j */
    @NonNull
    public final InterfaceC1372a f62729j;

    /* renamed from: k */
    public int f62730k;

    /* renamed from: l */
    public boolean f62731l;

    /* renamed from: m */
    public ViewOnAttachStateChangeListenerC19033q f62732m;

    /* renamed from: p */
    public int f62735p;

    /* renamed from: q */
    public int f62736q;

    /* renamed from: r */
    public int f62737r;

    /* renamed from: s */
    public int f62738s;

    /* renamed from: t */
    public int f62739t;

    /* renamed from: u */
    public int f62740u;

    /* renamed from: v */
    public boolean f62741v;

    /* renamed from: w */
    public List<AbstractC19034r<B>> f62742w;

    /* renamed from: x */
    public Behavior f62743x;

    /* renamed from: y */
    public final AccessibilityManager f62744y;

    /* renamed from: A */
    public static final TimeInterpolator f62713A = C32369a.f121741b;

    /* renamed from: B */
    public static final TimeInterpolator f62714B = C32369a.f121740a;

    /* renamed from: C */
    public static final TimeInterpolator f62715C = C32369a.f121743d;

    /* renamed from: E */
    public static final boolean f62717E = false;

    /* renamed from: F */
    public static final int[] f62718F = {C18818R.attr.snackbarStyle};

    /* renamed from: G */
    public static final String f62719G = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: D */
    @NonNull
    public static final Handler f62716D = new Handler(Looper.getMainLooper(), new C19024h());

    /* renamed from: n */
    public boolean f62733n = false;

    /* renamed from: o */
    public final Runnable f62734o = new RunnableC19025i();

    /* renamed from: z */
    @NonNull
    public C19036a.b f62745z = new C19028l();

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: l */
        @NonNull
        public final C19035s f62746l = new C19035s(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: b */
        public boolean mo50011b(View view) {
            return this.f62746l.m51569a(view);
        }

        /* renamed from: m */
        public final void m51557m(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f62746l.m51571c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            this.f62746l.m51570b(coordinatorLayout, view, motionEvent);
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }
    }

    public static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: o */
        public static final View.OnTouchListener f62747o = new ViewOnTouchListenerC19016a();

        /* renamed from: d */
        public BaseTransientBottomBar<?> f62748d;

        /* renamed from: e */
        public C19006a f62749e;

        /* renamed from: f */
        public int f62750f;

        /* renamed from: g */
        public final float f62751g;

        /* renamed from: h */
        public final float f62752h;

        /* renamed from: i */
        public final int f62753i;

        /* renamed from: j */
        public final int f62754j;

        /* renamed from: k */
        public ColorStateList f62755k;

        /* renamed from: l */
        public PorterDuff.Mode f62756l;

        /* renamed from: m */
        public Rect f62757m;

        /* renamed from: n */
        public boolean f62758n;

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$a */
        public class ViewOnTouchListenerC19016a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public SnackbarBaseLayout(@NonNull Context context, AttributeSet attributeSet) {
            super(C8393a.m34298c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C18818R.styleable.SnackbarLayout);
            if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.SnackbarLayout_elevation)) {
                C46023c1.m145037v0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.SnackbarLayout_elevation, 0));
            }
            this.f62750f = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.SnackbarLayout_animationMode, 0);
            if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.SnackbarLayout_shapeAppearance) || typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.SnackbarLayout_shapeAppearanceOverlay)) {
                this.f62749e = C19006a.m51325e(context2, attributeSet, 0, 0).m51365m();
            }
            this.f62751g = typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(C78028c.m245190a(context2, typedArrayObtainStyledAttributes, C18818R.styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(C18977o.m51126j(typedArrayObtainStyledAttributes.getInt(C18818R.styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f62752h = typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f62753i = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.SnackbarLayout_android_maxWidth, -1);
            this.f62754j = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f62747o);
            setFocusable(true);
            if (getBackground() == null) {
                C46023c1.m145029r0(this, m51561d());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f62748d = baseTransientBottomBar;
        }

        /* renamed from: c */
        public void m51560c(ViewGroup viewGroup) {
            this.f62758n = true;
            viewGroup.addView(this);
            this.f62758n = false;
        }

        @NonNull
        /* renamed from: d */
        public final Drawable m51561d() {
            int iM172607j = C55414a.m172607j(this, C18818R.attr.colorSurface, C18818R.attr.colorOnSurface, getBackgroundOverlayColorAlpha());
            C19006a c19006a = this.f62749e;
            Drawable drawableM51517z = c19006a != null ? BaseTransientBottomBar.m51517z(iM172607j, c19006a) : BaseTransientBottomBar.m51516y(iM172607j, getResources());
            if (this.f62755k == null) {
                return C21209a.m62335r(drawableM51517z);
            }
            Drawable drawableM62335r = C21209a.m62335r(drawableM51517z);
            C21209a.m62332o(drawableM62335r, this.f62755k);
            return drawableM62335r;
        }

        /* renamed from: e */
        public final void m51562e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f62757m = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public float getActionTextColorAlpha() {
            return this.f62752h;
        }

        public int getAnimationMode() {
            return this.f62750f;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f62751g;
        }

        public int getMaxInlineActionWidth() {
            return this.f62754j;
        }

        public int getMaxWidth() {
            return this.f62753i;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f62748d;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m51533P();
            }
            C46023c1.m145015k0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f62748d;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m51534Q();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
            super.onLayout(z14, i14, i15, i16, i17);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f62748d;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m51535R();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i14, int i15) {
            super.onMeasure(i14, i15);
            if (this.f62753i > 0) {
                int measuredWidth = getMeasuredWidth();
                int i16 = this.f62753i;
                if (measuredWidth > i16) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i16, 1073741824), i15);
                }
            }
        }

        public void setAnimationMode(int i14) {
            this.f62750f = i14;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f62755k != null) {
                drawable = C21209a.m62335r(drawable.mutate());
                C21209a.m62332o(drawable, this.f62755k);
                C21209a.m62333p(drawable, this.f62756l);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f62755k = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM62335r = C21209a.m62335r(getBackground().mutate());
                C21209a.m62332o(drawableM62335r, colorStateList);
                C21209a.m62333p(drawableM62335r, this.f62756l);
                if (drawableM62335r != getBackground()) {
                    super.setBackgroundDrawable(drawableM62335r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f62756l = mode;
            if (getBackground() != null) {
                Drawable drawableM62335r = C21209a.m62335r(getBackground().mutate());
                C21209a.m62333p(drawableM62335r, mode);
                if (drawableM62335r != getBackground()) {
                    super.setBackgroundDrawable(drawableM62335r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f62758n || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m51562e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f62748d;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m51551h0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f62747o);
            super.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    public class C19017a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ int f62759d;

        public C19017a(int i14) {
            this.f62759d = i14;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m51536S(this.f62759d);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    public class C19018b implements ValueAnimator.AnimatorUpdateListener {
        public C19018b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f62728i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    public class C19019c implements ValueAnimator.AnimatorUpdateListener {
        public C19019c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f62728i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f62728i.setScaleY(fFloatValue);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    public class C19020d extends AnimatorListenerAdapter {
        public C19020d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m51537T();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f62729j.mo4368a(BaseTransientBottomBar.this.f62722c - BaseTransientBottomBar.this.f62720a, BaseTransientBottomBar.this.f62720a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    public class C19021e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public int f62764d;

        /* renamed from: e */
        public final /* synthetic */ int f62765e;

        public C19021e(int i14) {
            this.f62765e = i14;
            this.f62764d = i14;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f62717E) {
                C46023c1.m144992Y(BaseTransientBottomBar.this.f62728i, iIntValue - this.f62764d);
            } else {
                BaseTransientBottomBar.this.f62728i.setTranslationY(iIntValue);
            }
            this.f62764d = iIntValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    public class C19022f extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ int f62767d;

        public C19022f(int i14) {
            this.f62767d = i14;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m51536S(this.f62767d);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f62729j.mo4369b(0, BaseTransientBottomBar.this.f62721b);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    public class C19023g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public int f62769d = 0;

        public C19023g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f62717E) {
                C46023c1.m144992Y(BaseTransientBottomBar.this.f62728i, iIntValue - this.f62769d);
            } else {
                BaseTransientBottomBar.this.f62728i.setTranslationY(iIntValue);
            }
            this.f62769d = iIntValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    public class C19024h implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i14 = message.what;
            if (i14 == 0) {
                ((BaseTransientBottomBar) message.obj).m51545b0();
                return true;
            }
            if (i14 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).m51530M(message.arg1);
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    public class RunnableC19025i implements Runnable {
        public RunnableC19025i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f62728i == null || baseTransientBottomBar.f62727h == null) {
                return;
            }
            int iHeight = (C18978p.m51131a(BaseTransientBottomBar.this.f62727h).height() - BaseTransientBottomBar.this.m51528K()) + ((int) BaseTransientBottomBar.this.f62728i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f62739t) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f62740u = baseTransientBottomBar2.f62739t;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f62728i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f62719G, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f62740u = baseTransientBottomBar3.f62739t;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f62739t - iHeight;
            BaseTransientBottomBar.this.f62728i.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    public class C19026j implements InterfaceC46050j0 {
        public C19026j() {
        }

        @Override // p423m3.InterfaceC46050j0
        @NonNull
        public C46032e2 onApplyWindowInsets(View view, @NonNull C46032e2 c46032e2) {
            BaseTransientBottomBar.this.f62735p = c46032e2.m145182j();
            BaseTransientBottomBar.this.f62736q = c46032e2.m145183k();
            BaseTransientBottomBar.this.f62737r = c46032e2.m145184l();
            BaseTransientBottomBar.this.m51551h0();
            return c46032e2;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    public class C19027k extends C46013a {
        public C19027k() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168173a(Constants.DEFAULT_MAX_CACHE_SIZE);
            c53645j.m168197m0(true);
        }

        @Override // p423m3.C46013a
        public boolean performAccessibilityAction(View view, int i14, Bundle bundle) {
            if (i14 != 1048576) {
                return super.performAccessibilityAction(view, i14, bundle);
            }
            BaseTransientBottomBar.this.mo51518A();
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    public class C19028l implements C19036a.b {
        public C19028l() {
        }

        @Override // com.google.android.material.snackbar.C19036a.b
        /* renamed from: a */
        public void mo51563a() {
            Handler handler = BaseTransientBottomBar.f62716D;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C19036a.b
        /* renamed from: b */
        public void mo51564b(int i14) {
            Handler handler = BaseTransientBottomBar.f62716D;
            handler.sendMessage(handler.obtainMessage(1, i14, 0, BaseTransientBottomBar.this));
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    public class RunnableC19029m implements Runnable {
        public RunnableC19029m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.m51536S(3);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    public class C19030n implements SwipeDismissBehavior.InterfaceC18852c {
        public C19030n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC18852c
        /* renamed from: a */
        public void mo50019a(@NonNull View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m51519B(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC18852c
        /* renamed from: b */
        public void mo50020b(int i14) {
            if (i14 == 0) {
                C19036a.m51585c().m51595k(BaseTransientBottomBar.this.f62745z);
            } else if (i14 == 1 || i14 == 2) {
                C19036a.m51585c().m51594j(BaseTransientBottomBar.this.f62745z);
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    public class RunnableC19031o implements Runnable {
        public RunnableC19031o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f62728i;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f62728i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f62728i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m51547d0();
            } else {
                BaseTransientBottomBar.this.m51549f0();
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p */
    public class C19032p extends AnimatorListenerAdapter {
        public C19032p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m51537T();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$q */
    public static class ViewOnAttachStateChangeListenerC19033q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: d */
        @NonNull
        public final WeakReference<BaseTransientBottomBar> f62779d;

        /* renamed from: e */
        @NonNull
        public final WeakReference<View> f62780e;

        public ViewOnAttachStateChangeListenerC19033q(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            this.f62779d = new WeakReference<>(baseTransientBottomBar);
            this.f62780e = new WeakReference<>(view);
        }

        /* renamed from: a */
        public static ViewOnAttachStateChangeListenerC19033q m51565a(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            ViewOnAttachStateChangeListenerC19033q viewOnAttachStateChangeListenerC19033q = new ViewOnAttachStateChangeListenerC19033q(baseTransientBottomBar, view);
            if (C46023c1.m144985R(view)) {
                C18977o.m51117a(view, viewOnAttachStateChangeListenerC19033q);
            }
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC19033q);
            return viewOnAttachStateChangeListenerC19033q;
        }

        /* renamed from: b */
        public View m51566b() {
            return this.f62780e.get();
        }

        /* renamed from: c */
        public void m51567c() {
            if (this.f62780e.get() != null) {
                this.f62780e.get().removeOnAttachStateChangeListener(this);
                C18977o.m51127k(this.f62780e.get(), this);
            }
            this.f62780e.clear();
            this.f62779d.clear();
        }

        /* renamed from: d */
        public final boolean m51568d() {
            if (this.f62779d.get() != null) {
                return false;
            }
            m51567c();
            return true;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (m51568d() || !this.f62779d.get().f62733n) {
                return;
            }
            this.f62779d.get().m51538U();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (m51568d()) {
                return;
            }
            C18977o.m51117a(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (m51568d()) {
                return;
            }
            C18977o.m51127k(view, this);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$s */
    public static class C19035s {

        /* renamed from: a */
        public C19036a.b f62781a;

        public C19035s(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m50015i(0.1f);
            swipeDismissBehavior.m50013g(0.6f);
            swipeDismissBehavior.m50016j(0);
        }

        /* renamed from: a */
        public boolean m51569a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: b */
        public void m51570b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m16172v(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C19036a.m51585c().m51594j(this.f62781a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C19036a.m51585c().m51595k(this.f62781a);
            }
        }

        /* renamed from: c */
        public void m51571c(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f62781a = baseTransientBottomBar.f62745z;
        }
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull InterfaceC1372a interfaceC1372a) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (interfaceC1372a == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f62726g = viewGroup;
        this.f62729j = interfaceC1372a;
        this.f62727h = context;
        C18975m.m51100a(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(m51525H(), viewGroup, false);
        this.f62728i = snackbarBaseLayout;
        snackbarBaseLayout.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.m51583c(snackbarBaseLayout.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(snackbarBaseLayout.getMaxInlineActionWidth());
        }
        snackbarBaseLayout.addView(view);
        C46023c1.m145025p0(snackbarBaseLayout, 1);
        C46023c1.m145043y0(snackbarBaseLayout, 1);
        C46023c1.m145039w0(snackbarBaseLayout, true);
        C46023c1.m144960C0(snackbarBaseLayout, new C19026j());
        C46023c1.m145021n0(snackbarBaseLayout, new C19027k());
        this.f62744y = (AccessibilityManager) context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        this.f62722c = C73236a.m230851f(context, C18818R.attr.motionDurationLong2, Constants.SWIPE_THRESHOLD_VELOCITY);
        this.f62720a = C73236a.m230851f(context, C18818R.attr.motionDurationLong2, 150);
        this.f62721b = C73236a.m230851f(context, C18818R.attr.motionDurationMedium1, 75);
        this.f62723d = C73236a.m230852g(context, C18818R.attr.motionEasingEmphasizedInterpolator, f62714B);
        this.f62725f = C73236a.m230852g(context, C18818R.attr.motionEasingEmphasizedInterpolator, f62715C);
        this.f62724e = C73236a.m230852g(context, C18818R.attr.motionEasingEmphasizedInterpolator, f62713A);
    }

    @NonNull
    /* renamed from: y */
    public static GradientDrawable m51516y(int i14, @NonNull Resources resources) throws Resources.NotFoundException {
        float dimension = resources.getDimension(C18818R.dimen.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i14);
        return gradientDrawable;
    }

    @NonNull
    /* renamed from: z */
    public static MaterialShapeDrawable m51517z(int i14, @NonNull C19006a c19006a) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(c19006a);
        materialShapeDrawable.m51285b0(ColorStateList.valueOf(i14));
        return materialShapeDrawable;
    }

    /* renamed from: A */
    public void mo51518A() {
        m51519B(3);
    }

    /* renamed from: B */
    public void m51519B(int i14) {
        C19036a.m51585c().m51587b(this.f62745z, i14);
    }

    /* renamed from: C */
    public final ValueAnimator m51520C(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f62723d);
        valueAnimatorOfFloat.addUpdateListener(new C19018b());
        return valueAnimatorOfFloat;
    }

    /* renamed from: D */
    public View m51521D() {
        ViewOnAttachStateChangeListenerC19033q viewOnAttachStateChangeListenerC19033q = this.f62732m;
        if (viewOnAttachStateChangeListenerC19033q == null) {
            return null;
        }
        return viewOnAttachStateChangeListenerC19033q.m51566b();
    }

    /* renamed from: E */
    public int mo51522E() {
        return this.f62730k;
    }

    @NonNull
    /* renamed from: F */
    public SwipeDismissBehavior<? extends View> m51523F() {
        return new Behavior();
    }

    /* renamed from: G */
    public final ValueAnimator m51524G(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f62725f);
        valueAnimatorOfFloat.addUpdateListener(new C19019c());
        return valueAnimatorOfFloat;
    }

    /* renamed from: H */
    public int m51525H() {
        return m51529L() ? C18818R.layout.mtrl_layout_snackbar : C18818R.layout.design_layout_snackbar;
    }

    /* renamed from: I */
    public final int m51526I() {
        int height = this.f62728i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f62728i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    @NonNull
    /* renamed from: J */
    public View m51527J() {
        return this.f62728i;
    }

    /* renamed from: K */
    public final int m51528K() {
        int[] iArr = new int[2];
        this.f62728i.getLocationOnScreen(iArr);
        return iArr[1] + this.f62728i.getHeight();
    }

    /* renamed from: L */
    public boolean m51529L() {
        TypedArray typedArrayObtainStyledAttributes = this.f62727h.obtainStyledAttributes(f62718F);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* renamed from: M */
    public final void m51530M(int i14) {
        if (m51542Y() && this.f62728i.getVisibility() == 0) {
            m51554w(i14);
        } else {
            m51536S(i14);
        }
    }

    /* renamed from: N */
    public boolean m51531N() {
        return C19036a.m51585c().m51589e(this.f62745z);
    }

    /* renamed from: O */
    public final boolean m51532O() {
        ViewGroup.LayoutParams layoutParams = this.f62728i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C3725f) && (((CoordinatorLayout.C3725f) layoutParams).m16185f() instanceof SwipeDismissBehavior);
    }

    /* renamed from: P */
    public void m51533P() {
        WindowInsets rootWindowInsets = this.f62728i.getRootWindowInsets();
        if (rootWindowInsets != null) {
            this.f62739t = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            m51551h0();
        }
    }

    /* renamed from: Q */
    public void m51534Q() {
        if (m51531N()) {
            f62716D.post(new RunnableC19029m());
        }
    }

    /* renamed from: R */
    public void m51535R() {
        if (this.f62741v) {
            m51546c0();
            this.f62741v = false;
        }
    }

    /* renamed from: S */
    public void m51536S(int i14) {
        C19036a.m51585c().m51592h(this.f62745z);
        List<AbstractC19034r<B>> list = this.f62742w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f62742w.get(size).onDismissed(this, i14);
            }
        }
        ViewParent parent = this.f62728i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f62728i);
        }
    }

    /* renamed from: T */
    public void m51537T() {
        C19036a.m51585c().m51593i(this.f62745z);
        List<AbstractC19034r<B>> list = this.f62742w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f62742w.get(size).onShown(this);
            }
        }
    }

    /* renamed from: U */
    public final void m51538U() {
        this.f62738s = m51555x();
        m51551h0();
    }

    @NonNull
    /* renamed from: V */
    public B m51539V(View view) {
        ViewOnAttachStateChangeListenerC19033q viewOnAttachStateChangeListenerC19033q = this.f62732m;
        if (viewOnAttachStateChangeListenerC19033q != null) {
            viewOnAttachStateChangeListenerC19033q.m51567c();
        }
        this.f62732m = view == null ? null : ViewOnAttachStateChangeListenerC19033q.m51565a(this, view);
        return this;
    }

    @NonNull
    /* renamed from: W */
    public B m51540W(int i14) {
        this.f62730k = i14;
        return this;
    }

    /* renamed from: X */
    public final void m51541X(CoordinatorLayout.C3725f c3725f) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorM51523F = this.f62743x;
        if (swipeDismissBehaviorM51523F == null) {
            swipeDismissBehaviorM51523F = m51523F();
        }
        if (swipeDismissBehaviorM51523F instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorM51523F).m51557m(this);
        }
        swipeDismissBehaviorM51523F.m50014h(new C19030n());
        c3725f.m16194o(swipeDismissBehaviorM51523F);
        if (m51521D() == null) {
            c3725f.f21005g = 80;
        }
    }

    /* renamed from: Y */
    public boolean m51542Y() {
        AccessibilityManager accessibilityManager = this.f62744y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: Z */
    public final boolean m51543Z() {
        return this.f62739t > 0 && !this.f62731l && m51532O();
    }

    /* renamed from: a0 */
    public void mo51544a0() {
        C19036a.m51585c().m51597m(mo51522E(), this.f62745z);
    }

    /* renamed from: b0 */
    public final void m51545b0() {
        if (this.f62728i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f62728i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3725f) {
                m51541X((CoordinatorLayout.C3725f) layoutParams);
            }
            this.f62728i.m51560c(this.f62726g);
            m51538U();
            this.f62728i.setVisibility(4);
        }
        if (C46023c1.m144986S(this.f62728i)) {
            m51546c0();
        } else {
            this.f62741v = true;
        }
    }

    /* renamed from: c0 */
    public final void m51546c0() {
        if (m51542Y()) {
            m51553v();
            return;
        }
        if (this.f62728i.getParent() != null) {
            this.f62728i.setVisibility(0);
        }
        m51537T();
    }

    /* renamed from: d0 */
    public final void m51547d0() {
        ValueAnimator valueAnimatorM51520C = m51520C(0.0f, 1.0f);
        ValueAnimator valueAnimatorM51524G = m51524G(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorM51520C, valueAnimatorM51524G);
        animatorSet.setDuration(this.f62720a);
        animatorSet.addListener(new C19032p());
        animatorSet.start();
    }

    /* renamed from: e0 */
    public final void m51548e0(int i14) {
        ValueAnimator valueAnimatorM51520C = m51520C(1.0f, 0.0f);
        valueAnimatorM51520C.setDuration(this.f62721b);
        valueAnimatorM51520C.addListener(new C19017a(i14));
        valueAnimatorM51520C.start();
    }

    /* renamed from: f0 */
    public final void m51549f0() {
        int iM51526I = m51526I();
        if (f62717E) {
            C46023c1.m144992Y(this.f62728i, iM51526I);
        } else {
            this.f62728i.setTranslationY(iM51526I);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iM51526I, 0);
        valueAnimator.setInterpolator(this.f62724e);
        valueAnimator.setDuration(this.f62722c);
        valueAnimator.addListener(new C19020d());
        valueAnimator.addUpdateListener(new C19021e(iM51526I));
        valueAnimator.start();
    }

    /* renamed from: g0 */
    public final void m51550g0(int i14) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m51526I());
        valueAnimator.setInterpolator(this.f62724e);
        valueAnimator.setDuration(this.f62722c);
        valueAnimator.addListener(new C19022f(i14));
        valueAnimator.addUpdateListener(new C19023g());
        valueAnimator.start();
    }

    /* renamed from: h0 */
    public final void m51551h0() {
        ViewGroup.LayoutParams layoutParams = this.f62728i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(f62719G, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f62728i.f62757m == null) {
            Log.w(f62719G, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f62728i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i14 = this.f62728i.f62757m.bottom + (m51521D() != null ? this.f62738s : this.f62735p);
        int i15 = this.f62728i.f62757m.left + this.f62736q;
        int i16 = this.f62728i.f62757m.right + this.f62737r;
        int i17 = this.f62728i.f62757m.top;
        boolean z14 = (marginLayoutParams.bottomMargin == i14 && marginLayoutParams.leftMargin == i15 && marginLayoutParams.rightMargin == i16 && marginLayoutParams.topMargin == i17) ? false : true;
        if (z14) {
            marginLayoutParams.bottomMargin = i14;
            marginLayoutParams.leftMargin = i15;
            marginLayoutParams.rightMargin = i16;
            marginLayoutParams.topMargin = i17;
            this.f62728i.requestLayout();
        }
        if ((z14 || this.f62740u != this.f62739t) && m51543Z()) {
            this.f62728i.removeCallbacks(this.f62734o);
            this.f62728i.post(this.f62734o);
        }
    }

    @NonNull
    /* renamed from: u */
    public B m51552u(AbstractC19034r<B> abstractC19034r) {
        if (abstractC19034r == null) {
            return this;
        }
        if (this.f62742w == null) {
            this.f62742w = new ArrayList();
        }
        this.f62742w.add(abstractC19034r);
        return this;
    }

    /* renamed from: v */
    public void m51553v() {
        this.f62728i.post(new RunnableC19031o());
    }

    /* renamed from: w */
    public final void m51554w(int i14) {
        if (this.f62728i.getAnimationMode() == 1) {
            m51548e0(i14);
        } else {
            m51550g0(i14);
        }
    }

    /* renamed from: x */
    public final int m51555x() {
        if (m51521D() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        m51521D().getLocationOnScreen(iArr);
        int i14 = iArr[1];
        int[] iArr2 = new int[2];
        this.f62726g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f62726g.getHeight()) - i14;
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r */
    public static abstract class AbstractC19034r<B> {
        public static final int DISMISS_EVENT_ACTION = 1;
        public static final int DISMISS_EVENT_CONSECUTIVE = 4;
        public static final int DISMISS_EVENT_MANUAL = 3;
        public static final int DISMISS_EVENT_SWIPE = 0;
        public static final int DISMISS_EVENT_TIMEOUT = 2;

        public void onShown(B b14) {
        }

        public void onDismissed(B b14, int i14) {
        }
    }
}
