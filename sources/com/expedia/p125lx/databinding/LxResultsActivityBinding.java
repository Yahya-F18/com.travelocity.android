package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.error.LXErrorWidget;
import com.expedia.p125lx.searchresults.view.LXResultsPresenter;
import com.expedia.p125lx.searchresults.view.LXSearchResultsWidget;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxResultsActivityBinding implements InterfaceC29070a {

    @NonNull
    public final LXErrorWidget errorWidget;

    @NonNull
    public final LXResultsPresenter lxResultsPresenter;

    @NonNull
    public final UDSToolbar lxResultsToolbar;

    @NonNull
    public final ComposeView lxSearchResultsMapContainer;

    @NonNull
    public final LXSearchResultsWidget lxSearchResultsWidget;

    @NonNull
    private final LXResultsPresenter rootView;

    @NonNull
    public final LinearLayout swpLoaderContainer;

    private LxResultsActivityBinding(@NonNull LXResultsPresenter lXResultsPresenter, @NonNull LXErrorWidget lXErrorWidget, @NonNull LXResultsPresenter lXResultsPresenter2, @NonNull UDSToolbar uDSToolbar, @NonNull ComposeView composeView, @NonNull LXSearchResultsWidget lXSearchResultsWidget, @NonNull LinearLayout linearLayout) {
        this.rootView = lXResultsPresenter;
        this.errorWidget = lXErrorWidget;
        this.lxResultsPresenter = lXResultsPresenter2;
        this.lxResultsToolbar = uDSToolbar;
        this.lxSearchResultsMapContainer = composeView;
        this.lxSearchResultsWidget = lXSearchResultsWidget;
        this.swpLoaderContainer = linearLayout;
    }

    @NonNull
    public static LxResultsActivityBinding bind(@NonNull View view) {
        int i14 = C16007R.id.error_widget;
        LXErrorWidget lXErrorWidget = (LXErrorWidget) C29071b.m86554a(view, i14);
        if (lXErrorWidget != null) {
            LXResultsPresenter lXResultsPresenter = (LXResultsPresenter) view;
            i14 = C16007R.id.lx_results_toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                i14 = C16007R.id.lx_search_results_map_container;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    i14 = C16007R.id.lx_search_results_widget;
                    LXSearchResultsWidget lXSearchResultsWidget = (LXSearchResultsWidget) C29071b.m86554a(view, i14);
                    if (lXSearchResultsWidget != null) {
                        i14 = C16007R.id.swp_loader_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            return new LxResultsActivityBinding(lXResultsPresenter, lXErrorWidget, lXResultsPresenter, uDSToolbar, composeView, lXSearchResultsWidget, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxResultsActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxResultsActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_results_activity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXResultsPresenter getRoot() {
        return this.rootView;
    }
}
