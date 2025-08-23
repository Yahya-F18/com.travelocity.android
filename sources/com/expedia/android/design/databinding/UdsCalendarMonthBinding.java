package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.datepicker.MaterialCalendarGridView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCalendarMonthBinding implements InterfaceC29070a {

    @NonNull
    public final MaterialCalendarGridView monthGrid;

    @NonNull
    private final MaterialCalendarGridView rootView;

    private UdsCalendarMonthBinding(@NonNull MaterialCalendarGridView materialCalendarGridView, @NonNull MaterialCalendarGridView materialCalendarGridView2) {
        this.rootView = materialCalendarGridView;
        this.monthGrid = materialCalendarGridView2;
    }

    @NonNull
    public static UdsCalendarMonthBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) view;
        return new UdsCalendarMonthBinding(materialCalendarGridView, materialCalendarGridView);
    }

    @NonNull
    public static UdsCalendarMonthBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsCalendarMonthBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_calendar_month, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public MaterialCalendarGridView getRoot() {
        return this.rootView;
    }
}
