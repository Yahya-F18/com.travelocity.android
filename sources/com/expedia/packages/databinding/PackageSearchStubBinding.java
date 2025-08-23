package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.legacy.search.view.PackageSearchPresenter;
import com.expedia.packages.C16389R;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackageSearchStubBinding implements InterfaceC29070a {

    @NonNull
    private final PackageSearchPresenter rootView;

    private PackageSearchStubBinding(@NonNull PackageSearchPresenter packageSearchPresenter) {
        this.rootView = packageSearchPresenter;
    }

    @NonNull
    public static PackageSearchStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new PackageSearchStubBinding((PackageSearchPresenter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static PackageSearchStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageSearchStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.package_search_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public PackageSearchPresenter getRoot() {
        return this.rootView;
    }
}
