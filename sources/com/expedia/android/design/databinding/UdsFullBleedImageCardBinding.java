package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSImage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsFullBleedImageCardBinding implements InterfaceC29070a {

    @NonNull
    public final UDSImage fullBleedImage;

    @NonNull
    private final View rootView;

    private UdsFullBleedImageCardBinding(@NonNull View view, @NonNull UDSImage uDSImage) {
        this.rootView = view;
        this.fullBleedImage = uDSImage;
    }

    @NonNull
    public static UdsFullBleedImageCardBinding bind(@NonNull View view) {
        int i14 = C9671R.id.full_bleed_image;
        UDSImage uDSImage = (UDSImage) C29071b.m86554a(view, i14);
        if (uDSImage != null) {
            return new UdsFullBleedImageCardBinding(view, uDSImage);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsFullBleedImageCardBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_full_bleed_image_card, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
