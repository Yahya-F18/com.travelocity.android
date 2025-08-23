package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SingleSelectFilterLayoutBinding implements InterfaceC29070a {

    @NonNull
    private final SingleSelectFilter rootView;

    private SingleSelectFilterLayoutBinding(@NonNull SingleSelectFilter singleSelectFilter) {
        this.rootView = singleSelectFilter;
    }

    @NonNull
    public static SingleSelectFilterLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new SingleSelectFilterLayoutBinding((SingleSelectFilter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static SingleSelectFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SingleSelectFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.single_select_filter_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public SingleSelectFilter getRoot() {
        return this.rootView;
    }
}
