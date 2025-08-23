package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailMapViewBinding implements InterfaceC29070a {

    @NonNull
    public final HotelDetailsToolbar infositeMapToolbar;

    @NonNull
    public final ComposeView propertyDetailMapView;

    @NonNull
    private final View rootView;

    private HotelDetailMapViewBinding(@NonNull View view, @NonNull HotelDetailsToolbar hotelDetailsToolbar, @NonNull ComposeView composeView) {
        this.rootView = view;
        this.infositeMapToolbar = hotelDetailsToolbar;
        this.propertyDetailMapView = composeView;
    }

    @NonNull
    public static HotelDetailMapViewBinding bind(@NonNull View view) {
        int i14 = C15181R.id.infosite_map_toolbar;
        HotelDetailsToolbar hotelDetailsToolbar = (HotelDetailsToolbar) C29071b.m86554a(view, i14);
        if (hotelDetailsToolbar != null) {
            i14 = C15181R.id.property_detail_map_view;
            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView != null) {
                return new HotelDetailMapViewBinding(view, hotelDetailsToolbar, composeView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelDetailMapViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_detail_map_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
