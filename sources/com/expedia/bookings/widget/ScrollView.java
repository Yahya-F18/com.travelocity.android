package com.expedia.bookings.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class ScrollView extends android.widget.ScrollView {
    private HashSet<OnScrollListener> mOnScrollListener;

    public interface OnScrollListener {
        void onScrollChanged(ScrollView scrollView, int i14, int i15, int i16, int i17);
    }

    public ScrollView(Context context) {
        super(context);
        this.mOnScrollListener = new HashSet<>();
    }

    public void addOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener.add(onScrollListener);
    }

    @Override // android.view.View
    public void onScrollChanged(int i14, int i15, int i16, int i17) {
        super.onScrollChanged(i14, i15, i16, i17);
        Iterator<OnScrollListener> it = this.mOnScrollListener.iterator();
        while (it.hasNext()) {
            it.next().onScrollChanged(this, i14, i15, i16, i17);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public ScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnScrollListener = new HashSet<>();
    }

    public ScrollView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.mOnScrollListener = new HashSet<>();
    }
}
