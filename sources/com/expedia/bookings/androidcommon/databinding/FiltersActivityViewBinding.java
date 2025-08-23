package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.SortAndFilterView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class FiltersActivityViewBinding implements InterfaceC29070a {

    @NonNull
    private final SortAndFilterView rootView;

    @NonNull
    public final SortAndFilterView sortAndFilterView;

    private FiltersActivityViewBinding(@NonNull SortAndFilterView sortAndFilterView, @NonNull SortAndFilterView sortAndFilterView2) {
        this.rootView = sortAndFilterView;
        this.sortAndFilterView = sortAndFilterView2;
    }

    @NonNull
    public static FiltersActivityViewBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SortAndFilterView sortAndFilterView = (SortAndFilterView) view;
        return new FiltersActivityViewBinding(sortAndFilterView, sortAndFilterView);
    }

    @NonNull
    public static FiltersActivityViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FiltersActivityViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.filters_activity_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public SortAndFilterView getRoot() {
        return this.rootView;
    }
}
