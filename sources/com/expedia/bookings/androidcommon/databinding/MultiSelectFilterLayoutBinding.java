package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class MultiSelectFilterLayoutBinding implements InterfaceC29070a {

    @NonNull
    private final MultiSelectFilter rootView;

    private MultiSelectFilterLayoutBinding(@NonNull MultiSelectFilter multiSelectFilter) {
        this.rootView = multiSelectFilter;
    }

    @NonNull
    public static MultiSelectFilterLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new MultiSelectFilterLayoutBinding((MultiSelectFilter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MultiSelectFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MultiSelectFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.multi_select_filter_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public MultiSelectFilter getRoot() {
        return this.rootView;
    }
}
