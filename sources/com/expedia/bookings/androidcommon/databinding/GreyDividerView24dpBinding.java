package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class GreyDividerView24dpBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    private GreyDividerView24dpBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static GreyDividerView24dpBinding bind(@NonNull View view) {
        if (view != null) {
            return new GreyDividerView24dpBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static GreyDividerView24dpBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }

    @NonNull
    public static GreyDividerView24dpBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.grey_divider_view_24dp, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
