package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: d */
    public boolean f7876d;

    /* renamed from: e */
    public View f7877e;

    /* renamed from: f */
    public View f7878f;

    /* renamed from: g */
    public View f7879g;

    /* renamed from: h */
    public Drawable f7880h;

    /* renamed from: i */
    public Drawable f7881i;

    /* renamed from: j */
    public Drawable f7882j;

    /* renamed from: k */
    public boolean f7883k;

    /* renamed from: l */
    public boolean f7884l;

    /* renamed from: m */
    public int f7885m;

    /* renamed from: androidx.appcompat.widget.ActionBarContainer$a */
    public static class C1604a {
        /* renamed from: a */
        public static void m5338a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new ActionBarBackgroundDrawable(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.ActionBar);
        this.f7880h = typedArrayObtainStyledAttributes.getDrawable(C1533R.styleable.ActionBar_background);
        this.f7881i = typedArrayObtainStyledAttributes.getDrawable(C1533R.styleable.ActionBar_backgroundStacked);
        this.f7885m = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1533R.styleable.ActionBar_height, -1);
        boolean z14 = true;
        if (getId() == C1533R.id.split_action_bar) {
            this.f7883k = true;
            this.f7882j = typedArrayObtainStyledAttributes.getDrawable(C1533R.styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f7883k ? this.f7880h != null || this.f7881i != null : this.f7882j != null) {
            z14 = false;
        }
        setWillNotDraw(z14);
    }

    /* renamed from: a */
    public final int m5336a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    public final boolean m5337b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7880h;
        if (drawable != null && drawable.isStateful()) {
            this.f7880h.setState(getDrawableState());
        }
        Drawable drawable2 = this.f7881i;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f7881i.setState(getDrawableState());
        }
        Drawable drawable3 = this.f7882j;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f7882j.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f7877e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7880h;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f7881i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f7882j;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f7878f = findViewById(C1533R.id.action_bar);
        this.f7879g = findViewById(C1533R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f7876d || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        /*
            r4 = this;
            super.onLayout(r5, r6, r7, r8, r9)
            android.view.View r5 = r4.f7877e
            r7 = 8
            r9 = 1
            r0 = 0
            if (r5 == 0) goto L13
            int r1 = r5.getVisibility()
            if (r1 == r7) goto L13
            r1 = r9
            goto L14
        L13:
            r1 = r0
        L14:
            if (r5 == 0) goto L33
            int r2 = r5.getVisibility()
            if (r2 == r7) goto L33
            int r7 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r2 = r5.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r3 = r5.getMeasuredHeight()
            int r3 = r7 - r3
            int r2 = r2.bottomMargin
            int r3 = r3 - r2
            int r7 = r7 - r2
            r5.layout(r6, r3, r8, r7)
        L33:
            boolean r6 = r4.f7883k
            if (r6 == 0) goto L4b
            android.graphics.drawable.Drawable r5 = r4.f7882j
            if (r5 == 0) goto L48
            int r6 = r4.getMeasuredWidth()
            int r7 = r4.getMeasuredHeight()
            r5.setBounds(r0, r0, r6, r7)
            goto Lbe
        L48:
            r9 = r0
            goto Lbe
        L4b:
            android.graphics.drawable.Drawable r6 = r4.f7880h
            if (r6 == 0) goto La3
            android.view.View r6 = r4.f7878f
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L75
            android.graphics.drawable.Drawable r6 = r4.f7880h
            android.view.View r7 = r4.f7878f
            int r7 = r7.getLeft()
            android.view.View r8 = r4.f7878f
            int r8 = r8.getTop()
            android.view.View r0 = r4.f7878f
            int r0 = r0.getRight()
            android.view.View r2 = r4.f7878f
            int r2 = r2.getBottom()
            r6.setBounds(r7, r8, r0, r2)
            goto La2
        L75:
            android.view.View r6 = r4.f7879g
            if (r6 == 0) goto L9d
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L9d
            android.graphics.drawable.Drawable r6 = r4.f7880h
            android.view.View r7 = r4.f7879g
            int r7 = r7.getLeft()
            android.view.View r8 = r4.f7879g
            int r8 = r8.getTop()
            android.view.View r0 = r4.f7879g
            int r0 = r0.getRight()
            android.view.View r2 = r4.f7879g
            int r2 = r2.getBottom()
            r6.setBounds(r7, r8, r0, r2)
            goto La2
        L9d:
            android.graphics.drawable.Drawable r6 = r4.f7880h
            r6.setBounds(r0, r0, r0, r0)
        La2:
            r0 = r9
        La3:
            r4.f7884l = r1
            if (r1 == 0) goto L48
            android.graphics.drawable.Drawable r6 = r4.f7881i
            if (r6 == 0) goto L48
            int r7 = r5.getLeft()
            int r8 = r5.getTop()
            int r0 = r5.getRight()
            int r5 = r5.getBottom()
            r6.setBounds(r7, r8, r0, r5)
        Lbe:
            if (r9 == 0) goto Lc3
            r4.invalidate()
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        int i16;
        if (this.f7878f == null && View.MeasureSpec.getMode(i15) == Integer.MIN_VALUE && (i16 = this.f7885m) >= 0) {
            i15 = View.MeasureSpec.makeMeasureSpec(Math.min(i16, View.MeasureSpec.getSize(i15)), Integer.MIN_VALUE);
        }
        super.onMeasure(i14, i15);
        if (this.f7878f == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i15);
        View view = this.f7877e;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!m5337b(this.f7878f) ? m5336a(this.f7878f) : !m5337b(this.f7879g) ? m5336a(this.f7879g) : 0) + m5336a(this.f7877e), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i15) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f7880h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f7880h);
        }
        this.f7880h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f7878f;
            if (view != null) {
                this.f7880h.setBounds(view.getLeft(), this.f7878f.getTop(), this.f7878f.getRight(), this.f7878f.getBottom());
            }
        }
        boolean z14 = false;
        if (!this.f7883k ? !(this.f7880h != null || this.f7881i != null) : this.f7882j == null) {
            z14 = true;
        }
        setWillNotDraw(z14);
        invalidate();
        C1604a.m5338a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7882j;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7882j);
        }
        this.f7882j = drawable;
        boolean z14 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7883k && (drawable2 = this.f7882j) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f7883k ? !(this.f7880h != null || this.f7881i != null) : this.f7882j == null) {
            z14 = true;
        }
        setWillNotDraw(z14);
        invalidate();
        C1604a.m5338a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f7881i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f7881i);
        }
        this.f7881i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f7884l && (drawable2 = this.f7881i) != null) {
                drawable2.setBounds(this.f7877e.getLeft(), this.f7877e.getTop(), this.f7877e.getRight(), this.f7877e.getBottom());
            }
        }
        boolean z14 = false;
        if (!this.f7883k ? !(this.f7880h != null || this.f7881i != null) : this.f7882j == null) {
            z14 = true;
        }
        setWillNotDraw(z14);
        invalidate();
        C1604a.m5338a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f7877e;
        if (view != null) {
            removeView(view);
        }
        this.f7877e = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z14) {
        this.f7876d = z14;
        setDescendantFocusability(z14 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
        boolean z14 = i14 == 0;
        Drawable drawable = this.f7880h;
        if (drawable != null) {
            drawable.setVisible(z14, false);
        }
        Drawable drawable2 = this.f7881i;
        if (drawable2 != null) {
            drawable2.setVisible(z14, false);
        }
        Drawable drawable3 = this.f7882j;
        if (drawable3 != null) {
            drawable3.setVisible(z14, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        if (drawable == this.f7880h && !this.f7883k) {
            return true;
        }
        if (drawable == this.f7881i && this.f7884l) {
            return true;
        }
        return (drawable == this.f7882j && this.f7883k) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i14) {
        if (i14 != 0) {
            return super.startActionModeForChild(view, callback, i14);
        }
        return null;
    }
}
