package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.viewpager2.widget.ViewPager2;
import com.expedia.bookings.C9869R;
import com.google.android.material.tabs.TabLayout;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityPhoneLaunchBinding implements InterfaceC29070a {

    @NonNull
    public final TabLayout bottomTabLayout;

    @NonNull
    public final ComposeView composeRootView;

    @NonNull
    public final ComposeView enhancedPushPermissionPrompt;

    @NonNull
    public final ComposeView geoLocationSoftPrompt;

    @NonNull
    public final ComposeView profileCompletenessDialog;

    @NonNull
    public final ComposeView recommendedUpdateBanner;

    @NonNull
    public final ComposeView redirectNegativeFeedbackDialog;

    @NonNull
    public final FrameLayout rootLinearLayout;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final LinearLayout tabLayoutContainer;

    @NonNull
    public final ViewPager2 viewpager;

    private ActivityPhoneLaunchBinding(@NonNull FrameLayout frameLayout, @NonNull TabLayout tabLayout, @NonNull ComposeView composeView, @NonNull ComposeView composeView2, @NonNull ComposeView composeView3, @NonNull ComposeView composeView4, @NonNull ComposeView composeView5, @NonNull ComposeView composeView6, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull ViewPager2 viewPager2) {
        this.rootView = frameLayout;
        this.bottomTabLayout = tabLayout;
        this.composeRootView = composeView;
        this.enhancedPushPermissionPrompt = composeView2;
        this.geoLocationSoftPrompt = composeView3;
        this.profileCompletenessDialog = composeView4;
        this.recommendedUpdateBanner = composeView5;
        this.redirectNegativeFeedbackDialog = composeView6;
        this.rootLinearLayout = frameLayout2;
        this.tabLayoutContainer = linearLayout;
        this.viewpager = viewPager2;
    }

    @NonNull
    public static ActivityPhoneLaunchBinding bind(@NonNull View view) {
        int i14 = C9869R.id.bottom_tab_layout;
        TabLayout tabLayout = (TabLayout) C29071b.m86554a(view, i14);
        if (tabLayout != null) {
            i14 = C9869R.id.compose_root_view;
            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView != null) {
                i14 = C9869R.id.enhanced_push_permission_prompt;
                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView2 != null) {
                    i14 = C9869R.id.geo_location_soft_prompt;
                    ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView3 != null) {
                        i14 = C9869R.id.profile_completeness_dialog;
                        ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                        if (composeView4 != null) {
                            i14 = C9869R.id.recommended_update_banner;
                            ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                            if (composeView5 != null) {
                                i14 = C9869R.id.redirect_negative_feedback_dialog;
                                ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                if (composeView6 != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    i14 = C9869R.id.tab_layout_container;
                                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                    if (linearLayout != null) {
                                        i14 = C9869R.id.viewpager;
                                        ViewPager2 viewPager2 = (ViewPager2) C29071b.m86554a(view, i14);
                                        if (viewPager2 != null) {
                                            return new ActivityPhoneLaunchBinding(frameLayout, tabLayout, composeView, composeView2, composeView3, composeView4, composeView5, composeView6, frameLayout, linearLayout, viewPager2);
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
    public static ActivityPhoneLaunchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityPhoneLaunchBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_phone_launch, viewGroup, false);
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
