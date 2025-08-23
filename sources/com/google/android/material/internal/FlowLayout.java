package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import p423m3.C46023c1;
import p423m3.C46100w;

/* loaded from: classes10.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: d */
    public int f62276d;

    /* renamed from: e */
    public int f62277e;

    /* renamed from: f */
    public boolean f62278f;

    /* renamed from: g */
    public int f62279g;

    /* renamed from: a */
    public static int m50957a(int i14, int i15, int i16) {
        return i15 != Integer.MIN_VALUE ? i15 != 1073741824 ? i16 : i14 : Math.min(i16, i14);
    }

    /* renamed from: b */
    public int m50958b(@NonNull View view) {
        Object tag = view.getTag(C18818R.id.row_index_key);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public boolean mo50598c() {
        return this.f62278f;
    }

    public int getItemSpacing() {
        return this.f62277e;
    }

    public int getLineSpacing() {
        return this.f62276d;
    }

    public int getRowCount() {
        return this.f62279g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int iM145458a;
        int iM145459b;
        if (getChildCount() == 0) {
            this.f62279g = 0;
            return;
        }
        this.f62279g = 1;
        boolean z15 = C46023c1.m145044z(this) == 1;
        int paddingRight = z15 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z15 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i18 = (i16 - i14) - paddingLeft;
        int measuredWidth = paddingRight;
        int i19 = paddingTop;
        for (int i24 = 0; i24 < getChildCount(); i24++) {
            View childAt = getChildAt(i24);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(C18818R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM145459b = C46100w.m145459b(marginLayoutParams);
                    iM145458a = C46100w.m145458a(marginLayoutParams);
                } else {
                    iM145458a = 0;
                    iM145459b = 0;
                }
                int measuredWidth2 = measuredWidth + iM145459b + childAt.getMeasuredWidth();
                if (!this.f62278f && measuredWidth2 > i18) {
                    i19 = this.f62276d + paddingTop;
                    this.f62279g++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(C18818R.id.row_index_key, Integer.valueOf(this.f62279g - 1));
                int i25 = measuredWidth + iM145459b;
                int measuredWidth3 = childAt.getMeasuredWidth() + i25;
                int measuredHeight = childAt.getMeasuredHeight() + i19;
                if (z15) {
                    childAt.layout(i18 - measuredWidth3, i19, (i18 - measuredWidth) - iM145459b, measuredHeight);
                } else {
                    childAt.layout(i25, i19, measuredWidth3, measuredHeight);
                }
                measuredWidth += iM145459b + iM145458a + childAt.getMeasuredWidth() + this.f62277e;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        int i16;
        int i17;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i14);
        int mode = View.MeasureSpec.getMode(i14);
        int size2 = View.MeasureSpec.getSize(i15);
        int mode2 = View.MeasureSpec.getMode(i15);
        int i18 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i18 - getPaddingRight();
        int i19 = paddingTop;
        int i24 = 0;
        for (int i25 = 0; i25 < getChildCount(); i25++) {
            View childAt = getChildAt(i25);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i14, i15);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i16 = marginLayoutParams.leftMargin;
                    i17 = marginLayoutParams.rightMargin;
                } else {
                    i16 = 0;
                    i17 = 0;
                }
                int i26 = paddingLeft2;
                if (paddingLeft2 + i16 + childAt.getMeasuredWidth() <= paddingRight || mo50598c()) {
                    paddingLeft = i26;
                } else {
                    paddingLeft = getPaddingLeft();
                    i19 = this.f62276d + paddingTop;
                }
                int measuredWidth = paddingLeft + i16 + childAt.getMeasuredWidth();
                int measuredHeight = i19 + childAt.getMeasuredHeight();
                if (measuredWidth > i24) {
                    i24 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i16 + i17 + childAt.getMeasuredWidth() + this.f62277e;
                if (i25 == getChildCount() - 1) {
                    i24 += i17;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m50957a(size, mode, i24 + getPaddingRight()), m50957a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public void setItemSpacing(int i14) {
        this.f62277e = i14;
    }

    public void setLineSpacing(int i14) {
        this.f62276d = i14;
    }

    public void setSingleLine(boolean z14) {
        this.f62278f = z14;
    }
}
