package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelCellPriceTopAmenityBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout priceContainer;

    @NonNull
    public final ImageView priceInfoIcon;

    @NonNull
    public final LinearLayout priceInfoIconContainer;

    @NonNull
    public final LinearLayout priceMessages;

    @NonNull
    public final TextView pricePerNight;

    @NonNull
    public final PriceSummaryWrapper priceSummary;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView strikeThroughPrice;

    private HotelCellPriceTopAmenityBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull PriceSummaryWrapper priceSummaryWrapper, @NonNull TextView textView2) {
        this.rootView = view;
        this.priceContainer = linearLayout;
        this.priceInfoIcon = imageView;
        this.priceInfoIconContainer = linearLayout2;
        this.priceMessages = linearLayout3;
        this.pricePerNight = textView;
        this.priceSummary = priceSummaryWrapper;
        this.strikeThroughPrice = textView2;
    }

    @NonNull
    public static HotelCellPriceTopAmenityBinding bind(@NonNull View view) {
        int i14 = C15181R.id.price_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C15181R.id.price_info_icon;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C15181R.id.price_info_icon_container;
                LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout2 != null) {
                    i14 = C15181R.id.price_messages;
                    LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout3 != null) {
                        i14 = C15181R.id.price_per_night;
                        TextView textView = (TextView) C29071b.m86554a(view, i14);
                        if (textView != null) {
                            i14 = C15181R.id.price_summary;
                            PriceSummaryWrapper priceSummaryWrapper = (PriceSummaryWrapper) C29071b.m86554a(view, i14);
                            if (priceSummaryWrapper != null) {
                                i14 = C15181R.id.strike_through_price;
                                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                if (textView2 != null) {
                                    return new HotelCellPriceTopAmenityBinding(view, linearLayout, imageView, linearLayout2, linearLayout3, textView, priceSummaryWrapper, textView2);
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
    public static HotelCellPriceTopAmenityBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_cell_price_top_amenity, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
