package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCalendarDayOfWeekBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    private UdsCalendarDayOfWeekBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static UdsCalendarDayOfWeekBinding bind(@NonNull View view) {
        if (view != null) {
            return new UdsCalendarDayOfWeekBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UdsCalendarDayOfWeekBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsCalendarDayOfWeekBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_calendar_day_of_week, viewGroup, false);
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
