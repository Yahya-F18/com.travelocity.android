package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes10.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: d */
    public int f62299d;

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m50969b(int i14, boolean z14) {
        super.setVisibility(i14);
        if (z14) {
            this.f62299d = i14;
        }
    }

    public final int getUserSetVisibility() {
        return this.f62299d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i14) {
        m50969b(i14, true);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f62299d = getVisibility();
    }
}
