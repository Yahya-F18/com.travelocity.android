package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.C3718R;
import androidx.customview.view.AbsSavedState;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.google.android.material.card.MaterialCardView;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p005a3.C0149a;
import p167d3.C21209a;
import p397l3.C42821d;
import p397l3.C42825h;
import p397l3.InterfaceC42823f;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46046i0;
import p423m3.C46089t;
import p423m3.InterfaceC46038g0;
import p423m3.InterfaceC46042h0;
import p423m3.InterfaceC46050j0;
import p797z2.C86532a;
import p797z2.C86533b;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC46038g0, InterfaceC46042h0 {

    /* renamed from: A */
    public static final Comparator<View> f20971A;

    /* renamed from: B */
    public static final InterfaceC42823f<Rect> f20972B;

    /* renamed from: x */
    public static final String f20973x;

    /* renamed from: y */
    public static final Class<?>[] f20974y;

    /* renamed from: z */
    public static final ThreadLocal<Map<String, Constructor<AbstractC3722c>>> f20975z;

    /* renamed from: d */
    public final List<View> f20976d;

    /* renamed from: e */
    public final C86532a<View> f20977e;

    /* renamed from: f */
    public final List<View> f20978f;

    /* renamed from: g */
    public final List<View> f20979g;

    /* renamed from: h */
    public Paint f20980h;

    /* renamed from: i */
    public final int[] f20981i;

    /* renamed from: j */
    public final int[] f20982j;

    /* renamed from: k */
    public boolean f20983k;

    /* renamed from: l */
    public boolean f20984l;

    /* renamed from: m */
    public int[] f20985m;

    /* renamed from: n */
    public View f20986n;

    /* renamed from: o */
    public View f20987o;

    /* renamed from: p */
    public ViewTreeObserverOnPreDrawListenerC3726g f20988p;

    /* renamed from: q */
    public boolean f20989q;

    /* renamed from: r */
    public C46032e2 f20990r;

    /* renamed from: s */
    public boolean f20991s;

    /* renamed from: t */
    public Drawable f20992t;

    /* renamed from: u */
    public ViewGroup.OnHierarchyChangeListener f20993u;

    /* renamed from: v */
    public InterfaceC46050j0 f20994v;

    /* renamed from: w */
    public final C46046i0 f20995w;

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    public class C3720a implements InterfaceC46050j0 {
        public C3720a() {
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            return CoordinatorLayout.this.m16151Q(c46032e2);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    public interface InterfaceC3721b {
        @NonNull
        AbstractC3722c getBehavior();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    public static abstract class AbstractC3722c<V extends View> {
        public AbstractC3722c() {
        }

        public static Object getTag(@NonNull View view) {
            return ((C3725f) view.getLayoutParams()).f21016r;
        }

        public static void setTag(@NonNull View view, Object obj) {
            ((C3725f) view.getLayoutParams()).f21016r = obj;
        }

        public boolean blocksInteractionBelow(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14) {
            return getScrimOpacity(coordinatorLayout, v14) > 0.0f;
        }

        public boolean getInsetDodgeRect(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull Rect rect) {
            return false;
        }

        public int getScrimColor(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14) {
            return DefaultPolylineConfiguration.color;
        }

        public float getScrimOpacity(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14) {
            return 0.0f;
        }

        public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view) {
            return false;
        }

        public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view) {
            return false;
        }

        public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
            return false;
        }

        public boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14, int i15, int i16, int i17) {
            return false;
        }

        public boolean onNestedFling(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, float f14, float f15, boolean z14) {
            return false;
        }

        public boolean onNestedPreFling(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, float f14, float f15) {
            return false;
        }

        @Deprecated
        public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, @NonNull int[] iArr) {
        }

        @Deprecated
        public void onNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, int i16, int i17) {
        }

        @Deprecated
        public void onNestedScrollAccepted(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, @NonNull View view2, int i14) {
        }

        public boolean onRequestChildRectangleOnScreen(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull Rect rect, boolean z14) {
            return false;
        }

        public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, @NonNull View view2, int i14) {
            return false;
        }

        @Deprecated
        public void onStopNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view) {
        }

        public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public AbstractC3722c(Context context, AttributeSet attributeSet) {
        }

        public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, @NonNull int[] iArr, int i16) {
            if (i16 == 0) {
                onNestedPreScroll(coordinatorLayout, v14, view, i14, i15, iArr);
            }
        }

        @Deprecated
        public void onNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, int i16, int i17, int i18) {
            if (i18 == 0) {
                onNestedScroll(coordinatorLayout, v14, view, i14, i15, i16, i17);
            }
        }

        public void onNestedScrollAccepted(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, @NonNull View view2, int i14, int i15) {
            if (i15 == 0) {
                onNestedScrollAccepted(coordinatorLayout, v14, view, view2, i14);
            }
        }

        public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, @NonNull View view2, int i14, int i15) {
            if (i15 == 0) {
                return onStartNestedScroll(coordinatorLayout, v14, view, view2, i14);
            }
            return false;
        }

        public void onStopNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14) {
            if (i14 == 0) {
                onStopNestedScroll(coordinatorLayout, v14, view);
            }
        }

        public void onNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, int i16, int i17, int i18, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i16;
            iArr[1] = iArr[1] + i17;
            onNestedScroll(coordinatorLayout, v14, view, i14, i15, i16, i17, i18);
        }

        public void onDetachedFromLayoutParams() {
        }

        public void onAttachedToLayoutParams(@NonNull C3725f c3725f) {
        }

        @NonNull
        public C46032e2 onApplyWindowInsets(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull C46032e2 c46032e2) {
            return c46032e2;
        }

        public void onDependentViewRemoved(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view) {
        }

        public void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull Parcelable parcelable) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    public @interface InterfaceC3723d {
        Class<? extends AbstractC3722c> value();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    public class ViewGroupOnHierarchyChangeListenerC3724e implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroupOnHierarchyChangeListenerC3724e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f20993u;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m16141B(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f20993u;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    public class ViewTreeObserverOnPreDrawListenerC3726g implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC3726g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m16141B(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    public static class C3727h implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM144977L = C46023c1.m144977L(view);
            float fM144977L2 = C46023c1.m144977L(view2);
            if (fM144977L > fM144977L2) {
                return -1;
            }
            return fM144977L < fM144977L2 ? 1 : 0;
        }
    }

    static {
        Package r04 = CoordinatorLayout.class.getPackage();
        f20973x = r04 != null ? r04.getName() : null;
        f20971A = new C3727h();
        f20974y = new Class[]{Context.class, AttributeSet.class};
        f20975z = new ThreadLocal<>();
        f20972B = new C42825h(12);
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3718R.attr.coordinatorLayoutStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public static AbstractC3722c m16133E(Context context, AttributeSet attributeSet, String str) throws NoSuchMethodException, SecurityException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(TypeaheadConstants.DOT_VALUE)) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f20973x;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<AbstractC3722c>>> threadLocal = f20975z;
            Map<String, Constructor<AbstractC3722c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<AbstractC3722c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f20974y);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e14) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e14);
        }
    }

    /* renamed from: I */
    public static void m16134I(@NonNull Rect rect) {
        rect.setEmpty();
        f20972B.mo135052b(rect);
    }

    /* renamed from: L */
    public static int m16135L(int i14) {
        if (i14 == 0) {
            return 17;
        }
        return i14;
    }

    /* renamed from: M */
    public static int m16136M(int i14) {
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        return (i14 & 112) == 0 ? i14 | 48 : i14;
    }

    /* renamed from: N */
    public static int m16137N(int i14) {
        return i14 == 0 ? MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END : i14;
    }

    @NonNull
    /* renamed from: a */
    public static Rect m16138a() {
        Rect rectMo135051a = f20972B.mo135051a();
        return rectMo135051a == null ? new Rect() : rectMo135051a;
    }

    /* renamed from: c */
    public static int m16139c(int i14, int i15, int i16) {
        return i14 < i15 ? i15 : i14 > i16 ? i16 : i14;
    }

    /* renamed from: A */
    public void m16140A(View view, int i14) {
        AbstractC3722c abstractC3722cM16185f;
        C3725f c3725f = (C3725f) view.getLayoutParams();
        if (c3725f.f21009k != null) {
            Rect rectM16138a = m16138a();
            Rect rectM16138a2 = m16138a();
            Rect rectM16138a3 = m16138a();
            m16164n(c3725f.f21009k, rectM16138a);
            m16161k(view, false, rectM16138a2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m16166p(view, i14, rectM16138a, rectM16138a3, c3725f, measuredWidth, measuredHeight);
            boolean z14 = (rectM16138a3.left == rectM16138a2.left && rectM16138a3.top == rectM16138a2.top) ? false : true;
            m16154d(c3725f, rectM16138a3, measuredWidth, measuredHeight);
            int i15 = rectM16138a3.left - rectM16138a2.left;
            int i16 = rectM16138a3.top - rectM16138a2.top;
            if (i15 != 0) {
                C46023c1.m144991X(view, i15);
            }
            if (i16 != 0) {
                C46023c1.m144992Y(view, i16);
            }
            if (z14 && (abstractC3722cM16185f = c3725f.m16185f()) != null) {
                abstractC3722cM16185f.onDependentViewChanged(this, view, c3725f.f21009k);
            }
            m16134I(rectM16138a);
            m16134I(rectM16138a2);
            m16134I(rectM16138a3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16141B(int r18) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m16141B(int):void");
    }

    /* renamed from: C */
    public void m16142C(@NonNull View view, int i14) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        if (c3725f.m16180a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c3725f.f21009k;
        if (view2 != null) {
            m16174x(view, view2, i14);
            return;
        }
        int i15 = c3725f.f21003e;
        if (i15 >= 0) {
            m16175y(view, i15, i14);
        } else {
            m16173w(view, i14);
        }
    }

    /* renamed from: D */
    public void m16143D(View view, int i14, int i15, int i16, int i17) {
        measureChildWithMargins(view, i14, i15, i16, i17);
    }

    /* renamed from: F */
    public final boolean m16144F(MotionEvent motionEvent, int i14) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f20978f;
        m16170t(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zOnInterceptTouchEvent = false;
        boolean z14 = false;
        for (int i15 = 0; i15 < size; i15++) {
            View view = list.get(i15);
            C3725f c3725f = (C3725f) view.getLayoutParams();
            AbstractC3722c abstractC3722cM16185f = c3725f.m16185f();
            if (!(zOnInterceptTouchEvent || z14) || actionMasked == 0) {
                if (!zOnInterceptTouchEvent && abstractC3722cM16185f != null) {
                    if (i14 == 0) {
                        zOnInterceptTouchEvent = abstractC3722cM16185f.onInterceptTouchEvent(this, view, motionEvent);
                    } else if (i14 == 1) {
                        zOnInterceptTouchEvent = abstractC3722cM16185f.onTouchEvent(this, view, motionEvent);
                    }
                    if (zOnInterceptTouchEvent) {
                        this.f20986n = view;
                    }
                }
                boolean zM16182c = c3725f.m16182c();
                boolean zM16188i = c3725f.m16188i(this, view);
                z14 = zM16188i && !zM16182c;
                if (zM16188i && !z14) {
                    break;
                }
            } else if (abstractC3722cM16185f != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i14 == 0) {
                    abstractC3722cM16185f.onInterceptTouchEvent(this, view, motionEventObtain);
                } else if (i14 == 1) {
                    abstractC3722cM16185f.onTouchEvent(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zOnInterceptTouchEvent;
    }

    /* renamed from: G */
    public final void m16145G() {
        this.f20976d.clear();
        this.f20977e.m271561c();
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C3725f c3725fM16169s = m16169s(childAt);
            c3725fM16169s.m16183d(this, childAt);
            this.f20977e.m271560b(childAt);
            for (int i15 = 0; i15 < childCount; i15++) {
                if (i15 != i14) {
                    View childAt2 = getChildAt(i15);
                    if (c3725fM16169s.m16181b(this, childAt, childAt2)) {
                        if (!this.f20977e.m271562d(childAt2)) {
                            this.f20977e.m271560b(childAt2);
                        }
                        this.f20977e.m271559a(childAt2, childAt);
                    }
                }
            }
        }
        this.f20976d.addAll(this.f20977e.m271567i());
        Collections.reverse(this.f20976d);
    }

    /* renamed from: H */
    public void m16146H(View view, Rect rect) {
        ((C3725f) view.getLayoutParams()).m16196q(rect);
    }

    /* renamed from: J */
    public void m16147J() {
        if (this.f20984l && this.f20988p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f20988p);
        }
        this.f20989q = false;
    }

    /* renamed from: K */
    public final void m16148K(boolean z14) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            AbstractC3722c abstractC3722cM16185f = ((C3725f) childAt.getLayoutParams()).m16185f();
            if (abstractC3722cM16185f != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z14) {
                    abstractC3722cM16185f.onInterceptTouchEvent(this, childAt, motionEventObtain);
                } else {
                    abstractC3722cM16185f.onTouchEvent(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            ((C3725f) getChildAt(i15).getLayoutParams()).m16192m();
        }
        this.f20986n = null;
        this.f20983k = false;
    }

    /* renamed from: O */
    public final void m16149O(View view, int i14) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        int i15 = c3725f.f21007i;
        if (i15 != i14) {
            C46023c1.m144991X(view, i14 - i15);
            c3725f.f21007i = i14;
        }
    }

    /* renamed from: P */
    public final void m16150P(View view, int i14) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        int i15 = c3725f.f21008j;
        if (i15 != i14) {
            C46023c1.m144992Y(view, i14 - i15);
            c3725f.f21008j = i14;
        }
    }

    /* renamed from: Q */
    public final C46032e2 m16151Q(C46032e2 c46032e2) {
        if (C42821d.m135045a(this.f20990r, c46032e2)) {
            return c46032e2;
        }
        this.f20990r = c46032e2;
        boolean z14 = false;
        boolean z15 = c46032e2 != null && c46032e2.m145185m() > 0;
        this.f20991s = z15;
        if (!z15 && getBackground() == null) {
            z14 = true;
        }
        setWillNotDraw(z14);
        C46032e2 c46032e2M16155e = m16155e(c46032e2);
        requestLayout();
        return c46032e2M16155e;
    }

    /* renamed from: R */
    public final void m16152R() {
        if (!C46023c1.m145038w(this)) {
            C46023c1.m144960C0(this, null);
            return;
        }
        if (this.f20994v == null) {
            this.f20994v = new C3720a();
        }
        C46023c1.m144960C0(this, this.f20994v);
        setSystemUiVisibility(1280);
    }

    /* renamed from: b */
    public void m16153b() {
        if (this.f20984l) {
            if (this.f20988p == null) {
                this.f20988p = new ViewTreeObserverOnPreDrawListenerC3726g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f20988p);
        }
        this.f20989q = true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3725f) && super.checkLayoutParams(layoutParams);
    }

    /* renamed from: d */
    public final void m16154d(C3725f c3725f, Rect rect, int i14, int i15) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3725f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i14) - ((ViewGroup.MarginLayoutParams) c3725f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3725f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i15) - ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin));
        rect.set(iMax, iMax2, i14 + iMax, i15 + iMax2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean drawChild(android.graphics.Canvas r17, android.view.View r18, long r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C3725f) r2
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r2.f20999a
            if (r3 == 0) goto L8f
            float r3 = r3.getScrimOpacity(r0, r1)
            r4 = 0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L8f
            android.graphics.Paint r4 = r0.f20980h
            if (r4 != 0) goto L22
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r0.f20980h = r4
        L22:
            android.graphics.Paint r4 = r0.f20980h
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r2.f20999a
            int r2 = r2.getScrimColor(r0, r1)
            r4.setColor(r2)
            android.graphics.Paint r2 = r0.f20980h
            r4 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r4
            int r3 = java.lang.Math.round(r3)
            r4 = 0
            r5 = 255(0xff, float:3.57E-43)
            int r3 = m16139c(r3, r4, r5)
            r2.setAlpha(r3)
            int r2 = r17.save()
            boolean r3 = r1.isOpaque()
            if (r3 == 0) goto L65
            int r3 = r1.getLeft()
            float r5 = (float) r3
            int r3 = r1.getTop()
            float r6 = (float) r3
            int r3 = r1.getRight()
            float r7 = (float) r3
            int r3 = r1.getBottom()
            float r8 = (float) r3
            android.graphics.Region$Op r9 = android.graphics.Region.Op.DIFFERENCE
            r4 = r17
            r4.clipRect(r5, r6, r7, r8, r9)
        L65:
            int r3 = r0.getPaddingLeft()
            float r11 = (float) r3
            int r3 = r0.getPaddingTop()
            float r12 = (float) r3
            int r3 = r0.getWidth()
            int r4 = r0.getPaddingRight()
            int r3 = r3 - r4
            float r13 = (float) r3
            int r3 = r0.getHeight()
            int r4 = r0.getPaddingBottom()
            int r3 = r3 - r4
            float r14 = (float) r3
            android.graphics.Paint r15 = r0.f20980h
            r10 = r17
            r10.drawRect(r11, r12, r13, r14, r15)
            r4 = r10
            r4.restoreToCount(r2)
            goto L91
        L8f:
            r4 = r17
        L91:
            boolean r0 = super.drawChild(r17, r18, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f20992t;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final C46032e2 m16155e(C46032e2 c46032e2) {
        AbstractC3722c abstractC3722cM16185f;
        if (c46032e2.m145188q()) {
            return c46032e2;
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (C46023c1.m145038w(childAt) && (abstractC3722cM16185f = ((C3725f) childAt.getLayoutParams()).m16185f()) != null) {
                c46032e2 = abstractC3722cM16185f.onApplyWindowInsets(this, childAt, c46032e2);
                if (c46032e2.m145188q()) {
                    return c46032e2;
                }
            }
        }
        return c46032e2;
    }

    /* renamed from: f */
    public void m16156f(@NonNull View view) {
        List listM271565g = this.f20977e.m271565g(view);
        if (listM271565g == null || listM271565g.isEmpty()) {
            return;
        }
        for (int i14 = 0; i14 < listM271565g.size(); i14++) {
            View view2 = (View) listM271565g.get(i14);
            AbstractC3722c abstractC3722cM16185f = ((C3725f) view2.getLayoutParams()).m16185f();
            if (abstractC3722cM16185f != null) {
                abstractC3722cM16185f.onDependentViewChanged(this, view2, view);
            }
        }
    }

    /* renamed from: g */
    public void m16157g() {
        int childCount = getChildCount();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= childCount) {
                break;
            }
            if (m16171u(getChildAt(i14))) {
                z14 = true;
                break;
            }
            i14++;
        }
        if (z14 != this.f20989q) {
            if (z14) {
                m16153b();
            } else {
                m16147J();
            }
        }
    }

    public final List<View> getDependencySortedChildren() {
        m16145G();
        return Collections.unmodifiableList(this.f20976d);
    }

    public final C46032e2 getLastWindowInsets() {
        return this.f20990r;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f20995w.m145293a();
    }

    public Drawable getStatusBarBackground() {
        return this.f20992t;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C3725f generateDefaultLayoutParams() {
        return new C3725f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C3725f generateLayoutParams(AttributeSet attributeSet) {
        return new C3725f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C3725f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3725f ? new C3725f((C3725f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3725f((ViewGroup.MarginLayoutParams) layoutParams) : new C3725f(layoutParams);
    }

    /* renamed from: k */
    public void m16161k(View view, boolean z14, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z14) {
            m16164n(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @NonNull
    /* renamed from: l */
    public List<View> m16162l(@NonNull View view) {
        List<View> listM271566h = this.f20977e.m271566h(view);
        this.f20979g.clear();
        if (listM271566h != null) {
            this.f20979g.addAll(listM271566h);
        }
        return this.f20979g;
    }

    @NonNull
    /* renamed from: m */
    public List<View> m16163m(@NonNull View view) {
        List listM271565g = this.f20977e.m271565g(view);
        this.f20979g.clear();
        if (listM271565g != null) {
            this.f20979g.addAll(listM271565g);
        }
        return this.f20979g;
    }

    /* renamed from: n */
    public void m16164n(View view, Rect rect) {
        C86533b.m271570a(this, view, rect);
    }

    /* renamed from: o */
    public void m16165o(View view, int i14, Rect rect, Rect rect2) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m16166p(view, i14, rect, rect2, c3725f, measuredWidth, measuredHeight);
        m16154d(c3725f, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m16148K(false);
        if (this.f20989q) {
            if (this.f20988p == null) {
                this.f20988p = new ViewTreeObserverOnPreDrawListenerC3726g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f20988p);
        }
        if (this.f20990r == null && C46023c1.m145038w(this)) {
            C46023c1.m145015k0(this);
        }
        this.f20984l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m16148K(false);
        if (this.f20989q && this.f20988p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f20988p);
        }
        View view = this.f20987o;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f20984l = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f20991s || this.f20992t == null) {
            return;
        }
        C46032e2 c46032e2 = this.f20990r;
        int iM145185m = c46032e2 != null ? c46032e2.m145185m() : 0;
        if (iM145185m > 0) {
            this.f20992t.setBounds(0, 0, getWidth(), iM145185m);
            this.f20992t.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m16148K(true);
        }
        boolean zM16144F = m16144F(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM16144F;
        }
        m16148K(true);
        return zM16144F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        AbstractC3722c abstractC3722cM16185f;
        int iM145044z = C46023c1.m145044z(this);
        int size = this.f20976d.size();
        for (int i18 = 0; i18 < size; i18++) {
            View view = this.f20976d.get(i18);
            if (view.getVisibility() != 8 && ((abstractC3722cM16185f = ((C3725f) view.getLayoutParams()).m16185f()) == null || !abstractC3722cM16185f.onLayoutChild(this, view, iM145044z))) {
                m16142C(view, iM145044z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onNestedFling(android.view.View r12, float r13, float r14, boolean r15) {
        /*
            r11 = this;
            int r0 = r11.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L40
            android.view.View r6 = r11.getChildAt(r2)
            int r4 = r6.getVisibility()
            r5 = 8
            if (r4 != r5) goto L1b
        L15:
            r5 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            goto L38
        L1b:
            android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C3725f) r4
            boolean r5 = r4.m16189j(r1)
            if (r5 != 0) goto L28
            goto L15
        L28:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.m16185f()
            if (r4 == 0) goto L15
            r5 = r11
            r7 = r12
            r8 = r13
            r9 = r14
            r10 = r15
            boolean r11 = r4.onNestedFling(r5, r6, r7, r8, r9, r10)
            r3 = r3 | r11
        L38:
            int r2 = r2 + 1
            r11 = r5
            r12 = r7
            r13 = r8
            r14 = r9
            r15 = r10
            goto L7
        L40:
            r5 = r11
            if (r3 == 0) goto L47
            r11 = 1
            r5.m16141B(r11)
        L47:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedFling(android.view.View, float, float, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onNestedPreFling(android.view.View r11, float r12, float r13) {
        /*
            r10 = this;
            int r0 = r10.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L3d
            android.view.View r6 = r10.getChildAt(r2)
            int r4 = r6.getVisibility()
            r5 = 8
            if (r4 != r5) goto L1a
        L15:
            r5 = r10
            r7 = r11
            r8 = r12
            r9 = r13
            goto L36
        L1a:
            android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C3725f) r4
            boolean r5 = r4.m16189j(r1)
            if (r5 != 0) goto L27
            goto L15
        L27:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.m16185f()
            if (r4 == 0) goto L15
            r5 = r10
            r7 = r11
            r8 = r12
            r9 = r13
            boolean r10 = r4.onNestedPreFling(r5, r6, r7, r8, r9)
            r3 = r3 | r10
        L36:
            int r2 = r2 + 1
            r10 = r5
            r11 = r7
            r12 = r8
            r13 = r9
            goto L7
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedPreFling(android.view.View, float, float):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i14, int i15, int[] iArr) {
        onNestedPreScroll(view, i14, i15, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17) {
        onNestedScroll(view, i14, i15, i16, i17, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i14) {
        onNestedScrollAccepted(view, view2, i14, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        SparseArray<Parcelable> sparseArray = savedState.f20996f;
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            int id4 = childAt.getId();
            AbstractC3722c abstractC3722cM16185f = m16169s(childAt).m16185f();
            if (id4 != -1 && abstractC3722cM16185f != null && (parcelable2 = sparseArray.get(id4)) != null) {
                abstractC3722cM16185f.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            int id4 = childAt.getId();
            AbstractC3722c abstractC3722cM16185f = ((C3725f) childAt.getLayoutParams()).m16185f();
            if (id4 != -1 && abstractC3722cM16185f != null && (parcelableOnSaveInstanceState = abstractC3722cM16185f.onSaveInstanceState(this, childAt)) != null) {
                sparseArray.append(id4, parcelableOnSaveInstanceState);
            }
        }
        savedState.f20996f = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i14) {
        return onStartNestedScroll(view, view2, i14, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f20986n
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.m16144F(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = r5
            goto L2c
        L17:
            r3 = r5
        L18:
            android.view.View r6 = r0.f20986n
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C3725f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.m16185f()
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f20986n
            boolean r6 = r6.onTouchEvent(r0, r7, r1)
        L2c:
            android.view.View r7 = r0.f20986n
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L56
            r1 = 3
            if (r2 != r1) goto L55
            goto L56
        L55:
            return r6
        L56:
            r0.m16148K(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m16166p(View view, int i14, Rect rect, Rect rect2, C3725f c3725f, int i15, int i16) {
        int iM145446b = C46089t.m145446b(m16135L(c3725f.f21001c), i14);
        int iM145446b2 = C46089t.m145446b(m16136M(c3725f.f21002d), i14);
        int i17 = iM145446b & 7;
        int i18 = iM145446b & 112;
        int i19 = iM145446b2 & 7;
        int i24 = iM145446b2 & 112;
        int iWidth = i19 != 1 ? i19 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i24 != 16 ? i24 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i17 == 1) {
            iWidth -= i15 / 2;
        } else if (i17 != 5) {
            iWidth -= i15;
        }
        if (i18 == 16) {
            iHeight -= i16 / 2;
        } else if (i18 != 80) {
            iHeight -= i16;
        }
        rect2.set(iWidth, iHeight, i15 + iWidth, i16 + iHeight);
    }

    /* renamed from: q */
    public final int m16167q(int i14) {
        int[] iArr = this.f20985m;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i14);
            return 0;
        }
        if (i14 >= 0 && i14 < iArr.length) {
            return iArr[i14];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i14 + " out of range for " + this);
        return 0;
    }

    /* renamed from: r */
    public void m16168r(View view, Rect rect) {
        rect.set(((C3725f) view.getLayoutParams()).m16187h());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z14) {
        AbstractC3722c abstractC3722cM16185f = ((C3725f) view.getLayoutParams()).m16185f();
        if (abstractC3722cM16185f == null || !abstractC3722cM16185f.onRequestChildRectangleOnScreen(this, view, rect, z14)) {
            return super.requestChildRectangleOnScreen(view, rect, z14);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z14) {
        super.requestDisallowInterceptTouchEvent(z14);
        if (!z14 || this.f20983k) {
            return;
        }
        m16148K(false);
        this.f20983k = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public C3725f m16169s(View view) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        if (!c3725f.f21000b) {
            if (view instanceof InterfaceC3721b) {
                AbstractC3722c behavior = ((InterfaceC3721b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c3725f.m16194o(behavior);
                c3725f.f21000b = true;
                return c3725f;
            }
            InterfaceC3723d interfaceC3723d = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC3723d = (InterfaceC3723d) superclass.getAnnotation(InterfaceC3723d.class);
                if (interfaceC3723d != null) {
                    break;
                }
            }
            if (interfaceC3723d != null) {
                try {
                    c3725f.m16194o(interfaceC3723d.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e14) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC3723d.value().getName() + " could not be instantiated. Did you forget a default constructor?", e14);
                }
            }
            c3725f.f21000b = true;
        }
        return c3725f;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z14) {
        super.setFitsSystemWindows(z14);
        m16152R();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f20993u = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f20992t;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f20992t = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f20992t.setState(getDrawableState());
                }
                C21209a.m62330m(this.f20992t, C46023c1.m145044z(this));
                this.f20992t.setVisible(getVisibility() == 0, false);
                this.f20992t.setCallback(this);
            }
            C46023c1.m145003e0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i14) {
        setStatusBarBackground(new ColorDrawable(i14));
    }

    public void setStatusBarBackgroundResource(int i14) {
        setStatusBarBackground(i14 != 0 ? C0149a.getDrawable(getContext(), i14) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
        boolean z14 = i14 == 0;
        Drawable drawable = this.f20992t;
        if (drawable == null || drawable.isVisible() == z14) {
            return;
        }
        this.f20992t.setVisible(z14, false);
    }

    /* renamed from: t */
    public final void m16170t(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i14 = childCount - 1; i14 >= 0; i14--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i14) : i14));
        }
        Comparator<View> comparator = f20971A;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: u */
    public final boolean m16171u(View view) {
        return this.f20977e.m271568j(view);
    }

    /* renamed from: v */
    public boolean m16172v(@NonNull View view, int i14, int i15) {
        Rect rectM16138a = m16138a();
        m16164n(view, rectM16138a);
        try {
            return rectM16138a.contains(i14, i15);
        } finally {
            m16134I(rectM16138a);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f20992t;
    }

    /* renamed from: w */
    public final void m16173w(View view, int i14) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        Rect rectM16138a = m16138a();
        rectM16138a.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3725f).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3725f).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c3725f).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin);
        if (this.f20990r != null && C46023c1.m145038w(this) && !C46023c1.m145038w(view)) {
            rectM16138a.left += this.f20990r.m145183k();
            rectM16138a.top += this.f20990r.m145185m();
            rectM16138a.right -= this.f20990r.m145184l();
            rectM16138a.bottom -= this.f20990r.m145182j();
        }
        Rect rectM16138a2 = m16138a();
        C46089t.m145445a(m16136M(c3725f.f21001c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM16138a, rectM16138a2, i14);
        view.layout(rectM16138a2.left, rectM16138a2.top, rectM16138a2.right, rectM16138a2.bottom);
        m16134I(rectM16138a);
        m16134I(rectM16138a2);
    }

    /* renamed from: x */
    public final void m16174x(View view, View view2, int i14) {
        Rect rectM16138a = m16138a();
        Rect rectM16138a2 = m16138a();
        try {
            m16164n(view2, rectM16138a);
            m16165o(view, i14, rectM16138a, rectM16138a2);
            view.layout(rectM16138a2.left, rectM16138a2.top, rectM16138a2.right, rectM16138a2.bottom);
        } finally {
            m16134I(rectM16138a);
            m16134I(rectM16138a2);
        }
    }

    /* renamed from: y */
    public final void m16175y(View view, int i14, int i15) {
        C3725f c3725f = (C3725f) view.getLayoutParams();
        int iM145446b = C46089t.m145446b(m16137N(c3725f.f21001c), i15);
        int i16 = iM145446b & 7;
        int i17 = iM145446b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i15 == 1) {
            i14 = width - i14;
        }
        int iM16167q = m16167q(i14) - measuredWidth;
        if (i16 == 1) {
            iM16167q += measuredWidth / 2;
        } else if (i16 == 5) {
            iM16167q += measuredWidth;
        }
        int i18 = i17 != 16 ? i17 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3725f).leftMargin, Math.min(iM16167q, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c3725f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3725f).topMargin, Math.min(i18, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* renamed from: z */
    public final void m16176z(View view, Rect rect, int i14) {
        boolean z14;
        boolean z15;
        int width;
        int i15;
        int i16;
        int i17;
        int height;
        int i18;
        int i19;
        int i24;
        if (C46023c1.m144986S(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C3725f c3725f = (C3725f) view.getLayoutParams();
            AbstractC3722c abstractC3722cM16185f = c3725f.m16185f();
            Rect rectM16138a = m16138a();
            Rect rectM16138a2 = m16138a();
            rectM16138a2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC3722cM16185f == null || !abstractC3722cM16185f.getInsetDodgeRect(this, view, rectM16138a)) {
                rectM16138a.set(rectM16138a2);
            } else if (!rectM16138a2.contains(rectM16138a)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM16138a.toShortString() + " | Bounds:" + rectM16138a2.toShortString());
            }
            m16134I(rectM16138a2);
            if (rectM16138a.isEmpty()) {
                m16134I(rectM16138a);
                return;
            }
            int iM145446b = C46089t.m145446b(c3725f.f21006h, i14);
            boolean z16 = true;
            if ((iM145446b & 48) != 48 || (i19 = (rectM16138a.top - ((ViewGroup.MarginLayoutParams) c3725f).topMargin) - c3725f.f21008j) >= (i24 = rect.top)) {
                z14 = false;
            } else {
                m16150P(view, i24 - i19);
                z14 = true;
            }
            if ((iM145446b & 80) == 80 && (height = ((getHeight() - rectM16138a.bottom) - ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin) + c3725f.f21008j) < (i18 = rect.bottom)) {
                m16150P(view, height - i18);
                z14 = true;
            }
            if (!z14) {
                m16150P(view, 0);
            }
            if ((iM145446b & 3) != 3 || (i16 = (rectM16138a.left - ((ViewGroup.MarginLayoutParams) c3725f).leftMargin) - c3725f.f21007i) >= (i17 = rect.left)) {
                z15 = false;
            } else {
                m16149O(view, i17 - i16);
                z15 = true;
            }
            if ((iM145446b & 5) != 5 || (width = ((getWidth() - rectM16138a.right) - ((ViewGroup.MarginLayoutParams) c3725f).rightMargin) + c3725f.f21007i) >= (i15 = rect.right)) {
                z16 = z15;
            } else {
                m16149O(view, width - i15);
            }
            if (!z16) {
                m16149O(view, 0);
            }
            m16134I(rectM16138a);
        }
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet, int i14) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i14);
        this.f20976d = new ArrayList();
        this.f20977e = new C86532a<>();
        this.f20978f = new ArrayList();
        this.f20979g = new ArrayList();
        this.f20981i = new int[2];
        this.f20982j = new int[2];
        this.f20995w = new C46046i0(this);
        TypedArray typedArrayObtainStyledAttributes = i14 == 0 ? context.obtainStyledAttributes(attributeSet, C3718R.styleable.CoordinatorLayout, 0, C3718R.style.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, C3718R.styleable.CoordinatorLayout, i14, 0);
        if (i14 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, C3718R.styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, 0, C3718R.style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, C3718R.styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, i14, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3718R.styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f20985m = resources.getIntArray(resourceId);
            float f14 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f20985m.length;
            for (int i15 = 0; i15 < length; i15++) {
                coordinatorLayout.f20985m[i15] = (int) (r11[i15] * f14);
            }
        }
        coordinatorLayout.f20992t = typedArrayObtainStyledAttributes.getDrawable(C3718R.styleable.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        coordinatorLayout.m16152R();
        super.setOnHierarchyChangeListener(coordinatorLayout.new ViewGroupOnHierarchyChangeListenerC3724e());
        if (C46023c1.m145040x(coordinatorLayout) == 0) {
            C46023c1.m145043y0(coordinatorLayout, 1);
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedPreScroll(View view, int i14, int i15, int[] iArr, int i16) {
        AbstractC3722c abstractC3722cM16185f;
        int childCount = getChildCount();
        boolean z14 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                C3725f c3725f = (C3725f) childAt.getLayoutParams();
                if (c3725f.m16189j(i16) && (abstractC3722cM16185f = c3725f.m16185f()) != null) {
                    int[] iArr2 = this.f20981i;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC3722cM16185f.onNestedPreScroll(this, childAt, view, i14, i15, iArr2, i16);
                    int[] iArr3 = this.f20981i;
                    iMax = i14 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f20981i;
                    iMax2 = i15 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z14 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z14) {
            m16141B(1);
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17, int i18) {
        onNestedScroll(view, i14, i15, i16, i17, 0, this.f20982j);
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScrollAccepted(View view, View view2, int i14, int i15) {
        AbstractC3722c abstractC3722cM16185f;
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i16;
        int i17;
        this.f20995w.m145295c(view, view2, i14, i15);
        this.f20987o = view2;
        int childCount = getChildCount();
        int i18 = 0;
        while (i18 < childCount) {
            View childAt = this.getChildAt(i18);
            C3725f c3725f = (C3725f) childAt.getLayoutParams();
            if (c3725f.m16189j(i15) && (abstractC3722cM16185f = c3725f.m16185f()) != null) {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i16 = i14;
                i17 = i15;
                abstractC3722cM16185f.onNestedScrollAccepted(coordinatorLayout, childAt, view3, view4, i16, i17);
            } else {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i16 = i14;
                i17 = i15;
            }
            i18++;
            this = coordinatorLayout;
            view = view3;
            view2 = view4;
            i14 = i16;
            i15 = i17;
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public boolean onStartNestedScroll(View view, View view2, int i14, int i15) {
        int childCount = getChildCount();
        boolean z14 = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C3725f c3725f = (C3725f) childAt.getLayoutParams();
                AbstractC3722c abstractC3722cM16185f = c3725f.m16185f();
                if (abstractC3722cM16185f != null) {
                    boolean zOnStartNestedScroll = abstractC3722cM16185f.onStartNestedScroll(this, childAt, view, view2, i14, i15);
                    z14 |= zOnStartNestedScroll;
                    c3725f.m16197r(i15, zOnStartNestedScroll);
                } else {
                    c3725f.m16197r(i15, false);
                }
            }
        }
        return z14;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onStopNestedScroll(View view, int i14) {
        this.f20995w.m145297e(view, i14);
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            C3725f c3725f = (C3725f) childAt.getLayoutParams();
            if (c3725f.m16189j(i14)) {
                AbstractC3722c abstractC3722cM16185f = c3725f.m16185f();
                if (abstractC3722cM16185f != null) {
                    abstractC3722cM16185f.onStopNestedScroll(this, childAt, view, i14);
                }
                c3725f.m16191l(i14);
                c3725f.m16190k();
            }
        }
        this.f20987o = null;
    }

    @Override // p423m3.InterfaceC46042h0
    public void onNestedScroll(@NonNull View view, int i14, int i15, int i16, int i17, int i18, @NonNull int[] iArr) {
        AbstractC3722c abstractC3722cM16185f;
        int childCount = getChildCount();
        boolean z14 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                C3725f c3725f = (C3725f) childAt.getLayoutParams();
                if (c3725f.m16189j(i18) && (abstractC3722cM16185f = c3725f.m16185f()) != null) {
                    int[] iArr2 = this.f20981i;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC3722cM16185f.onNestedScroll(this, childAt, view, i14, i15, i16, i17, i18, iArr2);
                    int[] iArr3 = this.f20981i;
                    iMax = i16 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f20981i;
                    iMax2 = i17 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z14 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z14) {
            m16141B(1);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C3719a();

        /* renamed from: f */
        public SparseArray<Parcelable> f20996f;

        /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState$a */
        public static class C3719a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i14 = parcel.readInt();
            int[] iArr = new int[i14];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f20996f = new SparseArray<>(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                this.f20996f.append(iArr[i15], parcelableArray[i15]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            SparseArray<Parcelable> sparseArray = this.f20996f;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i15 = 0; i15 < size; i15++) {
                iArr[i15] = this.f20996f.keyAt(i15);
                parcelableArr[i15] = this.f20996f.valueAt(i15);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i14);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    public static class C3725f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public AbstractC3722c f20999a;

        /* renamed from: b */
        public boolean f21000b;

        /* renamed from: c */
        public int f21001c;

        /* renamed from: d */
        public int f21002d;

        /* renamed from: e */
        public int f21003e;

        /* renamed from: f */
        public int f21004f;

        /* renamed from: g */
        public int f21005g;

        /* renamed from: h */
        public int f21006h;

        /* renamed from: i */
        public int f21007i;

        /* renamed from: j */
        public int f21008j;

        /* renamed from: k */
        public View f21009k;

        /* renamed from: l */
        public View f21010l;

        /* renamed from: m */
        public boolean f21011m;

        /* renamed from: n */
        public boolean f21012n;

        /* renamed from: o */
        public boolean f21013o;

        /* renamed from: p */
        public boolean f21014p;

        /* renamed from: q */
        public final Rect f21015q;

        /* renamed from: r */
        public Object f21016r;

        public C3725f(int i14, int i15) {
            super(i14, i15);
            this.f21000b = false;
            this.f21001c = 0;
            this.f21002d = 0;
            this.f21003e = -1;
            this.f21004f = -1;
            this.f21005g = 0;
            this.f21006h = 0;
            this.f21015q = new Rect();
        }

        /* renamed from: a */
        public boolean m16180a() {
            return this.f21009k == null && this.f21004f != -1;
        }

        /* renamed from: b */
        public boolean m16181b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f21010l || m16198s(view2, C46023c1.m145044z(coordinatorLayout))) {
                return true;
            }
            AbstractC3722c abstractC3722c = this.f20999a;
            return abstractC3722c != null && abstractC3722c.layoutDependsOn(coordinatorLayout, view, view2);
        }

        /* renamed from: c */
        public boolean m16182c() {
            if (this.f20999a == null) {
                this.f21011m = false;
            }
            return this.f21011m;
        }

        /* renamed from: d */
        public View m16183d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f21004f == -1) {
                this.f21010l = null;
                this.f21009k = null;
                return null;
            }
            if (this.f21009k == null || !m16199t(view, coordinatorLayout)) {
                m16193n(view, coordinatorLayout);
            }
            return this.f21009k;
        }

        /* renamed from: e */
        public int m16184e() {
            return this.f21004f;
        }

        /* renamed from: f */
        public AbstractC3722c m16185f() {
            return this.f20999a;
        }

        /* renamed from: g */
        public boolean m16186g() {
            return this.f21014p;
        }

        /* renamed from: h */
        public Rect m16187h() {
            return this.f21015q;
        }

        /* renamed from: i */
        public boolean m16188i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z14 = this.f21011m;
            if (z14) {
                return true;
            }
            AbstractC3722c abstractC3722c = this.f20999a;
            boolean zBlocksInteractionBelow = (abstractC3722c != null ? abstractC3722c.blocksInteractionBelow(coordinatorLayout, view) : false) | z14;
            this.f21011m = zBlocksInteractionBelow;
            return zBlocksInteractionBelow;
        }

        /* renamed from: j */
        public boolean m16189j(int i14) {
            if (i14 == 0) {
                return this.f21012n;
            }
            if (i14 != 1) {
                return false;
            }
            return this.f21013o;
        }

        /* renamed from: k */
        public void m16190k() {
            this.f21014p = false;
        }

        /* renamed from: l */
        public void m16191l(int i14) {
            m16197r(i14, false);
        }

        /* renamed from: m */
        public void m16192m() {
            this.f21011m = false;
        }

        /* renamed from: n */
        public final void m16193n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f21004f);
            this.f21009k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f21010l = null;
                    this.f21009k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f21004f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f21010l = null;
                this.f21009k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f21010l = null;
                    this.f21009k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f21010l = viewFindViewById;
        }

        /* renamed from: o */
        public void m16194o(AbstractC3722c abstractC3722c) {
            AbstractC3722c abstractC3722c2 = this.f20999a;
            if (abstractC3722c2 != abstractC3722c) {
                if (abstractC3722c2 != null) {
                    abstractC3722c2.onDetachedFromLayoutParams();
                }
                this.f20999a = abstractC3722c;
                this.f21016r = null;
                this.f21000b = true;
                if (abstractC3722c != null) {
                    abstractC3722c.onAttachedToLayoutParams(this);
                }
            }
        }

        /* renamed from: p */
        public void m16195p(boolean z14) {
            this.f21014p = z14;
        }

        /* renamed from: q */
        public void m16196q(Rect rect) {
            this.f21015q.set(rect);
        }

        /* renamed from: r */
        public void m16197r(int i14, boolean z14) {
            if (i14 == 0) {
                this.f21012n = z14;
            } else {
                if (i14 != 1) {
                    return;
                }
                this.f21013o = z14;
            }
        }

        /* renamed from: s */
        public final boolean m16198s(View view, int i14) {
            int iM145446b = C46089t.m145446b(((C3725f) view.getLayoutParams()).f21005g, i14);
            return iM145446b != 0 && (C46089t.m145446b(this.f21006h, i14) & iM145446b) == iM145446b;
        }

        /* renamed from: t */
        public final boolean m16199t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f21009k.getId() != this.f21004f) {
                return false;
            }
            View view2 = this.f21009k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f21010l = null;
                    this.f21009k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f21010l = view2;
            return true;
        }

        public C3725f(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21000b = false;
            this.f21001c = 0;
            this.f21002d = 0;
            this.f21003e = -1;
            this.f21004f = -1;
            this.f21005g = 0;
            this.f21006h = 0;
            this.f21015q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3718R.styleable.CoordinatorLayout_Layout);
            this.f21001c = typedArrayObtainStyledAttributes.getInteger(C3718R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f21004f = typedArrayObtainStyledAttributes.getResourceId(C3718R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f21002d = typedArrayObtainStyledAttributes.getInteger(C3718R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f21003e = typedArrayObtainStyledAttributes.getInteger(C3718R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f21005g = typedArrayObtainStyledAttributes.getInt(C3718R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f21006h = typedArrayObtainStyledAttributes.getInt(C3718R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C3718R.styleable.CoordinatorLayout_Layout_layout_behavior);
            this.f21000b = zHasValue;
            if (zHasValue) {
                this.f20999a = CoordinatorLayout.m16133E(context, attributeSet, typedArrayObtainStyledAttributes.getString(C3718R.styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC3722c abstractC3722c = this.f20999a;
            if (abstractC3722c != null) {
                abstractC3722c.onAttachedToLayoutParams(this);
            }
        }

        public C3725f(C3725f c3725f) {
            super((ViewGroup.MarginLayoutParams) c3725f);
            this.f21000b = false;
            this.f21001c = 0;
            this.f21002d = 0;
            this.f21003e = -1;
            this.f21004f = -1;
            this.f21005g = 0;
            this.f21006h = 0;
            this.f21015q = new Rect();
        }

        public C3725f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21000b = false;
            this.f21001c = 0;
            this.f21002d = 0;
            this.f21003e = -1;
            this.f21004f = -1;
            this.f21005g = 0;
            this.f21006h = 0;
            this.f21015q = new Rect();
        }

        public C3725f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21000b = false;
            this.f21001c = 0;
            this.f21002d = 0;
            this.f21003e = -1;
            this.f21004f = -1;
            this.f21005g = 0;
            this.f21006h = 0;
            this.f21015q = new Rect();
        }
    }
}
