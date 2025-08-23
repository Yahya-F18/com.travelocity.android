package androidx.legacy.widget;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.view.View;

@Deprecated
/* loaded from: classes.dex */
public class Space extends View {
    /* renamed from: a */
    public static int m18619a(int i14, int i15) {
        int mode = View.MeasureSpec.getMode(i15);
        int size = View.MeasureSpec.getSize(i15);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i14 : size : Math.min(i14, size);
    }

    @Override // android.view.View
    @Deprecated
    public void onMeasure(int i14, int i15) {
        setMeasuredDimension(m18619a(getSuggestedMinimumWidth(), i14), m18619a(getSuggestedMinimumHeight(), i15));
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    @Deprecated
    public void draw(Canvas canvas) {
    }
}
