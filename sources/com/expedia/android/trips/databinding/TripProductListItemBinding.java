package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.triplist.TripProductItemView;
import com.expedia.bookings.itin.triplist.TripProductOptionsView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripProductListItemBinding implements InterfaceC29070a {

    @NonNull
    public final TextView pastTripTitle;

    @NonNull
    private final TripProductItemView rootView;

    @NonNull
    public final ImageView tripFolderListItemChevron;

    @NonNull
    public final ConstraintLayout tripProductDescriptionContainer;

    @NonNull
    public final View tripProductDescriptionDivider;

    @NonNull
    public final ImageView tripProductItemIcon;

    @NonNull
    public final TextView tripProductItemSubtitle;

    @NonNull
    public final TextView tripProductItemTitle;

    @NonNull
    public final TripProductOptionsView tripProductOptions;

    private TripProductListItemBinding(@NonNull TripProductItemView tripProductItemView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TripProductOptionsView tripProductOptionsView) {
        this.rootView = tripProductItemView;
        this.pastTripTitle = textView;
        this.tripFolderListItemChevron = imageView;
        this.tripProductDescriptionContainer = constraintLayout;
        this.tripProductDescriptionDivider = view;
        this.tripProductItemIcon = imageView2;
        this.tripProductItemSubtitle = textView2;
        this.tripProductItemTitle = textView3;
        this.tripProductOptions = tripProductOptionsView;
    }

    @NonNull
    public static TripProductListItemBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9867R.id.past_trip_title;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9867R.id.trip_folder_list_item_chevron;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C9867R.id.trip_product_description_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                if (constraintLayout != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9867R.id.trip_product_description_divider))) != null) {
                    i14 = C9867R.id.trip_product_item_icon;
                    ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView2 != null) {
                        i14 = C9867R.id.trip_product_item_subtitle;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            i14 = C9867R.id.trip_product_item_title;
                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                            if (textView3 != null) {
                                i14 = C9867R.id.trip_product_options;
                                TripProductOptionsView tripProductOptionsView = (TripProductOptionsView) C29071b.m86554a(view, i14);
                                if (tripProductOptionsView != null) {
                                    return new TripProductListItemBinding((TripProductItemView) view, textView, imageView, constraintLayout, viewM86554a, imageView2, textView2, textView3, tripProductOptionsView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripProductListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripProductListItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trip_product_list_item, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TripProductItemView getRoot() {
        return this.rootView;
    }
}
