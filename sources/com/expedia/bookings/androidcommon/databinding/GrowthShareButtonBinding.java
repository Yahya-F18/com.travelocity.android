package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class GrowthShareButtonBinding implements InterfaceC29070a {

    @NonNull
    private final GrowthShareButton rootView;

    @NonNull
    public final ImageButton shareButton;

    private GrowthShareButtonBinding(@NonNull GrowthShareButton growthShareButton, @NonNull ImageButton imageButton) {
        this.rootView = growthShareButton;
        this.shareButton = imageButton;
    }

    @NonNull
    public static GrowthShareButtonBinding bind(@NonNull View view) {
        int i14 = C10001R.id.share_button;
        ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
        if (imageButton != null) {
            return new GrowthShareButtonBinding((GrowthShareButton) view, imageButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static GrowthShareButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GrowthShareButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.growth_share_button, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public GrowthShareButton getRoot() {
        return this.rootView;
    }
}
