package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class PricingRewardAdditionalInfoButtonBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout button;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView title;

    private PricingRewardAdditionalInfoButtonBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.button = linearLayout2;
        this.title = textView;
    }

    @NonNull
    public static PricingRewardAdditionalInfoButtonBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i14 = C9867R.id.title;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new PricingRewardAdditionalInfoButtonBinding(linearLayout, linearLayout, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PricingRewardAdditionalInfoButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PricingRewardAdditionalInfoButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.pricing_reward_additional_info_button, viewGroup, false);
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
