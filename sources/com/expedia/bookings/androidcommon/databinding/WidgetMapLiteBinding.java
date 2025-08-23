package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.gms.maps.MapView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class WidgetMapLiteBinding implements InterfaceC29070a {

    @NonNull
    public final MapView liteMapView;

    @NonNull
    private final View rootView;

    private WidgetMapLiteBinding(@NonNull View view, @NonNull MapView mapView) {
        this.rootView = view;
        this.liteMapView = mapView;
    }

    @NonNull
    public static WidgetMapLiteBinding bind(@NonNull View view) {
        int i14 = C10001R.id.lite_map_view;
        MapView mapView = (MapView) C29071b.m86554a(view, i14);
        if (mapView != null) {
            return new WidgetMapLiteBinding(view, mapView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetMapLiteBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.widget_map_lite, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
