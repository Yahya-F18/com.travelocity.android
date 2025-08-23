package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class LoyaltyEarnMessageBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView spannableText;

    private LoyaltyEarnMessageBinding(@NonNull View view, @NonNull TextView textView) {
        this.rootView = view;
        this.spannableText = textView;
    }

    @NonNull
    public static LoyaltyEarnMessageBinding bind(@NonNull View view) {
        int i14 = C14424R.id.spannableText;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new LoyaltyEarnMessageBinding(view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LoyaltyEarnMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C14424R.layout.loyalty_earn_message, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
