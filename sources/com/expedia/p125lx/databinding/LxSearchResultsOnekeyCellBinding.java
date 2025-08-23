package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.p125lx.C16007R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxSearchResultsOnekeyCellBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView oneKeyBanner;

    @NonNull
    private final RelativeLayout rootView;

    private LxSearchResultsOnekeyCellBinding(@NonNull RelativeLayout relativeLayout, @NonNull ComposeView composeView) {
        this.rootView = relativeLayout;
        this.oneKeyBanner = composeView;
    }

    @NonNull
    public static LxSearchResultsOnekeyCellBinding bind(@NonNull View view) {
        int i14 = C16007R.id.one_key_banner;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            return new LxSearchResultsOnekeyCellBinding((RelativeLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxSearchResultsOnekeyCellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxSearchResultsOnekeyCellBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_search_results_onekey_cell, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
