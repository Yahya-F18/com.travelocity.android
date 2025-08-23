package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.C18787c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.http2.Http2Connection;
import p423m3.C46023c1;

/* loaded from: classes10.dex */
public class FlexboxLayout extends ViewGroup implements InterfaceC18785a {

    /* renamed from: d */
    public int f61152d;

    /* renamed from: e */
    public int f61153e;

    /* renamed from: f */
    public int f61154f;

    /* renamed from: g */
    public int f61155g;

    /* renamed from: h */
    public int f61156h;

    /* renamed from: i */
    public int f61157i;

    /* renamed from: j */
    public Drawable f61158j;

    /* renamed from: k */
    public Drawable f61159k;

    /* renamed from: l */
    public int f61160l;

    /* renamed from: m */
    public int f61161m;

    /* renamed from: n */
    public int f61162n;

    /* renamed from: o */
    public int f61163o;

    /* renamed from: p */
    public int[] f61164p;

    /* renamed from: q */
    public SparseIntArray f61165q;

    /* renamed from: r */
    public C18787c f61166r;

    /* renamed from: s */
    public List<C18786b> f61167s;

    /* renamed from: t */
    public C18787c.b f61168t;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: A */
    public final void m49544A() {
        if (this.f61158j == null && this.f61159k == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: a */
    public void mo49545a(View view, int i14, int i15, C18786b c18786b) {
        if (m49563s(i14, i15)) {
            if (mo49555k()) {
                int i16 = c18786b.f61239e;
                int i17 = this.f61163o;
                c18786b.f61239e = i16 + i17;
                c18786b.f61240f += i17;
                return;
            }
            int i18 = c18786b.f61239e;
            int i19 = this.f61162n;
            c18786b.f61239e = i18 + i19;
            c18786b.f61240f += i19;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        if (this.f61165q == null) {
            this.f61165q = new SparseIntArray(getChildCount());
        }
        this.f61164p = this.f61166r.m49727n(view, i14, layoutParams, this.f61165q);
        super.addView(view, i14, layoutParams);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: b */
    public View mo49546b(int i14) {
        return getChildAt(i14);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: c */
    public int mo49547c(int i14, int i15, int i16) {
        return ViewGroup.getChildMeasureSpec(i14, i15, i16);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: d */
    public int mo49548d(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: e */
    public View mo49549e(int i14) {
        return m49562r(i14);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: f */
    public int mo49550f(View view, int i14, int i15) {
        int i16;
        int i17;
        if (mo49555k()) {
            i16 = m49563s(i14, i15) ? this.f61163o : 0;
            if ((this.f61161m & 4) <= 0) {
                return i16;
            }
            i17 = this.f61163o;
        } else {
            i16 = m49563s(i14, i15) ? this.f61162n : 0;
            if ((this.f61160l & 4) <= 0) {
                return i16;
            }
            i17 = this.f61162n;
        }
        return i16 + i17;
    }

    /* renamed from: g */
    public final boolean m49551g(int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.f61167s.get(i15).m49686c() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getAlignContent() {
        return this.f61156h;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getAlignItems() {
        return this.f61155g;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f61158j;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f61159k;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getFlexDirection() {
        return this.f61152d;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C18786b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f61167s.size());
        for (C18786b c18786b : this.f61167s) {
            if (c18786b.m49686c() != 0) {
                arrayList.add(c18786b);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public List<C18786b> getFlexLinesInternal() {
        return this.f61167s;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getFlexWrap() {
        return this.f61153e;
    }

    public int getJustifyContent() {
        return this.f61154f;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getLargestMainSize() {
        Iterator<C18786b> it = this.f61167s.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f61239e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getMaxLine() {
        return this.f61157i;
    }

    public int getShowDividerHorizontal() {
        return this.f61160l;
    }

    public int getShowDividerVertical() {
        return this.f61161m;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getSumOfCrossSize() {
        int size = this.f61167s.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            C18786b c18786b = this.f61167s.get(i15);
            if (m49564t(i15)) {
                i14 += mo49555k() ? this.f61162n : this.f61163o;
            }
            if (m49565u(i15)) {
                i14 += mo49555k() ? this.f61162n : this.f61163o;
            }
            i14 += c18786b.f61241g;
        }
        return i14;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: h */
    public int mo49552h(int i14, int i15, int i16) {
        return ViewGroup.getChildMeasureSpec(i14, i15, i16);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: i */
    public void mo49553i(C18786b c18786b) {
        if (mo49555k()) {
            if ((this.f61161m & 4) > 0) {
                int i14 = c18786b.f61239e;
                int i15 = this.f61163o;
                c18786b.f61239e = i14 + i15;
                c18786b.f61240f += i15;
                return;
            }
            return;
        }
        if ((this.f61160l & 4) > 0) {
            int i16 = c18786b.f61239e;
            int i17 = this.f61162n;
            c18786b.f61239e = i16 + i17;
            c18786b.f61240f += i17;
        }
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: k */
    public boolean mo49555k() {
        int i14 = this.f61152d;
        return i14 == 0 || i14 == 1;
    }

    /* renamed from: l */
    public final boolean m49556l(int i14, int i15) {
        for (int i16 = 1; i16 <= i15; i16++) {
            View viewM49562r = m49562r(i14 - i16);
            if (viewM49562r != null && viewM49562r.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final void m49557m(Canvas canvas, boolean z14, boolean z15) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f61167s.size();
        for (int i14 = 0; i14 < size; i14++) {
            C18786b c18786b = this.f61167s.get(i14);
            for (int i15 = 0; i15 < c18786b.f61242h; i15++) {
                int i16 = c18786b.f61249o + i15;
                View viewM49562r = m49562r(i16);
                if (viewM49562r != null && viewM49562r.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM49562r.getLayoutParams();
                    if (m49563s(i16, i15)) {
                        m49560p(canvas, z14 ? viewM49562r.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewM49562r.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f61163o, c18786b.f61236b, c18786b.f61241g);
                    }
                    if (i15 == c18786b.f61242h - 1 && (this.f61161m & 4) > 0) {
                        m49560p(canvas, z14 ? (viewM49562r.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f61163o : viewM49562r.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, c18786b.f61236b, c18786b.f61241g);
                    }
                }
            }
            if (m49564t(i14)) {
                m49559o(canvas, paddingLeft, z15 ? c18786b.f61238d : c18786b.f61236b - this.f61162n, iMax);
            }
            if (m49565u(i14) && (this.f61160l & 4) > 0) {
                m49559o(canvas, paddingLeft, z15 ? c18786b.f61236b - this.f61162n : c18786b.f61238d, iMax);
            }
        }
    }

    /* renamed from: n */
    public final void m49558n(Canvas canvas, boolean z14, boolean z15) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f61167s.size();
        for (int i14 = 0; i14 < size; i14++) {
            C18786b c18786b = this.f61167s.get(i14);
            for (int i15 = 0; i15 < c18786b.f61242h; i15++) {
                int i16 = c18786b.f61249o + i15;
                View viewM49562r = m49562r(i16);
                if (viewM49562r != null && viewM49562r.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM49562r.getLayoutParams();
                    if (m49563s(i16, i15)) {
                        m49559o(canvas, c18786b.f61235a, z15 ? viewM49562r.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewM49562r.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f61162n, c18786b.f61241g);
                    }
                    if (i15 == c18786b.f61242h - 1 && (this.f61160l & 4) > 0) {
                        m49559o(canvas, c18786b.f61235a, z15 ? (viewM49562r.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f61162n : viewM49562r.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, c18786b.f61241g);
                    }
                }
            }
            if (m49564t(i14)) {
                m49560p(canvas, z14 ? c18786b.f61237c : c18786b.f61235a - this.f61163o, paddingTop, iMax);
            }
            if (m49565u(i14) && (this.f61161m & 4) > 0) {
                m49560p(canvas, z14 ? c18786b.f61235a - this.f61163o : c18786b.f61237c, paddingTop, iMax);
            }
        }
    }

    /* renamed from: o */
    public final void m49559o(Canvas canvas, int i14, int i15, int i16) {
        Drawable drawable = this.f61158j;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i14, i15, i16 + i14, this.f61162n + i15);
        this.f61158j.draw(canvas);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f61159k == null && this.f61158j == null) {
            return;
        }
        if (this.f61160l == 0 && this.f61161m == 0) {
            return;
        }
        int iM145044z = C46023c1.m145044z(this);
        int i14 = this.f61152d;
        if (i14 == 0) {
            m49557m(canvas, iM145044z == 1, this.f61153e == 2);
            return;
        }
        if (i14 == 1) {
            m49557m(canvas, iM145044z != 1, this.f61153e == 2);
            return;
        }
        if (i14 == 2) {
            boolean z14 = iM145044z == 1;
            if (this.f61153e == 2) {
                z14 = !z14;
            }
            m49558n(canvas, z14, false);
            return;
        }
        if (i14 != 3) {
            return;
        }
        boolean z15 = iM145044z == 1;
        if (this.f61153e == 2) {
            z15 = !z15;
        }
        m49558n(canvas, z15, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        boolean z15;
        FlexboxLayout flexboxLayout;
        int i18;
        int i19;
        int i24;
        int i25;
        boolean z16;
        FlexboxLayout flexboxLayout2;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z17;
        int iM145044z = C46023c1.m145044z(this);
        int i34 = this.f61152d;
        if (i34 == 0) {
            if (iM145044z == 1) {
                z15 = true;
                flexboxLayout = this;
                i18 = i14;
                i25 = i15;
                i24 = i17;
                i19 = i16;
            } else {
                z15 = false;
                flexboxLayout = this;
                i18 = i14;
                i19 = i16;
                i24 = i17;
                i25 = i15;
            }
            flexboxLayout.m49566v(z15, i18, i25, i19, i24);
            return;
        }
        if (i34 == 1) {
            if (iM145044z != 1) {
                z16 = true;
                flexboxLayout2 = this;
                i26 = i14;
                i29 = i15;
                i28 = i17;
                i27 = i16;
            } else {
                z16 = false;
                flexboxLayout2 = this;
                i26 = i14;
                i27 = i16;
                i28 = i17;
                i29 = i15;
            }
            flexboxLayout2.m49566v(z16, i26, i29, i27, i28);
            return;
        }
        if (i34 == 2) {
            z17 = iM145044z == 1;
            if (this.f61153e == 2) {
                z17 = !z17;
            }
            m49567w(z17, false, i14, i15, i16, i17);
            return;
        }
        if (i34 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f61152d);
        }
        z17 = iM145044z == 1;
        if (this.f61153e == 2) {
            z17 = !z17;
        }
        m49567w(z17, true, i14, i15, i16, i17);
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        if (this.f61165q == null) {
            this.f61165q = new SparseIntArray(getChildCount());
        }
        if (this.f61166r.m49702O(this.f61165q)) {
            this.f61164p = this.f61166r.m49726m(this.f61165q);
        }
        int i16 = this.f61152d;
        if (i16 == 0 || i16 == 1) {
            m49568x(i14, i15);
            return;
        }
        if (i16 == 2 || i16 == 3) {
            m49569y(i14, i15);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f61152d);
    }

    /* renamed from: p */
    public final void m49560p(Canvas canvas, int i14, int i15, int i16) {
        Drawable drawable = this.f61159k;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i14, i15, this.f61163o + i14, i16 + i15);
        this.f61159k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: r */
    public View m49562r(int i14) {
        if (i14 < 0) {
            return null;
        }
        int[] iArr = this.f61164p;
        if (i14 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i14]);
    }

    /* renamed from: s */
    public final boolean m49563s(int i14, int i15) {
        return m49556l(i14, i15) ? mo49555k() ? (this.f61161m & 1) != 0 : (this.f61160l & 1) != 0 : mo49555k() ? (this.f61161m & 2) != 0 : (this.f61160l & 2) != 0;
    }

    public void setAlignContent(int i14) {
        if (this.f61156h != i14) {
            this.f61156h = i14;
            requestLayout();
        }
    }

    public void setAlignItems(int i14) {
        if (this.f61155g != i14) {
            this.f61155g = i14;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f61158j) {
            return;
        }
        this.f61158j = drawable;
        if (drawable != null) {
            this.f61162n = drawable.getIntrinsicHeight();
        } else {
            this.f61162n = 0;
        }
        m49544A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f61159k) {
            return;
        }
        this.f61159k = drawable;
        if (drawable != null) {
            this.f61163o = drawable.getIntrinsicWidth();
        } else {
            this.f61163o = 0;
        }
        m49544A();
        requestLayout();
    }

    public void setFlexDirection(int i14) {
        if (this.f61152d != i14) {
            this.f61152d = i14;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public void setFlexLines(List<C18786b> list) {
        this.f61167s = list;
    }

    public void setFlexWrap(int i14) {
        if (this.f61153e != i14) {
            this.f61153e = i14;
            requestLayout();
        }
    }

    public void setJustifyContent(int i14) {
        if (this.f61154f != i14) {
            this.f61154f = i14;
            requestLayout();
        }
    }

    public void setMaxLine(int i14) {
        if (this.f61157i != i14) {
            this.f61157i = i14;
            requestLayout();
        }
    }

    public void setShowDivider(int i14) {
        setShowDividerVertical(i14);
        setShowDividerHorizontal(i14);
    }

    public void setShowDividerHorizontal(int i14) {
        if (i14 != this.f61160l) {
            this.f61160l = i14;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i14) {
        if (i14 != this.f61161m) {
            this.f61161m = i14;
            requestLayout();
        }
    }

    /* renamed from: t */
    public final boolean m49564t(int i14) {
        if (i14 >= 0 && i14 < this.f61167s.size()) {
            if (m49551g(i14)) {
                return mo49555k() ? (this.f61160l & 1) != 0 : (this.f61161m & 1) != 0;
            }
            if (mo49555k()) {
                return (this.f61160l & 2) != 0;
            }
            if ((this.f61161m & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public final boolean m49565u(int i14) {
        if (i14 >= 0 && i14 < this.f61167s.size()) {
            for (int i15 = i14 + 1; i15 < this.f61167s.size(); i15++) {
                if (this.f61167s.get(i15).m49686c() > 0) {
                    return false;
                }
            }
            if (mo49555k()) {
                return (this.f61160l & 4) != 0;
            }
            if ((this.f61161m & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m49566v(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m49566v(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m49567w(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m49567w(boolean, boolean, int, int, int, int):void");
    }

    /* renamed from: x */
    public final void m49568x(int i14, int i15) {
        this.f61167s.clear();
        this.f61168t.m49740a();
        this.f61166r.m49716c(this.f61168t, i14, i15);
        this.f61167s = this.f61168t.f61258a;
        this.f61166r.m49729p(i14, i15);
        if (this.f61155g == 3) {
            for (C18786b c18786b : this.f61167s) {
                int iMax = Integer.MIN_VALUE;
                for (int i16 = 0; i16 < c18786b.f61242h; i16++) {
                    View viewM49562r = m49562r(c18786b.f61249o + i16);
                    if (viewM49562r != null && viewM49562r.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewM49562r.getLayoutParams();
                        iMax = this.f61153e != 2 ? Math.max(iMax, viewM49562r.getMeasuredHeight() + Math.max(c18786b.f61246l - viewM49562r.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewM49562r.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((c18786b.f61246l - viewM49562r.getMeasuredHeight()) + viewM49562r.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                c18786b.f61241g = iMax;
            }
        }
        this.f61166r.m49728o(i14, i15, getPaddingTop() + getPaddingBottom());
        this.f61166r.m49711X();
        m49570z(this.f61152d, i14, i15, this.f61168t.f61259b);
    }

    /* renamed from: y */
    public final void m49569y(int i14, int i15) {
        this.f61167s.clear();
        this.f61168t.m49740a();
        this.f61166r.m49719f(this.f61168t, i14, i15);
        this.f61167s = this.f61168t.f61258a;
        this.f61166r.m49729p(i14, i15);
        this.f61166r.m49728o(i14, i15, getPaddingLeft() + getPaddingRight());
        this.f61166r.m49711X();
        m49570z(this.f61152d, i14, i15, this.f61168t.f61259b);
    }

    /* renamed from: z */
    public final void m49570z(int i14, int i15, int i16, int i17) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i15);
        int size = View.MeasureSpec.getSize(i15);
        int mode2 = View.MeasureSpec.getMode(i16);
        int size2 = View.MeasureSpec.getSize(i16);
        if (i14 == 0 || i14 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i14 != 2 && i14 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i14);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i17 = View.combineMeasuredStates(i17, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i15, i17);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i15, i17);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i17 = View.combineMeasuredStates(i17, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i15, i17);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i17 = View.combineMeasuredStates(i17, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i16, i17);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i16, i17);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i17 = View.combineMeasuredStates(i17, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i16, i17);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f61157i = -1;
        this.f61166r = new C18787c(this);
        this.f61167s = new ArrayList();
        this.f61168t = new C18787c.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18784R.styleable.FlexboxLayout, i14, 0);
        this.f61152d = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_flexDirection, 0);
        this.f61153e = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_flexWrap, 0);
        this.f61154f = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_justifyContent, 0);
        this.f61155g = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_alignItems, 0);
        this.f61156h = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_alignContent, 0);
        this.f61157i = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C18784R.styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C18784R.styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(C18784R.styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i15 = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_showDivider, 0);
        if (i15 != 0) {
            this.f61161m = i15;
            this.f61160l = i15;
        }
        int i16 = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_showDividerVertical, 0);
        if (i16 != 0) {
            this.f61161m = i16;
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i17 != 0) {
            this.f61160l = i17;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C18778a();

        /* renamed from: d */
        public int f61169d;

        /* renamed from: e */
        public float f61170e;

        /* renamed from: f */
        public float f61171f;

        /* renamed from: g */
        public int f61172g;

        /* renamed from: h */
        public float f61173h;

        /* renamed from: i */
        public int f61174i;

        /* renamed from: j */
        public int f61175j;

        /* renamed from: k */
        public int f61176k;

        /* renamed from: l */
        public int f61177l;

        /* renamed from: m */
        public boolean f61178m;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$LayoutParams$a */
        public class C18778a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i14) {
                return new LayoutParams[i14];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61169d = 1;
            this.f61170e = 0.0f;
            this.f61171f = 1.0f;
            this.f61172g = -1;
            this.f61173h = -1.0f;
            this.f61174i = -1;
            this.f61175j = -1;
            this.f61176k = 16777215;
            this.f61177l = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18784R.styleable.FlexboxLayout_Layout);
            this.f61169d = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f61170e = typedArrayObtainStyledAttributes.getFloat(C18784R.styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f61171f = typedArrayObtainStyledAttributes.getFloat(C18784R.styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f61172g = typedArrayObtainStyledAttributes.getInt(C18784R.styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f61173h = typedArrayObtainStyledAttributes.getFraction(C18784R.styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f61174i = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18784R.styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f61175j = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18784R.styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f61176k = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18784R.styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.f61177l = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18784R.styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.f61178m = typedArrayObtainStyledAttributes.getBoolean(C18784R.styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: J0 */
        public void mo49530J0(int i14) {
            this.f61174i = i14;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: K0 */
        public int mo49531K0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Q */
        public int mo49532Q() {
            return this.f61172g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: W0 */
        public int mo49533W0() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Y */
        public float mo49534Y() {
            return this.f61171f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Z0 */
        public int mo49535Z0() {
            return this.f61177l;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.f61175j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f61169d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: k0 */
        public void mo49536k0(int i14) {
            this.f61175j = i14;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: m */
        public int mo49537m() {
            return this.f61174i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: m0 */
        public float mo49538m0() {
            return this.f61170e;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: n0 */
        public float mo49539n0() {
            return this.f61173h;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: q0 */
        public boolean mo49540q0() {
            return this.f61178m;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: v */
        public int mo49541v() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: w0 */
        public int mo49542w0() {
            return this.f61176k;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f61169d);
            parcel.writeFloat(this.f61170e);
            parcel.writeFloat(this.f61171f);
            parcel.writeInt(this.f61172g);
            parcel.writeFloat(this.f61173h);
            parcel.writeInt(this.f61174i);
            parcel.writeInt(this.f61175j);
            parcel.writeInt(this.f61176k);
            parcel.writeInt(this.f61177l);
            parcel.writeByte(this.f61178m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: y */
        public int mo49543y() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f61169d = 1;
            this.f61170e = 0.0f;
            this.f61171f = 1.0f;
            this.f61172g = -1;
            this.f61173h = -1.0f;
            this.f61174i = -1;
            this.f61175j = -1;
            this.f61176k = 16777215;
            this.f61177l = 16777215;
            this.f61169d = layoutParams.f61169d;
            this.f61170e = layoutParams.f61170e;
            this.f61171f = layoutParams.f61171f;
            this.f61172g = layoutParams.f61172g;
            this.f61173h = layoutParams.f61173h;
            this.f61174i = layoutParams.f61174i;
            this.f61175j = layoutParams.f61175j;
            this.f61176k = layoutParams.f61176k;
            this.f61177l = layoutParams.f61177l;
            this.f61178m = layoutParams.f61178m;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61169d = 1;
            this.f61170e = 0.0f;
            this.f61171f = 1.0f;
            this.f61172g = -1;
            this.f61173h = -1.0f;
            this.f61174i = -1;
            this.f61175j = -1;
            this.f61176k = 16777215;
            this.f61177l = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f61169d = 1;
            this.f61170e = 0.0f;
            this.f61171f = 1.0f;
            this.f61172g = -1;
            this.f61173h = -1.0f;
            this.f61174i = -1;
            this.f61175j = -1;
            this.f61176k = 16777215;
            this.f61177l = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f61169d = 1;
            this.f61170e = 0.0f;
            this.f61171f = 1.0f;
            this.f61172g = -1;
            this.f61173h = -1.0f;
            this.f61174i = -1;
            this.f61175j = -1;
            this.f61176k = 16777215;
            this.f61177l = 16777215;
            this.f61169d = parcel.readInt();
            this.f61170e = parcel.readFloat();
            this.f61171f = parcel.readFloat();
            this.f61172g = parcel.readInt();
            this.f61173h = parcel.readFloat();
            this.f61174i = parcel.readInt();
            this.f61175j = parcel.readInt();
            this.f61176k = parcel.readInt();
            this.f61177l = parcel.readInt();
            this.f61178m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: j */
    public void mo49554j(int i14, View view) {
    }
}
