package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ExploreDestinationViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView exploreDestinationChevron;

    @NonNull
    public final LinearLayout exploreDestinationContainer;

    @NonNull
    public final ImageView exploreDestinationImage;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final CardView tripExploreDestinationCardView;

    @NonNull
    public final TextView yourDestinationGuideSubtitle;

    @NonNull
    public final TextView yourDestinationGuideTitle;

    private ExploreDestinationViewBinding(@NonNull CardView cardView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView2, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = cardView;
        this.exploreDestinationChevron = imageView;
        this.exploreDestinationContainer = linearLayout;
        this.exploreDestinationImage = imageView2;
        this.tripExploreDestinationCardView = cardView2;
        this.yourDestinationGuideSubtitle = textView;
        this.yourDestinationGuideTitle = textView2;
    }

    @NonNull
    public static ExploreDestinationViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.explore_destination_chevron;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9867R.id.explore_destination_container;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C9867R.id.explore_destination_image;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    CardView cardView = (CardView) view;
                    i14 = C9867R.id.your_destination_guide_subtitle;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C9867R.id.your_destination_guide_title;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            return new ExploreDestinationViewBinding(cardView, imageView, linearLayout, imageView2, cardView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ExploreDestinationViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ExploreDestinationViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.explore_destination_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CardView getRoot() {
        return this.rootView;
    }
}
