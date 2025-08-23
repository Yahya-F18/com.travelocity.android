package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ImageChevronBannerBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView imageChevronBannerFallbackImage;

    @NonNull
    public final ImageView imageChevronBannerLeftImage;

    @NonNull
    public final TextView imageChevronBannerSubtitle;

    @NonNull
    public final TextView imageChevronBannerTitle;

    @NonNull
    public final UDSCardView imageChevronCardView;

    @NonNull
    private final ImageChevronBannerView rootView;

    private ImageChevronBannerBinding(@NonNull ImageChevronBannerView imageChevronBannerView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSCardView uDSCardView) {
        this.rootView = imageChevronBannerView;
        this.imageChevronBannerFallbackImage = imageView;
        this.imageChevronBannerLeftImage = imageView2;
        this.imageChevronBannerSubtitle = textView;
        this.imageChevronBannerTitle = textView2;
        this.imageChevronCardView = uDSCardView;
    }

    @NonNull
    public static ImageChevronBannerBinding bind(@NonNull View view) {
        int i14 = C9867R.id.image_chevron_banner_fallback_image;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9867R.id.image_chevron_banner_left_image;
            ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
            if (imageView2 != null) {
                i14 = C9867R.id.image_chevron_banner_subtitle;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9867R.id.image_chevron_banner_title;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C9867R.id.image_chevron_card_view;
                        UDSCardView uDSCardView = (UDSCardView) C29071b.m86554a(view, i14);
                        if (uDSCardView != null) {
                            return new ImageChevronBannerBinding((ImageChevronBannerView) view, imageView, imageView2, textView, textView2, uDSCardView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ImageChevronBannerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ImageChevronBannerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.image_chevron_banner, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ImageChevronBannerView getRoot() {
        return this.rootView;
    }
}
