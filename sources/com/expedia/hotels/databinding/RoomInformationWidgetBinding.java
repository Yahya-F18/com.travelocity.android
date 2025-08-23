package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class RoomInformationWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout container;

    @NonNull
    public final HotelDetailGalleryView gallery;

    @NonNull
    public final LinearLayout roomDetailContentContainer;

    @NonNull
    public final TextView roomHeading;

    @NonNull
    public final LinearLayout roomOffersContainer;

    @NonNull
    public final TextView roomSubHeading;

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSToolbar toolbar;

    private RoomInformationWidgetBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull HotelDetailGalleryView hotelDetailGalleryView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull LinearLayout linearLayout3, @NonNull TextView textView2, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.container = linearLayout;
        this.gallery = hotelDetailGalleryView;
        this.roomDetailContentContainer = linearLayout2;
        this.roomHeading = textView;
        this.roomOffersContainer = linearLayout3;
        this.roomSubHeading = textView2;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static RoomInformationWidgetBinding bind(@NonNull View view) {
        int i14 = C15181R.id.container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C15181R.id.gallery;
            HotelDetailGalleryView hotelDetailGalleryView = (HotelDetailGalleryView) C29071b.m86554a(view, i14);
            if (hotelDetailGalleryView != null) {
                i14 = C15181R.id.room_detail_content_container;
                LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout2 != null) {
                    i14 = C15181R.id.room_heading;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C15181R.id.room_offers_container;
                        LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout3 != null) {
                            i14 = C15181R.id.room_sub_heading;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null) {
                                i14 = C15181R.id.toolbar;
                                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                if (uDSToolbar != null) {
                                    return new RoomInformationWidgetBinding(view, linearLayout, hotelDetailGalleryView, linearLayout2, textView, linearLayout3, textView2, uDSToolbar);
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
    public static RoomInformationWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.room_information_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
