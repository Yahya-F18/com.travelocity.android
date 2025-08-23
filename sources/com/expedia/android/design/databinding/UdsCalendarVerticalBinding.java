package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsCalendarVerticalBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerView monthsRecyclerView;

    @NonNull
    private final RecyclerView rootView;

    private UdsCalendarVerticalBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.rootView = recyclerView;
        this.monthsRecyclerView = recyclerView2;
    }

    @NonNull
    public static UdsCalendarVerticalBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new UdsCalendarVerticalBinding(recyclerView, recyclerView);
    }

    @NonNull
    public static UdsCalendarVerticalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsCalendarVerticalBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_calendar_vertical, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RecyclerView getRoot() {
        return this.rootView;
    }
}
