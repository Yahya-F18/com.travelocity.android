package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C4707m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SmoothCalendarLayoutManager.java */
/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes10.dex */
public class C18940q extends LinearLayoutManager {

    /* compiled from: SmoothCalendarLayoutManager.java */
    /* renamed from: com.google.android.material.datepicker.q$a */
    public class a extends C4707m {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4707m
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public C18940q(Context context, int i14, boolean z14) {
        super(context, i14, z14);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0, int i14) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i14);
        startSmoothScroll(aVar);
    }
}
