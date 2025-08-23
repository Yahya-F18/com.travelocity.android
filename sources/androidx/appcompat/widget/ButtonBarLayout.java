package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import p423m3.C46023c1;

/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: d */
    public boolean f8036d;

    /* renamed from: e */
    public boolean f8037e;

    /* renamed from: f */
    public int f8038f;

    public ButtonBarLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8038f = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.ButtonBarLayout);
        C46023c1.m145017l0(this, context, C1533R.styleable.ButtonBarLayout, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f8036d = typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.ButtonBarLayout_allowStacking, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f8036d);
        }
    }

    private void setStacked(boolean z14) {
        if (this.f8037e != z14) {
            if (!z14 || this.f8036d) {
                this.f8037e = z14;
                setOrientation(z14 ? 1 : 0);
                setGravity(z14 ? 8388613 : 80);
                View viewFindViewById = findViewById(C1533R.id.spacer);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z14 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    /* renamed from: a */
    public final int m5449a(int i14) {
        int childCount = getChildCount();
        while (i14 < childCount) {
            if (getChildAt(i14).getVisibility() == 0) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    /* renamed from: b */
    public final boolean m5450b() {
        return this.f8037e;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        int iMakeMeasureSpec;
        boolean z14;
        int size = View.MeasureSpec.getSize(i14);
        int paddingBottom = 0;
        if (this.f8036d) {
            if (size > this.f8038f && m5450b()) {
                setStacked(false);
            }
            this.f8038f = size;
        }
        if (m5450b() || View.MeasureSpec.getMode(i14) != 1073741824) {
            iMakeMeasureSpec = i14;
            z14 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z14 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i15);
        if (this.f8036d && !m5450b() && (getMeasuredWidthAndState() & DefaultPolylineConfiguration.color) == 16777216) {
            setStacked(true);
            z14 = true;
        }
        if (z14) {
            super.onMeasure(i14, i15);
        }
        int iM5449a = m5449a(0);
        if (iM5449a >= 0) {
            View childAt = getChildAt(iM5449a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (m5450b()) {
                int iM5449a2 = m5449a(iM5449a + 1);
                if (iM5449a2 >= 0) {
                    paddingTop += getChildAt(iM5449a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                paddingBottom = paddingTop;
            } else {
                paddingBottom = paddingTop + getPaddingBottom();
            }
        }
        if (C46023c1.m144955A(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i15 == 0) {
                super.onMeasure(i14, i15);
            }
        }
    }

    public void setAllowStacking(boolean z14) {
        if (this.f8036d != z14) {
            this.f8036d = z14;
            if (!z14 && m5450b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
