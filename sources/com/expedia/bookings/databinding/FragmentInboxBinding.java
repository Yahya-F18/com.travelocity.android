package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class FragmentInboxBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView inboxAccountSignIn;

    @NonNull
    public final ConstraintLayout loggedInView;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final WebView webView;

    @NonNull
    public final UDSLoader webviewProgressView;

    private FragmentInboxBinding(@NonNull FrameLayout frameLayout, @NonNull ComposeView composeView, @NonNull ConstraintLayout constraintLayout, @NonNull UDSToolbar uDSToolbar, @NonNull WebView webView, @NonNull UDSLoader uDSLoader) {
        this.rootView = frameLayout;
        this.inboxAccountSignIn = composeView;
        this.loggedInView = constraintLayout;
        this.toolbar = uDSToolbar;
        this.webView = webView;
        this.webviewProgressView = uDSLoader;
    }

    @NonNull
    public static FragmentInboxBinding bind(@NonNull View view) {
        int i14 = C9869R.id.inbox_account_sign_in;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C9869R.id.logged_in_view;
            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
            if (constraintLayout != null) {
                i14 = C9869R.id.toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    i14 = C9869R.id.web_view;
                    WebView webView = (WebView) C29071b.m86554a(view, i14);
                    if (webView != null) {
                        i14 = C9869R.id.webview_progress_view;
                        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                        if (uDSLoader != null) {
                            return new FragmentInboxBinding((FrameLayout) view, composeView, constraintLayout, uDSToolbar, webView, uDSLoader);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FragmentInboxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentInboxBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.fragment_inbox, viewGroup, false);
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
