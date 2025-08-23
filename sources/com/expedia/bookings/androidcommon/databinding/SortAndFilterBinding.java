package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SortAndFilterBinding implements InterfaceC29070a {

    @NonNull
    public final ViewStub buttonStub;

    @NonNull
    public final CompositeSortFilter mainCompositeFilter;

    @NonNull
    public final ScrollView mainFilterContainer;

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSToolbar toolbarSortFilter;

    private SortAndFilterBinding(@NonNull View view, @NonNull ViewStub viewStub, @NonNull CompositeSortFilter compositeSortFilter, @NonNull ScrollView scrollView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.buttonStub = viewStub;
        this.mainCompositeFilter = compositeSortFilter;
        this.mainFilterContainer = scrollView;
        this.toolbarSortFilter = uDSToolbar;
    }

    @NonNull
    public static SortAndFilterBinding bind(@NonNull View view) {
        int i14 = C10001R.id.button_stub;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            i14 = C10001R.id.main_composite_filter;
            CompositeSortFilter compositeSortFilter = (CompositeSortFilter) C29071b.m86554a(view, i14);
            if (compositeSortFilter != null) {
                i14 = C10001R.id.main_filter_container;
                ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                if (scrollView != null) {
                    i14 = C10001R.id.toolbar_sort_filter;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        return new SortAndFilterBinding(view, viewStub, compositeSortFilter, scrollView, uDSToolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SortAndFilterBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.sort_and_filter, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
