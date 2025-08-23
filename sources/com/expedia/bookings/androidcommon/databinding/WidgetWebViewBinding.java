package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class WidgetWebViewBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ComposeView shareBannerContainerHotelPdp;

    @NonNull
    public final FrameLayout webContainer;

    @NonNull
    public final LoadingOverlayWidget webDetailsLoadingOverlay;

    @NonNull
    public final UDSToolbar webViewToolbar;

    private WidgetWebViewBinding(@NonNull LinearLayout linearLayout, @NonNull ComposeView composeView, @NonNull FrameLayout frameLayout, @NonNull LoadingOverlayWidget loadingOverlayWidget, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = linearLayout;
        this.shareBannerContainerHotelPdp = composeView;
        this.webContainer = frameLayout;
        this.webDetailsLoadingOverlay = loadingOverlayWidget;
        this.webViewToolbar = uDSToolbar;
    }

    @NonNull
    public static WidgetWebViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.share_banner_container_hotel_pdp;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C10001R.id.web_container;
            FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
            if (frameLayout != null) {
                i14 = C10001R.id.web_details_loading_overlay;
                LoadingOverlayWidget loadingOverlayWidget = (LoadingOverlayWidget) C29071b.m86554a(view, i14);
                if (loadingOverlayWidget != null) {
                    i14 = C10001R.id.web_view_toolbar;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        return new WidgetWebViewBinding((LinearLayout) view, composeView, frameLayout, loadingOverlayWidget, uDSToolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetWebViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetWebViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.widget_web_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
