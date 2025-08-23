package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailTopAmenitiesViewBinding implements InterfaceC29070a {

    @NonNull
    public final ConstraintLayout etpContainer;

    @NonNull
    public final TextView etpTextView;

    @NonNull
    public final LinearLayout leftContainer;

    @NonNull
    public final TextView leftFreeCancelTextView;

    @NonNull
    public final View leftRightHorizontalDivider;

    @NonNull
    public final TextView noCcTextView;

    @NonNull
    public final LinearLayout rightContainer;

    @NonNull
    public final ImageView rightInfoIcon;

    @NonNull
    private final View rootView;

    private HotelDetailTopAmenitiesViewBinding(@NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull View view2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView) {
        this.rootView = view;
        this.etpContainer = constraintLayout;
        this.etpTextView = textView;
        this.leftContainer = linearLayout;
        this.leftFreeCancelTextView = textView2;
        this.leftRightHorizontalDivider = view2;
        this.noCcTextView = textView3;
        this.rightContainer = linearLayout2;
        this.rightInfoIcon = imageView;
    }

    @NonNull
    public static HotelDetailTopAmenitiesViewBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C15181R.id.etp_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
        if (constraintLayout != null) {
            i14 = C15181R.id.etp_text_view;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C15181R.id.left_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C15181R.id.left_free_cancel_text_view;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.left_right_horizontal_divider))) != null) {
                        i14 = C15181R.id.no_cc_text_view;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C15181R.id.right_container;
                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout2 != null) {
                                i14 = C15181R.id.right_info_icon;
                                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                                if (imageView != null) {
                                    return new HotelDetailTopAmenitiesViewBinding(view, constraintLayout, textView, linearLayout, textView2, viewM86554a, textView3, linearLayout2, imageView);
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
    public static HotelDetailTopAmenitiesViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_detail_top_amenities_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
