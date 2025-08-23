package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCalendarMonthLabeledBinding implements InterfaceC29070a {

    @NonNull
    public final GridView daysOfWeek;

    @NonNull
    public final TextView monthTitle;

    @NonNull
    private final LinearLayout rootView;

    private UdsCalendarMonthLabeledBinding(@NonNull LinearLayout linearLayout, @NonNull GridView gridView, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.daysOfWeek = gridView;
        this.monthTitle = textView;
    }

    @NonNull
    public static UdsCalendarMonthLabeledBinding bind(@NonNull View view) {
        int i14 = C9671R.id.days_of_week;
        GridView gridView = (GridView) C29071b.m86554a(view, i14);
        if (gridView != null) {
            i14 = C9671R.id.month_title;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new UdsCalendarMonthLabeledBinding((LinearLayout) view, gridView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsCalendarMonthLabeledBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsCalendarMonthLabeledBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_calendar_month_labeled, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
