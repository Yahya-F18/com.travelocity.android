package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LoadingOverlayBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout loaderBackgroundFrame;

    @NonNull
    public final View loadingOverlay;

    @NonNull
    public final TextView overlayLoadingText;

    @NonNull
    public final FrameLayout overlayTitleContainer;

    @NonNull
    private final View rootView;

    @NonNull
    public final FrameLayout webContainer;

    @NonNull
    public final LinearLayout webviewLoadingScreen;

    @NonNull
    public final UDSLoader webviewProgressView;

    private LoadingOverlayBinding(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull View view2, @NonNull TextView textView, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull LinearLayout linearLayout, @NonNull UDSLoader uDSLoader) {
        this.rootView = view;
        this.loaderBackgroundFrame = frameLayout;
        this.loadingOverlay = view2;
        this.overlayLoadingText = textView;
        this.overlayTitleContainer = frameLayout2;
        this.webContainer = frameLayout3;
        this.webviewLoadingScreen = linearLayout;
        this.webviewProgressView = uDSLoader;
    }

    @NonNull
    public static LoadingOverlayBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C10001R.id.loader_background_frame;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null && (viewM86554a = C29071b.m86554a(view, (i14 = C10001R.id.loading_overlay))) != null) {
            i14 = C10001R.id.overlay_loading_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C10001R.id.overlay_title_container;
                FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                if (frameLayout2 != null) {
                    i14 = C10001R.id.web_container;
                    FrameLayout frameLayout3 = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout3 != null) {
                        i14 = C10001R.id.webview_loading_screen;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            i14 = C10001R.id.webview_progress_view;
                            UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                            if (uDSLoader != null) {
                                return new LoadingOverlayBinding(view, frameLayout, viewM86554a, textView, frameLayout2, frameLayout3, linearLayout, uDSLoader);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LoadingOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.loading_overlay, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
