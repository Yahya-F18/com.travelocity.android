package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelRoomRateActionButtonBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton hotelBookButton;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView soldOutButton;

    @NonNull
    public final Button viewRoomButton;

    private HotelRoomRateActionButtonBinding(@NonNull View view, @NonNull UDSButton uDSButton, @NonNull TextView textView, @NonNull Button button) {
        this.rootView = view;
        this.hotelBookButton = uDSButton;
        this.soldOutButton = textView;
        this.viewRoomButton = button;
    }

    @NonNull
    public static HotelRoomRateActionButtonBinding bind(@NonNull View view) {
        int i14 = C15181R.id.hotel_book_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C15181R.id.sold_out_button;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C15181R.id.view_room_button;
                Button button = (Button) C29071b.m86554a(view, i14);
                if (button != null) {
                    return new HotelRoomRateActionButtonBinding(view, uDSButton, textView, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelRoomRateActionButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_room_rate_action_button, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
