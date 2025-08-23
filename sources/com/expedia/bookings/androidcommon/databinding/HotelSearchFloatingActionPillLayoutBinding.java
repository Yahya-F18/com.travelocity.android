package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class HotelSearchFloatingActionPillLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView addAPlace;

    @NonNull
    public final TextView fapFilterButton;

    @NonNull
    public final LinearLayout fapFilterContainer;

    @NonNull
    public final ImageView fapFilterIcon;

    @NonNull
    public final TextView fapFilterNumberText;

    @NonNull
    public final LinearLayout fapToggleContainer;

    @NonNull
    public final ImageView fapToggleIcon;

    @NonNull
    public final TextView fapToggleViewButton;

    @NonNull
    public final LinearLayout floatingActions;

    @NonNull
    public final ConstraintLayout legacyPill;

    @NonNull
    public final ComposeView mapToggle;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final ComposeView snackbarHostContainer;

    @NonNull
    public final View verticalDivider;

    private HotelSearchFloatingActionPillLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull ComposeView composeView, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout3, @NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView2, @NonNull ComposeView composeView3, @NonNull View view) {
        this.rootView = frameLayout;
        this.addAPlace = composeView;
        this.fapFilterButton = textView;
        this.fapFilterContainer = linearLayout;
        this.fapFilterIcon = imageView;
        this.fapFilterNumberText = textView2;
        this.fapToggleContainer = linearLayout2;
        this.fapToggleIcon = imageView2;
        this.fapToggleViewButton = textView3;
        this.floatingActions = linearLayout3;
        this.legacyPill = constraintLayout;
        this.mapToggle = composeView2;
        this.snackbarHostContainer = composeView3;
        this.verticalDivider = view;
    }

    @NonNull
    public static HotelSearchFloatingActionPillLayoutBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C10001R.id.add_a_place;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C10001R.id.fap_filter_button;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C10001R.id.fap_filter_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C10001R.id.fap_filter_icon;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        i14 = C10001R.id.fap_filter_number_text;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            i14 = C10001R.id.fap_toggle_container;
                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout2 != null) {
                                i14 = C10001R.id.fap_toggle_icon;
                                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                                if (imageView2 != null) {
                                    i14 = C10001R.id.fap_toggle_view_button;
                                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView3 != null) {
                                        i14 = C10001R.id.floating_actions;
                                        LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                                        if (linearLayout3 != null) {
                                            i14 = C10001R.id.legacy_pill;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                                            if (constraintLayout != null) {
                                                i14 = C10001R.id.map_toggle;
                                                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                                if (composeView2 != null) {
                                                    i14 = C10001R.id.snackbar_host_container;
                                                    ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                                    if (composeView3 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C10001R.id.vertical_divider))) != null) {
                                                        return new HotelSearchFloatingActionPillLayoutBinding((FrameLayout) view, composeView, textView, linearLayout, imageView, textView2, linearLayout2, imageView2, textView3, linearLayout3, constraintLayout, composeView2, composeView3, viewM86554a);
                                                    }
                                                }
                                            }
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
    public static HotelSearchFloatingActionPillLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelSearchFloatingActionPillLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.hotel_search_floating_action_pill_layout, viewGroup, false);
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
