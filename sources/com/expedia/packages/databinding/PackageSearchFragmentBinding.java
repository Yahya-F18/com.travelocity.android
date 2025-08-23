package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.packages.C16389R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackageSearchFragmentBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ViewStub widgetPackageSearchPresenter;

    private PackageSearchFragmentBinding(@NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub) {
        this.rootView = linearLayout;
        this.widgetPackageSearchPresenter = viewStub;
    }

    @NonNull
    public static PackageSearchFragmentBinding bind(@NonNull View view) {
        int i14 = C16389R.id.widget_package_search_presenter;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            return new PackageSearchFragmentBinding((LinearLayout) view, viewStub);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PackageSearchFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageSearchFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.package_search_fragment, viewGroup, false);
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
