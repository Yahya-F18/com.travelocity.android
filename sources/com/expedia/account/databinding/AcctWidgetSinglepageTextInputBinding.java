package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctWidgetSinglepageTextInputBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSFormField singlePageTextField;

    private AcctWidgetSinglepageTextInputBinding(@NonNull View view, @NonNull UDSFormField uDSFormField) {
        this.rootView = view;
        this.singlePageTextField = uDSFormField;
    }

    @NonNull
    public static AcctWidgetSinglepageTextInputBinding bind(@NonNull View view) {
        int i14 = C9510R.id.single_page_text_field;
        UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
        if (uDSFormField != null) {
            return new AcctWidgetSinglepageTextInputBinding(view, uDSFormField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AcctWidgetSinglepageTextInputBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9510R.layout.acct__widget_singlepage_text_input, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
