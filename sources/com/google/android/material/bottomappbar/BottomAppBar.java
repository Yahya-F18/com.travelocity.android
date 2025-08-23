package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C18818R;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32369a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p167d3.C21209a;
import p423m3.C46023c1;
import tl3.C73236a;
import yl3.C85709g;

/* loaded from: classes10.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC3721b {

    /* renamed from: d */
    public Integer f61509d;

    /* renamed from: e */
    public final MaterialShapeDrawable f61510e;

    /* renamed from: f */
    public Animator f61511f;

    /* renamed from: g */
    public Animator f61512g;

    /* renamed from: h */
    public int f61513h;

    /* renamed from: i */
    public int f61514i;

    /* renamed from: j */
    public int f61515j;

    /* renamed from: k */
    public final int f61516k;

    /* renamed from: l */
    public int f61517l;

    /* renamed from: m */
    public int f61518m;

    /* renamed from: n */
    public final boolean f61519n;

    /* renamed from: o */
    public boolean f61520o;

    /* renamed from: p */
    public int f61521p;

    /* renamed from: q */
    public ArrayList<InterfaceC18862g> f61522q;

    /* renamed from: r */
    public int f61523r;

    /* renamed from: s */
    public boolean f61524s;

    /* renamed from: t */
    public boolean f61525t;

    /* renamed from: u */
    public Behavior f61526u;

    /* renamed from: v */
    public int f61527v;

    /* renamed from: w */
    public int f61528w;

    /* renamed from: x */
    public int f61529x;

    /* renamed from: y */
    @NonNull
    public AnimatorListenerAdapter f61530y;

    /* renamed from: z */
    public static final int f61508z = C18818R.style.Widget_MaterialComponents_BottomAppBar;

    /* renamed from: A */
    public static final int f61506A = C18818R.attr.motionDurationLong2;

    /* renamed from: B */
    public static final int f61507B = C18818R.attr.motionEasingEmphasizedInterpolator;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C18855a();

        /* renamed from: f */
        public int f61536f;

        /* renamed from: g */
        public boolean f61537g;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$SavedState$a */
        public class C18855a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f61536f);
            parcel.writeInt(this.f61537g ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f61536f = parcel.readInt();
            this.f61537g = parcel.readInt() != 0;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    public class C18856a extends AnimatorListenerAdapter {
        public C18856a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m50043A();
            BottomAppBar.this.f61511f = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m50044B();
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    public class C18857b extends FloatingActionButton.AbstractC18952b {

        /* renamed from: a */
        public final /* synthetic */ int f61539a;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b$a */
        public class a extends FloatingActionButton.AbstractC18952b {
            public a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC18952b
            /* renamed from: b */
            public void mo50074b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m50043A();
            }
        }

        public C18857b(int i14) {
            this.f61539a = i14;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC18952b
        /* renamed from: a */
        public void mo50073a(@NonNull FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m50048F(this.f61539a));
            floatingActionButton.m50861t(new a());
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    public class C18858c extends AnimatorListenerAdapter {
        public C18858c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m50043A();
            BottomAppBar.this.f61524s = false;
            BottomAppBar.this.f61512g = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m50044B();
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    public class C18859d extends AnimatorListenerAdapter {

        /* renamed from: d */
        public boolean f61543d;

        /* renamed from: e */
        public final /* synthetic */ ActionMenuView f61544e;

        /* renamed from: f */
        public final /* synthetic */ int f61545f;

        /* renamed from: g */
        public final /* synthetic */ boolean f61546g;

        public C18859d(ActionMenuView actionMenuView, int i14, boolean z14) {
            this.f61544e = actionMenuView;
            this.f61545f = i14;
            this.f61546g = z14;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f61543d = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f61543d) {
                return;
            }
            boolean z14 = BottomAppBar.this.f61523r != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m50053K(bottomAppBar.f61523r);
            BottomAppBar.this.m50059Q(this.f61544e, this.f61545f, this.f61546g, z14);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    public class RunnableC18860e implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ ActionMenuView f61548d;

        /* renamed from: e */
        public final /* synthetic */ int f61549e;

        /* renamed from: f */
        public final /* synthetic */ boolean f61550f;

        public RunnableC18860e(ActionMenuView actionMenuView, int i14, boolean z14) {
            this.f61548d = actionMenuView;
            this.f61549e = i14;
            this.f61550f = z14;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61548d.setTranslationX(BottomAppBar.this.m50047E(r0, this.f61549e, this.f61550f));
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    public class C18861f extends AnimatorListenerAdapter {
        public C18861f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f61530y.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonM50045C = BottomAppBar.this.m50045C();
            if (floatingActionButtonM50045C != null) {
                floatingActionButtonM50045C.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    public interface InterfaceC18862g {
        /* renamed from: a */
        void m50075a(BottomAppBar bottomAppBar);

        /* renamed from: b */
        void m50076b(BottomAppBar bottomAppBar);
    }

    /* renamed from: R */
    public static void m50021R(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C3725f c3725f = (CoordinatorLayout.C3725f) view.getLayoutParams();
        c3725f.f21002d = 17;
        int i14 = bottomAppBar.f61515j;
        if (i14 == 1) {
            c3725f.f21002d = 17 | 48;
        }
        if (i14 == 0) {
            c3725f.f21002d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f61527v;
    }

    private int getFabAlignmentAnimationDuration() {
        return C73236a.m230851f(getContext(), f61506A, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m50048F(this.f61513h);
    }

    private float getFabTranslationY() {
        if (this.f61515j == 1) {
            return -getTopEdgeTreatment().m50078d();
        }
        return m50046D() != null ? (-((getMeasuredHeight() + getBottomInset()) - r0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f61529x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f61528w;
    }

    @NonNull
    private C18864b getTopEdgeTreatment() {
        return (C18864b) this.f61510e.m51263E().m51336p();
    }

    /* renamed from: A */
    public final void m50043A() {
        ArrayList<InterfaceC18862g> arrayList;
        int i14 = this.f61521p - 1;
        this.f61521p = i14;
        if (i14 != 0 || (arrayList = this.f61522q) == null) {
            return;
        }
        Iterator<InterfaceC18862g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m50075a(this);
        }
    }

    /* renamed from: B */
    public final void m50044B() {
        ArrayList<InterfaceC18862g> arrayList;
        int i14 = this.f61521p;
        this.f61521p = i14 + 1;
        if (i14 != 0 || (arrayList = this.f61522q) == null) {
            return;
        }
        Iterator<InterfaceC18862g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m50076b(this);
        }
    }

    /* renamed from: C */
    public final FloatingActionButton m50045C() {
        View viewM50046D = m50046D();
        if (viewM50046D instanceof FloatingActionButton) {
            return (FloatingActionButton) viewM50046D;
        }
        return null;
    }

    /* renamed from: D */
    public final View m50046D() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m16163m(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: E */
    public int m50047E(@NonNull ActionMenuView actionMenuView, int i14, boolean z14) throws Resources.NotFoundException {
        int i15 = 0;
        if (this.f61518m != 1 && (i14 != 1 || !z14)) {
            return 0;
        }
        boolean zM51125i = C18977o.m51125i(this);
        int measuredWidth = zM51125i ? getMeasuredWidth() : 0;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if ((childAt.getLayoutParams() instanceof Toolbar.C1675g) && (((Toolbar.C1675g) childAt.getLayoutParams()).f7543a & 8388615) == 8388611) {
                measuredWidth = zM51125i ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM51125i ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i17 = zM51125i ? this.f61528w : -this.f61529x;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C18818R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zM51125i) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i15 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i17) + i15);
    }

    /* renamed from: F */
    public final float m50048F(int i14) {
        boolean zM51125i = C18977o.m51125i(this);
        if (i14 != 1) {
            return 0.0f;
        }
        return ((getMeasuredWidth() / 2) - ((zM51125i ? this.f61529x : this.f61528w) + ((this.f61517l == -1 || m50046D() == null) ? this.f61516k : (r6.getMeasuredWidth() / 2) + this.f61517l))) * (zM51125i ? -1 : 1);
    }

    /* renamed from: G */
    public final boolean m50049G() {
        FloatingActionButton floatingActionButtonM50045C = m50045C();
        return floatingActionButtonM50045C != null && floatingActionButtonM50045C.m50857p();
    }

    /* renamed from: H */
    public final void m50050H(int i14, boolean z14) {
        if (!C46023c1.m144986S(this)) {
            this.f61524s = false;
            m50053K(this.f61523r);
            return;
        }
        Animator animator = this.f61512g;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m50049G()) {
            i14 = 0;
            z14 = false;
        }
        m50064z(i14, z14, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f61512g = animatorSet;
        animatorSet.addListener(new C18858c());
        this.f61512g.start();
    }

    /* renamed from: I */
    public final void m50051I(int i14) {
        if (this.f61513h == i14 || !C46023c1.m144986S(this)) {
            return;
        }
        Animator animator = this.f61511f;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f61514i == 1) {
            m50063y(i14, arrayList);
        } else {
            m50062x(i14, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(C73236a.m230852g(getContext(), f61507B, C32369a.f121740a));
        this.f61511f = animatorSet;
        animatorSet.addListener(new C18856a());
        this.f61511f.start();
    }

    /* renamed from: J */
    public final Drawable m50052J(Drawable drawable) {
        if (drawable == null || this.f61509d == null) {
            return drawable;
        }
        Drawable drawableM62335r = C21209a.m62335r(drawable.mutate());
        C21209a.m62331n(drawableM62335r, this.f61509d.intValue());
        return drawableM62335r;
    }

    /* renamed from: K */
    public void m50053K(int i14) {
        if (i14 != 0) {
            this.f61523r = 0;
            getMenu().clear();
            inflateMenu(i14);
        }
    }

    /* renamed from: L */
    public final void m50054L() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f61512g != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m50049G()) {
            m50058P(actionMenuView, this.f61513h, this.f61525t);
        } else {
            m50058P(actionMenuView, 0, false);
        }
    }

    /* renamed from: M */
    public final void m50055M() {
        getTopEdgeTreatment().m50088n(getFabTranslationX());
        this.f61510e.m51286c0((this.f61525t && m50049G() && this.f61515j == 1) ? 1.0f : 0.0f);
        View viewM50046D = m50046D();
        if (viewM50046D != null) {
            viewM50046D.setTranslationY(getFabTranslationY());
            viewM50046D.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: N */
    public void m50056N(int i14, int i15) {
        this.f61523r = i15;
        this.f61524s = true;
        m50050H(i14, this.f61525t);
        m50051I(i14);
        this.f61513h = i14;
    }

    /* renamed from: O */
    public boolean m50057O(int i14) {
        float f14 = i14;
        if (f14 == getTopEdgeTreatment().m50082h()) {
            return false;
        }
        getTopEdgeTreatment().m50087m(f14);
        this.f61510e.invalidateSelf();
        return true;
    }

    /* renamed from: P */
    public final void m50058P(@NonNull ActionMenuView actionMenuView, int i14, boolean z14) {
        m50059Q(actionMenuView, i14, z14, false);
    }

    /* renamed from: Q */
    public final void m50059Q(@NonNull ActionMenuView actionMenuView, int i14, boolean z14, boolean z15) {
        RunnableC18860e runnableC18860e = new RunnableC18860e(actionMenuView, i14, z14);
        if (z15) {
            actionMenuView.post(runnableC18860e);
        } else {
            runnableC18860e.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f61510e.m51267I();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m50078d();
    }

    public int getFabAlignmentMode() {
        return this.f61513h;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f61517l;
    }

    public int getFabAnchorMode() {
        return this.f61515j;
    }

    public int getFabAnimationMode() {
        return this.f61514i;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m50080f();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m50081g();
    }

    public boolean getHideOnScroll() {
        return this.f61520o;
    }

    public int getMenuAlignmentMode() {
        return this.f61518m;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269168f(this, this.f61510e);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        if (z14) {
            m50061w();
            m50055M();
            final View viewM50046D = m50046D();
            if (viewM50046D != null && C46023c1.m144986S(viewM50046D)) {
                viewM50046D.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewM50046D.requestLayout();
                    }
                });
            }
        }
        m50054L();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        this.f61513h = savedState.f61536f;
        this.f61525t = savedState.f61537g;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f61536f = this.f61513h;
        savedState.f61537g = this.f61525t;
        return savedState;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C21209a.m62332o(this.f61510e, colorStateList);
    }

    public void setCradleVerticalOffset(float f14) {
        if (f14 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m50083i(f14);
            this.f61510e.invalidateSelf();
            m50055M();
        }
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        this.f61510e.m51284a0(f14);
        getBehavior().m50000e(this, this.f61510e.m51262D() - this.f61510e.m51261C());
    }

    public void setFabAlignmentMode(int i14) {
        m50056N(i14, 0);
    }

    public void setFabAlignmentModeEndMargin(int i14) {
        if (this.f61517l != i14) {
            this.f61517l = i14;
            m50055M();
        }
    }

    public void setFabAnchorMode(int i14) {
        this.f61515j = i14;
        m50055M();
        View viewM50046D = m50046D();
        if (viewM50046D != null) {
            m50021R(this, viewM50046D);
            viewM50046D.requestLayout();
            this.f61510e.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i14) {
        this.f61514i = i14;
    }

    public void setFabCornerSize(float f14) {
        if (f14 != getTopEdgeTreatment().m50079e()) {
            getTopEdgeTreatment().m50084j(f14);
            this.f61510e.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f14) {
        if (f14 != getFabCradleMargin()) {
            getTopEdgeTreatment().m50085k(f14);
            this.f61510e.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f14) {
        if (f14 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m50086l(f14);
            this.f61510e.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z14) {
        this.f61520o = z14;
    }

    public void setMenuAlignmentMode(int i14) {
        if (this.f61518m != i14) {
            this.f61518m = i14;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m50058P(actionMenuView, this.f61513h, m50049G());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m50052J(drawable));
    }

    public void setNavigationIconTint(int i14) {
        this.f61509d = Integer.valueOf(i14);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    /* renamed from: v */
    public final void m50060v(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.m50846e(this.f61530y);
        floatingActionButton.m50847f(new C18861f());
        floatingActionButton.m50848g(null);
    }

    /* renamed from: w */
    public final void m50061w() {
        Animator animator = this.f61512g;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f61511f;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: x */
    public void m50062x(int i14, List<Animator> list) {
        FloatingActionButton floatingActionButtonM50045C = m50045C();
        if (floatingActionButtonM50045C == null || floatingActionButtonM50045C.m50856o()) {
            return;
        }
        m50044B();
        floatingActionButtonM50045C.m50854m(new C18857b(i14));
    }

    /* renamed from: y */
    public final void m50063y(int i14, @NonNull List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m50045C(), "translationX", m50048F(i14));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    /* renamed from: z */
    public final void m50064z(int i14, boolean z14, @NonNull List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - m50047E(actionMenuView, i14, z14)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new C18859d(actionMenuView, i14, z14));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC3721b
    @NonNull
    public Behavior getBehavior() {
        if (this.f61526u == null) {
            this.f61526u = new Behavior();
        }
        return this.f61526u;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: m */
        @NonNull
        public final Rect f61531m;

        /* renamed from: n */
        public WeakReference<BottomAppBar> f61532n;

        /* renamed from: o */
        public int f61533o;

        /* renamed from: p */
        public final View.OnLayoutChangeListener f61534p;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        public class ViewOnLayoutChangeListenerC18854a implements View.OnLayoutChangeListener {
            public ViewOnLayoutChangeListenerC18854a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f61532n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.m50851j(Behavior.this.f61531m);
                    int iHeight = Behavior.this.f61531m.height();
                    bottomAppBar.m50057O(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m51338r().mo269158a(new RectF(Behavior.this.f61531m)));
                    height = iHeight;
                }
                CoordinatorLayout.C3725f c3725f = (CoordinatorLayout.C3725f) view.getLayoutParams();
                if (Behavior.this.f61533o == 0) {
                    if (bottomAppBar.f61515j == 1) {
                        ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C18818R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c3725f).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c3725f).rightMargin = bottomAppBar.getRightInset();
                    if (C18977o.m51125i(view)) {
                        ((ViewGroup.MarginLayoutParams) c3725f).leftMargin += bottomAppBar.f61516k;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c3725f).rightMargin += bottomAppBar.f61516k;
                    }
                }
                bottomAppBar.m50055M();
            }
        }

        public Behavior() {
            this.f61534p = new ViewOnLayoutChangeListenerC18854a();
            this.f61531m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, int i14) {
            this.f61532n = new WeakReference<>(bottomAppBar);
            View viewM50046D = bottomAppBar.m50046D();
            if (viewM50046D != null && !C46023c1.m144986S(viewM50046D)) {
                BottomAppBar.m50021R(bottomAppBar, viewM50046D);
                this.f61533o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C3725f) viewM50046D.getLayoutParams())).bottomMargin;
                if (viewM50046D instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewM50046D;
                    if (bottomAppBar.f61515j == 0 && bottomAppBar.f61519n) {
                        C46023c1.m145037v0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(C18818R.animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(C18818R.animator.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.m50060v(floatingActionButton);
                }
                viewM50046D.addOnLayoutChangeListener(this.f61534p);
                bottomAppBar.m50055M();
            }
            coordinatorLayout.m16142C(bottomAppBar, i14);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i14);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i14, int i15) {
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view, view2, i14, i15);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61534p = new ViewOnLayoutChangeListenerC18854a();
            this.f61531m = new Rect();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
