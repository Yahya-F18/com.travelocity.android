package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class LaunchBadgeNotificationsTabViewBinding implements InterfaceC29070a {

    @NonNull
    public final ConstraintLayout launchContainerNotificationsTab;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView tabBadge;

    @NonNull
    public final ImageView tabIcon;

    @NonNull
    public final TextView tabText;

    private LaunchBadgeNotificationsTabViewBinding(@NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.launchContainerNotificationsTab = constraintLayout;
        this.tabBadge = imageView;
        this.tabIcon = imageView2;
        this.tabText = textView;
    }

    @NonNull
    public static LaunchBadgeNotificationsTabViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.launch_container_notifications_tab;
        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
        if (constraintLayout != null) {
            i14 = C9869R.id.tab_badge;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C9869R.id.tab_icon;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C9869R.id.tab_text;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        return new LaunchBadgeNotificationsTabViewBinding((LinearLayout) view, constraintLayout, imageView, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LaunchBadgeNotificationsTabViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LaunchBadgeNotificationsTabViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.launch_badge_notifications_tab_view, viewGroup, false);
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
