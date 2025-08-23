package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelCellAmenitiesBinding implements InterfaceC29070a {

    @NonNull
    public final ConstraintLayout amenitiesContainer;

    @NonNull
    public final Flow amenitiesContainerFlow;

    @NonNull
    private final View rootView;

    private HotelCellAmenitiesBinding(@NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull Flow flow) {
        this.rootView = view;
        this.amenitiesContainer = constraintLayout;
        this.amenitiesContainerFlow = flow;
    }

    @NonNull
    public static HotelCellAmenitiesBinding bind(@NonNull View view) {
        int i14 = C15181R.id.amenities_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
        if (constraintLayout != null) {
            i14 = C15181R.id.amenities_container_flow;
            Flow flow = (Flow) C29071b.m86554a(view, i14);
            if (flow != null) {
                return new HotelCellAmenitiesBinding(view, constraintLayout, flow);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelCellAmenitiesBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_cell_amenities, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
