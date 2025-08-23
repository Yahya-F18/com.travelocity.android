package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class WidgetItinViewReceiptBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final EGDSButton viewReceiptButton;

    private WidgetItinViewReceiptBinding(@NonNull View view, @NonNull EGDSButton eGDSButton) {
        this.rootView = view;
        this.viewReceiptButton = eGDSButton;
    }

    @NonNull
    public static WidgetItinViewReceiptBinding bind(@NonNull View view) {
        int i14 = C9867R.id.view_receipt_button;
        EGDSButton eGDSButton = (EGDSButton) C29071b.m86554a(view, i14);
        if (eGDSButton != null) {
            return new WidgetItinViewReceiptBinding(view, eGDSButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetItinViewReceiptBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9867R.layout.widget_itin_view_receipt, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
