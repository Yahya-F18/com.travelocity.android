package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.content.dots.CarouselPagedDotsView;
import com.expedia.hotels.infosite.gallery.content.recycler.HotelDetailGalleryRecyclerView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailGalleryViewBinding implements InterfaceC29070a {

    @NonNull
    public final CarouselPagedDotsView hotelDetailCarouselPagedDots;

    @NonNull
    public final TextView hotelGalleryDescription;

    @NonNull
    public final LinearLayout hotelGalleryDescriptionContainer;

    @NonNull
    public final TextView hotelGalleryFullscreenPhotoCount;

    @NonNull
    public final ImageView hotelGalleryGridIcon;

    @NonNull
    public final View hotelGalleryImageBottomGradient;

    @NonNull
    public final View hotelGalleryIndicator;

    @NonNull
    public final TextView hotelGallerySeeAllIcon;

    @NonNull
    public final View hotelGallerySeeAllOverlay;

    @NonNull
    public final HotelDetailGalleryRecyclerView imagesGallery;

    @NonNull
    private final View rootView;

    private HotelDetailGalleryViewBinding(@NonNull View view, @NonNull CarouselPagedDotsView carouselPagedDotsView, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull View view2, @NonNull View view3, @NonNull TextView textView3, @NonNull View view4, @NonNull HotelDetailGalleryRecyclerView hotelDetailGalleryRecyclerView) {
        this.rootView = view;
        this.hotelDetailCarouselPagedDots = carouselPagedDotsView;
        this.hotelGalleryDescription = textView;
        this.hotelGalleryDescriptionContainer = linearLayout;
        this.hotelGalleryFullscreenPhotoCount = textView2;
        this.hotelGalleryGridIcon = imageView;
        this.hotelGalleryImageBottomGradient = view2;
        this.hotelGalleryIndicator = view3;
        this.hotelGallerySeeAllIcon = textView3;
        this.hotelGallerySeeAllOverlay = view4;
        this.imagesGallery = hotelDetailGalleryRecyclerView;
    }

    @NonNull
    public static HotelDetailGalleryViewBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        View viewM86554a3;
        int i14 = C15181R.id.hotel_detail_carousel_paged_dots;
        CarouselPagedDotsView carouselPagedDotsView = (CarouselPagedDotsView) C29071b.m86554a(view, i14);
        if (carouselPagedDotsView != null) {
            i14 = C15181R.id.hotel_gallery_description;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C15181R.id.hotel_gallery_description_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C15181R.id.hotel_gallery_fullscreen_photo_count;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C15181R.id.hotel_gallery_grid_icon;
                        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                        if (imageView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.hotel_gallery_image_bottom_gradient))) != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C15181R.id.hotel_gallery_indicator))) != null) {
                            i14 = C15181R.id.hotel_gallery_see_all_icon;
                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                            if (textView3 != null && (viewM86554a3 = C29071b.m86554a(view, (i14 = C15181R.id.hotel_gallery_see_all_overlay))) != null) {
                                i14 = C15181R.id.images_gallery;
                                HotelDetailGalleryRecyclerView hotelDetailGalleryRecyclerView = (HotelDetailGalleryRecyclerView) C29071b.m86554a(view, i14);
                                if (hotelDetailGalleryRecyclerView != null) {
                                    return new HotelDetailGalleryViewBinding(view, carouselPagedDotsView, textView, linearLayout, textView2, imageView, viewM86554a, viewM86554a2, textView3, viewM86554a3, hotelDetailGalleryRecyclerView);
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
    public static HotelDetailGalleryViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_detail_gallery_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
