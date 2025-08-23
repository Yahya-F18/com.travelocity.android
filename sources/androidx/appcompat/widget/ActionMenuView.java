package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.widget.LinearLayoutCompat;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements C1594e.b, InterfaceC1599j {

    /* renamed from: A */
    public int f7968A;

    /* renamed from: B */
    public int f7969B;

    /* renamed from: C */
    public int f7970C;

    /* renamed from: D */
    public InterfaceC1622e f7971D;

    /* renamed from: s */
    public C1594e f7972s;

    /* renamed from: t */
    public Context f7973t;

    /* renamed from: u */
    public int f7974u;

    /* renamed from: v */
    public boolean f7975v;

    /* renamed from: w */
    public ActionMenuPresenter f7976w;

    /* renamed from: x */
    public InterfaceC1598i.a f7977x;

    /* renamed from: y */
    public C1594e.a f7978y;

    /* renamed from: z */
    public boolean f7979z;

    /* renamed from: androidx.appcompat.widget.ActionMenuView$a */
    public interface InterfaceC1618a {
        /* renamed from: a */
        boolean mo5148a();

        /* renamed from: b */
        boolean mo5149b();
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$c */
    public static class C1620c extends LinearLayoutCompat.C1642a {

        /* renamed from: a */
        @ViewDebug.ExportedProperty
        public boolean f7980a;

        /* renamed from: b */
        @ViewDebug.ExportedProperty
        public int f7981b;

        /* renamed from: c */
        @ViewDebug.ExportedProperty
        public int f7982c;

        /* renamed from: d */
        @ViewDebug.ExportedProperty
        public boolean f7983d;

        /* renamed from: e */
        @ViewDebug.ExportedProperty
        public boolean f7984e;

        /* renamed from: f */
        public boolean f7985f;

        public C1620c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C1620c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C1620c(C1620c c1620c) {
            super((ViewGroup.LayoutParams) c1620c);
            this.f7980a = c1620c.f7980a;
        }

        public C1620c(int i14, int i15) {
            super(i14, i15);
            this.f7980a = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$d */
    public class C1621d implements C1594e.a {
        public C1621d() {
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: a */
        public boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
            InterfaceC1622e interfaceC1622e = ActionMenuView.this.f7971D;
            return interfaceC1622e != null && interfaceC1622e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: b */
        public void mo4915b(@NonNull C1594e c1594e) {
            C1594e.a aVar = ActionMenuView.this.f7978y;
            if (aVar != null) {
                aVar.mo4915b(c1594e);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$e */
    public interface InterfaceC1622e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m5391J(android.view.View r5, int r6, int r7, int r8, int r9) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.ActionMenuView$c r0 = (androidx.appcompat.widget.ActionMenuView.C1620c) r0
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = r1 - r9
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            boolean r9 = r5 instanceof androidx.appcompat.view.menu.ActionMenuItemView
            if (r9 == 0) goto L1b
            r9 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r9 = (androidx.appcompat.view.menu.ActionMenuItemView) r9
            goto L1c
        L1b:
            r9 = 0
        L1c:
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L28
            boolean r9 = r9.m5152e()
            if (r9 == 0) goto L28
            r9 = r2
            goto L29
        L28:
            r9 = r1
        L29:
            if (r7 <= 0) goto L4c
            r3 = 2
            if (r9 == 0) goto L30
            if (r7 < r3) goto L4c
        L30:
            int r7 = r7 * r6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            r5.measure(r7, r8)
            int r7 = r5.getMeasuredWidth()
            int r4 = r7 / r6
            int r7 = r7 % r6
            if (r7 == 0) goto L45
            int r4 = r4 + 1
        L45:
            if (r9 == 0) goto L4a
            if (r4 >= r3) goto L4a
            goto L4d
        L4a:
            r3 = r4
            goto L4d
        L4c:
            r3 = r1
        L4d:
            boolean r7 = r0.f7980a
            if (r7 != 0) goto L54
            if (r9 == 0) goto L54
            r1 = r2
        L54:
            r0.f7983d = r1
            r0.f7981b = r3
            int r6 = r6 * r3
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            r5.measure(r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.m5391J(android.view.View, int, int, int, int):int");
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C1620c generateDefaultLayoutParams() {
        C1620c c1620c = new C1620c(-2, -2);
        ((LinearLayout.LayoutParams) c1620c).gravity = 16;
        return c1620c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C1620c generateLayoutParams(AttributeSet attributeSet) {
        return new C1620c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C1620c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C1620c c1620c = layoutParams instanceof C1620c ? new C1620c((C1620c) layoutParams) : new C1620c(layoutParams);
        if (((LinearLayout.LayoutParams) c1620c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c1620c).gravity = 16;
        }
        return c1620c;
    }

    /* renamed from: D */
    public C1620c m5395D() {
        C1620c c1620cGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c1620cGenerateDefaultLayoutParams.f7980a = true;
        return c1620cGenerateDefaultLayoutParams;
    }

    /* renamed from: E */
    public boolean m5396E(int i14) {
        boolean zMo5148a = false;
        if (i14 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i14 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i14);
        if (i14 < getChildCount() && (childAt instanceof InterfaceC1618a)) {
            zMo5148a = ((InterfaceC1618a) childAt).mo5148a();
        }
        return (i14 <= 0 || !(childAt2 instanceof InterfaceC1618a)) ? zMo5148a : ((InterfaceC1618a) childAt2).mo5149b() | zMo5148a;
    }

    /* renamed from: F */
    public boolean m5397F() {
        ActionMenuPresenter actionMenuPresenter = this.f7976w;
        return actionMenuPresenter != null && actionMenuPresenter.m5376B();
    }

    /* renamed from: G */
    public boolean m5398G() {
        ActionMenuPresenter actionMenuPresenter = this.f7976w;
        return actionMenuPresenter != null && actionMenuPresenter.m5378D();
    }

    /* renamed from: H */
    public boolean m5399H() {
        ActionMenuPresenter actionMenuPresenter = this.f7976w;
        return actionMenuPresenter != null && actionMenuPresenter.m5379E();
    }

    /* renamed from: I */
    public boolean m5400I() {
        return this.f7975v;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* renamed from: K */
    public final void m5401K(int i14, int i15) {
        long j14;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        ?? r34;
        int i18;
        int mode = View.MeasureSpec.getMode(i15);
        int size = View.MeasureSpec.getSize(i14);
        int size2 = View.MeasureSpec.getSize(i15);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i15, paddingTop, -2);
        int i19 = size - paddingLeft;
        int i24 = this.f7969B;
        int i25 = i19 / i24;
        int i26 = i19 % i24;
        if (i25 == 0) {
            setMeasuredDimension(i19, 0);
            return;
        }
        int i27 = i24 + (i26 / i25);
        int childCount = getChildCount();
        int iMax = 0;
        int i28 = 0;
        boolean z16 = false;
        int i29 = 0;
        int iMax2 = 0;
        int i34 = 0;
        long j15 = 0;
        while (i28 < childCount) {
            View childAt = getChildAt(i28);
            int i35 = size2;
            if (childAt.getVisibility() == 8) {
                i18 = i27;
            } else {
                boolean z17 = childAt instanceof ActionMenuItemView;
                i29++;
                if (z17) {
                    int i36 = this.f7970C;
                    z15 = z17;
                    r34 = 0;
                    childAt.setPadding(i36, 0, i36, 0);
                } else {
                    z15 = z17;
                    r34 = 0;
                }
                C1620c c1620c = (C1620c) childAt.getLayoutParams();
                c1620c.f7985f = r34;
                c1620c.f7982c = r34;
                c1620c.f7981b = r34;
                c1620c.f7983d = r34;
                ((LinearLayout.LayoutParams) c1620c).leftMargin = r34;
                ((LinearLayout.LayoutParams) c1620c).rightMargin = r34;
                c1620c.f7984e = z15 && ((ActionMenuItemView) childAt).m5152e();
                int iM5391J = m5391J(childAt, i27, c1620c.f7980a ? 1 : i25, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM5391J);
                i18 = i27;
                if (c1620c.f7983d) {
                    i34++;
                }
                if (c1620c.f7980a) {
                    z16 = true;
                }
                i25 -= iM5391J;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM5391J == 1) {
                    j15 |= 1 << i28;
                }
            }
            i28++;
            size2 = i35;
            i27 = i18;
        }
        int i37 = size2;
        int i38 = i27;
        char c14 = 2;
        boolean z18 = z16 && i29 == 2;
        boolean z19 = false;
        while (i34 > 0 && i25 > 0) {
            int i39 = Integer.MAX_VALUE;
            long j16 = 0;
            char c15 = c14;
            int i44 = 0;
            int i45 = 0;
            j14 = 1;
            while (i45 < childCount) {
                C1620c c1620c2 = (C1620c) getChildAt(i45).getLayoutParams();
                boolean z24 = z18;
                if (c1620c2.f7983d) {
                    int i46 = c1620c2.f7981b;
                    if (i46 < i39) {
                        j16 = 1 << i45;
                        i39 = i46;
                        i44 = 1;
                    } else if (i46 == i39) {
                        j16 |= 1 << i45;
                        i44++;
                    }
                }
                i45++;
                z18 = z24;
            }
            boolean z25 = z18;
            j15 |= j16;
            if (i44 > i25) {
                break;
            }
            int i47 = i39 + 1;
            int i48 = 0;
            while (i48 < childCount) {
                View childAt2 = getChildAt(i48);
                C1620c c1620c3 = (C1620c) childAt2.getLayoutParams();
                long j17 = 1 << i48;
                if ((j16 & j17) == 0) {
                    if (c1620c3.f7981b == i47) {
                        j15 |= j17;
                    }
                    i17 = i48;
                } else {
                    if (!z25 || !c1620c3.f7984e) {
                        i17 = i48;
                        z14 = true;
                    } else if (i25 == 1) {
                        int i49 = this.f7970C;
                        z14 = true;
                        i17 = i48;
                        childAt2.setPadding(i49 + i38, 0, i49, 0);
                    } else {
                        i17 = i48;
                        z14 = true;
                    }
                    c1620c3.f7981b++;
                    c1620c3.f7985f = z14;
                    i25--;
                }
                i48 = i17 + 1;
            }
            c14 = c15;
            z18 = z25;
            z19 = true;
        }
        j14 = 1;
        boolean z26 = !z16 && i29 == 1;
        if (i25 <= 0 || j15 == 0 || (i25 >= i29 - 1 && !z26 && iMax2 <= 1)) {
            i16 = 0;
        } else {
            float fBitCount = Long.bitCount(j15);
            if (z26) {
                i16 = 0;
            } else {
                if ((j15 & j14) != 0) {
                    i16 = 0;
                    if (!((C1620c) getChildAt(0).getLayoutParams()).f7984e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i16 = 0;
                }
                int i54 = childCount - 1;
                if ((j15 & (1 << i54)) != 0 && !((C1620c) getChildAt(i54).getLayoutParams()).f7984e) {
                    fBitCount -= 0.5f;
                }
            }
            int i55 = fBitCount > 0.0f ? (int) ((i25 * i38) / fBitCount) : i16;
            boolean z27 = z19;
            for (int i56 = i16; i56 < childCount; i56++) {
                if ((j15 & (1 << i56)) != 0) {
                    View childAt3 = getChildAt(i56);
                    C1620c c1620c4 = (C1620c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1620c4.f7982c = i55;
                        c1620c4.f7985f = true;
                        if (i56 == 0 && !c1620c4.f7984e) {
                            ((LinearLayout.LayoutParams) c1620c4).leftMargin = (-i55) / 2;
                        }
                        z27 = true;
                    } else if (c1620c4.f7980a) {
                        c1620c4.f7982c = i55;
                        c1620c4.f7985f = true;
                        ((LinearLayout.LayoutParams) c1620c4).rightMargin = (-i55) / 2;
                        z27 = true;
                    } else {
                        if (i56 != 0) {
                            ((LinearLayout.LayoutParams) c1620c4).leftMargin = i55 / 2;
                        }
                        if (i56 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c1620c4).rightMargin = i55 / 2;
                        }
                    }
                }
            }
            z19 = z27;
        }
        if (z19) {
            for (int i57 = i16; i57 < childCount; i57++) {
                View childAt4 = getChildAt(i57);
                C1620c c1620c5 = (C1620c) childAt4.getLayoutParams();
                if (c1620c5.f7985f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1620c5.f7981b * i38) + c1620c5.f7982c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i19, mode != 1073741824 ? iMax : i37);
    }

    /* renamed from: L */
    public C1594e m5402L() {
        return this.f7972s;
    }

    /* renamed from: M */
    public void m5403M(InterfaceC1598i.a aVar, C1594e.a aVar2) {
        this.f7977x = aVar;
        this.f7978y = aVar2;
    }

    /* renamed from: N */
    public boolean m5404N() {
        ActionMenuPresenter actionMenuPresenter = this.f7976w;
        return actionMenuPresenter != null && actionMenuPresenter.m5385K();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j
    /* renamed from: a */
    public void mo5158a(C1594e c1594e) {
        this.f7972s = c1594e;
    }

    @Override // androidx.appcompat.view.menu.C1594e.b
    /* renamed from: b */
    public boolean mo5159b(C1596g c1596g) {
        return this.f7972s.m5237M(c1596g, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1620c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f7972s == null) {
            Context context = getContext();
            C1594e c1594e = new C1594e(context);
            this.f7972s = c1594e;
            c1594e.mo5243S(new C1621d());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f7976w = actionMenuPresenter;
            actionMenuPresenter.m5384J(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f7976w;
            InterfaceC1598i.a c1619b = this.f7977x;
            if (c1619b == null) {
                c1619b = new C1619b();
            }
            actionMenuPresenter2.mo5184i(c1619b);
            this.f7972s.m5255c(this.f7976w, this.f7973t);
            this.f7976w.m5382H(this);
        }
        return this.f7972s;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f7976w.m5375A();
    }

    public int getPopupTheme() {
        return this.f7974u;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f7976w;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo5181e(false);
            if (this.f7976w.m5379E()) {
                this.f7976w.m5376B();
                this.f7976w.m5385K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m5408z();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int width;
        int paddingLeft;
        if (!this.f7979z) {
            super.onLayout(z14, i14, i15, i16, i17);
            return;
        }
        int childCount = getChildCount();
        int i18 = (i17 - i15) / 2;
        int dividerWidth = getDividerWidth();
        int i19 = i16 - i14;
        int paddingRight = (i19 - getPaddingRight()) - getPaddingLeft();
        boolean zM5752b = C1703m0.m5752b(this);
        int i24 = 0;
        int i25 = 0;
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            if (childAt.getVisibility() != 8) {
                C1620c c1620c = (C1620c) childAt.getLayoutParams();
                if (c1620c.f7980a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m5396E(i26)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM5752b) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c1620c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1620c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i27 = i18 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i27, width, measuredHeight + i27);
                    paddingRight -= measuredWidth;
                    i24 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1620c).leftMargin) + ((LinearLayout.LayoutParams) c1620c).rightMargin;
                    m5396E(i26);
                    i25++;
                }
            }
        }
        if (childCount == 1 && i24 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i28 = (i19 / 2) - (measuredWidth2 / 2);
            int i29 = i18 - (measuredHeight2 / 2);
            childAt2.layout(i28, i29, measuredWidth2 + i28, measuredHeight2 + i29);
            return;
        }
        int i34 = i25 - (i24 ^ 1);
        int iMax = Math.max(0, i34 > 0 ? paddingRight / i34 : 0);
        if (zM5752b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i35 = 0; i35 < childCount; i35++) {
                View childAt3 = getChildAt(i35);
                C1620c c1620c2 = (C1620c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1620c2.f7980a) {
                    int i36 = width2 - ((LinearLayout.LayoutParams) c1620c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i37 = i18 - (measuredHeight3 / 2);
                    childAt3.layout(i36 - measuredWidth3, i37, i36, measuredHeight3 + i37);
                    width2 = i36 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1620c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i38 = 0; i38 < childCount; i38++) {
            View childAt4 = getChildAt(i38);
            C1620c c1620c3 = (C1620c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1620c3.f7980a) {
                int i39 = paddingLeft2 + ((LinearLayout.LayoutParams) c1620c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i44 = i18 - (measuredHeight4 / 2);
                childAt4.layout(i39, i44, i39 + measuredWidth4, measuredHeight4 + i44);
                paddingLeft2 = i39 + measuredWidth4 + ((LinearLayout.LayoutParams) c1620c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i14, int i15) {
        C1594e c1594e;
        boolean z14 = this.f7979z;
        boolean z15 = View.MeasureSpec.getMode(i14) == 1073741824;
        this.f7979z = z15;
        if (z14 != z15) {
            this.f7968A = 0;
        }
        int size = View.MeasureSpec.getSize(i14);
        if (this.f7979z && (c1594e = this.f7972s) != null && size != this.f7968A) {
            this.f7968A = size;
            c1594e.m5236L(true);
        }
        int childCount = getChildCount();
        if (this.f7979z && childCount > 0) {
            m5401K(i14, i15);
            return;
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            C1620c c1620c = (C1620c) getChildAt(i16).getLayoutParams();
            ((LinearLayout.LayoutParams) c1620c).rightMargin = 0;
            ((LinearLayout.LayoutParams) c1620c).leftMargin = 0;
        }
        super.onMeasure(i14, i15);
    }

    public void setExpandedActionViewsExclusive(boolean z14) {
        this.f7976w.m5381G(z14);
    }

    public void setOnMenuItemClickListener(InterfaceC1622e interfaceC1622e) {
        this.f7971D = interfaceC1622e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f7976w.m5383I(drawable);
    }

    public void setOverflowReserved(boolean z14) {
        this.f7975v = z14;
    }

    public void setPopupTheme(int i14) {
        if (this.f7974u != i14) {
            this.f7974u = i14;
            if (i14 == 0) {
                this.f7973t = getContext();
            } else {
                this.f7973t = new ContextThemeWrapper(getContext(), i14);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f7976w = actionMenuPresenter;
        actionMenuPresenter.m5382H(this);
    }

    /* renamed from: z */
    public void m5408z() {
        ActionMenuPresenter actionMenuPresenter = this.f7976w;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m5386y();
        }
    }

    public ActionMenuView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f14 = context.getResources().getDisplayMetrics().density;
        this.f7969B = (int) (56.0f * f14);
        this.f7970C = (int) (f14 * 4.0f);
        this.f7973t = context;
        this.f7974u = 0;
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$b */
    public static class C1619b implements InterfaceC1598i.a {
        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: c */
        public boolean mo4982c(@NonNull C1594e c1594e) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: b */
        public void mo4981b(@NonNull C1594e c1594e, boolean z14) {
        }
    }
}
