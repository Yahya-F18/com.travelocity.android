package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class WebViewActivityBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout rootContent;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final UDSLoader webviewProgressView;

    private WebViewActivityBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull UDSToolbar uDSToolbar, @NonNull UDSLoader uDSLoader) {
        this.rootView = frameLayout;
        this.rootContent = frameLayout2;
        this.toolbar = uDSToolbar;
        this.webviewProgressView = uDSLoader;
    }

    @NonNull
    public static WebViewActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.root_content;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9869R.id.toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                i14 = C9869R.id.webview_progress_view;
                UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                if (uDSLoader != null) {
                    return new WebViewActivityBinding((FrameLayout) view, frameLayout, uDSToolbar, uDSLoader);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WebViewActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WebViewActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.web_view_activity, viewGroup, false);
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
