package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.car.view.CarWebView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class CarWebViewActivityBinding implements InterfaceC29070a {

    @NonNull
    public final CarWebView carWebView;

    @NonNull
    private final FrameLayout rootView;

    private CarWebViewActivityBinding(@NonNull FrameLayout frameLayout, @NonNull CarWebView carWebView) {
        this.rootView = frameLayout;
        this.carWebView = carWebView;
    }

    @NonNull
    public static CarWebViewActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.car_web_view;
        CarWebView carWebView = (CarWebView) C29071b.m86554a(view, i14);
        if (carWebView != null) {
            return new CarWebViewActivityBinding((FrameLayout) view, carWebView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CarWebViewActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CarWebViewActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.car_web_view_activity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
