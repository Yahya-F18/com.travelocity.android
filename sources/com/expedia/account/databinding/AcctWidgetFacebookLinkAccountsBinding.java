package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.expedia.account.singlepage.SinglePageInputTextPresenter;
import com.expedia.android.design.component.UDSToolbar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctWidgetFacebookLinkAccountsBinding implements InterfaceC29070a {

    @NonNull
    public final SinglePageInputTextPresenter facebookEmailAddress;

    @NonNull
    public final TextView facebookForgotPassword;

    @NonNull
    public final TextView facebookHeaderMessage;

    @NonNull
    public final Button facebookLinkAccountsButton;

    @NonNull
    public final SinglePageInputTextPresenter facebookPassword;

    @NonNull
    public final UDSToolbar facebookToolbar;

    @NonNull
    private final View rootView;

    private AcctWidgetFacebookLinkAccountsBinding(@NonNull View view, @NonNull SinglePageInputTextPresenter singlePageInputTextPresenter, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull SinglePageInputTextPresenter singlePageInputTextPresenter2, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.facebookEmailAddress = singlePageInputTextPresenter;
        this.facebookForgotPassword = textView;
        this.facebookHeaderMessage = textView2;
        this.facebookLinkAccountsButton = button;
        this.facebookPassword = singlePageInputTextPresenter2;
        this.facebookToolbar = uDSToolbar;
    }

    @NonNull
    public static AcctWidgetFacebookLinkAccountsBinding bind(@NonNull View view) {
        int i14 = C9510R.id.facebook_email_address;
        SinglePageInputTextPresenter singlePageInputTextPresenter = (SinglePageInputTextPresenter) C29071b.m86554a(view, i14);
        if (singlePageInputTextPresenter != null) {
            i14 = C9510R.id.facebook_forgot_password;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9510R.id.facebook_header_message;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9510R.id.facebook_link_accounts_button;
                    Button button = (Button) C29071b.m86554a(view, i14);
                    if (button != null) {
                        i14 = C9510R.id.facebook_password;
                        SinglePageInputTextPresenter singlePageInputTextPresenter2 = (SinglePageInputTextPresenter) C29071b.m86554a(view, i14);
                        if (singlePageInputTextPresenter2 != null) {
                            i14 = C9510R.id.facebook_toolbar;
                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                            if (uDSToolbar != null) {
                                return new AcctWidgetFacebookLinkAccountsBinding(view, singlePageInputTextPresenter, textView, textView2, button, singlePageInputTextPresenter2, uDSToolbar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AcctWidgetFacebookLinkAccountsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9510R.layout.acct__widget_facebook_link_accounts, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
