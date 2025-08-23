package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AdapterCleanlinessRowSafetyMeasureBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    @NonNull
    public final TextView rowSafetyMeasure;

    private AdapterCleanlinessRowSafetyMeasureBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.rowSafetyMeasure = textView2;
    }

    @NonNull
    public static AdapterCleanlinessRowSafetyMeasureBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new AdapterCleanlinessRowSafetyMeasureBinding(textView, textView);
    }

    @NonNull
    public static AdapterCleanlinessRowSafetyMeasureBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AdapterCleanlinessRowSafetyMeasureBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.adapter_cleanliness_row_safety_measure, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
