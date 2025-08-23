package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class CarouselPagedDotsMoreIndicatorDotBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    private CarouselPagedDotsMoreIndicatorDotBinding(@NonNull LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @NonNull
    public static CarouselPagedDotsMoreIndicatorDotBinding bind(@NonNull View view) {
        if (view != null) {
            return new CarouselPagedDotsMoreIndicatorDotBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static CarouselPagedDotsMoreIndicatorDotBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CarouselPagedDotsMoreIndicatorDotBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.carousel_paged_dots_more_indicator_dot, viewGroup, false);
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
