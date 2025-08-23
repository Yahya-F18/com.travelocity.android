package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import androidx.core.widget.C3775f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p167d3.C21209a;
import p423m3.C46063m1;

/* loaded from: classes.dex */
class DropDownListView extends ListView {

    /* renamed from: d */
    public final Rect f8047d;

    /* renamed from: e */
    public int f8048e;

    /* renamed from: f */
    public int f8049f;

    /* renamed from: g */
    public int f8050g;

    /* renamed from: h */
    public int f8051h;

    /* renamed from: i */
    public int f8052i;

    /* renamed from: j */
    public GateKeeperDrawable f8053j;

    /* renamed from: k */
    public boolean f8054k;

    /* renamed from: l */
    public boolean f8055l;

    /* renamed from: m */
    public boolean f8056m;

    /* renamed from: n */
    public C46063m1 f8057n;

    /* renamed from: o */
    public C3775f f8058o;

    /* renamed from: p */
    public RunnableC1641e f8059p;

    public static class GateKeeperDrawable extends DrawableWrapperCompat {

        /* renamed from: e */
        public boolean f8060e;

        public GateKeeperDrawable(Drawable drawable) {
            super(drawable);
            this.f8060e = true;
        }

        /* renamed from: b */
        public void m5465b(boolean z14) {
            this.f8060e = z14;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (this.f8060e) {
                super.draw(canvas);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void setHotspot(float f14, float f15) {
            if (this.f8060e) {
                super.setHotspot(f14, f15);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i14, int i15, int i16, int i17) {
            if (this.f8060e) {
                super.setHotspotBounds(i14, i15, i16, i17);
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f8060e) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z14, boolean z15) {
            if (this.f8060e) {
                return super.setVisible(z14, z15);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.DropDownListView$a */
    public static class C1637a {
        /* renamed from: a */
        public static void m5466a(View view, float f14, float f15) {
            view.drawableHotspotChanged(f14, f15);
        }
    }

    /* renamed from: androidx.appcompat.widget.DropDownListView$b */
    public static class C1638b {

        /* renamed from: a */
        public static Method f8061a;

        /* renamed from: b */
        public static Method f8062b;

        /* renamed from: c */
        public static Method f8063c;

        /* renamed from: d */
        public static boolean f8064d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f8061a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f8062b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f8063c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f8064d = true;
            } catch (NoSuchMethodException e14) {
                e14.printStackTrace();
            }
        }

        /* renamed from: a */
        public static boolean m5467a() {
            return f8064d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: b */
        public static void m5468b(DropDownListView dropDownListView, int i14, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                f8061a.invoke(dropDownListView, Integer.valueOf(i14), view, Boolean.FALSE, -1, -1);
                f8062b.invoke(dropDownListView, Integer.valueOf(i14));
                f8063c.invoke(dropDownListView, Integer.valueOf(i14));
            } catch (IllegalAccessException e14) {
                e14.printStackTrace();
            } catch (InvocationTargetException e15) {
                e15.printStackTrace();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.DropDownListView$c */
    public static class C1639c {
        /* renamed from: a */
        public static boolean m5469a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* renamed from: b */
        public static void m5470b(AbsListView absListView, boolean z14) {
            absListView.setSelectedChildViewEnabled(z14);
        }
    }

    /* renamed from: androidx.appcompat.widget.DropDownListView$d */
    public static class C1640d {

        /* renamed from: a */
        public static final Field f8065a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e14) {
                e14.printStackTrace();
            }
            f8065a = declaredField;
        }

        /* renamed from: a */
        public static boolean m5471a(AbsListView absListView) {
            Field field = f8065a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e14) {
                e14.printStackTrace();
                return false;
            }
        }

        /* renamed from: b */
        public static void m5472b(AbsListView absListView, boolean z14) throws IllegalAccessException, IllegalArgumentException {
            Field field = f8065a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z14));
                } catch (IllegalAccessException e14) {
                    e14.printStackTrace();
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.DropDownListView$e */
    public class RunnableC1641e implements Runnable {
        public RunnableC1641e() {
        }

        /* renamed from: a */
        public void m5473a() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f8059p = null;
            dropDownListView.removeCallbacks(this);
        }

        /* renamed from: b */
        public void m5474b() {
            DropDownListView.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f8059p = null;
            dropDownListView.drawableStateChanged();
        }
    }

    public DropDownListView(@NonNull Context context, boolean z14) {
        super(context, null, C1533R.attr.dropDownListViewStyle);
        this.f8047d = new Rect();
        this.f8048e = 0;
        this.f8049f = 0;
        this.f8050g = 0;
        this.f8051h = 0;
        this.f8055l = z14;
        setCacheColorHint(0);
    }

    private void setSelectorEnabled(boolean z14) {
        GateKeeperDrawable gateKeeperDrawable = this.f8053j;
        if (gateKeeperDrawable != null) {
            gateKeeperDrawable.m5465b(z14);
        }
    }

    /* renamed from: a */
    public final void m5452a() {
        this.f8056m = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f8052i - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C46063m1 c46063m1 = this.f8057n;
        if (c46063m1 != null) {
            c46063m1.m145332c();
            this.f8057n = null;
        }
    }

    /* renamed from: b */
    public final void m5453b(View view, int i14) {
        performItemClick(view, i14, getItemIdAtPosition(i14));
    }

    /* renamed from: c */
    public final void m5454c(Canvas canvas) {
        Drawable selector;
        if (this.f8047d.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f8047d);
        selector.draw(canvas);
    }

    /* renamed from: d */
    public int mo5455d(int i14, int i15, int i16, int i17, int i18) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i19 = 0;
        int i24 = 0;
        int i25 = 0;
        View view = null;
        while (i19 < count) {
            int itemViewType = adapter.getItemViewType(i19);
            if (itemViewType != i24) {
                view = null;
                i24 = itemViewType;
            }
            view = adapter.getView(i19, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i26 = layoutParams.height;
            view.measure(i14, i26 > 0 ? View.MeasureSpec.makeMeasureSpec(i26, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i19 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i17) {
                return (i18 < 0 || i19 <= i18 || i25 <= 0 || measuredHeight == i17) ? i17 : i25;
            }
            if (i18 >= 0 && i19 >= i18) {
                i25 = measuredHeight;
            }
            i19++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m5454c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f8059p != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m5464m();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo5456e(android.view.MotionEvent r8, int r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r3 = r1
            r9 = r2
            goto L46
        L11:
            r9 = r2
            r3 = r9
            goto L46
        L14:
            r3 = r1
            goto L17
        L16:
            r3 = r2
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = r1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.m5460i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.m5453b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.m5452a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.f r9 = r7.f8058o
            if (r9 != 0) goto L5a
            androidx.core.widget.f r9 = new androidx.core.widget.f
            r9.<init>(r7)
            r7.f8058o = r9
        L5a:
            androidx.core.widget.f r9 = r7.f8058o
            r9.m16563m(r1)
            androidx.core.widget.f r9 = r7.f8058o
            r9.onTouch(r7, r8)
            return r3
        L65:
            androidx.core.widget.f r7 = r7.f8058o
            if (r7 == 0) goto L6c
            r7.m16563m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.DropDownListView.mo5456e(android.view.MotionEvent, int):boolean");
    }

    /* renamed from: f */
    public final void m5457f(int i14, View view) throws IllegalAccessException, IllegalArgumentException {
        Rect rect = this.f8047d;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f8048e;
        rect.top -= this.f8049f;
        rect.right += this.f8050g;
        rect.bottom += this.f8051h;
        boolean zM5461j = m5461j();
        if (view.isEnabled() != zM5461j) {
            m5462k(!zM5461j);
            if (i14 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* renamed from: g */
    public final void m5458g(int i14, View view) throws IllegalAccessException, IllegalArgumentException {
        Drawable selector = getSelector();
        boolean z14 = (selector == null || i14 == -1) ? false : true;
        if (z14) {
            selector.setVisible(false, false);
        }
        m5457f(i14, view);
        if (z14) {
            Rect rect = this.f8047d;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            C21209a.m62328k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* renamed from: h */
    public final void m5459h(int i14, View view, float f14, float f15) throws IllegalAccessException, IllegalArgumentException {
        m5458g(i14, view);
        Drawable selector = getSelector();
        if (selector == null || i14 == -1) {
            return;
        }
        C21209a.m62328k(selector, f14, f15);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f8055l || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f8055l || super.hasWindowFocus();
    }

    /* renamed from: i */
    public final void m5460i(View view, int i14, float f14, float f15) throws IllegalAccessException, IllegalArgumentException {
        View childAt;
        this.f8056m = true;
        C1637a.m5466a(this, f14, f15);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i15 = this.f8052i;
        if (i15 != -1 && (childAt = getChildAt(i15 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f8052i = i14;
        C1637a.m5466a(view, f14 - view.getLeft(), f15 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m5459h(i14, view, f14, f15);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f8055l || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f8055l && this.f8054k) || super.isInTouchMode();
    }

    /* renamed from: j */
    public final boolean m5461j() {
        return Build.VERSION.SDK_INT >= 33 ? C1639c.m5469a(this) : C1640d.m5471a(this);
    }

    /* renamed from: k */
    public final void m5462k(boolean z14) throws IllegalAccessException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 33) {
            C1639c.m5470b(this, z14);
        } else {
            C1640d.m5472b(this, z14);
        }
    }

    /* renamed from: l */
    public final boolean m5463l() {
        return this.f8056m;
    }

    /* renamed from: m */
    public final void m5464m() {
        Drawable selector = getSelector();
        if (selector != null && m5463l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f8059p = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i14 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f8059p == null) {
            RunnableC1641e runnableC1641e = new RunnableC1641e();
            this.f8059p = runnableC1641e;
            runnableC1641e.m5474b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i14 < 30 || !C1638b.m5467a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    C1638b.m5468b(this, iPointToPosition, childAt);
                }
            }
            m5464m();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f8052i = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC1641e runnableC1641e = this.f8059p;
        if (runnableC1641e != null) {
            runnableC1641e.m5473a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z14) {
        this.f8054k = z14;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        GateKeeperDrawable gateKeeperDrawable = drawable != null ? new GateKeeperDrawable(drawable) : null;
        this.f8053j = gateKeeperDrawable;
        super.setSelector(gateKeeperDrawable);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f8048e = rect.left;
        this.f8049f = rect.top;
        this.f8050g = rect.right;
        this.f8051h = rect.bottom;
    }
}
