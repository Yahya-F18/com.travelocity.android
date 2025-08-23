package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import com.google.android.material.card.MaterialCardView;
import p423m3.C46023c1;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: d */
    public boolean f8069d;

    /* renamed from: e */
    public int f8070e;

    /* renamed from: f */
    public int f8071f;

    /* renamed from: g */
    public int f8072g;

    /* renamed from: h */
    public int f8073h;

    /* renamed from: i */
    public int f8074i;

    /* renamed from: j */
    public float f8075j;

    /* renamed from: k */
    public boolean f8076k;

    /* renamed from: l */
    public int[] f8077l;

    /* renamed from: m */
    public int[] f8078m;

    /* renamed from: n */
    public Drawable f8079n;

    /* renamed from: o */
    public int f8080o;

    /* renamed from: p */
    public int f8081p;

    /* renamed from: q */
    public int f8082q;

    /* renamed from: r */
    public int f8083r;

    /* renamed from: androidx.appcompat.widget.LinearLayoutCompat$a */
    public static class C1642a extends LinearLayout.LayoutParams {
        public C1642a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C1642a(int i14, int i15) {
            super(i14, i15);
        }

        public C1642a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C1642a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public LinearLayoutCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m5475j(int r10, int r11) {
        /*
            r9 = this;
            int r0 = r9.getMeasuredWidth()
            r1 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            r0 = 0
        Lb:
            if (r0 >= r10) goto L3d
            android.view.View r3 = r9.m5485q(r0)
            int r1 = r3.getVisibility()
            r2 = 8
            if (r1 == r2) goto L36
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r1 = (androidx.appcompat.widget.LinearLayoutCompat.C1642a) r1
            int r2 = r1.width
            r5 = -1
            if (r2 != r5) goto L36
            int r8 = r1.height
            int r2 = r3.getMeasuredHeight()
            r1.height = r2
            r5 = 0
            r7 = 0
            r2 = r9
            r6 = r11
            r2.measureChildWithMargins(r3, r4, r5, r6, r7)
            r1.height = r8
            goto L38
        L36:
            r2 = r9
            r6 = r11
        L38:
            int r0 = r0 + 1
            r9 = r2
            r11 = r6
            goto Lb
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m5475j(int, int):void");
    }

    /* renamed from: y */
    private void m5476y(View view, int i14, int i15, int i16, int i17) {
        view.layout(i14, i15, i16 + i14, i17 + i15);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1642a;
    }

    /* renamed from: e */
    public void m5477e(Canvas canvas) {
        int right;
        int left;
        int i14;
        int virtualChildCount = getVirtualChildCount();
        boolean zM5752b = C1703m0.m5752b(this);
        for (int i15 = 0; i15 < virtualChildCount; i15++) {
            View viewM5485q = m5485q(i15);
            if (viewM5485q != null && viewM5485q.getVisibility() != 8 && m5486r(i15)) {
                C1642a c1642a = (C1642a) viewM5485q.getLayoutParams();
                m5480h(canvas, zM5752b ? viewM5485q.getRight() + ((LinearLayout.LayoutParams) c1642a).rightMargin : (viewM5485q.getLeft() - ((LinearLayout.LayoutParams) c1642a).leftMargin) - this.f8080o);
            }
        }
        if (m5486r(virtualChildCount)) {
            View viewM5485q2 = m5485q(virtualChildCount - 1);
            if (viewM5485q2 != null) {
                C1642a c1642a2 = (C1642a) viewM5485q2.getLayoutParams();
                if (zM5752b) {
                    left = viewM5485q2.getLeft() - ((LinearLayout.LayoutParams) c1642a2).leftMargin;
                    i14 = this.f8080o;
                    right = left - i14;
                } else {
                    right = viewM5485q2.getRight() + ((LinearLayout.LayoutParams) c1642a2).rightMargin;
                }
            } else if (zM5752b) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i14 = this.f8080o;
                right = left - i14;
            }
            m5480h(canvas, right);
        }
    }

    /* renamed from: f */
    public void m5478f(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i14 = 0; i14 < virtualChildCount; i14++) {
            View viewM5485q = m5485q(i14);
            if (viewM5485q != null && viewM5485q.getVisibility() != 8 && m5486r(i14)) {
                m5479g(canvas, (viewM5485q.getTop() - ((LinearLayout.LayoutParams) ((C1642a) viewM5485q.getLayoutParams())).topMargin) - this.f8081p);
            }
        }
        if (m5486r(virtualChildCount)) {
            View viewM5485q2 = m5485q(virtualChildCount - 1);
            m5479g(canvas, viewM5485q2 == null ? (getHeight() - getPaddingBottom()) - this.f8081p : viewM5485q2.getBottom() + ((LinearLayout.LayoutParams) ((C1642a) viewM5485q2.getLayoutParams())).bottomMargin);
        }
    }

    /* renamed from: g */
    public void m5479g(Canvas canvas, int i14) {
        this.f8079n.setBounds(getPaddingLeft() + this.f8083r, i14, (getWidth() - getPaddingRight()) - this.f8083r, this.f8081p + i14);
        this.f8079n.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i14;
        if (this.f8070e < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i15 = this.f8070e;
        if (childCount <= i15) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i15);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f8070e == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f8071f;
        if (this.f8072g == 1 && (i14 = this.f8073h & 112) != 48) {
            if (i14 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f8074i) / 2;
            } else if (i14 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f8074i;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((C1642a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f8070e;
    }

    public Drawable getDividerDrawable() {
        return this.f8079n;
    }

    public int getDividerPadding() {
        return this.f8083r;
    }

    public int getDividerWidth() {
        return this.f8080o;
    }

    public int getGravity() {
        return this.f8073h;
    }

    public int getOrientation() {
        return this.f8072g;
    }

    public int getShowDividers() {
        return this.f8082q;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f8075j;
    }

    /* renamed from: h */
    public void m5480h(Canvas canvas, int i14) {
        this.f8079n.setBounds(i14, getPaddingTop() + this.f8083r, this.f8080o + i14, (getHeight() - getPaddingBottom()) - this.f8083r);
        this.f8079n.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5481i(int r10, int r11) {
        /*
            r9 = this;
            int r0 = r9.getMeasuredHeight()
            r1 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            r0 = 0
        Lb:
            if (r0 >= r10) goto L3d
            android.view.View r3 = r9.m5485q(r0)
            int r1 = r3.getVisibility()
            r2 = 8
            if (r1 == r2) goto L36
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r1 = (androidx.appcompat.widget.LinearLayoutCompat.C1642a) r1
            int r2 = r1.height
            r4 = -1
            if (r2 != r4) goto L36
            int r8 = r1.width
            int r2 = r3.getMeasuredWidth()
            r1.width = r2
            r5 = 0
            r7 = 0
            r2 = r9
            r4 = r11
            r2.measureChildWithMargins(r3, r4, r5, r6, r7)
            r1.width = r8
            goto L38
        L36:
            r2 = r9
            r4 = r11
        L38:
            int r0 = r0 + 1
            r9 = r2
            r11 = r4
            goto Lb
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m5481i(int, int):void");
    }

    @Override // android.view.ViewGroup
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C1642a generateDefaultLayoutParams() {
        int i14 = this.f8072g;
        if (i14 == 0) {
            return new C1642a(-2, -2);
        }
        if (i14 == 1) {
            return new C1642a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C1642a generateLayoutParams(AttributeSet attributeSet) {
        return new C1642a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C1642a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1642a ? new C1642a((ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1642a((ViewGroup.MarginLayoutParams) layoutParams) : new C1642a(layoutParams);
    }

    /* renamed from: n */
    public int m5482n(View view, int i14) {
        return 0;
    }

    /* renamed from: o */
    public int m5483o(View view) {
        return 0;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.f8079n == null) {
            return;
        }
        if (this.f8072g == 1) {
            m5478f(canvas);
        } else {
            m5477e(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        if (this.f8072g == 1) {
            m5488t(i14, i15, i16, i17);
        } else {
            m5487s(i14, i15, i16, i17);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        if (this.f8072g == 1) {
            m5492x(i14, i15);
        } else {
            m5490v(i14, i15);
        }
    }

    /* renamed from: p */
    public int m5484p(View view) {
        return 0;
    }

    /* renamed from: q */
    public View m5485q(int i14) {
        return getChildAt(i14);
    }

    /* renamed from: r */
    public boolean m5486r(int i14) {
        if (i14 == 0) {
            return (this.f8082q & 1) != 0;
        }
        if (i14 == getChildCount()) {
            return (this.f8082q & 4) != 0;
        }
        if ((this.f8082q & 2) != 0) {
            for (int i15 = i14 - 1; i15 >= 0; i15--) {
                if (getChildAt(i15).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m5487s(int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m5487s(int, int, int, int):void");
    }

    public void setBaselineAligned(boolean z14) {
        this.f8069d = z14;
    }

    public void setBaselineAlignedChildIndex(int i14) {
        if (i14 >= 0 && i14 < getChildCount()) {
            this.f8070e = i14;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f8079n) {
            return;
        }
        this.f8079n = drawable;
        if (drawable != null) {
            this.f8080o = drawable.getIntrinsicWidth();
            this.f8081p = drawable.getIntrinsicHeight();
        } else {
            this.f8080o = 0;
            this.f8081p = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i14) {
        this.f8083r = i14;
    }

    public void setGravity(int i14) {
        if (this.f8073h != i14) {
            if ((8388615 & i14) == 0) {
                i14 |= 8388611;
            }
            if ((i14 & 112) == 0) {
                i14 |= 48;
            }
            this.f8073h = i14;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i14) {
        int i15 = i14 & 8388615;
        int i16 = this.f8073h;
        if ((8388615 & i16) != i15) {
            this.f8073h = i15 | ((-8388616) & i16);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z14) {
        this.f8076k = z14;
    }

    public void setOrientation(int i14) {
        if (this.f8072g != i14) {
            this.f8072g = i14;
            requestLayout();
        }
    }

    public void setShowDividers(int i14) {
        if (i14 != this.f8082q) {
            requestLayout();
        }
        this.f8082q = i14;
    }

    public void setVerticalGravity(int i14) {
        int i15 = i14 & 112;
        int i16 = this.f8073h;
        if ((i16 & 112) != i15) {
            this.f8073h = i15 | (i16 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f14) {
        this.f8075j = Math.max(0.0f, f14);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m5488t(int r12, int r13, int r14, int r15) {
        /*
            r11 = this;
            int r0 = r11.getPaddingLeft()
            int r14 = r14 - r12
            int r12 = r11.getPaddingRight()
            int r12 = r14 - r12
            int r14 = r14 - r0
            int r1 = r11.getPaddingRight()
            int r14 = r14 - r1
            int r1 = r11.getVirtualChildCount()
            int r2 = r11.f8073h
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 8388615(0x800007, float:1.1754953E-38)
            r2 = r2 & r4
            r4 = 16
            if (r3 == r4) goto L35
            r4 = 80
            if (r3 == r4) goto L2a
            int r13 = r11.getPaddingTop()
            goto L41
        L2a:
            int r3 = r11.getPaddingTop()
            int r3 = r3 + r15
            int r3 = r3 - r13
            int r13 = r11.f8074i
            int r13 = r3 - r13
            goto L41
        L35:
            int r3 = r11.getPaddingTop()
            int r15 = r15 - r13
            int r13 = r11.f8074i
            int r15 = r15 - r13
            int r15 = r15 / 2
            int r13 = r3 + r15
        L41:
            r15 = 0
        L42:
            if (r15 >= r1) goto Lba
            android.view.View r4 = r11.m5485q(r15)
            r9 = 1
            if (r4 != 0) goto L52
            int r3 = r11.m5491w(r15)
            int r13 = r13 + r3
        L50:
            r3 = r11
            goto Lb7
        L52:
            int r3 = r4.getVisibility()
            r5 = 8
            if (r3 == r5) goto L50
            int r7 = r4.getMeasuredWidth()
            int r8 = r4.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            r10 = r3
            androidx.appcompat.widget.LinearLayoutCompat$a r10 = (androidx.appcompat.widget.LinearLayoutCompat.C1642a) r10
            int r3 = r10.gravity
            if (r3 >= 0) goto L6e
            r3 = r2
        L6e:
            int r5 = r11.getLayoutDirection()
            int r3 = p423m3.C46089t.m145446b(r3, r5)
            r3 = r3 & 7
            if (r3 == r9) goto L88
            r5 = 5
            if (r3 == r5) goto L82
            int r3 = r10.leftMargin
            int r3 = r3 + r0
        L80:
            r5 = r3
            goto L93
        L82:
            int r3 = r12 - r7
            int r5 = r10.rightMargin
        L86:
            int r3 = r3 - r5
            goto L80
        L88:
            int r3 = r14 - r7
            int r3 = r3 / 2
            int r3 = r3 + r0
            int r5 = r10.leftMargin
            int r3 = r3 + r5
            int r5 = r10.rightMargin
            goto L86
        L93:
            boolean r3 = r11.m5486r(r15)
            if (r3 == 0) goto L9c
            int r3 = r11.f8081p
            int r13 = r13 + r3
        L9c:
            int r3 = r10.topMargin
            int r13 = r13 + r3
            int r3 = r11.m5483o(r4)
            int r6 = r13 + r3
            r3 = r11
            r3.m5476y(r4, r5, r6, r7, r8)
            int r11 = r10.bottomMargin
            int r8 = r8 + r11
            int r11 = r3.m5484p(r4)
            int r8 = r8 + r11
            int r13 = r13 + r8
            int r11 = r3.m5482n(r4, r15)
            int r15 = r15 + r11
        Lb7:
            int r15 = r15 + r9
            r11 = r3
            goto L42
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m5488t(int, int, int, int):void");
    }

    /* renamed from: u */
    public void m5489u(View view, int i14, int i15, int i16, int i17, int i18) {
        measureChildWithMargins(view, i15, i16, i17, i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0461  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m5490v(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 1294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m5490v(int, int):void");
    }

    /* renamed from: w */
    public int m5491w(int i14) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0160  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m5492x(int r28, int r29) {
        /*
            Method dump skipped, instructions count: 879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.m5492x(int, int):void");
    }

    public LinearLayoutCompat(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f8069d = true;
        this.f8070e = -1;
        this.f8071f = 0;
        this.f8073h = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, C1533R.styleable.LinearLayoutCompat, i14, 0);
        C46023c1.m145017l0(this, context, C1533R.styleable.LinearLayoutCompat, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        int iM5668k = c1689f0M5657v.m5668k(C1533R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (iM5668k >= 0) {
            setOrientation(iM5668k);
        }
        int iM5668k2 = c1689f0M5657v.m5668k(C1533R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (iM5668k2 >= 0) {
            setGravity(iM5668k2);
        }
        boolean zM5658a = c1689f0M5657v.m5658a(C1533R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!zM5658a) {
            setBaselineAligned(zM5658a);
        }
        this.f8075j = c1689f0M5657v.m5666i(C1533R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f8070e = c1689f0M5657v.m5668k(C1533R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f8076k = c1689f0M5657v.m5658a(C1533R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(c1689f0M5657v.m5664g(C1533R.styleable.LinearLayoutCompat_divider));
        this.f8082q = c1689f0M5657v.m5668k(C1533R.styleable.LinearLayoutCompat_showDividers, 0);
        this.f8083r = c1689f0M5657v.m5663f(C1533R.styleable.LinearLayoutCompat_dividerPadding, 0);
        c1689f0M5657v.m5678x();
    }
}
