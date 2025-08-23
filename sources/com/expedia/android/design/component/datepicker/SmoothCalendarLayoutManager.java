package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C4707m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
class SmoothCalendarLayoutManager extends LinearLayoutManager {
    private static final float MILLISECONDS_PER_INCH = 100.0f;

    public SmoothCalendarLayoutManager(Context context, int i14, boolean z14) {
        super(context, i14, z14);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0, int i14) {
        C4707m c4707m = new C4707m(recyclerView.getContext()) { // from class: com.expedia.android.design.component.datepicker.SmoothCalendarLayoutManager.1
            @Override // androidx.recyclerview.widget.C4707m
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return SmoothCalendarLayoutManager.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
            }
        };
        c4707m.setTargetPosition(i14);
        startSmoothScroll(c4707m);
    }
}
