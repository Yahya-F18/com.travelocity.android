package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TabletHotelRoomHeaderBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView headerImageView;

    @NonNull
    public final LinearLayout roomFeaturesContainer;

    @NonNull
    public final ImageView roomInfoIcon;

    @NonNull
    public final ImageView roomPhotoIndicator;

    @NonNull
    public final TextView roomTypeTextView;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView viewDetailsText;

    private TabletHotelRoomHeaderBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = view;
        this.headerImageView = imageView;
        this.roomFeaturesContainer = linearLayout;
        this.roomInfoIcon = imageView2;
        this.roomPhotoIndicator = imageView3;
        this.roomTypeTextView = textView;
        this.viewDetailsText = textView2;
    }

    @NonNull
    public static TabletHotelRoomHeaderBinding bind(@NonNull View view) {
        int i14 = C15181R.id.header_image_view;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C15181R.id.room_features_container;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C15181R.id.room_info_icon;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C15181R.id.room_photo_indicator;
                    ImageView imageView3 = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView3 != null) {
                        i14 = C15181R.id.room_type_text_view;
                        TextView textView = (TextView) C29071b.m86554a(view, i14);
                        if (textView != null) {
                            i14 = C15181R.id.view_details_text;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null) {
                                return new TabletHotelRoomHeaderBinding(view, imageView, linearLayout, imageView2, imageView3, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TabletHotelRoomHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.tablet_hotel_room_header, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
