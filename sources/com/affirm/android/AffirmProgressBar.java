package com.affirm.android;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import p005a3.C0149a;

/* loaded from: classes12.dex */
class AffirmProgressBar extends ProgressBar {
    public AffirmProgressBar(Context context) {
        this(context, null);
    }

    public AffirmProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AffirmProgressBar(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        getIndeterminateDrawable().setColorFilter(C0149a.getColor(getContext(), C8555R.color.affirm_indigo), PorterDuff.Mode.SRC_IN);
    }
}
