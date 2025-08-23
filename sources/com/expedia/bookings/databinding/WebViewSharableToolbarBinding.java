package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.itin.common.WebViewToolbar;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class WebViewSharableToolbarBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout rootContent;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSLoader webviewProgressView;

    @NonNull
    public final WebViewToolbar widgetItinToolbar;

    private WebViewSharableToolbarBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull UDSLoader uDSLoader, @NonNull WebViewToolbar webViewToolbar) {
        this.rootView = frameLayout;
        this.rootContent = frameLayout2;
        this.webviewProgressView = uDSLoader;
        this.widgetItinToolbar = webViewToolbar;
    }

    @NonNull
    public static WebViewSharableToolbarBinding bind(@NonNull View view) {
        int i14 = C9869R.id.root_content;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9869R.id.webview_progress_view;
            UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
            if (uDSLoader != null) {
                i14 = C9869R.id.widget_itin_toolbar;
                WebViewToolbar webViewToolbar = (WebViewToolbar) C29071b.m86554a(view, i14);
                if (webViewToolbar != null) {
                    return new WebViewSharableToolbarBinding((FrameLayout) view, frameLayout, uDSLoader, webViewToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WebViewSharableToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WebViewSharableToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.web_view_sharable_toolbar, viewGroup, false);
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
