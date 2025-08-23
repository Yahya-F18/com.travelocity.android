package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinPricingRewardsSectionViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView itinPricingRewardsLogo;

    @NonNull
    public final LinearLayout itinPricingRewardsPendingPointsButton;

    @NonNull
    public final TextView itinPricingRewardsPointsBase;

    @NonNull
    public final LinearLayout itinPricingRewardsPointsBonusContainer;

    @NonNull
    public final TextView itinPricingRewardsPointsEarned;

    @NonNull
    public final EGDSButton itinPricingRewardsViewRewardsButton;

    @NonNull
    public final TextView pendingPointsButtonText;

    @NonNull
    private final View rootView;

    @NonNull
    public final ImageView svgLogo;

    @NonNull
    public final TextView svgText;

    private ItinPricingRewardsSectionViewBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull EGDSButton eGDSButton, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull TextView textView4) {
        this.rootView = view;
        this.itinPricingRewardsLogo = imageView;
        this.itinPricingRewardsPendingPointsButton = linearLayout;
        this.itinPricingRewardsPointsBase = textView;
        this.itinPricingRewardsPointsBonusContainer = linearLayout2;
        this.itinPricingRewardsPointsEarned = textView2;
        this.itinPricingRewardsViewRewardsButton = eGDSButton;
        this.pendingPointsButtonText = textView3;
        this.svgLogo = imageView2;
        this.svgText = textView4;
    }

    @NonNull
    public static ItinPricingRewardsSectionViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.itin_pricing_rewards_logo;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9867R.id.itin_pricing_rewards_pending_points_button;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C9867R.id.itin_pricing_rewards_points_base;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9867R.id.itin_pricing_rewards_points_bonus_container;
                    LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout2 != null) {
                        i14 = C9867R.id.itin_pricing_rewards_points_earned;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            i14 = C9867R.id.itin_pricing_rewards_view_rewards_button;
                            EGDSButton eGDSButton = (EGDSButton) C29071b.m86554a(view, i14);
                            if (eGDSButton != null) {
                                i14 = C9867R.id.pending_points_button_text;
                                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                if (textView3 != null) {
                                    i14 = C9867R.id.svgLogo;
                                    ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                                    if (imageView2 != null) {
                                        i14 = C9867R.id.svgText;
                                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView4 != null) {
                                            return new ItinPricingRewardsSectionViewBinding(view, imageView, linearLayout, textView, linearLayout2, textView2, eGDSButton, textView3, imageView2, textView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinPricingRewardsSectionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9867R.layout.itin_pricing_rewards_section_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
