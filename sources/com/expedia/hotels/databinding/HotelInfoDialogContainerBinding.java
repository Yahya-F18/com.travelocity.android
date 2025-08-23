package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelInfoDialogContainerBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout hotelInfoDialogItemContainer;

    @NonNull
    private final LinearLayout rootView;

    private HotelInfoDialogContainerBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.hotelInfoDialogItemContainer = linearLayout2;
    }

    @NonNull
    public static HotelInfoDialogContainerBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new HotelInfoDialogContainerBinding(linearLayout, linearLayout);
    }

    @NonNull
    public static HotelInfoDialogContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelInfoDialogContainerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_info_dialog_container, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
