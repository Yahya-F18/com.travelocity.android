package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.maps.view.EGMapView;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.price.view.LXPriceBar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class ActivityInfositeMapBinding implements InterfaceC29070a {

    @NonNull
    public final EGMapView lxInfositeEgMapView;

    @NonNull
    public final LXPriceBar lxMapSelectTicketsBar;

    @NonNull
    public final UDSToolbar lxToolbar;

    @NonNull
    private final View rootView;

    private ActivityInfositeMapBinding(@NonNull View view, @NonNull EGMapView eGMapView, @NonNull LXPriceBar lXPriceBar, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.lxInfositeEgMapView = eGMapView;
        this.lxMapSelectTicketsBar = lXPriceBar;
        this.lxToolbar = uDSToolbar;
    }

    @NonNull
    public static ActivityInfositeMapBinding bind(@NonNull View view) {
        int i14 = C16007R.id.lx_infosite_eg_map_view;
        EGMapView eGMapView = (EGMapView) C29071b.m86554a(view, i14);
        if (eGMapView != null) {
            i14 = C16007R.id.lx_map_select_tickets_bar;
            LXPriceBar lXPriceBar = (LXPriceBar) C29071b.m86554a(view, i14);
            if (lXPriceBar != null) {
                i14 = C16007R.id.lx_toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new ActivityInfositeMapBinding(view, eGMapView, lXPriceBar, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityInfositeMapBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.activity_infosite_map, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
