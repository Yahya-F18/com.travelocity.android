package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.account.AccountView;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class AccountLibActivityBinding implements InterfaceC29070a {

    @NonNull
    public final AccountView accountView;

    @NonNull
    private final View rootView;

    private AccountLibActivityBinding(@NonNull View view, @NonNull AccountView accountView) {
        this.rootView = view;
        this.accountView = accountView;
    }

    @NonNull
    public static AccountLibActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.account_view;
        AccountView accountView = (AccountView) C29071b.m86554a(view, i14);
        if (accountView != null) {
            return new AccountLibActivityBinding(view, accountView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AccountLibActivityBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.account_lib_activity, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
