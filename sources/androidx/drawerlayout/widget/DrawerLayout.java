package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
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
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.C3858c;
import java.util.ArrayList;
import java.util.List;
import p005a3.C0149a;
import p052c3.C7442c;
import p167d3.C21209a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46089t;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: J */
    public static final int[] f21835J = {R.attr.colorPrimaryDark};

    /* renamed from: K */
    public static final int[] f21836K = {R.attr.layout_gravity};

    /* renamed from: L */
    public static final boolean f21837L = true;

    /* renamed from: M */
    public static final boolean f21838M = true;

    /* renamed from: N */
    public static boolean f21839N = true;

    /* renamed from: A */
    public boolean f21840A;

    /* renamed from: B */
    public Drawable f21841B;

    /* renamed from: C */
    public Drawable f21842C;

    /* renamed from: D */
    public Drawable f21843D;

    /* renamed from: E */
    public Drawable f21844E;

    /* renamed from: F */
    public final ArrayList<View> f21845F;

    /* renamed from: G */
    public Rect f21846G;

    /* renamed from: H */
    public Matrix f21847H;

    /* renamed from: I */
    public final InterfaceC53648m f21848I;

    /* renamed from: d */
    public float f21849d;

    /* renamed from: e */
    public int f21850e;

    /* renamed from: f */
    public int f21851f;

    /* renamed from: g */
    public float f21852g;

    /* renamed from: h */
    public Paint f21853h;

    /* renamed from: i */
    public final C3858c f21854i;

    /* renamed from: j */
    public final C3858c f21855j;

    /* renamed from: k */
    public int f21856k;

    /* renamed from: l */
    public boolean f21857l;

    /* renamed from: m */
    public boolean f21858m;

    /* renamed from: n */
    public int f21859n;

    /* renamed from: o */
    public int f21860o;

    /* renamed from: p */
    public int f21861p;

    /* renamed from: q */
    public int f21862q;

    /* renamed from: r */
    public boolean f21863r;

    /* renamed from: s */
    public InterfaceC3938a f21864s;

    /* renamed from: t */
    public List<InterfaceC3938a> f21865t;

    /* renamed from: u */
    public float f21866u;

    /* renamed from: v */
    public float f21867v;

    /* renamed from: w */
    public Drawable f21868w;

    /* renamed from: x */
    public Drawable f21869x;

    /* renamed from: y */
    public Drawable f21870y;

    /* renamed from: z */
    public Object f21871z;

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    public interface InterfaceC3938a {
        void onDrawerClosed(@NonNull View view);

        void onDrawerOpened(@NonNull View view);

        void onDrawerSlide(@NonNull View view, float f14);

        void onDrawerStateChanged(int i14);
    }

    /* renamed from: s */
    public static String m17887s(int i14) {
        return (i14 & 3) == 3 ? "LEFT" : (i14 & 5) == 5 ? "RIGHT" : Integer.toHexString(i14);
    }

    /* renamed from: t */
    public static boolean m17888t(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: A */
    public final boolean m17889A(float f14, float f15, View view) {
        if (this.f21846G == null) {
            this.f21846G = new Rect();
        }
        view.getHitRect(this.f21846G);
        return this.f21846G.contains((int) f14, (int) f15);
    }

    /* renamed from: B */
    public final void m17890B(Drawable drawable, int i14) {
        if (drawable == null || !C21209a.m62325h(drawable)) {
            return;
        }
        C21209a.m62330m(drawable, i14);
    }

    /* renamed from: C */
    public void m17891C(View view, float f14) {
        float fM17919q = m17919q(view);
        float width = view.getWidth();
        int i14 = ((int) (width * f14)) - ((int) (fM17919q * width));
        if (!m17904b(view, 3)) {
            i14 = -i14;
        }
        view.offsetLeftAndRight(i14);
        m17899K(view, f14);
    }

    /* renamed from: D */
    public void m17892D(@NonNull View view) {
        m17893E(view, true);
    }

    /* renamed from: E */
    public void m17893E(@NonNull View view, boolean z14) {
        if (!m17925y(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C3939b c3939b = (C3939b) view.getLayoutParams();
        if (this.f21858m) {
            c3939b.f21878b = 1.0f;
            c3939b.f21880d = 1;
            m17901M(view, true);
            m17900L(view);
        } else if (z14) {
            c3939b.f21880d |= 2;
            if (m17904b(view, 3)) {
                this.f21854i.m16910N(view, 0, view.getTop());
            } else {
                this.f21855j.m16910N(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m17891C(view, 1.0f);
            m17902N(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: F */
    public void m17894F(@NonNull InterfaceC3938a interfaceC3938a) {
        List<InterfaceC3938a> list;
        if (interfaceC3938a == null || (list = this.f21865t) == null) {
            return;
        }
        list.remove(interfaceC3938a);
    }

    /* renamed from: G */
    public final Drawable m17895G() {
        int iM145044z = C46023c1.m145044z(this);
        if (iM145044z == 0) {
            Drawable drawable = this.f21841B;
            if (drawable != null) {
                m17890B(drawable, iM145044z);
                return this.f21841B;
            }
        } else {
            Drawable drawable2 = this.f21842C;
            if (drawable2 != null) {
                m17890B(drawable2, iM145044z);
                return this.f21842C;
            }
        }
        return this.f21843D;
    }

    /* renamed from: H */
    public final Drawable m17896H() {
        int iM145044z = C46023c1.m145044z(this);
        if (iM145044z == 0) {
            Drawable drawable = this.f21842C;
            if (drawable != null) {
                m17890B(drawable, iM145044z);
                return this.f21842C;
            }
        } else {
            Drawable drawable2 = this.f21841B;
            if (drawable2 != null) {
                m17890B(drawable2, iM145044z);
                return this.f21841B;
            }
        }
        return this.f21844E;
    }

    /* renamed from: I */
    public final void m17897I() {
        if (f21838M) {
            return;
        }
        this.f21869x = m17895G();
        this.f21870y = m17896H();
    }

    /* renamed from: J */
    public void m17898J(int i14, int i15) {
        View viewM17913k;
        int iM145446b = C46089t.m145446b(i15, C46023c1.m145044z(this));
        if (i15 == 3) {
            this.f21859n = i14;
        } else if (i15 == 5) {
            this.f21860o = i14;
        } else if (i15 == 8388611) {
            this.f21861p = i14;
        } else if (i15 == 8388613) {
            this.f21862q = i14;
        }
        if (i14 != 0) {
            (iM145446b == 3 ? this.f21854i : this.f21855j).m16912a();
        }
        if (i14 != 1) {
            if (i14 == 2 && (viewM17913k = m17913k(iM145446b)) != null) {
                m17892D(viewM17913k);
                return;
            }
            return;
        }
        View viewM17913k2 = m17913k(iM145446b);
        if (viewM17913k2 != null) {
            m17905c(viewM17913k2);
        }
    }

    /* renamed from: K */
    public void m17899K(View view, float f14) {
        C3939b c3939b = (C3939b) view.getLayoutParams();
        if (f14 == c3939b.f21878b) {
            return;
        }
        c3939b.f21878b = f14;
        m17911i(view, f14);
    }

    /* renamed from: L */
    public final void m17900L(View view) {
        C53645j.a aVar = C53645j.a.f214901y;
        C46023c1.m145009h0(view, aVar.m168224b());
        if (!m17924x(view) || m17917o(view) == 2) {
            return;
        }
        C46023c1.m145013j0(view, aVar, null, this.f21848I);
    }

    /* renamed from: M */
    public final void m17901M(View view, boolean z14) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if ((z14 || m17925y(childAt)) && !(z14 && childAt == view)) {
                C46023c1.m145043y0(childAt, 4);
            } else {
                C46023c1.m145043y0(childAt, 1);
            }
        }
    }

    /* renamed from: N */
    public void m17902N(int i14, View view) {
        int i15;
        int iM16935z = this.f21854i.m16935z();
        int iM16935z2 = this.f21855j.m16935z();
        if (iM16935z == 1 || iM16935z2 == 1) {
            i15 = 1;
        } else {
            i15 = 2;
            if (iM16935z != 2 && iM16935z2 != 2) {
                i15 = 0;
            }
        }
        if (view != null && i14 == 0) {
            float f14 = ((C3939b) view.getLayoutParams()).f21878b;
            if (f14 == 0.0f) {
                m17909g(view);
            } else if (f14 == 1.0f) {
                m17910h(view);
            }
        }
        if (i15 != this.f21856k) {
            this.f21856k = i15;
            List<InterfaceC3938a> list = this.f21865t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f21865t.get(size).onDrawerStateChanged(i15);
                }
            }
        }
    }

    /* renamed from: a */
    public void m17903a(@NonNull InterfaceC3938a interfaceC3938a) {
        if (interfaceC3938a == null) {
            return;
        }
        if (this.f21865t == null) {
            this.f21865t = new ArrayList();
        }
        this.f21865t.add(interfaceC3938a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i14, int i15) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z14 = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (!m17925y(childAt)) {
                this.f21845F.add(childAt);
            } else if (m17924x(childAt)) {
                childAt.addFocusables(arrayList, i14, i15);
                z14 = true;
            }
        }
        if (!z14) {
            int size = this.f21845F.size();
            for (int i17 = 0; i17 < size; i17++) {
                View view = this.f21845F.get(i17);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i14, i15);
                }
            }
        }
        this.f21845F.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i14, layoutParams);
        if (m17914l() != null || m17925y(view)) {
            C46023c1.m145043y0(view, 4);
        } else {
            C46023c1.m145043y0(view, 1);
        }
        if (f21837L) {
            return;
        }
        C46023c1.m145021n0(view, null);
    }

    /* renamed from: b */
    public boolean m17904b(View view, int i14) {
        return (m17918p(view) & i14) == i14;
    }

    /* renamed from: c */
    public void m17905c(@NonNull View view) {
        m17906d(view, true);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3939b) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i14 = 0; i14 < childCount; i14++) {
            fMax = Math.max(fMax, ((C3939b) getChildAt(i14).getLayoutParams()).f21878b);
        }
        this.f21852g = fMax;
        boolean zM16924m = this.f21854i.m16924m(true);
        boolean zM16924m2 = this.f21855j.m16924m(true);
        if (zM16924m || zM16924m2) {
            C46023c1.m145003e0(this);
        }
    }

    /* renamed from: d */
    public void m17906d(@NonNull View view, boolean z14) {
        if (!m17925y(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C3939b c3939b = (C3939b) view.getLayoutParams();
        if (this.f21858m) {
            c3939b.f21878b = 0.0f;
            c3939b.f21880d = 0;
        } else if (z14) {
            c3939b.f21880d |= 4;
            if (m17904b(view, 3)) {
                this.f21854i.m16910N(view, -view.getWidth(), view.getTop());
            } else {
                this.f21855j.m16910N(view, getWidth(), view.getTop());
            }
        } else {
            m17891C(view, 0.0f);
            m17902N(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f21852g <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x14 = motionEvent.getX();
        float y14 = motionEvent.getY();
        for (int i14 = childCount - 1; i14 >= 0; i14--) {
            View childAt = getChildAt(i14);
            if (m17889A(x14, y14, childAt) && !m17923w(childAt) && m17912j(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j14) {
        int height = getHeight();
        boolean zM17923w = m17923w(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i14 = 0;
        if (zM17923w) {
            int childCount = getChildCount();
            int i15 = 0;
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                if (childAt != view && childAt.getVisibility() == 0 && m17888t(childAt) && m17925y(childAt) && childAt.getHeight() >= height) {
                    if (m17904b(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i15) {
                            i15 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i15, 0, width, getHeight());
            i14 = i15;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j14);
        canvas.restoreToCount(iSave);
        float f14 = this.f21852g;
        if (f14 > 0.0f && zM17923w) {
            this.f21853h.setColor((this.f21851f & 16777215) | (((int) ((((-16777216) & r0) >>> 24) * f14)) << 24));
            canvas.drawRect(i14, 0.0f, width, getHeight(), this.f21853h);
            return zDrawChild;
        }
        if (this.f21869x != null && m17904b(view, 3)) {
            int intrinsicWidth = this.f21869x.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f21854i.m16932w(), 1.0f));
            this.f21869x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f21869x.setAlpha((int) (fMax * 255.0f));
            this.f21869x.draw(canvas);
            return zDrawChild;
        }
        if (this.f21870y != null && m17904b(view, 5)) {
            int intrinsicWidth2 = this.f21870y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f21855j.m16932w(), 1.0f));
            this.f21870y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f21870y.setAlpha((int) (fMax2 * 255.0f));
            this.f21870y.draw(canvas);
        }
        return zDrawChild;
    }

    /* renamed from: e */
    public void m17907e() {
        m17908f(false);
    }

    /* renamed from: f */
    public void m17908f(boolean z14) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C3939b c3939b = (C3939b) childAt.getLayoutParams();
            if (m17925y(childAt) && (!z14 || c3939b.f21879c)) {
                int width = childAt.getWidth();
                if (m17904b(childAt, 3)) {
                    this.f21854i.m16910N(childAt, -width, childAt.getTop());
                } else {
                    this.f21855j.m16910N(childAt, getWidth(), childAt.getTop());
                }
                c3939b.f21879c = false;
            }
        }
        throw null;
    }

    /* renamed from: g */
    public void m17909g(View view) {
        View rootView;
        C3939b c3939b = (C3939b) view.getLayoutParams();
        if ((c3939b.f21880d & 1) == 1) {
            c3939b.f21880d = 0;
            List<InterfaceC3938a> list = this.f21865t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f21865t.get(size).onDrawerClosed(view);
                }
            }
            m17901M(view, false);
            m17900L(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C3939b(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3939b ? new C3939b((C3939b) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3939b((ViewGroup.MarginLayoutParams) layoutParams) : new C3939b(layoutParams);
    }

    public float getDrawerElevation() {
        if (f21838M) {
            return this.f21849d;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f21868w;
    }

    /* renamed from: h */
    public void m17910h(View view) {
        C3939b c3939b = (C3939b) view.getLayoutParams();
        if ((c3939b.f21880d & 1) == 0) {
            c3939b.f21880d = 1;
            List<InterfaceC3938a> list = this.f21865t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f21865t.get(size).onDrawerOpened(view);
                }
            }
            m17901M(view, true);
            m17900L(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: i */
    public void m17911i(View view, float f14) {
        List<InterfaceC3938a> list = this.f21865t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f21865t.get(size).onDrawerSlide(view, f14);
            }
        }
    }

    /* renamed from: j */
    public final boolean m17912j(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM17920r = m17920r(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM17920r);
            motionEventM17920r.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* renamed from: k */
    public View m17913k(int i14) {
        int iM145446b = C46089t.m145446b(i14, C46023c1.m145044z(this)) & 7;
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if ((m17918p(childAt) & 7) == iM145446b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: l */
    public View m17914l() {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if ((((C3939b) childAt.getLayoutParams()).f21880d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    public View m17915m() {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (m17925y(childAt) && m17926z(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: n */
    public int m17916n(int i14) {
        int iM145044z = C46023c1.m145044z(this);
        if (i14 == 3) {
            int i15 = this.f21859n;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iM145044z == 0 ? this.f21861p : this.f21862q;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i14 == 5) {
            int i17 = this.f21860o;
            if (i17 != 3) {
                return i17;
            }
            int i18 = iM145044z == 0 ? this.f21862q : this.f21861p;
            if (i18 != 3) {
                return i18;
            }
            return 0;
        }
        if (i14 == 8388611) {
            int i19 = this.f21861p;
            if (i19 != 3) {
                return i19;
            }
            int i24 = iM145044z == 0 ? this.f21859n : this.f21860o;
            if (i24 != 3) {
                return i24;
            }
            return 0;
        }
        if (i14 != 8388613) {
            return 0;
        }
        int i25 = this.f21862q;
        if (i25 != 3) {
            return i25;
        }
        int i26 = iM145044z == 0 ? this.f21860o : this.f21859n;
        if (i26 != 3) {
            return i26;
        }
        return 0;
    }

    /* renamed from: o */
    public int m17917o(@NonNull View view) {
        if (m17925y(view)) {
            return m17916n(((C3939b) view.getLayoutParams()).f21877a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f21858m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f21858m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f21840A || this.f21868w == null) {
            return;
        }
        Object obj = this.f21871z;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f21868w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f21868w.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            androidx.customview.widget.c r1 = r6.f21854i
            boolean r1 = r1.m16909M(r7)
            androidx.customview.widget.c r2 = r6.f21855j
            boolean r2 = r2.m16909M(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L30
            if (r0 == r2) goto L29
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L29
            goto L2e
        L1e:
            androidx.customview.widget.c r7 = r6.f21854i
            boolean r7 = r7.m16915d(r4)
            if (r7 != 0) goto L27
            goto L2e
        L27:
            r6 = 0
            throw r6
        L29:
            r6.m17908f(r2)
            r6.f21863r = r3
        L2e:
            r7 = r3
            goto L58
        L30:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f21866u = r0
            r6.f21867v = r7
            float r4 = r6.f21852g
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L55
            androidx.customview.widget.c r4 = r6.f21854i
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.m16929t(r0, r7)
            if (r7 == 0) goto L55
            boolean r7 = r6.m17923w(r7)
            if (r7 == 0) goto L55
            r7 = r2
            goto L56
        L55:
            r7 = r3
        L56:
            r6.f21863r = r3
        L58:
            if (r1 != 0) goto L68
            if (r7 != 0) goto L68
            boolean r7 = r6.m17921u()
            if (r7 != 0) goto L68
            boolean r6 = r6.f21863r
            if (r6 == 0) goto L67
            goto L68
        L67:
            return r3
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i14, KeyEvent keyEvent) {
        if (i14 != 4 || !m17922v()) {
            return super.onKeyDown(i14, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i14, KeyEvent keyEvent) {
        if (i14 != 4) {
            return super.onKeyUp(i14, keyEvent);
        }
        View viewM17915m = m17915m();
        if (viewM17915m != null && m17917o(viewM17915m) == 0) {
            m17907e();
        }
        return viewM17915m != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        WindowInsets rootWindowInsets;
        float f14;
        int i18;
        boolean z15 = true;
        this.f21857l = true;
        int i19 = i16 - i14;
        int childCount = getChildCount();
        int i24 = 0;
        while (i24 < childCount) {
            View childAt = getChildAt(i24);
            if (childAt.getVisibility() != 8) {
                C3939b c3939b = (C3939b) childAt.getLayoutParams();
                if (m17923w(childAt)) {
                    int i25 = ((ViewGroup.MarginLayoutParams) c3939b).leftMargin;
                    childAt.layout(i25, ((ViewGroup.MarginLayoutParams) c3939b).topMargin, childAt.getMeasuredWidth() + i25, ((ViewGroup.MarginLayoutParams) c3939b).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m17904b(childAt, 3)) {
                        float f15 = measuredWidth;
                        i18 = (-measuredWidth) + ((int) (c3939b.f21878b * f15));
                        f14 = (measuredWidth + i18) / f15;
                    } else {
                        float f16 = measuredWidth;
                        f14 = (i19 - r11) / f16;
                        i18 = i19 - ((int) (c3939b.f21878b * f16));
                    }
                    boolean z16 = f14 != c3939b.f21878b ? z15 : false;
                    int i26 = c3939b.f21877a & 112;
                    if (i26 == 16) {
                        int i27 = i17 - i15;
                        int i28 = (i27 - measuredHeight) / 2;
                        int i29 = ((ViewGroup.MarginLayoutParams) c3939b).topMargin;
                        if (i28 < i29) {
                            i28 = i29;
                        } else {
                            int i34 = i28 + measuredHeight;
                            int i35 = ((ViewGroup.MarginLayoutParams) c3939b).bottomMargin;
                            if (i34 > i27 - i35) {
                                i28 = (i27 - i35) - measuredHeight;
                            }
                        }
                        childAt.layout(i18, i28, measuredWidth + i18, measuredHeight + i28);
                    } else if (i26 != 80) {
                        int i36 = ((ViewGroup.MarginLayoutParams) c3939b).topMargin;
                        childAt.layout(i18, i36, measuredWidth + i18, measuredHeight + i36);
                    } else {
                        int i37 = i17 - i15;
                        childAt.layout(i18, (i37 - ((ViewGroup.MarginLayoutParams) c3939b).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i18, i37 - ((ViewGroup.MarginLayoutParams) c3939b).bottomMargin);
                    }
                    if (z16) {
                        m17899K(childAt, f14);
                    }
                    int i38 = c3939b.f21878b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i38) {
                        childAt.setVisibility(i38);
                    }
                }
            }
            i24++;
            z15 = true;
        }
        if (f21839N && (rootWindowInsets = getRootWindowInsets()) != null) {
            C7442c c7442cM145181i = C46032e2.m145171x(rootWindowInsets).m145181i();
            C3858c c3858c = this.f21854i;
            c3858c.m16907K(Math.max(c3858c.m16931v(), c7442cM145181i.f38452a));
            C3858c c3858c2 = this.f21855j;
            c3858c2.m16907K(Math.max(c3858c2.m16931v(), c7442cM145181i.f38454c));
        }
        this.f21857l = false;
        this.f21858m = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i14, int i15) {
        int mode = View.MeasureSpec.getMode(i14);
        int mode2 = View.MeasureSpec.getMode(i15);
        int size = View.MeasureSpec.getSize(i14);
        int size2 = View.MeasureSpec.getSize(i15);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z14 = this.f21871z != null && C46023c1.m145038w(this);
        int iM145044z = C46023c1.m145044z(this);
        int childCount = getChildCount();
        boolean z15 = false;
        boolean z16 = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C3939b c3939b = (C3939b) childAt.getLayoutParams();
                if (z14) {
                    int iM145446b = C46089t.m145446b(c3939b.f21877a, iM145044z);
                    if (C46023c1.m145038w(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f21871z;
                        if (iM145446b == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iM145446b == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f21871z;
                        if (iM145446b == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iM145446b == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c3939b).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c3939b).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c3939b).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c3939b).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m17923w(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c3939b).leftMargin) - ((ViewGroup.MarginLayoutParams) c3939b).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c3939b).topMargin) - ((ViewGroup.MarginLayoutParams) c3939b).bottomMargin, 1073741824));
                } else {
                    if (!m17925y(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i16 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f21838M) {
                        float fM145034u = C46023c1.m145034u(childAt);
                        float f14 = this.f21849d;
                        if (fM145034u != f14) {
                            C46023c1.m145037v0(childAt, f14);
                        }
                    }
                    int iM17918p = m17918p(childAt) & 7;
                    boolean z17 = iM17918p == 3;
                    if ((z17 && z15) || (!z17 && z16)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m17887s(iM17918p) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z17) {
                        z15 = true;
                    } else {
                        z16 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i14, this.f21850e + ((ViewGroup.MarginLayoutParams) c3939b).leftMargin + ((ViewGroup.MarginLayoutParams) c3939b).rightMargin, ((ViewGroup.MarginLayoutParams) c3939b).width), ViewGroup.getChildMeasureSpec(i15, ((ViewGroup.MarginLayoutParams) c3939b).topMargin + ((ViewGroup.MarginLayoutParams) c3939b).bottomMargin, ((ViewGroup.MarginLayoutParams) c3939b).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewM17913k;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        int i14 = savedState.f21872f;
        if (i14 != 0 && (viewM17913k = m17913k(i14)) != null) {
            m17892D(viewM17913k);
        }
        int i15 = savedState.f21873g;
        if (i15 != 3) {
            m17898J(i15, 3);
        }
        int i16 = savedState.f21874h;
        if (i16 != 3) {
            m17898J(i16, 5);
        }
        int i17 = savedState.f21875i;
        if (i17 != 3) {
            m17898J(i17, 8388611);
        }
        int i18 = savedState.f21876j;
        if (i18 != 3) {
            m17898J(i18, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i14) {
        m17897I();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            C3939b c3939b = (C3939b) getChildAt(i14).getLayoutParams();
            int i15 = c3939b.f21880d;
            boolean z14 = i15 == 1;
            boolean z15 = i15 == 2;
            if (z14 || z15) {
                savedState.f21872f = c3939b.f21877a;
                break;
            }
        }
        savedState.f21873g = this.f21859n;
        savedState.f21874h = this.f21860o;
        savedState.f21875i = this.f21861p;
        savedState.f21876j = this.f21862q;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.customview.widget.c r0 = r6.f21854i
            r0.m16901E(r7)
            androidx.customview.widget.c r0 = r6.f21855j
            r0.m16901E(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5f
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L6d
        L1a:
            r6.m17908f(r2)
            r6.f21863r = r1
            goto L6d
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            androidx.customview.widget.c r3 = r6.f21854i
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.m16929t(r4, r5)
            if (r3 == 0) goto L5a
            boolean r3 = r6.m17923w(r3)
            if (r3 == 0) goto L5a
            float r3 = r6.f21866u
            float r0 = r0 - r3
            float r3 = r6.f21867v
            float r7 = r7 - r3
            androidx.customview.widget.c r3 = r6.f21854i
            int r3 = r3.m16934y()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5a
            android.view.View r7 = r6.m17914l()
            if (r7 == 0) goto L5a
            int r7 = r6.m17917o(r7)
            r0 = 2
            if (r7 != r0) goto L5b
        L5a:
            r1 = r2
        L5b:
            r6.m17908f(r1)
            goto L6d
        L5f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f21866u = r0
            r6.f21867v = r7
            r6.f21863r = r1
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public int m17918p(View view) {
        return C46089t.m145446b(((C3939b) view.getLayoutParams()).f21877a, C46023c1.m145044z(this));
    }

    /* renamed from: q */
    public float m17919q(View view) {
        return ((C3939b) view.getLayoutParams()).f21878b;
    }

    /* renamed from: r */
    public final MotionEvent m17920r(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f21847H == null) {
                this.f21847H = new Matrix();
            }
            matrix.invert(this.f21847H);
            motionEventObtain.transform(this.f21847H);
        }
        return motionEventObtain;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z14) {
        super.requestDisallowInterceptTouchEvent(z14);
        if (z14) {
            m17908f(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f21857l) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f14) {
        this.f21849d = f14;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (m17925y(childAt)) {
                C46023c1.m145037v0(childAt, this.f21849d);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC3938a interfaceC3938a) {
        InterfaceC3938a interfaceC3938a2 = this.f21864s;
        if (interfaceC3938a2 != null) {
            m17894F(interfaceC3938a2);
        }
        if (interfaceC3938a != null) {
            m17903a(interfaceC3938a);
        }
        this.f21864s = interfaceC3938a;
    }

    public void setDrawerLockMode(int i14) {
        m17898J(i14, 3);
        m17898J(i14, 5);
    }

    public void setScrimColor(int i14) {
        this.f21851f = i14;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f21868w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i14) {
        this.f21868w = new ColorDrawable(i14);
        invalidate();
    }

    /* renamed from: u */
    public final boolean m17921u() {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            if (((C3939b) getChildAt(i14).getLayoutParams()).f21879c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public final boolean m17922v() {
        return m17915m() != null;
    }

    /* renamed from: w */
    public boolean m17923w(View view) {
        return ((C3939b) view.getLayoutParams()).f21877a == 0;
    }

    /* renamed from: x */
    public boolean m17924x(@NonNull View view) {
        if (m17925y(view)) {
            return (((C3939b) view.getLayoutParams()).f21880d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: y */
    public boolean m17925y(View view) {
        int iM145446b = C46089t.m145446b(((C3939b) view.getLayoutParams()).f21877a, C46023c1.m145044z(view));
        return ((iM145446b & 3) == 0 && (iM145446b & 5) == 0) ? false : true;
    }

    /* renamed from: z */
    public boolean m17926z(@NonNull View view) {
        if (m17925y(view)) {
            return ((C3939b) view.getLayoutParams()).f21878b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setStatusBarBackground(int i14) {
        this.f21868w = i14 != 0 ? C0149a.getDrawable(getContext(), i14) : null;
        invalidate();
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    public static class C3939b extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f21877a;

        /* renamed from: b */
        public float f21878b;

        /* renamed from: c */
        public boolean f21879c;

        /* renamed from: d */
        public int f21880d;

        public C3939b(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21877a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f21836K);
            this.f21877a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C3939b(int i14, int i15) {
            super(i14, i15);
            this.f21877a = 0;
        }

        public C3939b(@NonNull C3939b c3939b) {
            super((ViewGroup.MarginLayoutParams) c3939b);
            this.f21877a = 0;
            this.f21877a = c3939b.f21877a;
        }

        public C3939b(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21877a = 0;
        }

        public C3939b(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21877a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C3939b(getContext(), attributeSet);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C3937a();

        /* renamed from: f */
        public int f21872f;

        /* renamed from: g */
        public int f21873g;

        /* renamed from: h */
        public int f21874h;

        /* renamed from: i */
        public int f21875i;

        /* renamed from: j */
        public int f21876j;

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$SavedState$a */
        public class C3937a implements Parcelable.ClassLoaderCreator<SavedState> {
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

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21872f = 0;
            this.f21872f = parcel.readInt();
            this.f21873g = parcel.readInt();
            this.f21874h = parcel.readInt();
            this.f21875i = parcel.readInt();
            this.f21876j = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f21872f);
            parcel.writeInt(this.f21873g);
            parcel.writeInt(this.f21874h);
            parcel.writeInt(this.f21875i);
            parcel.writeInt(this.f21876j);
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.f21872f = 0;
        }
    }
}
