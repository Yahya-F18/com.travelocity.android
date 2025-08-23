package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.common.support.view.ItinConfirmBottomSheetWrapperView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationActivityBinding implements InterfaceC29070a {

    @NonNull
    public final ItinConfirmBottomSheetWrapperView bottomSheet;

    @NonNull
    public final ComposeView customerConsentSheet;

    @NonNull
    public final ComposeView itinComposeContainer;

    @NonNull
    public final ComposeView itinConfimationShareBanner;

    @NonNull
    public final RecyclerView itinConfirmationRecyclerView;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSButton viewItineraryButton;

    private ItinConfirmationActivityBinding(@NonNull FrameLayout frameLayout, @NonNull ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView, @NonNull ComposeView composeView, @NonNull ComposeView composeView2, @NonNull ComposeView composeView3, @NonNull RecyclerView recyclerView, @NonNull UDSButton uDSButton) {
        this.rootView = frameLayout;
        this.bottomSheet = itinConfirmBottomSheetWrapperView;
        this.customerConsentSheet = composeView;
        this.itinComposeContainer = composeView2;
        this.itinConfimationShareBanner = composeView3;
        this.itinConfirmationRecyclerView = recyclerView;
        this.viewItineraryButton = uDSButton;
    }

    @NonNull
    public static ItinConfirmationActivityBinding bind(@NonNull View view) {
        int i14 = C9867R.id.bottomSheet;
        ItinConfirmBottomSheetWrapperView itinConfirmBottomSheetWrapperView = (ItinConfirmBottomSheetWrapperView) C29071b.m86554a(view, i14);
        if (itinConfirmBottomSheetWrapperView != null) {
            i14 = C9867R.id.customerConsentSheet;
            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView != null) {
                i14 = C9867R.id.itin_compose_container;
                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView2 != null) {
                    i14 = C9867R.id.itin_confimation_share_banner;
                    ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView3 != null) {
                        i14 = C9867R.id.itin_confirmation_recycler_view;
                        RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                        if (recyclerView != null) {
                            i14 = C9867R.id.view_itinerary_button;
                            UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                            if (uDSButton != null) {
                                return new ItinConfirmationActivityBinding((FrameLayout) view, itinConfirmBottomSheetWrapperView, composeView, composeView2, composeView3, recyclerView, uDSButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_activity, viewGroup, false);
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
