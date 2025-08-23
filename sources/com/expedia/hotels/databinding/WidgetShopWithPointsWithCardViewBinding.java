package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.UDSSwitch;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetShopWithPointsWithCardViewBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSSwitch udsSwitch;

    private WidgetShopWithPointsWithCardViewBinding(@NonNull View view, @NonNull UDSSwitch uDSSwitch) {
        this.rootView = view;
        this.udsSwitch = uDSSwitch;
    }

    @NonNull
    public static WidgetShopWithPointsWithCardViewBinding bind(@NonNull View view) {
        int i14 = C15181R.id.uds_switch;
        UDSSwitch uDSSwitch = (UDSSwitch) C29071b.m86554a(view, i14);
        if (uDSSwitch != null) {
            return new WidgetShopWithPointsWithCardViewBinding(view, uDSSwitch);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetShopWithPointsWithCardViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.widget_shop_with_points_with_card_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
