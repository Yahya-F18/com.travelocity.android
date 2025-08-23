package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TripPlanningDirectWordViewBinding implements InterfaceC29070a {

    @NonNull
    private final UDSButton rootView;

    private TripPlanningDirectWordViewBinding(@NonNull UDSButton uDSButton) {
        this.rootView = uDSButton;
    }

    @NonNull
    public static TripPlanningDirectWordViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new TripPlanningDirectWordViewBinding((UDSButton) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TripPlanningDirectWordViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripPlanningDirectWordViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.trip_planning_direct_word_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSButton getRoot() {
        return this.rootView;
    }
}
