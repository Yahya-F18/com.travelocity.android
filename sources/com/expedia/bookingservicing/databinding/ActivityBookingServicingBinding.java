package com.expedia.bookingservicing.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.expedia.bookingservicing.C12979R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class ActivityBookingServicingBinding implements InterfaceC29070a {

    @NonNull
    public final FragmentContainerView fragmentNavHost;

    @NonNull
    private final FragmentContainerView rootView;

    private ActivityBookingServicingBinding(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.rootView = fragmentContainerView;
        this.fragmentNavHost = fragmentContainerView2;
    }

    @NonNull
    public static ActivityBookingServicingBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        return new ActivityBookingServicingBinding(fragmentContainerView, fragmentContainerView);
    }

    @NonNull
    public static ActivityBookingServicingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityBookingServicingBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C12979R.layout.activity_booking_servicing, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FragmentContainerView getRoot() {
        return this.rootView;
    }
}
