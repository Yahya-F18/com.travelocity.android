package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class OneKeyLoyaltyViewBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout mainlayout;

    @NonNull
    public final FragmentContainerView oneKeyLoyaltyFragment;

    @NonNull
    private final FrameLayout rootView;

    private OneKeyLoyaltyViewBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FragmentContainerView fragmentContainerView) {
        this.rootView = frameLayout;
        this.mainlayout = frameLayout2;
        this.oneKeyLoyaltyFragment = fragmentContainerView;
    }

    @NonNull
    public static OneKeyLoyaltyViewBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i14 = C14424R.id.one_key_loyalty_fragment;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) C29071b.m86554a(view, i14);
        if (fragmentContainerView != null) {
            return new OneKeyLoyaltyViewBinding(frameLayout, frameLayout, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static OneKeyLoyaltyViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OneKeyLoyaltyViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.one_key_loyalty_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
