package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import cm3.C8393a;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C18975m;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32369a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p167d3.C21209a;
import p259g3.C28834a;
import p273h.C31123a;
import p397l3.C42821d;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46030e0;
import p423m3.InterfaceC46050j0;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;
import tl3.C73236a;
import vl3.C78028c;
import yl3.C85709g;

/* loaded from: classes10.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC3721b {

    /* renamed from: B */
    public static final int f61307B = C18818R.style.Widget_Design_AppBarLayout;

    /* renamed from: A */
    public Behavior f61308A;

    /* renamed from: d */
    public int f61309d;

    /* renamed from: e */
    public int f61310e;

    /* renamed from: f */
    public int f61311f;

    /* renamed from: g */
    public int f61312g;

    /* renamed from: h */
    public boolean f61313h;

    /* renamed from: i */
    public int f61314i;

    /* renamed from: j */
    public C46032e2 f61315j;

    /* renamed from: k */
    public List<InterfaceC18826b> f61316k;

    /* renamed from: l */
    public boolean f61317l;

    /* renamed from: m */
    public boolean f61318m;

    /* renamed from: n */
    public boolean f61319n;

    /* renamed from: o */
    public boolean f61320o;

    /* renamed from: p */
    public int f61321p;

    /* renamed from: q */
    public WeakReference<View> f61322q;

    /* renamed from: r */
    public final ColorStateList f61323r;

    /* renamed from: s */
    public ValueAnimator f61324s;

    /* renamed from: t */
    public ValueAnimator.AnimatorUpdateListener f61325t;

    /* renamed from: u */
    public final List<InterfaceC18830f> f61326u;

    /* renamed from: v */
    public final long f61327v;

    /* renamed from: w */
    public final TimeInterpolator f61328w;

    /* renamed from: x */
    public int[] f61329x;

    /* renamed from: y */
    public Drawable f61330y;

    /* renamed from: z */
    public final float f61331z;

    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC18840d<T> {
        private static final double EXPAND_BY_KEY_EVENT_THRESHOLD_PERCENTAGE = 0.1d;
        private static final int MAX_OFFSET_ANIMATION_DURATION = 600;
        private boolean coordinatorLayoutA11yScrollable;
        private WeakReference<View> lastNestedScrollingChildRef;
        private int lastStartedType;
        private ValueAnimator offsetAnimator;
        private int offsetDelta;
        private AbstractC18824e onDragCallback;
        private SavedState savedState;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        public class C18820a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: d */
            public final /* synthetic */ CoordinatorLayout f61337d;

            /* renamed from: e */
            public final /* synthetic */ AppBarLayout f61338e;

            public C18820a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f61337d = coordinatorLayout;
                this.f61338e = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                BaseBehavior.this.setHeaderTopBottomOffset(this.f61337d, this.f61338e, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        public class C18821b extends C46013a {
            public C18821b() {
            }

            @Override // p423m3.C46013a
            public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
                super.onInitializeAccessibilityNodeInfo(view, c53645j);
                c53645j.m168145I0(BaseBehavior.this.coordinatorLayoutA11yScrollable);
                c53645j.m168186g0(ScrollView.class.getName());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        public class C18822c implements InterfaceC53648m {

            /* renamed from: a */
            public final /* synthetic */ CoordinatorLayout f61341a;

            /* renamed from: b */
            public final /* synthetic */ AppBarLayout f61342b;

            /* renamed from: c */
            public final /* synthetic */ View f61343c;

            /* renamed from: d */
            public final /* synthetic */ int f61344d;

            public C18822c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i14) {
                this.f61341a = coordinatorLayout;
                this.f61342b = appBarLayout;
                this.f61343c = view;
                this.f61344d = i14;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p438n3.InterfaceC53648m
            /* renamed from: a */
            public boolean mo23227a(@NonNull View view, InterfaceC53648m.a aVar) {
                BaseBehavior.this.onNestedPreScroll(this.f61341a, (CoordinatorLayout) this.f61342b, this.f61343c, 0, this.f61344d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$d */
        public class C18823d implements InterfaceC53648m {

            /* renamed from: a */
            public final /* synthetic */ AppBarLayout f61346a;

            /* renamed from: b */
            public final /* synthetic */ boolean f61347b;

            public C18823d(AppBarLayout appBarLayout, boolean z14) {
                this.f61346a = appBarLayout;
                this.f61347b = z14;
            }

            @Override // p438n3.InterfaceC53648m
            /* renamed from: a */
            public boolean mo23227a(@NonNull View view, InterfaceC53648m.a aVar) {
                this.f61346a.setExpanded(this.f61347b);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e */
        public static abstract class AbstractC18824e<T extends AppBarLayout> {
        }

        public BaseBehavior() {
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m49818a(BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout, View view2, KeyEvent keyEvent) {
            baseBehavior.controlExpansionOnKeyPress(keyEvent, view, appBarLayout);
            return false;
        }

        private boolean addAccessibilityScrollActions(CoordinatorLayout coordinatorLayout, @NonNull T t14, @NonNull View view) {
            boolean z14 = false;
            if (getTopBottomOffsetForScrollingSibling() != (-t14.getTotalScrollRange())) {
                addActionToExpand(coordinatorLayout, t14, C53645j.a.f214893q, false);
                z14 = true;
            }
            if (getTopBottomOffsetForScrollingSibling() != 0) {
                if (!view.canScrollVertically(-1)) {
                    addActionToExpand(coordinatorLayout, t14, C53645j.a.f214894r, true);
                    return true;
                }
                int i14 = -t14.getDownNestedPreScrollRange();
                if (i14 != 0) {
                    C46023c1.m145013j0(coordinatorLayout, C53645j.a.f214894r, null, new C18822c(coordinatorLayout, t14, view, i14));
                    return true;
                }
            }
            return z14;
        }

        private void addActionToExpand(CoordinatorLayout coordinatorLayout, @NonNull T t14, @NonNull C53645j.a aVar, boolean z14) {
            C46023c1.m145013j0(coordinatorLayout, aVar, null, new C18823d(t14, z14));
        }

        private void animateOffsetTo(CoordinatorLayout coordinatorLayout, @NonNull T t14, int i14, float f14) {
            int iAbs = Math.abs(getTopBottomOffsetForScrollingSibling() - i14);
            float fAbs = Math.abs(f14);
            animateOffsetWithDuration(coordinatorLayout, t14, i14, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t14.getHeight()) + 1.0f) * 150.0f));
        }

        private void animateOffsetWithDuration(CoordinatorLayout coordinatorLayout, T t14, int i14, int i15) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            if (topBottomOffsetForScrollingSibling == i14) {
                ValueAnimator valueAnimator = this.offsetAnimator;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.offsetAnimator.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.offsetAnimator;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.offsetAnimator = valueAnimator3;
                valueAnimator3.setInterpolator(C32369a.f121744e);
                this.offsetAnimator.addUpdateListener(new C18820a(coordinatorLayout, t14));
            } else {
                valueAnimator2.cancel();
            }
            this.offsetAnimator.setDuration(Math.min(i15, 600));
            this.offsetAnimator.setIntValues(topBottomOffsetForScrollingSibling, i14);
            this.offsetAnimator.start();
        }

        private int calculateSnapOffset(int i14, int i15, int i16) {
            return i14 < (i15 + i16) / 2 ? i15 : i16;
        }

        private boolean canScrollChildren(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14, @NonNull View view) {
            return t14.m49803l() && coordinatorLayout.getHeight() - view.getHeight() <= t14.getHeight();
        }

        private static boolean checkFlag(int i14, int i15) {
            return (i14 & i15) == i15;
        }

        private boolean childrenHaveScrollFlags(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                if (((C18829e) appBarLayout.getChildAt(i14).getLayoutParams()).f61352a != 0) {
                    return true;
                }
            }
            return false;
        }

        private void controlExpansionOnKeyPress(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19 || keyCode == 280 || keyCode == 92) {
                    if (view.getScrollY() < view.getMeasuredHeight() * EXPAND_BY_KEY_EVENT_THRESHOLD_PERCENTAGE) {
                        appBarLayout.setExpanded(true);
                    }
                } else if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                    appBarLayout.setExpanded(false);
                }
            }
        }

        private View findFirstScrollingChild(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = coordinatorLayout.getChildAt(i14);
                if ((childAt instanceof InterfaceC46030e0) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View getAppBarChildOnOffset(@NonNull AppBarLayout appBarLayout, int i14) {
            int iAbs = Math.abs(i14);
            int childCount = appBarLayout.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = appBarLayout.getChildAt(i15);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int getChildIndexOnOffset(@NonNull T t14, int i14) {
            int childCount = t14.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = t14.getChildAt(i15);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C18829e c18829e = (C18829e) childAt.getLayoutParams();
                if (checkFlag(c18829e.m49833c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c18829e).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c18829e).bottomMargin;
                }
                int i16 = -i14;
                if (top <= i16 && bottom >= i16) {
                    return i15;
                }
            }
            return -1;
        }

        private View getChildWithScrollingBehavior(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = coordinatorLayout.getChildAt(i14);
                if (((CoordinatorLayout.C3725f) childAt.getLayoutParams()).m16185f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int interpolateOffset(@NonNull T t14, int i14) {
            int iAbs = Math.abs(i14);
            int childCount = t14.getChildCount();
            int topInset = 0;
            int i15 = 0;
            while (true) {
                if (i15 >= childCount) {
                    break;
                }
                View childAt = t14.getChildAt(i15);
                C18829e c18829e = (C18829e) childAt.getLayoutParams();
                Interpolator interpolatorM49834d = c18829e.m49834d();
                if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                    i15++;
                } else if (interpolatorM49834d != null) {
                    int iM49833c = c18829e.m49833c();
                    if ((iM49833c & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) c18829e).topMargin + ((LinearLayout.LayoutParams) c18829e).bottomMargin;
                        if ((iM49833c & 2) != 0) {
                            topInset -= C46023c1.m144955A(childAt);
                        }
                    }
                    if (C46023c1.m145038w(childAt)) {
                        topInset -= t14.getTopInset();
                    }
                    if (topInset > 0) {
                        float f14 = topInset;
                        return Integer.signum(i14) * (childAt.getTop() + Math.round(f14 * interpolatorM49834d.getInterpolation((iAbs - childAt.getTop()) / f14)));
                    }
                }
            }
            return i14;
        }

        private boolean shouldJumpElevationState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14) {
            List<View> listM16163m = coordinatorLayout.m16163m(t14);
            int size = listM16163m.size();
            for (int i14 = 0; i14 < size; i14++) {
                CoordinatorLayout.AbstractC3722c abstractC3722cM16185f = ((CoordinatorLayout.C3725f) listM16163m.get(i14).getLayoutParams()).m16185f();
                if (abstractC3722cM16185f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) abstractC3722cM16185f).m49872d() != 0;
                }
            }
            return false;
        }

        private void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout, @NonNull T t14) {
            int topInset = t14.getTopInset() + t14.getPaddingTop();
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling() - topInset;
            int childIndexOnOffset = getChildIndexOnOffset(t14, topBottomOffsetForScrollingSibling);
            if (childIndexOnOffset >= 0) {
                View childAt = t14.getChildAt(childIndexOnOffset);
                C18829e c18829e = (C18829e) childAt.getLayoutParams();
                int iM49833c = c18829e.m49833c();
                if ((iM49833c & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iM144955A = -childAt.getBottom();
                    if (childIndexOnOffset == 0 && C46023c1.m145038w(t14) && C46023c1.m145038w(childAt)) {
                        topInset2 -= t14.getTopInset();
                    }
                    if (checkFlag(iM49833c, 2)) {
                        iM144955A += C46023c1.m144955A(childAt);
                    } else if (checkFlag(iM49833c, 5)) {
                        int iM144955A2 = C46023c1.m144955A(childAt) + iM144955A;
                        if (topBottomOffsetForScrollingSibling < iM144955A2) {
                            topInset2 = iM144955A2;
                        } else {
                            iM144955A = iM144955A2;
                        }
                    }
                    if (checkFlag(iM49833c, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) c18829e).topMargin;
                        iM144955A -= ((LinearLayout.LayoutParams) c18829e).bottomMargin;
                    }
                    animateOffsetTo(coordinatorLayout, t14, C28834a.m85883b(calculateSnapOffset(topBottomOffsetForScrollingSibling, iM144955A, topInset2) + topInset, -t14.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void updateAccessibilityActions(CoordinatorLayout coordinatorLayout, @NonNull T t14) {
            View childWithScrollingBehavior;
            C46023c1.m145009h0(coordinatorLayout, C53645j.a.f214893q.m168224b());
            C46023c1.m145009h0(coordinatorLayout, C53645j.a.f214894r.m168224b());
            if (t14.getTotalScrollRange() == 0 || (childWithScrollingBehavior = getChildWithScrollingBehavior(coordinatorLayout)) == null || !childrenHaveScrollFlags(t14)) {
                return;
            }
            if (!C46023c1.m144979M(coordinatorLayout)) {
                C46023c1.m145021n0(coordinatorLayout, new C18821b());
            }
            this.coordinatorLayoutA11yScrollable = addAccessibilityScrollActions(coordinatorLayout, t14, childWithScrollingBehavior);
        }

        private void updateAppBarLayoutDrawableState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14, int i14, int i15, boolean z14) {
            View appBarChildOnOffset = getAppBarChildOnOffset(t14, i14);
            boolean zM49790B = false;
            if (appBarChildOnOffset != null) {
                int iM49833c = ((C18829e) appBarChildOnOffset.getLayoutParams()).m49833c();
                if ((iM49833c & 1) != 0) {
                    int iM144955A = C46023c1.m144955A(appBarChildOnOffset);
                    if (i15 <= 0 || (iM49833c & 12) == 0 ? !((iM49833c & 2) == 0 || (-i14) < (appBarChildOnOffset.getBottom() - iM144955A) - t14.getTopInset()) : (-i14) >= (appBarChildOnOffset.getBottom() - iM144955A) - t14.getTopInset()) {
                        zM49790B = true;
                    }
                }
            }
            if (t14.m49807p()) {
                zM49790B = t14.m49790B(findFirstScrollingChild(coordinatorLayout));
            }
            boolean zM49816y = t14.m49816y(zM49790B);
            if (z14 || (zM49816y && shouldJumpElevationState(coordinatorLayout, t14))) {
                t14.jumpDrawablesToCurrentState();
            }
        }

        @Override // com.google.android.material.appbar.AbstractC18840d
        public int getTopBottomOffsetForScrollingSibling() {
            return getTopAndBottomOffset() + this.offsetDelta;
        }

        public boolean isOffsetAnimatorRunning() {
            ValueAnimator valueAnimator = this.offsetAnimator;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        public void restoreScrollState(SavedState savedState, boolean z14) {
            if (this.savedState == null || z14) {
                this.savedState = savedState;
            }
        }

        public SavedState saveScrollState(Parcelable parcelable, @NonNull T t14) {
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = t14.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = t14.getChildAt(i14);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f21424e;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z14 = topAndBottomOffset == 0;
                    savedState.f61333g = z14;
                    savedState.f61332f = !z14 && (-topAndBottomOffset) >= t14.getTotalScrollRange();
                    savedState.f61334h = i14;
                    savedState.f61336j = bottom == C46023c1.m144955A(childAt) + t14.getTopInset();
                    savedState.f61335i = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.AbstractC18840d
        public boolean canDragView(T t14) {
            WeakReference<View> weakReference = this.lastNestedScrollingChildRef;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // com.google.android.material.appbar.AbstractC18840d
        public int getMaxDragOffset(@NonNull T t14) {
            return -t14.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC18840d
        public int getScrollRangeForDragFling(@NonNull T t14) {
            return t14.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC18840d
        public void onFlingFinished(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14) {
            snapToChildIfNeeded(coordinatorLayout, t14);
            if (t14.m49807p()) {
                t14.m49816y(t14.m49790B(findFirstScrollingChild(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.C18842f, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull final T t14, int i14) {
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, (CoordinatorLayout) t14, i14);
            int pendingAction = t14.getPendingAction();
            SavedState savedState = this.savedState;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z14 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i15 = -t14.getUpNestedPreScrollRange();
                        if (z14) {
                            animateOffsetTo(coordinatorLayout, t14, i15, 0.0f);
                        } else {
                            setHeaderTopBottomOffset(coordinatorLayout, t14, i15);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z14) {
                            animateOffsetTo(coordinatorLayout, t14, 0, 0.0f);
                        } else {
                            setHeaderTopBottomOffset(coordinatorLayout, t14, 0);
                        }
                    }
                }
            } else if (savedState.f61332f) {
                setHeaderTopBottomOffset(coordinatorLayout, t14, -t14.getTotalScrollRange());
            } else if (savedState.f61333g) {
                setHeaderTopBottomOffset(coordinatorLayout, t14, 0);
            } else {
                View childAt = t14.getChildAt(savedState.f61334h);
                setHeaderTopBottomOffset(coordinatorLayout, t14, (-childAt.getBottom()) + (this.savedState.f61336j ? C46023c1.m144955A(childAt) + t14.getTopInset() : Math.round(childAt.getHeight() * this.savedState.f61335i)));
            }
            t14.m49812u();
            this.savedState = null;
            setTopAndBottomOffset(C28834a.m85883b(getTopAndBottomOffset(), -t14.getTotalScrollRange(), 0));
            updateAppBarLayoutDrawableState(coordinatorLayout, t14, getTopAndBottomOffset(), 0, true);
            t14.m49808q(getTopAndBottomOffset());
            updateAccessibilityActions(coordinatorLayout, t14);
            final View viewFindFirstScrollingChild = findFirstScrollingChild(coordinatorLayout);
            if (viewFindFirstScrollingChild != null) {
                viewFindFirstScrollingChild.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener() { // from class: com.google.android.material.appbar.c
                    @Override // android.view.View.OnUnhandledKeyEventListener
                    public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
                        return AppBarLayout.BaseBehavior.m49818a(this.f61403a, viewFindFirstScrollingChild, t14, view, keyEvent);
                    }
                });
            }
            return zOnLayoutChild;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14, int i14, int i15, int i16, int i17) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C3725f) t14.getLayoutParams())).height != -2) {
                return super.onMeasureChild(coordinatorLayout, (CoordinatorLayout) t14, i14, i15, i16, i17);
            }
            coordinatorLayout.m16143D(t14, i14, i15, View.MeasureSpec.makeMeasureSpec(0, 0), i17);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r7, @androidx.annotation.NonNull T r8, android.view.View r9, int r10, int r11, int[] r12, int r13) {
            /*
                r6 = this;
                if (r11 == 0) goto L26
                if (r11 >= 0) goto L11
                int r10 = r8.getTotalScrollRange()
                int r10 = -r10
                int r13 = r8.getDownNestedPreScrollRange()
                int r13 = r13 + r10
            Le:
                r4 = r10
                r5 = r13
                goto L18
            L11:
                int r10 = r8.getUpNestedPreScrollRange()
                int r10 = -r10
                r13 = 0
                goto Le
            L18:
                if (r4 == r5) goto L26
                r10 = 1
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r11
                int r6 = r0.scroll(r1, r2, r3, r4, r5)
                r12[r10] = r6
                goto L27
            L26:
                r2 = r8
            L27:
                boolean r6 = r2.m49807p()
                if (r6 == 0) goto L34
                boolean r6 = r2.m49790B(r9)
                r2.m49816y(r6)
            L34:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int, int[], int):void");
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, @NonNull T t14, View view, int i14, int i15, int i16, int i17, int i18, int[] iArr) {
            BaseBehavior<T> baseBehavior;
            CoordinatorLayout coordinatorLayout2;
            T t15;
            int i19;
            if (i17 < 0) {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                t15 = t14;
                i19 = i17;
                iArr[1] = baseBehavior.scroll(coordinatorLayout2, t15, i19, -t14.getDownNestedScrollRange(), 0);
            } else {
                baseBehavior = this;
                coordinatorLayout2 = coordinatorLayout;
                t15 = t14;
                i19 = i17;
            }
            if (i19 == 0) {
                baseBehavior.updateAccessibilityActions(coordinatorLayout2, t15);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                restoreScrollState((SavedState) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, (CoordinatorLayout) t14, this.savedState.m16870a());
            } else {
                super.onRestoreInstanceState(coordinatorLayout, (CoordinatorLayout) t14, parcelable);
                this.savedState = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14) {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, (CoordinatorLayout) t14);
            SavedState savedStateSaveScrollState = saveScrollState(parcelableOnSaveInstanceState, t14);
            return savedStateSaveScrollState == null ? parcelableOnSaveInstanceState : savedStateSaveScrollState;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14, @NonNull View view, View view2, int i14, int i15) {
            ValueAnimator valueAnimator;
            boolean z14 = (i14 & 2) != 0 && (t14.m49807p() || canScrollChildren(coordinatorLayout, t14, view));
            if (z14 && (valueAnimator = this.offsetAnimator) != null) {
                valueAnimator.cancel();
            }
            this.lastNestedScrollingChildRef = null;
            this.lastStartedType = i15;
            return z14;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, @NonNull T t14, View view, int i14) {
            if (this.lastStartedType == 0 || i14 == 1) {
                snapToChildIfNeeded(coordinatorLayout, t14);
                if (t14.m49807p()) {
                    t14.m49816y(t14.m49790B(view));
                }
            }
            this.lastNestedScrollingChildRef = new WeakReference<>(view);
        }

        @Override // com.google.android.material.appbar.AbstractC18840d
        public int setHeaderTopBottomOffset(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t14, int i14, int i15, int i16) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            int i17 = 0;
            if (i15 == 0 || topBottomOffsetForScrollingSibling < i15 || topBottomOffsetForScrollingSibling > i16) {
                this.offsetDelta = 0;
            } else {
                int iM85883b = C28834a.m85883b(i14, i15, i16);
                if (topBottomOffsetForScrollingSibling != iM85883b) {
                    int iInterpolateOffset = t14.m49801j() ? interpolateOffset(t14, iM85883b) : iM85883b;
                    boolean topAndBottomOffset = setTopAndBottomOffset(iInterpolateOffset);
                    int i18 = topBottomOffsetForScrollingSibling - iM85883b;
                    this.offsetDelta = iM85883b - iInterpolateOffset;
                    if (topAndBottomOffset) {
                        while (i17 < t14.getChildCount()) {
                            C18829e c18829e = (C18829e) t14.getChildAt(i17).getLayoutParams();
                            AbstractC18827c abstractC18827cM49832b = c18829e.m49832b();
                            if (abstractC18827cM49832b != null && (c18829e.m49833c() & 1) != 0) {
                                abstractC18827cM49832b.mo49829a(t14, t14.getChildAt(i17), getTopAndBottomOffset());
                            }
                            i17++;
                        }
                    }
                    if (!topAndBottomOffset && t14.m49801j()) {
                        coordinatorLayout.m16156f(t14);
                    }
                    t14.m49808q(getTopAndBottomOffset());
                    updateAppBarLayoutDrawableState(coordinatorLayout, t14, iM85883b, iM85883b < topBottomOffsetForScrollingSibling ? -1 : 1, false);
                    i17 = i18;
                }
            }
            updateAccessibilityActions(coordinatorLayout, t14);
            return i17;
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new C18819a();

            /* renamed from: f */
            public boolean f61332f;

            /* renamed from: g */
            public boolean f61333g;

            /* renamed from: h */
            public int f61334h;

            /* renamed from: i */
            public float f61335i;

            /* renamed from: j */
            public boolean f61336j;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState$a */
            public class C18819a implements Parcelable.ClassLoaderCreator<SavedState> {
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

            public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f61332f = parcel.readByte() != 0;
                this.f61333g = parcel.readByte() != 0;
                this.f61334h = parcel.readInt();
                this.f61335i = parcel.readFloat();
                this.f61336j = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(@NonNull Parcel parcel, int i14) {
                super.writeToParcel(parcel, i14);
                parcel.writeByte(this.f61332f ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f61333g ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f61334h);
                parcel.writeFloat(this.f61335i);
                parcel.writeByte(this.f61336j ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }

        public void setDragCallback(AbstractC18824e abstractC18824e) {
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.AbstractC18840d, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i14) {
            return super.onLayoutChild(coordinatorLayout, (CoordinatorLayout) appBarLayout, i14);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i14, int i15, int i16, int i17) {
            return super.onMeasureChild(coordinatorLayout, (CoordinatorLayout) appBarLayout, i14, i15, i16, i17);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i14, int i15, int[] iArr, int i16) {
            super.onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i14, i15, iArr, i16);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i14, int i15, int i16, int i17, int i18, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i14, i15, i16, i17, i18, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, (CoordinatorLayout) appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout) {
            return super.onSaveInstanceState(coordinatorLayout, (CoordinatorLayout) appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, View view2, int i14, int i15) {
            return super.onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, view2, i14, i15);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i14) {
            super.onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i14);
        }

        @Override // com.google.android.material.appbar.AbstractC18840d, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public /* bridge */ /* synthetic */ boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            return super.onTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void setDragCallback(BaseBehavior.AbstractC18824e abstractC18824e) {
            super.setDragCallback(abstractC18824e);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z14) {
            super.setHorizontalOffsetEnabled(z14);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i14) {
            return super.setLeftAndRightOffset(i14);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i14) {
            return super.setTopAndBottomOffset(i14);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z14) {
            super.setVerticalOffsetEnabled(z14);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends AbstractC18841e {
        public ScrollingViewBehavior() {
        }

        /* renamed from: k */
        public static int m49822k(@NonNull AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC3722c abstractC3722cM16185f = ((CoordinatorLayout.C3725f) appBarLayout.getLayoutParams()).m16185f();
            if (abstractC3722cM16185f instanceof BaseBehavior) {
                return ((BaseBehavior) abstractC3722cM16185f).getTopBottomOffsetForScrollingSibling();
            }
            return 0;
        }

        @Override // com.google.android.material.appbar.AbstractC18841e
        /* renamed from: c */
        public float mo49824c(View view) {
            int i14;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iM49822k = m49822k(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iM49822k > downNestedPreScrollRange) && (i14 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iM49822k / i14) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.AbstractC18841e
        /* renamed from: e */
        public int mo49825e(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo49825e(view);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.AbstractC18841e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public AppBarLayout mo49823a(@NonNull List<View> list) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                View view = list.get(i14);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        /* renamed from: l */
        public final void m49827l(@NonNull View view, @NonNull View view2) {
            CoordinatorLayout.AbstractC3722c abstractC3722cM16185f = ((CoordinatorLayout.C3725f) view2.getLayoutParams()).m16185f();
            if (abstractC3722cM16185f instanceof BaseBehavior) {
                C46023c1.m144992Y(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC3722cM16185f).offsetDelta) + m49873f()) - m49871b(view2));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        /* renamed from: m */
        public final void m49828m(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m49807p()) {
                    appBarLayout.m49816y(appBarLayout.m49790B(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            m49827l(view, view2);
            m49828m(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public void onDependentViewRemoved(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            if (view2 instanceof AppBarLayout) {
                C46023c1.m145009h0(coordinatorLayout, C53645j.a.f214893q.m168224b());
                C46023c1.m145009h0(coordinatorLayout, C53645j.a.f214894r.m168224b());
                C46023c1.m145021n0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.C18842f, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i14) {
            return super.onLayoutChild(coordinatorLayout, view, i14);
        }

        @Override // com.google.android.material.appbar.AbstractC18841e, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public /* bridge */ /* synthetic */ boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i14, int i15, int i16, int i17) {
            return super.onMeasureChild(coordinatorLayout, view, i14, i15, i16, i17);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onRequestChildRectangleOnScreen(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z14) {
            AppBarLayout appBarLayoutMo49823a = mo49823a(coordinatorLayout.m16162l(view));
            if (appBarLayoutMo49823a != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f61409a;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutMo49823a.m49813v(false, !z14);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z14) {
            super.setHorizontalOffsetEnabled(z14);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i14) {
            return super.setLeftAndRightOffset(i14);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i14) {
            return super.setTopAndBottomOffset(i14);
        }

        @Override // com.google.android.material.appbar.C18842f
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z14) {
            super.setVerticalOffsetEnabled(z14);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.ScrollingViewBehavior_Layout);
            m49874h(typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    public class C18825a implements InterfaceC46050j0 {
        public C18825a() {
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            return AppBarLayout.this.m49809r(c46032e2);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    public interface InterfaceC18826b<T extends AppBarLayout> {
        void onOffsetChanged(T t14, int i14);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    public static abstract class AbstractC18827c {
        /* renamed from: a */
        public abstract void mo49829a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f14);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    public static class C18828d extends AbstractC18827c {

        /* renamed from: a */
        public final Rect f61350a = new Rect();

        /* renamed from: b */
        public final Rect f61351b = new Rect();

        /* renamed from: b */
        public static void m49830b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC18827c
        /* renamed from: a */
        public void mo49829a(@NonNull AppBarLayout appBarLayout, @NonNull View view, float f14) {
            m49830b(this.f61350a, appBarLayout, view);
            float fAbs = this.f61350a.top - Math.abs(f14);
            if (fAbs > 0.0f) {
                C46023c1.m145035u0(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float fM85882a = 1.0f - C28834a.m85882a(Math.abs(fAbs / this.f61350a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f61350a.height() * 0.3f) * (1.0f - (fM85882a * fM85882a)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f61351b);
            this.f61351b.offset(0, (int) (-fHeight));
            C46023c1.m145035u0(view, this.f61351b);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$f */
    public interface InterfaceC18830f {
        /* renamed from: a */
        void m49838a(float f14, int i14);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$g */
    public interface InterfaceC18831g extends InterfaceC18826b<AppBarLayout> {
    }

    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.appBarLayoutStyle);
    }

    /* renamed from: a */
    public static /* synthetic */ void m49787a(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.m51284a0(fFloatValue);
        Drawable drawable = appBarLayout.f61330y;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).m51284a0(fFloatValue);
        }
        Iterator<InterfaceC18830f> it = appBarLayout.f61326u.iterator();
        while (it.hasNext()) {
            it.next().m49838a(fFloatValue, materialShapeDrawable.m51259A());
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m49788b(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.setAlpha(iFloatValue);
        for (InterfaceC18830f interfaceC18830f : appBarLayout.f61326u) {
            if (materialShapeDrawable.m51315x() != null) {
                interfaceC18830f.m49838a(0.0f, materialShapeDrawable.m51315x().withAlpha(iFloatValue).getDefaultColor());
            }
        }
    }

    /* renamed from: A */
    public final boolean m49789A() {
        return this.f61330y != null && getTopInset() > 0;
    }

    /* renamed from: B */
    public boolean m49790B(View view) {
        View viewM49797f = m49797f(view);
        if (viewM49797f != null) {
            view = viewM49797f;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* renamed from: C */
    public final boolean m49791C() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !C46023c1.m145038w(childAt)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    public final void m49792D(float f14, float f15) {
        ValueAnimator valueAnimator = this.f61324s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f14, f15);
        this.f61324s = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f61327v);
        this.f61324s.setInterpolator(this.f61328w);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f61325t;
        if (animatorUpdateListener != null) {
            this.f61324s.addUpdateListener(animatorUpdateListener);
        }
        this.f61324s.start();
    }

    /* renamed from: E */
    public final void m49793E() {
        setWillNotDraw(!m49789A());
    }

    /* renamed from: c */
    public void m49794c(InterfaceC18826b interfaceC18826b) {
        if (this.f61316k == null) {
            this.f61316k = new ArrayList();
        }
        if (interfaceC18826b == null || this.f61316k.contains(interfaceC18826b)) {
            return;
        }
        this.f61316k.add(interfaceC18826b);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C18829e;
    }

    /* renamed from: d */
    public void m49795d(InterfaceC18831g interfaceC18831g) {
        m49794c(interfaceC18831g);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (m49789A()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f61309d);
            this.f61330y.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f61330y;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public final void m49796e() {
        WeakReference<View> weakReference = this.f61322q;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f61322q = null;
    }

    /* renamed from: f */
    public final View m49797f(View view) {
        int i14;
        if (this.f61322q == null && (i14 = this.f61321p) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i14) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f61321p);
            }
            if (viewFindViewById != null) {
                this.f61322q = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f61322q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18829e generateDefaultLayoutParams() {
        return new C18829e(-1, -2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC3721b
    @NonNull
    public CoordinatorLayout.AbstractC3722c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f61308A = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int iM144955A;
        int i14 = this.f61311f;
        if (i14 != -1) {
            return i14;
        }
        int i15 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C18829e c18829e = (C18829e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i16 = c18829e.f61352a;
                if ((i16 & 5) != 5) {
                    if (i15 > 0) {
                        break;
                    }
                } else {
                    int i17 = ((LinearLayout.LayoutParams) c18829e).topMargin + ((LinearLayout.LayoutParams) c18829e).bottomMargin;
                    if ((i16 & 8) != 0) {
                        iM144955A = C46023c1.m144955A(childAt);
                    } else if ((i16 & 2) != 0) {
                        iM144955A = measuredHeight - C46023c1.m144955A(childAt);
                    } else {
                        iMin = i17 + measuredHeight;
                        if (childCount == 0 && C46023c1.m145038w(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i15 += iMin;
                    }
                    iMin = i17 + iM144955A;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i15 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i15);
        this.f61311f = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i14 = this.f61312g;
        if (i14 != -1) {
            return i14;
        }
        int childCount = getChildCount();
        int i15 = 0;
        int iM144955A = 0;
        while (true) {
            if (i15 >= childCount) {
                break;
            }
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C18829e c18829e = (C18829e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c18829e).topMargin + ((LinearLayout.LayoutParams) c18829e).bottomMargin;
                int i16 = c18829e.f61352a;
                if ((i16 & 1) == 0) {
                    break;
                }
                iM144955A += measuredHeight;
                if ((i16 & 2) != 0) {
                    iM144955A -= C46023c1.m144955A(childAt);
                    break;
                }
            }
            i15++;
        }
        int iMax = Math.max(0, iM144955A);
        this.f61312g = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f61321p;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iM144955A = C46023c1.m144955A(this);
        if (iM144955A == 0) {
            int childCount = getChildCount();
            iM144955A = childCount >= 1 ? C46023c1.m144955A(getChildAt(childCount - 1)) : 0;
            if (iM144955A == 0) {
                return getHeight() / 3;
            }
        }
        return (iM144955A * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f61314i;
    }

    public Drawable getStatusBarForeground() {
        return this.f61330y;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        C46032e2 c46032e2 = this.f61315j;
        if (c46032e2 != null) {
            return c46032e2.m145185m();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i14 = this.f61310e;
        if (i14 != -1) {
            return i14;
        }
        int childCount = getChildCount();
        int i15 = 0;
        int iM144955A = 0;
        while (true) {
            if (i15 >= childCount) {
                break;
            }
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C18829e c18829e = (C18829e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i16 = c18829e.f61352a;
                if ((i16 & 1) == 0) {
                    break;
                }
                iM144955A += measuredHeight + ((LinearLayout.LayoutParams) c18829e).topMargin + ((LinearLayout.LayoutParams) c18829e).bottomMargin;
                if (i15 == 0 && C46023c1.m145038w(childAt)) {
                    iM144955A -= getTopInset();
                }
                if ((i16 & 2) != 0) {
                    iM144955A -= C46023c1.m144955A(childAt);
                    break;
                }
            }
            i15++;
        }
        int iMax = Math.max(0, iM144955A);
        this.f61310e = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C18829e generateLayoutParams(AttributeSet attributeSet) {
        return new C18829e(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C18829e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new C18829e((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C18829e((ViewGroup.MarginLayoutParams) layoutParams) : new C18829e(layoutParams);
    }

    /* renamed from: j */
    public boolean m49801j() {
        return this.f61313h;
    }

    /* renamed from: k */
    public final boolean m49802k() {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            if (((C18829e) getChildAt(i14).getLayoutParams()).m49835e()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public boolean m49803l() {
        return getTotalScrollRange() != 0;
    }

    /* renamed from: m */
    public final void m49804m(final MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.setAlpha(this.f61319n ? SuggestionResultType.REGION : 0);
        materialShapeDrawable.m51285b0(this.f61323r);
        this.f61325t = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.m49788b(this.f61401d, materialShapeDrawable, valueAnimator);
            }
        };
    }

    /* renamed from: n */
    public final void m49805n(Context context, final MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.m51275Q(context);
        this.f61325t = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.m49787a(this.f61399d, materialShapeDrawable, valueAnimator);
            }
        };
    }

    /* renamed from: o */
    public final void m49806o() {
        Behavior behavior = this.f61308A;
        BaseBehavior.SavedState savedStateSaveScrollState = (behavior == null || this.f61310e == -1 || this.f61314i != 0) ? null : behavior.saveScrollState(AbsSavedState.f21424e, this);
        this.f61310e = -1;
        this.f61311f = -1;
        this.f61312g = -1;
        if (savedStateSaveScrollState != null) {
            this.f61308A.restoreScrollState(savedStateSaveScrollState, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269167e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i14) {
        if (this.f61329x == null) {
            this.f61329x = new int[4];
        }
        int[] iArr = this.f61329x;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + iArr.length);
        boolean z14 = this.f61318m;
        int i15 = C18818R.attr.state_liftable;
        if (!z14) {
            i15 = -i15;
        }
        iArr[0] = i15;
        iArr[1] = (z14 && this.f61319n) ? C18818R.attr.state_lifted : -C18818R.attr.state_lifted;
        int i16 = C18818R.attr.state_collapsible;
        if (!z14) {
            i16 = -i16;
        }
        iArr[2] = i16;
        iArr[3] = (z14 && this.f61319n) ? C18818R.attr.state_collapsed : -C18818R.attr.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m49796e();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        boolean z15 = true;
        if (C46023c1.m145038w(this) && m49791C()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C46023c1.m144992Y(getChildAt(childCount), topInset);
            }
        }
        m49806o();
        this.f61313h = false;
        int childCount2 = getChildCount();
        int i18 = 0;
        while (true) {
            if (i18 >= childCount2) {
                break;
            }
            if (((C18829e) getChildAt(i18).getLayoutParams()).m49834d() != null) {
                this.f61313h = true;
                break;
            }
            i18++;
        }
        Drawable drawable = this.f61330y;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f61317l) {
            return;
        }
        if (!this.f61320o && !m49802k()) {
            z15 = false;
        }
        m49815x(z15);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        int mode = View.MeasureSpec.getMode(i15);
        if (mode != 1073741824 && C46023c1.m145038w(this) && m49791C()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C28834a.m85883b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i15));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m49806o();
    }

    /* renamed from: p */
    public boolean m49807p() {
        return this.f61320o;
    }

    /* renamed from: q */
    public void m49808q(int i14) {
        this.f61309d = i14;
        if (!willNotDraw()) {
            C46023c1.m145003e0(this);
        }
        List<InterfaceC18826b> list = this.f61316k;
        if (list != null) {
            int size = list.size();
            for (int i15 = 0; i15 < size; i15++) {
                InterfaceC18826b interfaceC18826b = this.f61316k.get(i15);
                if (interfaceC18826b != null) {
                    interfaceC18826b.onOffsetChanged(this, i14);
                }
            }
        }
    }

    /* renamed from: r */
    public C46032e2 m49809r(C46032e2 c46032e2) {
        C46032e2 c46032e22 = C46023c1.m145038w(this) ? c46032e2 : null;
        if (!C42821d.m135045a(this.f61315j, c46032e22)) {
            this.f61315j = c46032e22;
            m49793E();
            requestLayout();
        }
        return c46032e2;
    }

    /* renamed from: s */
    public void m49810s(InterfaceC18826b interfaceC18826b) {
        List<InterfaceC18826b> list = this.f61316k;
        if (list == null || interfaceC18826b == null) {
            return;
        }
        list.remove(interfaceC18826b);
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        C85709g.m269166d(this, f14);
    }

    public void setExpanded(boolean z14) {
        m49813v(z14, C46023c1.m144986S(this));
    }

    public void setLiftOnScroll(boolean z14) {
        this.f61320o = z14;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f61321p = -1;
        if (view == null) {
            m49796e();
        } else {
            this.f61322q = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i14) {
        this.f61321p = i14;
        m49796e();
    }

    public void setLiftableOverrideEnabled(boolean z14) {
        this.f61317l = z14;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i14) {
        if (i14 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i14);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f61330y;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f61330y = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f61330y.setState(getDrawableState());
                }
                C21209a.m62330m(this.f61330y, C46023c1.m145044z(this));
                this.f61330y.setVisible(getVisibility() == 0, false);
                this.f61330y.setCallback(this);
            }
            m49793E();
            C46023c1.m145003e0(this);
        }
    }

    public void setStatusBarForegroundColor(int i14) {
        setStatusBarForeground(new ColorDrawable(i14));
    }

    public void setStatusBarForegroundResource(int i14) {
        setStatusBarForeground(C31123a.m92802b(getContext(), i14));
    }

    @Deprecated
    public void setTargetElevation(float f14) throws Resources.NotFoundException {
        C18844h.m49888b(this, f14);
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
        boolean z14 = i14 == 0;
        Drawable drawable = this.f61330y;
        if (drawable != null) {
            drawable.setVisible(z14, false);
        }
    }

    /* renamed from: t */
    public void m49811t(InterfaceC18831g interfaceC18831g) {
        m49810s(interfaceC18831g);
    }

    /* renamed from: u */
    public void m49812u() {
        this.f61314i = 0;
    }

    /* renamed from: v */
    public void m49813v(boolean z14, boolean z15) {
        m49814w(z14, z15, true);
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f61330y;
    }

    /* renamed from: w */
    public final void m49814w(boolean z14, boolean z15, boolean z16) {
        this.f61314i = (z14 ? 1 : 2) | (z15 ? 4 : 0) | (z16 ? 8 : 0);
        requestLayout();
    }

    /* renamed from: x */
    public final boolean m49815x(boolean z14) {
        if (this.f61318m == z14) {
            return false;
        }
        this.f61318m = z14;
        refreshDrawableState();
        return true;
    }

    /* renamed from: y */
    public boolean m49816y(boolean z14) {
        return m49817z(z14, !this.f61317l);
    }

    /* renamed from: z */
    public boolean m49817z(boolean z14, boolean z15) {
        if (!z15 || this.f61319n == z14) {
            return false;
        }
        this.f61319n = z14;
        refreshDrawableState();
        if (!this.f61320o || !(getBackground() instanceof MaterialShapeDrawable)) {
            return true;
        }
        if (this.f61323r != null) {
            m49792D(z14 ? 0.0f : 255.0f, z14 ? 255.0f : 0.0f);
            return true;
        }
        m49792D(z14 ? 0.0f : this.f61331z, z14 ? this.f61331z : 0.0f);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        int i15 = f61307B;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f61310e = -1;
        this.f61311f = -1;
        this.f61312g = -1;
        this.f61314i = 0;
        this.f61326u = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            C18844h.m49887a(this);
        }
        C18844h.m49889c(this, attributeSet, i14, i15);
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.AppBarLayout, i14, i15, new int[0]);
        C46023c1.m145029r0(this, typedArrayM51108i.getDrawable(C18818R.styleable.AppBarLayout_android_background));
        ColorStateList colorStateListM245190a = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.AppBarLayout_liftOnScrollColor);
        this.f61323r = colorStateListM245190a;
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m51285b0(ColorStateList.valueOf(colorDrawable.getColor()));
            if (colorStateListM245190a != null) {
                m49804m(materialShapeDrawable);
            } else {
                m49805n(context2, materialShapeDrawable);
            }
            C46023c1.m145029r0(this, materialShapeDrawable);
        }
        this.f61327v = C73236a.m230851f(context2, C18818R.attr.motionDurationMedium2, getResources().getInteger(C18818R.integer.app_bar_elevation_anim_duration));
        this.f61328w = C73236a.m230852g(context2, C18818R.attr.motionEasingStandardInterpolator, C32369a.f121740a);
        if (typedArrayM51108i.hasValue(C18818R.styleable.AppBarLayout_expanded)) {
            m49814w(typedArrayM51108i.getBoolean(C18818R.styleable.AppBarLayout_expanded, false), false, false);
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.AppBarLayout_elevation)) {
            C18844h.m49888b(this, typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.AppBarLayout_elevation, 0));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.AppBarLayout_android_keyboardNavigationCluster)) {
            setKeyboardNavigationCluster(typedArrayM51108i.getBoolean(C18818R.styleable.AppBarLayout_android_keyboardNavigationCluster, false));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.AppBarLayout_android_touchscreenBlocksFocus)) {
            setTouchscreenBlocksFocus(typedArrayM51108i.getBoolean(C18818R.styleable.AppBarLayout_android_touchscreenBlocksFocus, false));
        }
        this.f61331z = getResources().getDimension(C18818R.dimen.design_appbar_elevation);
        this.f61320o = typedArrayM51108i.getBoolean(C18818R.styleable.AppBarLayout_liftOnScroll, false);
        this.f61321p = typedArrayM51108i.getResourceId(C18818R.styleable.AppBarLayout_liftOnScrollTargetViewId, -1);
        setStatusBarForeground(typedArrayM51108i.getDrawable(C18818R.styleable.AppBarLayout_statusBarForeground));
        typedArrayM51108i.recycle();
        C46023c1.m144960C0(this, new C18825a());
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$e */
    public static class C18829e extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public int f61352a;

        /* renamed from: b */
        public AbstractC18827c f61353b;

        /* renamed from: c */
        public Interpolator f61354c;

        public C18829e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61352a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.AppBarLayout_Layout);
            this.f61352a = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            m49836f(typedArrayObtainStyledAttributes.getInt(C18818R.styleable.AppBarLayout_Layout_layout_scrollEffect, 0));
            if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f61354c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public final AbstractC18827c m49831a(int i14) {
            if (i14 != 1) {
                return null;
            }
            return new C18828d();
        }

        /* renamed from: b */
        public AbstractC18827c m49832b() {
            return this.f61353b;
        }

        /* renamed from: c */
        public int m49833c() {
            return this.f61352a;
        }

        /* renamed from: d */
        public Interpolator m49834d() {
            return this.f61354c;
        }

        /* renamed from: e */
        public boolean m49835e() {
            int i14 = this.f61352a;
            return (i14 & 1) == 1 && (i14 & 10) != 0;
        }

        /* renamed from: f */
        public void m49836f(int i14) {
            this.f61353b = m49831a(i14);
        }

        /* renamed from: g */
        public void m49837g(int i14) {
            this.f61352a = i14;
        }

        public C18829e(int i14, int i15) {
            super(i14, i15);
            this.f61352a = 1;
        }

        public C18829e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61352a = 1;
        }

        public C18829e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f61352a = 1;
        }

        public C18829e(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61352a = 1;
        }
    }
}
