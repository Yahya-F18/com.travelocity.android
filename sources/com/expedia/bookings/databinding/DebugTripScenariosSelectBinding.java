package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class DebugTripScenariosSelectBinding implements InterfaceC29070a {

    @NonNull
    private final RecyclerView rootView;

    @NonNull
    public final RecyclerView tripScenariosSelectRecyclerView;

    private DebugTripScenariosSelectBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.rootView = recyclerView;
        this.tripScenariosSelectRecyclerView = recyclerView2;
    }

    @NonNull
    public static DebugTripScenariosSelectBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new DebugTripScenariosSelectBinding(recyclerView, recyclerView);
    }

    @NonNull
    public static DebugTripScenariosSelectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DebugTripScenariosSelectBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.debug_trip_scenarios_select, viewGroup, false);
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
