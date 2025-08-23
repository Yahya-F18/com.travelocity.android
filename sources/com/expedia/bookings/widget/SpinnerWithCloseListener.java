package com.expedia.bookings.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.widget.AppCompatSpinner;

/* loaded from: classes5.dex */
public class SpinnerWithCloseListener extends AppCompatSpinner {
    private OnSpinnerCloseListener mListener;
    private boolean mOpenInitiated;

    public interface OnSpinnerCloseListener {
        void onSpinnerClosed(android.widget.Spinner spinner);
    }

    public SpinnerWithCloseListener(Context context) {
        super(context);
        this.mOpenInitiated = false;
    }

    private void performClosedEvent() {
        this.mOpenInitiated = false;
        OnSpinnerCloseListener onSpinnerCloseListener = this.mListener;
        if (onSpinnerCloseListener != null) {
            onSpinnerCloseListener.onSpinnerClosed(this);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32768) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z14) {
        if (this.mOpenInitiated && z14) {
            performClosedEvent();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.Spinner, android.view.View
    public boolean performClick() {
        this.mOpenInitiated = true;
        return super.performClick();
    }

    public void setOnSpinnerCloseListener(OnSpinnerCloseListener onSpinnerCloseListener) {
        this.mListener = onSpinnerCloseListener;
    }

    public SpinnerWithCloseListener(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOpenInitiated = false;
    }

    public SpinnerWithCloseListener(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.mOpenInitiated = false;
    }
}
