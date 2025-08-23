package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.itin.common.WebViewToolbar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ItinAdditionalInfoViewBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout itinAdditionalPricingInfoContainer;

    @NonNull
    private final View rootView;

    @NonNull
    public final WebViewToolbar widgetItinToolbar;

    private ItinAdditionalInfoViewBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull WebViewToolbar webViewToolbar) {
        this.rootView = view;
        this.itinAdditionalPricingInfoContainer = linearLayout;
        this.widgetItinToolbar = webViewToolbar;
    }

    @NonNull
    public static ItinAdditionalInfoViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.itin_additional_pricing_info_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C9869R.id.widget_itin_toolbar;
            WebViewToolbar webViewToolbar = (WebViewToolbar) C29071b.m86554a(view, i14);
            if (webViewToolbar != null) {
                return new ItinAdditionalInfoViewBinding(view, linearLayout, webViewToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinAdditionalInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.itin_additional_info_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
