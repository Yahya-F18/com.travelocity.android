package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.packages.C16389R;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackageSearchResultsFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView container;

    @NonNull
    private final ComposeView rootView;

    private PackageSearchResultsFragmentBinding(@NonNull ComposeView composeView, @NonNull ComposeView composeView2) {
        this.rootView = composeView;
        this.container = composeView2;
    }

    @NonNull
    public static PackageSearchResultsFragmentBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) view;
        return new PackageSearchResultsFragmentBinding(composeView, composeView);
    }

    @NonNull
    public static PackageSearchResultsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageSearchResultsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.package_search_results_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ComposeView getRoot() {
        return this.rootView;
    }
}
