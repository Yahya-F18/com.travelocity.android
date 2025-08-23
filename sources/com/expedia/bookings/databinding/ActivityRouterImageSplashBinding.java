package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityRouterImageSplashBinding implements InterfaceC29070a {

    @NonNull
    public final LottieAnimationView lottieAnimationView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ImageView staticLogo;

    private ActivityRouterImageSplashBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull ImageView imageView) {
        this.rootView = constraintLayout;
        this.lottieAnimationView = lottieAnimationView;
        this.staticLogo = imageView;
    }

    @NonNull
    public static ActivityRouterImageSplashBinding bind(@NonNull View view) {
        int i14 = C9869R.id.lottieAnimationView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) C29071b.m86554a(view, i14);
        if (lottieAnimationView != null) {
            i14 = C9869R.id.static_logo;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                return new ActivityRouterImageSplashBinding((ConstraintLayout) view, lottieAnimationView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityRouterImageSplashBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityRouterImageSplashBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_router_image_splash, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
