package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class LaunchDiscoverTabViewBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final FrameLayout tabAnimationFrame;

    @NonNull
    public final LottieAnimationView tabDefaultAnimation;

    @NonNull
    public final ImageView tabIcon;

    @NonNull
    public final LottieAnimationView tabSelectedAnimation;

    @NonNull
    public final TextView tabText;

    private LaunchDiscoverTabViewBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull ImageView imageView, @NonNull LottieAnimationView lottieAnimationView2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.tabAnimationFrame = frameLayout;
        this.tabDefaultAnimation = lottieAnimationView;
        this.tabIcon = imageView;
        this.tabSelectedAnimation = lottieAnimationView2;
        this.tabText = textView;
    }

    @NonNull
    public static LaunchDiscoverTabViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.tab_animation_frame;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9869R.id.tab_default_animation;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) C29071b.m86554a(view, i14);
            if (lottieAnimationView != null) {
                i14 = C9869R.id.tab_icon;
                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                if (imageView != null) {
                    i14 = C9869R.id.tab_selected_animation;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) C29071b.m86554a(view, i14);
                    if (lottieAnimationView2 != null) {
                        i14 = C9869R.id.tab_text;
                        TextView textView = (TextView) C29071b.m86554a(view, i14);
                        if (textView != null) {
                            return new LaunchDiscoverTabViewBinding((LinearLayout) view, frameLayout, lottieAnimationView, imageView, lottieAnimationView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LaunchDiscoverTabViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LaunchDiscoverTabViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.launch_discover_tab_view, viewGroup, false);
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
