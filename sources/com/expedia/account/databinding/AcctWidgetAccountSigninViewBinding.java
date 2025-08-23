package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.expedia.account.singlepage.SinglePageInputTextPresenter;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.android.design.component.UDSButton;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctWidgetAccountSigninViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageButton facebookSignInButton;

    @NonNull
    public final UDSBanner forcedLogoutMessagingBanner;

    @NonNull
    public final ImageButton googleSignInButton;

    @NonNull
    public final LinearLayout multipleSigninOptionsLayout;

    /* renamed from: or */
    @NonNull
    public final TextView f46551or;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView signinAnotherAccountTextView;

    @NonNull
    public final UDSButton signinButton;

    @NonNull
    public final SinglePageInputTextPresenter signinEmailAddress;

    @NonNull
    public final UDSButton signinForgotPassword;

    @NonNull
    public final SinglePageInputTextPresenter signinPassword;

    @NonNull
    public final Button signinWithFacebookButton;

    @NonNull
    public final Button signinWithGoogleButton;

    private AcctWidgetAccountSigninViewBinding(@NonNull View view, @NonNull ImageButton imageButton, @NonNull UDSBanner uDSBanner, @NonNull ImageButton imageButton2, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSButton uDSButton, @NonNull SinglePageInputTextPresenter singlePageInputTextPresenter, @NonNull UDSButton uDSButton2, @NonNull SinglePageInputTextPresenter singlePageInputTextPresenter2, @NonNull Button button, @NonNull Button button2) {
        this.rootView = view;
        this.facebookSignInButton = imageButton;
        this.forcedLogoutMessagingBanner = uDSBanner;
        this.googleSignInButton = imageButton2;
        this.multipleSigninOptionsLayout = linearLayout;
        this.f46551or = textView;
        this.signinAnotherAccountTextView = textView2;
        this.signinButton = uDSButton;
        this.signinEmailAddress = singlePageInputTextPresenter;
        this.signinForgotPassword = uDSButton2;
        this.signinPassword = singlePageInputTextPresenter2;
        this.signinWithFacebookButton = button;
        this.signinWithGoogleButton = button2;
    }

    @NonNull
    public static AcctWidgetAccountSigninViewBinding bind(@NonNull View view) {
        int i14 = C9510R.id.facebook_sign_in_button;
        ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
        if (imageButton != null) {
            i14 = C9510R.id.forced_logout_messaging_banner;
            UDSBanner uDSBanner = (UDSBanner) C29071b.m86554a(view, i14);
            if (uDSBanner != null) {
                i14 = C9510R.id.google_sign_in_button;
                ImageButton imageButton2 = (ImageButton) C29071b.m86554a(view, i14);
                if (imageButton2 != null) {
                    i14 = C9510R.id.multiple_signin_options_layout;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        i14 = C9510R.id.f46544or;
                        TextView textView = (TextView) C29071b.m86554a(view, i14);
                        if (textView != null) {
                            i14 = C9510R.id.signin_another_account_text_view;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null) {
                                i14 = C9510R.id.signin_button;
                                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                                if (uDSButton != null) {
                                    i14 = C9510R.id.signin_email_address;
                                    SinglePageInputTextPresenter singlePageInputTextPresenter = (SinglePageInputTextPresenter) C29071b.m86554a(view, i14);
                                    if (singlePageInputTextPresenter != null) {
                                        i14 = C9510R.id.signin_forgot_password;
                                        UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                                        if (uDSButton2 != null) {
                                            i14 = C9510R.id.signin_password;
                                            SinglePageInputTextPresenter singlePageInputTextPresenter2 = (SinglePageInputTextPresenter) C29071b.m86554a(view, i14);
                                            if (singlePageInputTextPresenter2 != null) {
                                                i14 = C9510R.id.signin_with_facebook_button;
                                                Button button = (Button) C29071b.m86554a(view, i14);
                                                if (button != null) {
                                                    i14 = C9510R.id.signin_with_google_button;
                                                    Button button2 = (Button) C29071b.m86554a(view, i14);
                                                    if (button2 != null) {
                                                        return new AcctWidgetAccountSigninViewBinding(view, imageButton, uDSBanner, imageButton2, linearLayout, textView, textView2, uDSButton, singlePageInputTextPresenter, uDSButton2, singlePageInputTextPresenter2, button, button2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AcctWidgetAccountSigninViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9510R.layout.acct__widget_account_signin_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
