package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;

/* loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: d */
    public final C1696j f8008d;

    public AppCompatRatingBar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        Bitmap bitmapM5695b = this.f8008d.m5695b();
        if (bitmapM5695b != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM5695b.getWidth() * getNumStars(), i14, 0), getMeasuredHeight());
        }
    }

    public AppCompatRatingBar(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        C1679a0.m5598a(this, getContext());
        C1696j c1696j = new C1696j(this);
        this.f8008d = c1696j;
        c1696j.mo5696c(attributeSet, i14);
    }
}
