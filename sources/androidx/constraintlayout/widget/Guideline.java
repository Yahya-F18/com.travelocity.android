package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Guideline extends View {

    /* renamed from: d */
    public boolean f20775d;

    public Guideline(Context context) {
        super(context);
        this.f20775d = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z14) {
        this.f20775d = z14;
    }

    public void setGuidelineBegin(int i14) {
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) getLayoutParams();
        if (this.f20775d && c3708b.f20703a == i14) {
            return;
        }
        c3708b.f20703a = i14;
        setLayoutParams(c3708b);
    }

    public void setGuidelineEnd(int i14) {
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) getLayoutParams();
        if (this.f20775d && c3708b.f20705b == i14) {
            return;
        }
        c3708b.f20705b = i14;
        setLayoutParams(c3708b);
    }

    public void setGuidelinePercent(float f14) {
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) getLayoutParams();
        if (this.f20775d && c3708b.f20707c == f14) {
            return;
        }
        c3708b.f20707c = f14;
        setLayoutParams(c3708b);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20775d = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
    }
}
