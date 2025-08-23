package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.p125lx.C16007R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxSelectTicketButtonBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton lxSelectTicketButton;

    @NonNull
    private final View rootView;

    private LxSelectTicketButtonBinding(@NonNull View view, @NonNull UDSButton uDSButton) {
        this.rootView = view;
        this.lxSelectTicketButton = uDSButton;
    }

    @NonNull
    public static LxSelectTicketButtonBinding bind(@NonNull View view) {
        int i14 = C16007R.id.lx_select_ticket_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            return new LxSelectTicketButtonBinding(view, uDSButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxSelectTicketButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_select_ticket_button, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
