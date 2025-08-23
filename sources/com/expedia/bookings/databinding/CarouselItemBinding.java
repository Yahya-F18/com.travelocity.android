package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.C9869R;
import com.google.android.material.card.MaterialCardView;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class CarouselItemBinding implements InterfaceC29070a {

    @NonNull
    public final MaterialCardView carouselCardView;

    @NonNull
    public final UDSBadge carouselItemBadge;

    @NonNull
    public final ImageView carouselItemImage;

    @NonNull
    public final TextView carouselItemSubtitle;

    @NonNull
    public final TextView carouselItemTitle;

    @NonNull
    private final ConstraintLayout rootView;

    private CarouselItemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull UDSBadge uDSBadge, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.carouselCardView = materialCardView;
        this.carouselItemBadge = uDSBadge;
        this.carouselItemImage = imageView;
        this.carouselItemSubtitle = textView;
        this.carouselItemTitle = textView2;
    }

    @NonNull
    public static CarouselItemBinding bind(@NonNull View view) {
        int i14 = C9869R.id.carousel_card_view;
        MaterialCardView materialCardView = (MaterialCardView) C29071b.m86554a(view, i14);
        if (materialCardView != null) {
            i14 = C9869R.id.carousel_item_badge;
            UDSBadge uDSBadge = (UDSBadge) C29071b.m86554a(view, i14);
            if (uDSBadge != null) {
                i14 = C9869R.id.carousel_item_image;
                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                if (imageView != null) {
                    i14 = C9869R.id.carousel_item_subtitle;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C9869R.id.carousel_item_title;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            return new CarouselItemBinding((ConstraintLayout) view, materialCardView, uDSBadge, imageView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CarouselItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CarouselItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.carousel_item, viewGroup, false);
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
