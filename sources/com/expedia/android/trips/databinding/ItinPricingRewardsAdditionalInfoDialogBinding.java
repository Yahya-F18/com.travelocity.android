package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinPricingRewardsAdditionalInfoDialogBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout additionalFeesLinksContainer;

    @NonNull
    public final TextView body;

    @NonNull
    public final View divider;

    @NonNull
    public final TextView doneButton;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView title;

    private ItinPricingRewardsAdditionalInfoDialogBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = constraintLayout;
        this.additionalFeesLinksContainer = linearLayout;
        this.body = textView;
        this.divider = view;
        this.doneButton = textView2;
        this.title = textView3;
    }

    @NonNull
    public static ItinPricingRewardsAdditionalInfoDialogBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9867R.id.additional_fees_links_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C9867R.id.body;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.divider))) != null) {
                i14 = C9867R.id.done_button;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9867R.id.title;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        return new ItinPricingRewardsAdditionalInfoDialogBinding((ConstraintLayout) view, linearLayout, textView, viewM86554a, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinPricingRewardsAdditionalInfoDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinPricingRewardsAdditionalInfoDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_pricing_rewards_additional_info_dialog, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
