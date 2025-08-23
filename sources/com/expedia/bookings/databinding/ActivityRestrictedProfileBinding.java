package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityRestrictedProfileBinding implements InterfaceC29070a {

    @NonNull
    public final TextView restrictedProfileMessage;

    @NonNull
    private final View rootView;

    private ActivityRestrictedProfileBinding(@NonNull View view, @NonNull TextView textView) {
        this.rootView = view;
        this.restrictedProfileMessage = textView;
    }

    @NonNull
    public static ActivityRestrictedProfileBinding bind(@NonNull View view) {
        int i14 = C9869R.id.restricted_profile_message;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new ActivityRestrictedProfileBinding(view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityRestrictedProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.activity_restricted_profile, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
