package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinGenericMapViewBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    private ItinGenericMapViewBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static ItinGenericMapViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItinGenericMapViewBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItinGenericMapViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.itin_generic_map_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
