package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.error.HotelErrorPresenter;
import com.expedia.hotels.searchresults.HotelPresenter;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class ActivityHotelBinding implements InterfaceC29070a {

    @NonNull
    public final LoadingOverlayWidget detailsLoadingOverlay;

    @NonNull
    public final ViewStub detailsStub;

    @NonNull
    public final HotelPresenter hotelPresenter;

    @NonNull
    public final ViewStub resultsStub;

    @NonNull
    private final HotelPresenter rootView;

    @NonNull
    public final ViewStub webCheckoutViewStub;

    @NonNull
    public final HotelErrorPresenter widgetHotelErrors;

    private ActivityHotelBinding(@NonNull HotelPresenter hotelPresenter, @NonNull LoadingOverlayWidget loadingOverlayWidget, @NonNull ViewStub viewStub, @NonNull HotelPresenter hotelPresenter2, @NonNull ViewStub viewStub2, @NonNull ViewStub viewStub3, @NonNull HotelErrorPresenter hotelErrorPresenter) {
        this.rootView = hotelPresenter;
        this.detailsLoadingOverlay = loadingOverlayWidget;
        this.detailsStub = viewStub;
        this.hotelPresenter = hotelPresenter2;
        this.resultsStub = viewStub2;
        this.webCheckoutViewStub = viewStub3;
        this.widgetHotelErrors = hotelErrorPresenter;
    }

    @NonNull
    public static ActivityHotelBinding bind(@NonNull View view) {
        int i14 = C15181R.id.details_loading_overlay;
        LoadingOverlayWidget loadingOverlayWidget = (LoadingOverlayWidget) C29071b.m86554a(view, i14);
        if (loadingOverlayWidget != null) {
            i14 = C15181R.id.details_stub;
            ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
            if (viewStub != null) {
                HotelPresenter hotelPresenter = (HotelPresenter) view;
                i14 = C15181R.id.results_stub;
                ViewStub viewStub2 = (ViewStub) C29071b.m86554a(view, i14);
                if (viewStub2 != null) {
                    i14 = C15181R.id.web_checkout_view_stub;
                    ViewStub viewStub3 = (ViewStub) C29071b.m86554a(view, i14);
                    if (viewStub3 != null) {
                        i14 = C15181R.id.widget_hotel_errors;
                        HotelErrorPresenter hotelErrorPresenter = (HotelErrorPresenter) C29071b.m86554a(view, i14);
                        if (hotelErrorPresenter != null) {
                            return new ActivityHotelBinding(hotelPresenter, loadingOverlayWidget, viewStub, hotelPresenter, viewStub2, viewStub3, hotelErrorPresenter);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityHotelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityHotelBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.activity_hotel, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelPresenter getRoot() {
        return this.rootView;
    }
}
