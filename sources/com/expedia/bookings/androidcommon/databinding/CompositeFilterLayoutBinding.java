package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.CompositeSortFilter;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CompositeFilterLayoutBinding implements InterfaceC29070a {

    @NonNull
    private final CompositeSortFilter rootView;

    private CompositeFilterLayoutBinding(@NonNull CompositeSortFilter compositeSortFilter) {
        this.rootView = compositeSortFilter;
    }

    @NonNull
    public static CompositeFilterLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new CompositeFilterLayoutBinding((CompositeSortFilter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static CompositeFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CompositeFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.composite_filter_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CompositeSortFilter getRoot() {
        return this.rootView;
    }
}
