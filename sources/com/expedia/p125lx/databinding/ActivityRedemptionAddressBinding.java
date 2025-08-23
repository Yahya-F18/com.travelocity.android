package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class ActivityRedemptionAddressBinding implements InterfaceC29070a {

    @NonNull
    public final TextView activityRedemptionAddress;

    @NonNull
    public final LinearLayout distanceContainer;

    @NonNull
    public final ImageView distanceIcon;

    @NonNull
    public final TextView distanceText;

    @NonNull
    private final LinearLayout rootView;

    private ActivityRedemptionAddressBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.activityRedemptionAddress = textView;
        this.distanceContainer = linearLayout2;
        this.distanceIcon = imageView;
        this.distanceText = textView2;
    }

    @NonNull
    public static ActivityRedemptionAddressBinding bind(@NonNull View view) {
        int i14 = C16007R.id.activity_redemption_address;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C16007R.id.distance_container;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C16007R.id.distance_icon;
                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                if (imageView != null) {
                    i14 = C16007R.id.distance_text;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new ActivityRedemptionAddressBinding((LinearLayout) view, textView, linearLayout, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityRedemptionAddressBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityRedemptionAddressBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.activity_redemption_address, viewGroup, false);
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
