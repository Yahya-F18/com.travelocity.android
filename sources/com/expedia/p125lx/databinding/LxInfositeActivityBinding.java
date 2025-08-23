package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.gallery.FullScreenGalleryWidget;
import com.expedia.p125lx.infosite.map.view.LXMapView;
import com.expedia.p125lx.infosite.view.LXInfositeContentWidget;
import com.expedia.p125lx.infosite.view.LXInfositePresenter;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxInfositeActivityBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView activityContainer;

    @NonNull
    public final UDSFloatingLoader activityDetailsProgressView;

    @NonNull
    public final FullScreenGalleryWidget fullScreenGalleryWidget;

    @NonNull
    public final LXInfositeContentWidget infositeContentWidget;

    @NonNull
    public final LoadingOverlayWidget infositeLoadingOverlay;

    @NonNull
    public final LinearLayout infositeLoadingView;

    @NonNull
    public final LXMapView infositeMapView;

    @NonNull
    public final UDSButton infositeSelectTicketButton;

    @NonNull
    public final WebCheckoutView infositeWebCheckoutView;

    @NonNull
    public final LXInfositePresenter lxInfositePresenter;

    @NonNull
    public final UDSToolbar lxInfositeToolbar;

    @NonNull
    private final LXInfositePresenter rootView;

    private LxInfositeActivityBinding(@NonNull LXInfositePresenter lXInfositePresenter, @NonNull ComposeView composeView, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull FullScreenGalleryWidget fullScreenGalleryWidget, @NonNull LXInfositeContentWidget lXInfositeContentWidget, @NonNull LoadingOverlayWidget loadingOverlayWidget, @NonNull LinearLayout linearLayout, @NonNull LXMapView lXMapView, @NonNull UDSButton uDSButton, @NonNull WebCheckoutView webCheckoutView, @NonNull LXInfositePresenter lXInfositePresenter2, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = lXInfositePresenter;
        this.activityContainer = composeView;
        this.activityDetailsProgressView = uDSFloatingLoader;
        this.fullScreenGalleryWidget = fullScreenGalleryWidget;
        this.infositeContentWidget = lXInfositeContentWidget;
        this.infositeLoadingOverlay = loadingOverlayWidget;
        this.infositeLoadingView = linearLayout;
        this.infositeMapView = lXMapView;
        this.infositeSelectTicketButton = uDSButton;
        this.infositeWebCheckoutView = webCheckoutView;
        this.lxInfositePresenter = lXInfositePresenter2;
        this.lxInfositeToolbar = uDSToolbar;
    }

    @NonNull
    public static LxInfositeActivityBinding bind(@NonNull View view) {
        int i14 = C16007R.id.activity_container;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C16007R.id.activity_details_progress_view;
            UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
            if (uDSFloatingLoader != null) {
                i14 = C16007R.id.full_screen_gallery_widget;
                FullScreenGalleryWidget fullScreenGalleryWidget = (FullScreenGalleryWidget) C29071b.m86554a(view, i14);
                if (fullScreenGalleryWidget != null) {
                    i14 = C16007R.id.infosite_content_widget;
                    LXInfositeContentWidget lXInfositeContentWidget = (LXInfositeContentWidget) C29071b.m86554a(view, i14);
                    if (lXInfositeContentWidget != null) {
                        i14 = C16007R.id.infosite_loading_overlay;
                        LoadingOverlayWidget loadingOverlayWidget = (LoadingOverlayWidget) C29071b.m86554a(view, i14);
                        if (loadingOverlayWidget != null) {
                            i14 = C16007R.id.infosite_loading_view;
                            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout != null) {
                                i14 = C16007R.id.infosite_map_view;
                                LXMapView lXMapView = (LXMapView) C29071b.m86554a(view, i14);
                                if (lXMapView != null) {
                                    i14 = C16007R.id.infosite_select_ticket_button;
                                    UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                                    if (uDSButton != null) {
                                        i14 = C16007R.id.infosite_web_checkout_view;
                                        WebCheckoutView webCheckoutView = (WebCheckoutView) C29071b.m86554a(view, i14);
                                        if (webCheckoutView != null) {
                                            LXInfositePresenter lXInfositePresenter = (LXInfositePresenter) view;
                                            i14 = C16007R.id.lx_infosite_toolbar;
                                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                            if (uDSToolbar != null) {
                                                return new LxInfositeActivityBinding(lXInfositePresenter, composeView, uDSFloatingLoader, fullScreenGalleryWidget, lXInfositeContentWidget, loadingOverlayWidget, linearLayout, lXMapView, uDSButton, webCheckoutView, lXInfositePresenter, uDSToolbar);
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
    public static LxInfositeActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxInfositeActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_infosite_activity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXInfositePresenter getRoot() {
        return this.rootView;
    }
}
